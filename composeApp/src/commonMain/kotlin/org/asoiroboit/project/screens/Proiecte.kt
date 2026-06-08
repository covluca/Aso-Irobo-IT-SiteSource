package org.asoiroboit.project.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.asoiroboit.project.tabs.Tab
import org.asoiroboit.project.tabs.TabGroup
import org.asoiroboit.project.tabs.TabList
import org.asoiroboit.project.tabs.TabPanel
import org.asoiroboit.project.tabs.rememberTabGroupState
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import siteasociatie.composeapp.generated.resources.Erasmus
import siteasociatie.composeapp.generated.resources.Kaufland
import siteasociatie.composeapp.generated.resources.Nuclearelectrica
import siteasociatie.composeapp.generated.resources.Res

import org.jetbrains.compose.resources.DrawableResource
import siteasociatie.composeapp.generated.resources.Orange
import siteasociatie.composeapp.generated.resources.OrangeC1
import siteasociatie.composeapp.generated.resources.OrangeC2

data class CarouselItem(
    val id: Int, val imageResId: DrawableResource, val contentDescription: String
)

@Preview
@Composable
fun Proiecte() {


    val categories = listOf("Nuclear Electrica", "StartONG", "Orange", "Erasmus")

    val state = rememberTabGroupState(
        selectedTab = categories.first(), orderedTabs = categories
    )

    TabGroup(state = state) {
        TabList(
            activateOnFocus = true, shape = Shapes().large, modifier = Modifier.fillMaxWidth()
        ) {
            categories.forEach { key ->
                Tab(key = key, indication = LocalIndication.current) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(17.dp)
                    ) {
                        Text(
                            modifier = Modifier.weight(2f)
                                .defaultMinSize(minWidth = 80.dp, minHeight = 32.dp)
                                .padding(vertical = 17.dp, horizontal = 8.dp),
                            text = key,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.displaySmall
                        )
                    }
                }
            }

        }



        categories.forEach { key ->
            TabPanel(key = key) {
                when (key) {
                    "Nuclear Electrica" -> Column {
                        NuclearElectrica()
                        Footer()
                    }

                    "StartONG" -> Column {
                        StartONG()
                        Footer()
                    }

                    "Orange" -> Column {
                        Orange()
                        Footer()
                    }

                    "Erasmus" -> Column {
                        Erasmus()
                        Footer()
                    }

                    else -> Box() {
                        Text("Content for $key", style = MaterialTheme.typography.titleLarge)
                    }
                }

            }

        }
    }
}

@Composable
fun NuclearElectrica() {
    Column {
        Surface(
            shape = RoundedCornerShape(17.dp, 17.dp, 0.dp, 0.dp),
            modifier = Modifier.height(IntrinsicSize.Max).padding(start = 120.dp, top = 30.dp)
        ) {
            Image(
                modifier = Modifier.padding(8.dp, 8.dp).size(300.dp),
                painter = painterResource(Res.drawable.Nuclearelectrica),
                contentDescription = ""
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(0.dp, 17.dp, 17.dp, 17.dp),
            modifier = Modifier.padding(120.dp, 0.dp, 120.dp, 48.dp)
        ) {
            Text(
                text = "Asociația de Inițiere în Robotică si IT  anunță că in perioada aprilie 2023 -octombrie 2024 are în desfășurare un proiect de îmbunătățire a bazei materiale necesare creșterii performanței în domeniul roboticii și IT .\n" + "Acest proiect  este finanțat  de S. N. NUCLEARELECTRICA S.A.  Finanțarea în valoare de 93.380 RON va fi folosită pentru achiziționarea de mobilier, laptopuri, televizoare, componente specifice construirii de roboți performanți, consumabile pentru aparatura deja existentă și, nu în ultimul rând, de echipament personalizat necesar pentru participarea la evenimentele viitoare.  In ultimii 4 ani (2019-2022), Nuclearelectrica a investit în total peste 40 milioane de lei în 168 de proiecte de implicare în comunitate, din care:\n" + "- peste 10 milioane lei în educatie (dotări de laboratoare de fizică-chimie-biologie-robotică; dotări de biblioteci; aparatură pentru învatamânt online și performant (table interactive, tablete, videoproiectoare); susținerea performanței (participări la concursuri școlare); susținerea proiectelor de orientare în carieră pentru tineri; programe de vară pentru elevi și studenți);\n" + "- peste 19 milioane lei în sănătate (dotîri de spitale, clinici și cabinete medicale; susținerea tratamentelor; crearea de facilități de recuperare pentru copii și tineri cu dizabilități; achiziția de aparatură pentru persoanele cu dizabilități);\n" + "- 2,9 milioane în protecția mediului (împăduriri, acțiuni de curățare a apelor; achiziția de sisteme de producere de energie verde).\n" + "Deoarece Asociația de Inițiere în Robotica și IT susține două echipe de robotică educațională, 11-15 ani , respectiv 15 -18 ani , materialele obținute în urma acestei sponsorizări vor contribui marcant la desfășurarea optimă a activităților de inițiere, descoperire, predare și însușire aprofundată a roboticii educaționale , precum și la  îmbunătățirea performanțelor echipelor ce participă în competițiile de robotică educațională FIRST Lego League , respectiv FIRST Tech Challenge .\n" + "Activitățile de robotică educațională au la bază principiile STEAM ( Știință , Tehnologie , Inginerie , Artă, Matematică), iar mijloacele materiale reprezintă un element definitoriu in dezvoltarea competenţelor de cooperare, comunicare, descoperirea diverselor aptitudini tehnice și nontehnice ale copiilor, având la bază ideea construcției unui ROBOT.\n" + "Activitățile desfășurate în cadrul asociației completează noțiunile teoretice deprinse în școală si încearcă să pună în practică noțiunile învățate prin experimente și modele practice.  Noțiunile de fizică sunt integrate în construcțiile mecanice , noțiunile de programare sunt integrate în programarea efectivă a roboților,  noțiunile de logică sunt integrate în proiectele dezvoltate , noțiunile de artă sunt integrate în designul elementelor construite, noțiunile de inginerie sunt integrate în soluțiile alese pentru realizarea roboților . \n" + "De asemenea, dotările create în urma acestei sponsorizări vor ajuta și departamentele de management și PR  în dezvoltarea unor competențe și abilități care să inspire o generație de lideri în știință și tehnologie, care sunt amabili și profesioniști. Ținem să precizăm că toate aceste activități sunt alternative de studiu  și dezvoltare personală a copiilor .\n" + "Rezultatele obținute până acum de echipele noastre sunt încurajatoare și ajutorul oferit de S.N. Nuclearelectrica S.A va da aripi și încredere următoarelor generații de elevi care vor conștientiza ca efortul lor este apreciat .\n" + "Sponsorul nostru  SOCIETATEA NAȚIONALĂ NUCLEARELECTRICA S.A. dovedește încă o dată întregii comunități, și mai ales nouă – beneficiarilor direcți (elevi și mentori) și beneficiarilor indirecți (părinți, autorități locale) - o implicare masivă, concretă și eficientă în dezvoltarea unor generații bine pregătite care pot fi absorbite ușor în piața forței de muncă.\n" + "Implicați sufletește în activitatea  pe care o desfășurăm zi de zi, mentorii și membrii echipelor  aduc mulțumiri speciale  sponsorului nostru pentru susținere și încredere!",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(33.dp, 33.dp),

                )
        }
    }
}

@Composable
fun StartONG() {
    Column {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(17.dp, 17.dp, 0.dp, 0.dp),
            modifier = Modifier.height(IntrinsicSize.Max).padding(start = 120.dp, top = 30.dp)
        ) {
            Image(
                modifier = Modifier.padding(8.dp, 8.dp).size(300.dp),
                painter = painterResource(Res.drawable.Kaufland),
                contentDescription = ""
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(0.dp, 17.dp, 17.dp, 17.dp),
            modifier = Modifier.padding(120.dp, 0.dp, 120.dp, 48.dp)
        ) {
            Text(
                text = "Avem vești minunate!\n" + "Asociația de Inițiere în Robotică și IT a câștigat proiectul „Generație prin educație”, cu sprijinul programului Start ONG, lansat de Kaufland România și implementat de Asociația Act for Tomorrow! \n" + "Prin acest proiect, în valoare de 24.400 lei, vom continua misiunea noastră de a forma tinerii în domeniul STEAM (Știință, Tehnologie, Inginerie, Artă și Matematică) prin:\n" + "cursuri interactive\n" + "sesiuni de consiliere și mentorat\n" + "conferințe și workshopuri aplicate\n" + "Scopul nostru este dezvoltarea deprinderilor practice, înțelegerea fenomenelor științifice și promovarea valorilor autentice prin conceptul de Gracious Professionalism – profesionalism cu generozitate – adus în România de comunitatea echipelor de robotică FIRST. \n" + "Noutatea acestui proiect constă în:\n" + "   extinderea activităților către un număr mai mare de beneficiari\n" + "   consolidarea parteneriatelor educaționale\n" + "   integrarea unor sesiuni aplicate de rezolvare a problemelor reale\n" + "Mulțumim tuturor celor care cred în educația prin inovație!",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(33.dp, 33.dp),

                )
        }
    }
}

@Composable
fun Erasmus() {
    Column {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(17.dp, 17.dp, 0.dp, 0.dp),
            modifier = Modifier.height(IntrinsicSize.Max).padding(start = 120.dp, top = 30.dp)
        ) {
            Image(
                modifier = Modifier.padding(8.dp, 8.dp).size(300.dp),
                painter = painterResource(Res.drawable.Erasmus),
                contentDescription = ""
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(0.dp, 17.dp, 17.dp, 17.dp),
            modifier = Modifier.padding(120.dp, 0.dp, 120.dp, 48.dp)
        ) {
            Text(
                text = "Anunț oficial – Proiect Erasmus+ aprobat pentru cofinantare\n" + "Organizația noastră are plăcerea să anunțe aprobarea proiectului depus în cadrul programului Erasmus+, Acțiunea Cheie 1 – Proiecte de participare a tinerilor (KA154), în cadrul Apelului 2025 – Runda 1.\n" + "   Titlu proiect : Vocea Tineretului\n" + "   Cod proiect: 2025-1-RO01-KA154-YOU-000304557\n" + "   Poziție în lista de selecție: 10\n" + "   Statut: Proiect selectat pentru finanțare\n" + "Mulțumim echipei care a contribuit la scrierea proiectului și partenerilor implicați. Așteptăm cu entuziasm implementarea activităților planificate alături de tineri și comunitate!\n",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(33.dp, 33.dp),

                )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Orange() {
    val items = remember {
        listOf(
            CarouselItem(1, Res.drawable.OrangeC1, "2"),
            CarouselItem(2, Res.drawable.OrangeC2, "3"),
            CarouselItem(4, Res.drawable.OrangeC1, "5"),
            CarouselItem(5, Res.drawable.OrangeC2, "6"),
            CarouselItem(1, Res.drawable.OrangeC1, "2"),
            CarouselItem(2, Res.drawable.OrangeC2, "3"),
            CarouselItem(4, Res.drawable.OrangeC1, "5"),
            CarouselItem(5, Res.drawable.OrangeC2, "6"),
            CarouselItem(1, Res.drawable.OrangeC1, "2"),
            CarouselItem(2, Res.drawable.OrangeC2, "3"),
            CarouselItem(4, Res.drawable.OrangeC1, "5"),
            CarouselItem(5, Res.drawable.OrangeC2, "6"),
            CarouselItem(1, Res.drawable.OrangeC1, "2"),
            CarouselItem(2, Res.drawable.OrangeC2, "3"),
            CarouselItem(4, Res.drawable.OrangeC1, "5"),
            CarouselItem(5, Res.drawable.OrangeC2, "6"),
        )
    }
    Column {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(17.dp, 17.dp, 0.dp, 0.dp),
            modifier = Modifier.height(IntrinsicSize.Max).padding(start = 120.dp, top = 30.dp)
        ) {
            Image(
                modifier = Modifier.padding(8.dp, 8.dp).size(300.dp),
                painter = painterResource(Res.drawable.Orange),
                contentDescription = ""
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(0.dp, 17.dp, 17.dp, 17.dp),
            modifier = Modifier.padding(120.dp, 0.dp, 120.dp, 48.dp)
        ) {
            Text(
                text = "In data de 1 decembrie 2024 am reusit sa finalizam proiectul SuperCoders sustinut de catre  Fundatia orange .\n" + "Am organizat o festivitate de premiere unde o parte dintre copiii ce au participat la acest proiect si-au prezentat in fata audientei proiectul realizat . Copiii si-au depasit emotiile si chiar au impresionat audienta ( formata din parinti/cunoscuti) cu performantele prezentate. Intelegem ca viitorul o sa aiba un cuvant de spus in lumea digitala , asa ca aceste oportunitati de a te pregati pt provocarile viitorului sunt mai mult decat importante/necesare .\n" + "Multumim inca odata Fundatia Orange si Alexandru Odobescu pt sustine si implicare.",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(33.dp, 33.dp),

                )
        }
/*
        val localDensity = LocalDensity.current
        var tabWidth by remember { mutableStateOf(0.dp) }

        Row(
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(Color.Green)
                .fillMaxWidth()
                .height(40.dp)
                .padding(horizontal = 8.dp)
        ) {

            Column(
                modifier = Modifier
                    .background(Color.Yellow)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .background(Color.Blue)
                        .weight(1F)
                        .onGloballyPositioned { coordinates ->
                            tabWidth = with(localDensity) { coordinates.size.width.toDp() }
                        }
                ) {
                    Text(
                        text = "TAB 1",
                        modifier = Modifier
                            .padding(8.dp)
                    )
                }
                HorizontalDivider(
                    thickness = 2.dp,
                    color = Color.Red,
                    modifier = Modifier
                        .width(tabWidth)
                        .padding(horizontal = 5.dp)
                )
            }

            Column(
                modifier = Modifier
                    .background(Color.Yellow)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .background(Color.Blue)
                        .weight(1F)
                        .onGloballyPositioned { coordinates ->
                            tabWidth = with(localDensity) { coordinates.size.width.toDp() }
                        }
                ) {
                    Text(
                        text = "TAB 2",
                        modifier = Modifier
                            .padding(8.dp)
                    )
                }
                HorizontalDivider(
                    thickness = 2.dp,
                    color = Color.Red,
                    modifier = Modifier
                        .width(tabWidth)
                        .padding(horizontal = 5.dp)
                )
            }
        }

        val maxWitdh =
            painterResource(items.minBy { painterResource(it.imageResId).intrinsicSize.width }.imageResId).intrinsicSize.width


 */
        ///Carousel test

        /*HorizontalMultiBrowseCarousel(
            state = rememberCarouselState { items.count() },
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp, bottom = 16.dp),
            preferredItemWidth = 300.dp,
            itemSpacing = 12.dp,
            contentPadding = PaddingValues(horizontal = 24.dp),
            maxSmallItemWidth = 120.dp
        ) { i ->
            val item = items[i]
            Image(
                modifier = Modifier
                    .maskClip(MaterialTheme.shapes.extraLarge),
                painter = painterResource(item.imageResId),
                contentDescription = item.contentDescription,
                contentScale = ContentScale.Fit
            )
        }
         */
    }
}
