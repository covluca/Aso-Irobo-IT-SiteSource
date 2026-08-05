package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.asoiroboit.project.theme.*
import org.jetbrains.compose.resources.painterResource
import siteasociatie.composeapp.generated.resources.*

@Composable
fun Proiecte() {
    var selectedProject by remember { mutableStateOf<ProjectData?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (selectedProject == null) {
            PageHero("Proiectele noastre", Res.drawable.Ftc24, alignment = Alignment.TopCenter, height = 350.dp)
            Spacer(Modifier.height(64.dp))
            ProjectGrid(onProjectClick = { selectedProject = it })
        } else {
            ProjectDetailScreen(project = selectedProject!!, onBack = { selectedProject = null })
        }

        Spacer(Modifier.height(64.dp))
        Footer()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectGrid(onProjectClick: (ProjectData) -> Unit) {
    val projects = remember {
        listOf(
            ProjectData(
                "S.N. Nuclear Electrica S.A.", 
                "Dotarea laboratoarelor și creșterea performanței în robotică prin investiții în tehnologie de ultimă oră.", 
                Res.drawable.Nuclearelectrica,
                "Asociația de Inițiere în Robotică si IT anunță că in perioada aprilie 2023 - octombrie 2024 are în desfășurare un proiect de îmbunătățire a bazei materiale necesare creșterii performanței în domeniul roboticii și IT. Finanțarea în valoare de 93.380 RON a fost folosită pentru achiziționarea de mobilier, laptopuri, televizoare și componente specifice pentru roboți performanți.",
                listOf("93.380 RON Finanțare", "100+ Elevi beneficiari", "Dotări de ultimă oră")
            ),
            ProjectData(
                "Vocea Tineretului (VoTin)", 
                "Încurajarea participării active a tinerilor la viața comunității și dialogul cu autoritățile publice.", 
                Res.drawable.votin,
                "Vocea Tineretului (VoTin) este un proiect finanțat prin programul Erasmus+, implementat de Asociația de Inițiere în Robotică și IT, care încurajează participarea activă a tinerilor la viața comunității și dialogul cu autoritățile publice. Prin consultări, dezbateri și activități de educație non-formală, tinerii și-au exprimat ideile, au propus soluții pentru dezvoltarea comunității și au participat la un dialog direct cu reprezentanții administrației locale și județene. Un rezultat important al proiectului este aplicația VoTin, un instrument digital care facilitează comunicarea dintre tineri și factorii de decizie.",
                listOf("136 de tineri implicați", "4 evenimente civice", "Aplicația digitală VoTin", "Program: Erasmus+ 2025–2026")
            ),
            ProjectData(
                "Start ONG (Kaufland)", 
                "Generație prin educație - cursuri de robotică și mentorat pentru tinerii din comunitate.", 
                Res.drawable.Kaufland,
                "Proiectul „Generație prin educație”, susținut de Kaufland România, vizează formarea tinerilor în domeniul STEAM prin cursuri interactive, sesiuni de mentorat și workshopuri aplicate. Ne concentrăm pe dezvoltarea deprinderilor practice și promovarea valorilor Gracious Professionalism.",
                listOf("24.400 RON Buget", "Cursuri STEAM", "Mentorat personalizat")
            ),
            ProjectData(
                "Orange SuperCoders", 
                "Inițiere în programare și logică digitală pentru elevii claselor primare și gimnaziale.", 
                Res.drawable.Orange,
                "SuperCoders este o inițiativă susținută de Fundația Orange care introduce copiii în lumea programării. Participanții învață să creeze propriile proiecte digitale, depășindu-și emoțiile și prezentând rezultatele în fața unei audiențe live.",
                listOf("50+ Copii instruiți", "Ateliere programare", "Prezentări publice")
            ),
            ProjectData(
                "Code4Future – Programming for All", 
                "Dezvoltarea competențelor digitale prin ateliere interactive, activități practice și hackathoane.", 
                Res.drawable.codeweek,
                "Code4Future – Programming for All este un proiect educațional dedicat dezvoltării competențelor digitale și de programare în rândul copiilor și tinerilor. Prin ateliere interactive, activități practice și provocări de tip hackathon, participanții au descoperit bazele programării folosind Scratch, Python și HTML/CSS, dezvoltând creativitatea, gândirea logică și spiritul de echipă. Proiectul a promovat incluziunea digitală și egalitatea de șanse, încurajând participarea fetelor în domeniul STEM. Ca rezultat, au fost formați elevi și profesori, au fost create cluburi locale de programare și a fost consolidată comunitatea Code Week la nivel local.",
                listOf("Program: EU Code Week", "Perioada: 2025", "Scratch, Python, HTML/CSS", "Incluziune digitală")
            ),
            ProjectData(
                "DroneEDU – Viitorul zboară din comunități", 
                "🚁 Educație prin tehnologie pentru meseriile viitorului. Pilotaj drone, AI și analiză de date.", 
                Res.drawable.droneedu,
                "DroneEDU este un proiect implementat de Asociația de Inițiere în Robotică și IT în cadrul Programului special Start ONG – Ready4Future 2025. Proiectul aduce tehnologiile viitorului mai aproape de tineri prin ateliere practice de pilotaj al dronelor, inteligență artificială și analiză de date. Prin intermediul unui laborator mobil, 100 de elevi din Pitești, Ștefănești și Mărăcineni vor învăța să utilizeze dronele în aplicații reale, dezvoltând competențe digitale, gândire critică și spirit de inovare. Totodată, proiectul va realiza un kit educațional open-source, astfel încât activitățile să poată fi replicate și în alte școli și comunități.",
                listOf("100 de elevi beneficiari", "3 comunități implicate", "3 ateliere practice", "Kit educațional gratuit", "Program: Start ONG 2025")
            ),
            ProjectData(
                "GreenBots STEAM", 
                "Utilizarea tehnologiei 3D pentru scanarea și reproducerea artefactelor istorice și culturale.", 
                Res.drawable.Ftc26,
                "Proiectul vizează refacerea unor artefacte prin scanare și imprimare 3D, îmbinând tehnologia modernă cu protejarea patrimoniului cultural. Elevii învață să folosească scanere 3D de precizie și să modeleze digital obiecte complexe.",
                listOf("Scanare 3D", "Reproducere artefacte", "Educație culturală")
            )
        )
    }

    Column(modifier = Modifier.padding(horizontal = 64.dp).widthIn(max = 1200.dp)) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            maxItemsInEachRow = 3
        ) {
            projects.forEach { project ->
                ProjectCard(
                    modifier = Modifier.width(350.dp), 
                    project = project, 
                    onClick = { onProjectClick(project) }
                )
            }
        }
    }
}

@Composable
fun ProjectCard(modifier: Modifier = Modifier, project: ProjectData, onClick: () -> Unit) {
    ElevatedCard(
        modifier = modifier.height(400.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column {
            Image(
                painter = painterResource(project.image),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(200.dp).padding(16.dp),
                contentScale = ContentScale.Fit
            )
            Column(modifier = Modifier.padding(24.dp)) {
                Text(project.title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue))
                Spacer(Modifier.height(12.dp))
                Text(project.description, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                Spacer(Modifier.weight(1f))
                Text(
                    text = "VEZI DETALII →", 
                    color = BrandCoral, 
                    fontWeight = FontWeight.Bold, 
                    modifier = Modifier.clickable { onClick() }
                )
            }
        }
    }
}

@Composable
fun ProjectDetailScreen(project: ProjectData, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Simple Back Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BrandDarkBlue)
                .padding(vertical = 16.dp, horizontal = 64.dp)
        ) {
            TextButton(onClick = onBack) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text("ÎNAPOI LA PROIECTE", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(48.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 64.dp)
                .widthIn(max = 1200.dp)
                .align(Alignment.CenterHorizontally),
            horizontalArrangement = Arrangement.spacedBy(48.dp)
        ) {
            // Main Content
            Column(modifier = Modifier.weight(1.5f)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                )
                Box(Modifier.padding(top = 8.dp).width(80.dp).height(4.dp).background(BrandCoral))
                
                Spacer(Modifier.height(32.dp))
                
                Text(
                    text = project.fullDescription,
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 32.sp),
                    color = Color.DarkGray
                )
                
                Spacer(Modifier.height(48.dp))
                
                // Project Image
                Surface(
                    modifier = Modifier.fillMaxWidth().height(400.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    shadowElevation = 8.dp
                ) {
                    Image(
                        painter = painterResource(project.image),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize().padding(32.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Sidebar: Impact
            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFFF0F4F8), RoundedCornerShape(16.dp))
                    .padding(32.dp)
            ) {
                Text(
                    text = "Impact și detalii",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = BrandDarkBlue)
                )
                Spacer(Modifier.height(24.dp))
                
                project.impact.forEach { metric ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 12.dp)) {
                        Icon(Icons.Default.CheckCircle, null, tint = BrandCoral, modifier = Modifier.size(24.dp))
                        Spacer(Modifier.width(16.dp))
                        Text(metric, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium))
                    }
                }
                
                Spacer(Modifier.height(32.dp))
                
                // Removed CTA Button
            }
        }
    }
}

data class ProjectData(
    val title: String, 
    val description: String, 
    val image: org.jetbrains.compose.resources.DrawableResource,
    val fullDescription: String,
    val impact: List<String>
)
