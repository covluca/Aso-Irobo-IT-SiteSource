package org.asoiroboit.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.asoiroboit.project.*
import org.asoiroboit.project.theme.*

@Composable
fun TeamManagementScreen() {
    var username by remember { mutableStateOf(getMemberId()) }
    var isAdmin by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val service = remember { WebhookService() }
    
    var stats by remember { mutableStateOf(MemberStats()) }
    var assignedTasks by remember { mutableStateOf(emptyList<MemberTask>()) }
    var backlogTasks by remember { mutableStateOf(emptyList<MemberTask>()) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    var taskSearchQuery by remember { mutableStateOf("") }
    var showMemberLookupDialog by remember { mutableStateOf(false) }
    var currentViewedUser by remember { mutableStateOf<String?>(null) }
    
    var showAddTaskDialog by remember { mutableStateOf(false) }
    var showAddEventDialog by remember { mutableStateOf(false) }
    var showAddMemberDialog by remember { mutableStateOf(false) }
    var showAdminLoginDialog by remember { mutableStateOf(false) }
    var showCompletionDialog by remember { mutableStateOf<MemberTask?>(null) }
    var showTaskDetailDialog by remember { mutableStateOf<MemberTask?>(null) }

    val refreshData: suspend (String) -> Unit = { user ->
        isLoading = true
        errorMessage = null
        try {
            stats = service.getMyStats(user)
            val tasksResponse = service.getMyTasks(user)
            assignedTasks = tasksResponse.assignedTasks
            backlogTasks = tasksResponse.backlogTasks
        } catch (e: Exception) {
            errorMessage = "Eroare: ${e.message}"
            println("Dashboard Refresh Error: ${e.message}")
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(username) {
        username?.let { user -> 
            currentViewedUser = user
            refreshData(user) 
        }
    }

    val filteredAssigned = assignedTasks.filter { 
        it.title.contains(taskSearchQuery, ignoreCase = true) || 
        it.primarySkill.contains(taskSearchQuery, ignoreCase = true)
    }
    val filteredBacklog = backlogTasks.filter {
        it.title.contains(taskSearchQuery, ignoreCase = true) || 
        it.primarySkill.contains(taskSearchQuery, ignoreCase = true)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBackground)
                .padding(24.dp)
        ) {
            ManagementHeader(
                memberId = currentViewedUser ?: "", 
                memberName = stats.name,
                isAdmin = isAdmin,
                isManager = stats.role == "MANAGER DE EVENIMENT",
                isLookingUp = currentViewedUser != username,
                onRefresh = {
                    scope.launch { currentViewedUser?.let { id -> refreshData(id) } }
                },
                onAddTask = { showAddTaskDialog = true },
                onAddEvent = { showAddEventDialog = true },
                onAddMember = { showAddMemberDialog = true },
                onAdminLogin = { showAdminLoginDialog = true },
                onMemberLookup = { showMemberLookupDialog = true },
                onReturnToMyDashboard = {
                    scope.launch {
                        username?.let { id -> 
                            currentViewedUser = id
                            refreshData(id) 
                        }
                    }
                },
                onWeeklyRun = {
                    scope.launch {
                        if (service.runWeeklyProcess()) {
                            currentViewedUser?.let { id -> refreshData(id) }
                        }
                    }
                }
            )
            
            Spacer(Modifier.height(32.dp))
            
            if (isLoading && currentViewedUser != null) {
                Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = BrandDarkBlue)
                }
            } else if (errorMessage != null) {
                Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(errorMessage!!, color = Color.Red)
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { scope.launch { currentViewedUser?.let { id -> refreshData(id) } } }) {
                            Text("REÎNCEARCĂ")
                        }
                    }
                }
            } else {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    // Left Column: Core Stats
                    ElevatedCard(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("Core Metrics", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                            Spacer(Modifier.height(16.dp))
                            CompactStatBar(title = "Competence", value = stats.competence, color = BrandDarkBlue)
                            Spacer(Modifier.height(12.dp))
                            CompactStatBar(title = "Responsibility", value = stats.responsibility, color = BrandDarkBlue)
                        }
                    }

                    // Right Column: Technical Skills
                    ElevatedCard(
                        modifier = Modifier.weight(1.5f),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("Technical Skills", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrandOrange)
                            Spacer(Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                                Column(modifier = Modifier.weight(1f)) {
                                    CompactStatBar(title = "Mechanical", value = stats.skills.mechanical, color = BrandOrange)
                                    Spacer(Modifier.height(12.dp))
                                    CompactStatBar(title = "Programming", value = stats.skills.programming, color = BrandOrange)
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    CompactStatBar(title = "Organization", value = stats.skills.organization, color = BrandGreen)
                                    Spacer(Modifier.height(12.dp))
                                    CompactStatBar(title = "PR", value = stats.skills.pr, color = BrandGreen)
                                }
                            }
                        }
                    }
                    
                    // Small Task Summary Card
                    ElevatedCard(
                        modifier = Modifier.width(200.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = BrandCoral.copy(alpha = 0.1f))
                    ) {
                        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Active Tasks", style = MaterialTheme.typography.labelMedium, color = BrandCoral)
                            Text(stats.openTasks.toString(), style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold, color = BrandCoral)
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Task-uri Active (${filteredAssigned.size})",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                        )
                        
                        OutlinedTextField(
                            value = taskSearchQuery,
                            onValueChange = { taskSearchQuery = it },
                            placeholder = { Text("Caută task...") },
                            leadingIcon = { Icon(Icons.Default.Search, null) },
                            modifier = Modifier.width(300.dp),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                    
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                    
                    if (filteredAssigned.isEmpty() && filteredBacklog.isEmpty() && !isLoading) {
                        Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
                            Text("Nu s-au găsit task-uri.", color = Color.Gray)
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            if (filteredAssigned.isNotEmpty()) {
                                Text("ACTIVE", style = MaterialTheme.typography.labelSmall, color = BrandCoral, fontWeight = FontWeight.Bold)
                                TableHeader()
                                filteredAssigned.forEach { task ->
                                    MemberRow(
                                        task = task, 
                                        onClick = { showTaskDetailDialog = task }
                                    )
                                }
                            }
                            
                            if (filteredBacklog.isNotEmpty()) {
                                Spacer(Modifier.height(16.dp))
                                Text("BACKLOG (${filteredBacklog.size})", style = MaterialTheme.typography.labelSmall, color = Color.Gray, fontWeight = FontWeight.Bold)
                                TableHeader()
                                filteredBacklog.forEach { task ->
                                    MemberRow(
                                        task = task, 
                                        onClick = { showTaskDetailDialog = task }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            BackupLinksSection(isAdmin)

            Spacer(Modifier.height(64.dp))
            Footer()
        }

        // Login Overlay
        if (username == null) {
            Box(
                modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                LoginBox { user ->
                    saveMemberId(user)
                    username = user
                }
            }
        }

        // Admin Login Dialog
        if (showAdminLoginDialog) {
            CustomOverlay {
                AdminLoginBox(
                    onDismiss = { showAdminLoginDialog = false },
                    onLogin = { pass ->
                        scope.launch {
                            if (service.adminLogin(pass)) {
                                isAdmin = true
                                showAdminLoginDialog = false
                            }
                        }
                    }
                )
            }
        }

        // Add Task Dialog
        if (showAddTaskDialog) {
            CustomOverlay {
                AddTaskBox(
                    onDismiss = { showAddTaskDialog = false },
                    onConfirm = { title, desc, skill, diff ->
                        scope.launch {
                            if (service.addTask(
                                title = title,
                                description = desc,
                                primarySkill = skill,
                                difficulty = diff
                            )) {
                                showAddTaskDialog = false
                                username?.let { user -> refreshData(user) }
                            }
                        }
                    }
                )
            }
        }

        // Add Member Dialog (Admin Only)
        if (showAddMemberDialog) {
            CustomOverlay {
                GenericFormBox(
                    title = "Adaugă Membru Nou",
                    onDismiss = { showAddMemberDialog = false },
                    onConfirm = { data ->
                        scope.launch {
                            if (service.addMember(
                                username = data["user"] ?: "",
                                name = data["name"] ?: ""
                            )) {
                                showAddMemberDialog = false
                            }
                        }
                    },
                    fields = listOf(
                        "user" to "Username",
                        "name" to "Nume Complet"
                    )
                )
            }
        }

        // Member Lookup Dialog
        if (showMemberLookupDialog) {
            CustomOverlay {
                GenericFormBox(
                    title = "Caută Membru",
                    onDismiss = { showMemberLookupDialog = false },
                    onConfirm = { data ->
                        val targetUser = data["user"]
                        if (!targetUser.isNullOrBlank()) {
                            scope.launch {
                                currentViewedUser = targetUser
                                refreshData(targetUser)
                                showMemberLookupDialog = false
                            }
                        }
                    },
                    fields = listOf("user" to "Username Membru")
                )
            }
        }

        // Task Detail Dialog
        showTaskDetailDialog?.let { task ->
            CustomOverlay {
                TaskDetailBox(
                    task = task,
                    onDismiss = { showTaskDetailDialog = null }
                )
            }
        }

        // Task Completion Dialog
        showCompletionDialog?.let { task ->
            CustomOverlay {
                GenericFormBox(
                    title = "Finalizează Task: ${task.title}",
                    onDismiss = { showCompletionDialog = null },
                    onConfirm = { data ->
                        scope.launch {
                            username?.let { user ->
                                if (service.completeTask(user, task.id, data["comments"] ?: "")) {
                                    showCompletionDialog = null
                                    refreshData(user)
                                }
                            }
                        }
                    },
                    fields = listOf("comments" to "Comentarii / Observații")
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BackupLinksSection(isAdmin: Boolean) {
    val uriHandler = LocalUriHandler.current
    val allForms = listOf(
        "Add member" to "https://n8n.vot-in.com/webhook/add-member/n8n-form",
        "Add task" to "https://n8n.vot-in.com/webhook/add-task/n8n-form",
        "Add event" to "https://n8n.vot-in.com/webhook/add-event/n8n-form",
        "Complete task" to "https://n8n.vot-in.com/webhook/complete-task/n8n-form",
        "View stats" to "https://n8n.vot-in.com/webhook/my-stats/n8n-form",
        "View tasks" to "https://n8n.vot-in.com/webhook/my-tasks/n8n-form",
        "View all tasks (admin)" to "https://n8n.vot-in.com/webhook/all-tasks/n8n-form",
        "Admin dashboard" to "https://n8n.vot-in.com/webhook/admin-dashboard/n8n-form",
        "Manage leave" to "https://n8n.vot-in.com/webhook/manage-leave/n8n-form",
        "Manual weekly run" to "https://n8n.vot-in.com/webhook/manual-weekly/n8n-form",
    )

    val publicForms = listOf("View stats", "View tasks")
    val visibleForms = if (isAdmin) allForms else allForms.filter { it.first in publicForms }

    if (visibleForms.isEmpty()) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 48.dp)
            .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .padding(24.dp)
    ) {
        Text(
            "Link-uri de Backup (n8n Forms)",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = Color.Gray)
        )
        Spacer(Modifier.height(16.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            visibleForms.forEach { (label, url) ->
                OutlinedButton(
                    onClick = { uriHandler.openUri(url) },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, BrandDarkBlue.copy(alpha = 0.3f))
                ) {
                    Text(label, style = MaterialTheme.typography.labelMedium, color = BrandDarkBlue)
                }
            }
        }
    }
}

@Composable
fun CompactStatBar(title: String, value: Int, color: Color) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Text(value.toString(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(3.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(value.toFloat() / 100f)
                    .fillMaxHeight()
                    .background(color, RoundedCornerShape(3.dp))
            )
        }
    }
}

@Composable
fun StatLevelBarCard(
    modifier: Modifier = Modifier,
    title: String,
    value: Int,
    icon: ImageVector,
    color: Color
) {
    ElevatedCard(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(color.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
                Text(text = title, style = MaterialTheme.typography.labelLarge, color = Color.Gray)
                Spacer(Modifier.weight(1f))
                Text(text = "LVL $value", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, color = color))
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Level Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(value.toFloat() / 100f)
                        .fillMaxHeight()
                        .background(color, RoundedCornerShape(6.dp))
                )
            }
        }
    }
}

@Composable
fun CustomOverlay(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)).clickable(enabled = false) { },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
fun LoginBox(onLogin: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    
    Card(
        modifier = Modifier.width(400.dp).padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Autentificare Membru",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { if (name.isNotBlank()) onLogin(name) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BrandDarkBlue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("ACCESEAZĂ DASHBOARD")
            }
        }
    }
}

@Composable
fun AdminLoginBox(onDismiss: () -> Unit, onLogin: (String) -> Unit) {
    var password by remember { mutableStateOf("") }
    
    Card(
        modifier = Modifier.width(350.dp).padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Admin Login", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Parolă") },
                visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDismiss) { Text("ANULEAZĂ") }
                Button(onClick = { onLogin(password) }) { Text("LOGIN") }
            }
        }
    }
}

@Composable
fun GenericFormBox(
    title: String,
    fields: List<Pair<String, String>>,
    onDismiss: () -> Unit,
    onConfirm: (Map<String, String>) -> Unit
) {
    val formData = remember { mutableStateMapOf<String, String>().apply { 
        fields.forEach { put(it.first, "") }
    } }

    Card(
        modifier = Modifier.width(450.dp).padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            Spacer(Modifier.height(16.dp))
            
            fields.forEach { (key, label) ->
                OutlinedTextField(
                    value = formData[key] ?: "",
                    onValueChange = { formData[key] = it },
                    label = { Text(label) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    singleLine = key != "description" && key != "comments"
                )
            }
            
            Spacer(Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDismiss) { Text("ANULEAZĂ") }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { onConfirm(formData.toMap()) },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDarkBlue),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("CONFIRMĂ")
                }
            }
        }
    }
}

@Composable
fun ManagementHeader(
    memberId: String, 
    memberName: String = "",
    isAdmin: Boolean,
    isManager: Boolean = false,
    isLookingUp: Boolean = false,
    onRefresh: () -> Unit,
    onAddTask: () -> Unit,
    onAddEvent: () -> Unit,
    onAddMember: () -> Unit,
    onAdminLogin: () -> Unit,
    onMemberLookup: () -> Unit,
    onReturnToMyDashboard: () -> Unit,
    onWeeklyRun: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Salut, ${if (memberName.isNotBlank()) memberName else memberId}!",
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isAdmin) "Admin Dashboard L3" else "Dashboard L3 - Management Central",
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isAdmin) BrandOrange else Color.Gray
                )
                if (isLookingUp) {
                    Spacer(Modifier.width(12.dp))
                    Surface(
                        color = BrandCoral.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier.clickable { onReturnToMyDashboard() }
                    ) {
                        Text(
                            "ÎNAPOI LA DASHBOARDUL MEU ✕", 
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandCoral
                        )
                    }
                }
            }
        }
        
        Row {
            IconButton(onClick = onRefresh) {
                Icon(Icons.Default.Refresh, null, tint = BrandDarkBlue)
            }
            Spacer(Modifier.width(8.dp))
            
            if (isAdmin || isManager) {
                TextButton(onClick = onMemberLookup) {
                    Icon(Icons.Default.Search, null, tint = BrandDarkBlue)
                    Spacer(Modifier.width(4.dp))
                    Text("CAUTĂ MEMBRU", color = BrandDarkBlue)
                }
                Spacer(Modifier.width(8.dp))
            }

            if (isAdmin) {
                Button(
                    onClick = onAddMember,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(Icons.Default.PersonAdd, null)
                    Spacer(Modifier.width(4.dp))
                    Text("MEMBRU")
                }
                Button(
                    onClick = onWeeklyRun,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDarkPurple),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(Icons.Default.History, null)
                    Spacer(Modifier.width(4.dp))
                    Text("WEEKLY")
                }
            } else if (!isAdmin && !isManager) {
                TextButton(onClick = onAdminLogin) {
                    Text("ADMIN", color = BrandDarkBlue)
                }
            }

            if (isAdmin || isManager) {
                Button(
                    onClick = onAddTask,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandCoral),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.Add, null)
                    Spacer(Modifier.width(4.dp))
                    Text("TASK")
                }
            }
        }
    }
}

@Composable
fun ManagementStatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: ImageVector,
    color: Color
) {
    ElevatedCard(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(24.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.labelLarge, color = Color.Gray)
                Text(text = value, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            }
        }
    }
}

@Composable
fun TableHeader() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("TITLU TASK", modifier = Modifier.weight(2f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        Text("SKILL / DIFICULTATE", modifier = Modifier.weight(1.5f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        Text("STATUS", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        Text("ACȚIUNI", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, textAlign = androidx.compose.ui.text.style.TextAlign.End)
    }
}

@Composable
fun MemberRow(task: MemberTask, onClick: () -> Unit) {
    SideEffect {
        println("Rendering Task: ${task.title} [${task.id}]")
    }
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(task.title, modifier = Modifier.weight(2f), style = MaterialTheme.typography.bodyMedium)
            Text("${task.primarySkill} (Lvl ${task.difficulty})", modifier = Modifier.weight(1.5f), style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Text(task.status, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, color = BrandOrange)
            
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                if (task.status == "COMPLETED") {
                    Icon(Icons.Default.CheckCircle, null, tint = BrandGreen, modifier = Modifier.size(24.dp))
                } else {
                    Icon(Icons.Default.Pending, null, tint = BrandOrange, modifier = Modifier.size(24.dp))
                }
            }
        }
    }
}

@Composable
fun TaskDetailBox(task: MemberTask, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier.width(500.dp).padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(task.title, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
                Surface(
                    color = (if (task.status == "COMPLETED") BrandGreen else BrandOrange).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        task.status, 
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (task.status == "COMPLETED") BrandGreen else BrandOrange
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            DetailLabelValue("Skill Primar", task.primarySkill)
            DetailLabelValue("Dificultate", "Lvl ${task.difficulty}")
            DetailLabelValue("Termen", task.deadline.ifBlank { "Nespecificat" })
            
            Spacer(Modifier.height(16.dp))
            Text("Descriere:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text(
                task.description.ifBlank { "Fără descriere." },
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
            
            Spacer(Modifier.height(32.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDismiss) { Text("ÎNCHIDE") }
            }
        }
    }
}

@Composable
fun DetailLabelValue(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text("$label: ", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskBox(onDismiss: () -> Unit, onConfirm: (String, String, String, Int) -> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("1") }
    var selectedSkill by remember { mutableStateOf("mechanical") }
    var expanded by remember { mutableStateOf(false) }
    
    val skills = listOf("mechanical", "programming", "pr", "organization")

    Card(
        modifier = Modifier.width(450.dp).padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Adaugă Task Nou", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            Spacer(Modifier.height(16.dp))
            
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Titlu Task") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Descriere") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(Modifier.height(8.dp))
            
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedSkill.uppercase(),
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Skill Primar") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryEditable, enabled = true).fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    skills.forEach { skill ->
                        DropdownMenuItem(
                            text = { Text(skill.uppercase()) },
                            onClick = {
                                selectedSkill = skill
                                expanded = false
                            }
                        )
                    }
                }
            }
            
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = difficulty, onValueChange = { difficulty = it }, label = { Text("Dificultate (1-5)") }, modifier = Modifier.fillMaxWidth())
            
            Spacer(Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDismiss) { Text("ANULEAZĂ") }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { 
                        println("Confirming Add Task: $title")
                        onConfirm(title, desc, selectedSkill, difficulty.toIntOrNull() ?: 1) 
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandDarkBlue),
                    enabled = title.isNotBlank()
                ) {
                    Text("CONFIRMĂ")
                }
            }
        }
    }
}
