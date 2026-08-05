package org.asoiroboit.project

import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.*

@Serializable
data class MemberSkills(
    @SerialName("Mechanical") val mechanical: Int = 0,
    @SerialName("Organization") val organization: Int = 0,
    @SerialName("PR") val pr: Int = 0,
    @SerialName("Programming") val programming: Int = 0
)

@Serializable
data class MemberStats(
    val competence: Int = 0,
    val responsibility: Int = 0,
    val skills: MemberSkills = MemberSkills(),
    @SerialName("assigned_tasks_count") val openTasks: Int = 0,
    @SerialName("active_members_total") val activeMembers: Int = 0,
    @SerialName("ongoing_projects_total") val ongoingProjects: Int = 0,
    val name: String = "",
    val active: Boolean = false,
    val role: String = ""
)

@Serializable
data class MemberTask(
    val id: String = "",
    val title: String = "",
    val status: String = "",
    val deadline: String = "",
    val description: String = "",
    @SerialName("primary_skill") val primarySkill: String = "",
    val difficulty: Int = 0
)

// Request Models
@Serializable
data class MemberRequest(
    val action: String,
    val username: String? = null,
    val name: String? = null,
    val competence: Int? = null,
    val responsibility: Int? = null,
    val skill_organization: Int? = null,
    val skill_mechanical: Int? = null,
    val skill_programming: Int? = null,
    val skill_pr: Int? = null
)

@Serializable
data class TaskRequest(
    val action: String,
    val username: String? = null,
    val task_id: String? = null,
    val title: String? = null,
    val description: String? = null,
    val primary_skill: String? = null,
    val difficulty: Int? = null,
    val completion_status: String? = null,
    val comments: String? = null,
    val min_competence: Int? = null,
    val min_skill: Int? = null
)

@Serializable
data class EventRequest(
    val action: String,
    val title: String,
    val date: String
)

@Serializable
data class GenericRequest(
    val username: String? = null,
    val password: String? = null,
    val confirm: Boolean? = null
)

@Serializable
data class MemberTasksResponse(
    val username: String = "",
    @SerialName("assigned_tasks") val assignedTasks: List<MemberTask> = emptyList(),
    @SerialName("backlog_tasks") val backlogTasks: List<MemberTask> = emptyList(),
    @SerialName("assigned_count") val assignedCount: Int = 0,
    @SerialName("backlog_count") val backlogCount: Int = 0
)

class WebhookService {
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
        encodeDefaults = false // Don't send null fields
    }

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(json)
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 15000
            connectTimeoutMillis = 10000
            socketTimeoutMillis = 15000
        }
    }

    private val baseUrl = "https://n8n.vot-in.com/webhook"

    suspend fun getMyStats(username: String): MemberStats {
        println("Fetching stats for $username...")
        return try {
            val response = client.post("$baseUrl/member") {
                contentType(ContentType.Application.Json)
                setBody(MemberRequest(action = "stats", username = username))
            }
            val rawBody = response.bodyAsText()
            println("RAW Stats Response: $rawBody")
            
            val jsonElement = json.parseToJsonElement(rawBody)
            when (jsonElement) {
                is JsonArray -> {
                    if (jsonElement.isNotEmpty()) json.decodeFromJsonElement<MemberStats>(jsonElement[0]) else MemberStats()
                }
                is JsonObject -> {
                    if (jsonElement.containsKey("stats")) {
                        json.decodeFromJsonElement<MemberStats>(jsonElement["stats"]!!)
                    } else {
                        // Look for the username key, being robust to whitespace or case
                        val normalizedUser = username.trim().lowercase()
                        val matchingKey = jsonElement.keys.find { it.trim().lowercase() == normalizedUser }
                        
                        if (matchingKey != null) {
                            json.decodeFromJsonElement<MemberStats>(jsonElement[matchingKey]!!)
                        } else {
                            json.decodeFromJsonElement<MemberStats>(jsonElement)
                        }
                    }
                }
                else -> MemberStats()
            }
        } catch (e: Exception) {
            println("Error fetching stats: ${e.message}")
            MemberStats()
        }
    }

    suspend fun getMyTasks(username: String): MemberTasksResponse {
        println("Fetching tasks for $username...")
        return try {
            val response = client.post("$baseUrl/mytasks") {
                contentType(ContentType.Application.Json)
                setBody(GenericRequest(username = username))
            }
            val rawBody = response.bodyAsText()
            println("RAW Tasks Response: $rawBody")
            
            try {
                val decoded = json.decodeFromString<MemberTasksResponse>(rawBody)
                println("SUCCESS: Decoded ${decoded.assignedTasks.size} assigned tasks.")
                decoded
            } catch (e: Exception) {
                println("DECODE ERROR: ${e.message}")
                // Manual fallback parsing
                val jsonElement = json.parseToJsonElement(rawBody)
                if (jsonElement is JsonObject) {
                    val assigned = jsonElement["assigned_tasks"]?.let { 
                        try { json.decodeFromJsonElement<List<MemberTask>>(it) } catch (e2: Exception) { 
                            println("Nested Assigned Parse Error: ${e2.message}")
                            emptyList<MemberTask>() 
                        }
                    } ?: emptyList()
                    MemberTasksResponse(username = username, assignedTasks = assigned)
                } else {
                    MemberTasksResponse(username = username)
                }
            }
        } catch (e: Exception) {
            println("FETCH ERROR: ${e.message}")
            MemberTasksResponse(username = username)
        }
    }

    suspend fun completeTask(username: String, taskId: String, comments: String = ""): Boolean {
        println("Completing task $taskId for $username...")
        return try {
            val request = TaskRequest(
                action = "complete",
                task_id = taskId,
                completion_status = "COMPLETE",
                comments = comments,
                username = username
            )
            val response = client.post("$baseUrl/task") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            println("Complete task response: ${response.status}")
            response.status.isSuccess()
        } catch (e: Exception) {
            println("Error completing task: ${e.message}")
            false
        }
    }

    suspend fun addTask(
        title: String,
        description: String,
        primarySkill: String,
        difficulty: Int,
        minCompetence: Int = 0,
        minSkill: Int = 0
    ): Boolean {
        println("Adding task '$title'...")
        return try {
            val request = TaskRequest(
                action = "add",
                title = title,
                description = description,
                primary_skill = primarySkill,
                difficulty = difficulty,
                min_competence = minCompetence,
                min_skill = minSkill
            )
            val response = client.post("$baseUrl/task") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            println("Add task response: ${response.status}")
            response.status.isSuccess()
        } catch (e: Exception) {
            println("Error adding task: ${e.message}")
            false
        }
    }

    suspend fun addMember(
        username: String,
        name: String,
        competence: Int = 50,
        responsibility: Int = 50,
        org: Int = 50,
        mech: Int = 50,
        prog: Int = 50,
        pr: Int = 50
    ): Boolean {
        println("Adding member $username...")
        return try {
            val request = MemberRequest(
                action = "add",
                username = username,
                name = name,
                competence = competence,
                responsibility = responsibility,
                skill_organization = org,
                skill_mechanical = mech,
                skill_programming = prog,
                skill_pr = pr
            )
            val response = client.post("$baseUrl/member") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            println("Add member response: ${response.status}")
            response.status.isSuccess()
        } catch (e: Exception) {
            println("Error adding member: ${e.message}")
            false
        }
    }

    suspend fun runWeeklyProcess(): Boolean {
        println("Running weekly process...")
        return try {
            val response = client.post("$baseUrl/weekly") {
                contentType(ContentType.Application.Json)
                setBody(GenericRequest(confirm = true))
            }
            response.status.isSuccess()
        } catch (e: Exception) {
            false
        }
    }

    suspend fun adminLogin(password: String): Boolean {
        return try {
            val response = client.post("$baseUrl/admin") {
                contentType(ContentType.Application.Json)
                setBody(GenericRequest(password = password))
            }
            response.status.isSuccess()
        } catch (e: Exception) {
            false
        }
    }

    suspend fun addEvent(title: String, date: String): Boolean {
        return try {
            val response = client.post("$baseUrl/event") {
                contentType(ContentType.Application.Json)
                setBody(EventRequest(action = "add", title = title, date = date))
            }
            response.status.isSuccess()
        } catch (e: Exception) {
            false
        }
    }
}
