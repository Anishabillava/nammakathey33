package com.example.nammakathey

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NammaKatheyApp()
        }
    }
}

data class Hero(
    val nameEn: String,
    val nameKn: String,
    val district: String,

    val page1En: String,
    val page2En: String,
    val page3En: String,
    val page4En: String,
    val page5En: String,
    val page6En: String,

    val page1Kn: String,
    val page2Kn: String,
    val page3Kn: String,
    val page4Kn: String,
    val page5Kn: String,
    val page6Kn: String,

    val statue: String
)

@Composable
fun NammaKatheyApp() {

    var screen by remember {
        mutableStateOf("home")
    }

    var selectedHero by remember {
        mutableStateOf<Hero?>(null)
    }

    var isKannada by remember {
        mutableStateOf(false)
    }

    val heroes = listOf(

        Hero(
            "Rani Abbakka",
            "ರಾಣಿ ಅಬ್ಬಕ್ಕ",
            "Udupi",

            "Rani Abbakka was the fearless queen of Ullal in Karnataka.",
            "She fought bravely against the Portuguese during the 16th century.",
            "She protected her kingdom and people with courage and intelligence.",
            "Rani Abbakka united local communities to resist foreign rule.",
            "Her leadership inspired many freedom fighters across India.",
            "Today she is remembered as one of India’s first women freedom fighters.",

            "ರಾಣಿ ಅಬ್ಬಕ್ಕ ಉಳ್ಳಾಲಿನ ಧೈರ್ಯಶಾಲಿ ರಾಣಿ.",
            "ಅವರು ಪೋರ್ಟುಗೀಸ್ ವಿರುದ್ಧ ಸಾಹಸದಿಂದ ಹೋರಾಡಿದರು.",
            "ತಮ್ಮ ರಾಜ್ಯ ಮತ್ತು ಜನರನ್ನು ರಕ್ಷಿಸಿದರು.",
            "ಅವರು ಜನರನ್ನು ಒಗ್ಗೂಡಿಸಿ ಹೋರಾಟ ನಡೆಸಿದರು.",
            "ಅವರ ನಾಯಕತ್ವ ಅನೇಕ ಜನರಿಗೆ ಪ್ರೇರಣೆ ನೀಡಿತು.",
            "ಇಂದು ಅವರು ಭಾರತದ ಮೊದಲ ಮಹಿಳಾ ಸ್ವಾತಂತ್ರ್ಯ ಹೋರಾಟಗಾರರಾಗಿ ನೆನಪಾಗಿದ್ದಾರೆ.",

            "Rani Abbakka Statue, Udupi"
        ),

        Hero(
            "Kuvempu",
            "ಕುವೆಂಪು",
            "Shivamogga",

            "Kuvempu was one of Karnataka’s greatest poets and writers.",
            "His full name was Kuppali Venkatappa Puttappa.",
            "He believed in equality, humanity, and education.",
            "His poems inspired love for Kannada language and culture.",
            "He became the first Kannada writer to receive the Jnanpith Award.",
            "His message of ‘Vishwa Manava’ still inspires people today.",

            "ಕುವೆಂಪು ಕರ್ನಾಟಕದ ಮಹಾನ್ ಕವಿಗಳಲ್ಲಿ ಒಬ್ಬರು.",
            "ಅವರ ಪೂರ್ಣ ಹೆಸರು ಕುಪ್ಪಳಿ ವೆಂಕಟಪ್ಪ ಪುಟ್ಟಪ್ಪ.",
            "ಅವರು ಸಮಾನತೆ ಮತ್ತು ಶಿಕ್ಷಣವನ್ನು ಪ್ರೋತ್ಸಾಹಿಸಿದರು.",
            "ಅವರ ಕವನಗಳು ಕನ್ನಡದ ಗೌರವವನ್ನು ಹೆಚ್ಚಿಸಿತು.",
            "ಅವರಿಗೆ ಜ್ಞಾನಪೀಠ ಪ್ರಶಸ್ತಿ ಲಭಿಸಿತು.",
            "ಅವರ ವಿಶ್ವಮಾನವ ಸಂದೇಶ ಇಂದು ಕೂಡ ಪ್ರೇರಣೆ ನೀಡುತ್ತದೆ.",

            "Kuvempu Memorial, Shivamogga"
        ),

        Hero(
            "Kittur Rani Chennamma",
            "ಕಿತ್ತೂರು ರಾಣಿ ಚೆನ್ನಮ್ಮ",
            "Belagavi",

            "Kittur Rani Chennamma was a brave queen of Karnataka.",
            "She fought against British rule to protect her kingdom.",
            "She refused to surrender to the British army.",
            "Her courage inspired many later freedom fighters.",
            "She became a symbol of patriotism and bravery.",
            "People across Karnataka still remember her heroism.",

            "ಕಿತ್ತೂರು ರಾಣಿ ಚೆನ್ನಮ್ಮ ಧೈರ್ಯಶಾಲಿ ರಾಣಿ.",
            "ಅವರು ಬ್ರಿಟಿಷರ ವಿರುದ್ಧ ಹೋರಾಡಿದರು.",
            "ತಮ್ಮ ರಾಜ್ಯವನ್ನು ರಕ್ಷಿಸಲು ಸಾಹಸ ತೋರಿದರು.",
            "ಅವರ ಧೈರ್ಯ ಅನೇಕ ಹೋರಾಟಗಾರರಿಗೆ ಪ್ರೇರಣೆ ನೀಡಿತು.",
            "ಅವರು ದೇಶಭಕ್ತಿಯ ಸಂಕೇತವಾಗಿದ್ದಾರೆ.",
            "ಇಂದಿಗೂ ಜನರು ಅವರನ್ನು ಗೌರವದಿಂದ ನೆನಪಿಸುತ್ತಾರೆ.",

            "Kittur Fort Memorial"
        ),

        Hero(
            "Sangolli Rayanna",
            "ಸಂಗೊಳ್ಳಿ ರಾಯಣ್ಣ",
            "Belagavi",

            "Sangolli Rayanna was a brave warrior of Kittur.",
            "He continued fighting after Rani Chennamma was captured.",
            "He organized attacks against British forces.",
            "He encouraged villagers to join the freedom movement.",
            "Rayanna sacrificed his life for the country.",
            "His bravery made him a legendary freedom fighter.",

            "ಸಂಗೊಳ್ಳಿ ರಾಯಣ್ಣ ಕಿತ್ತೂರಿನ ಧೈರ್ಯಶಾಲಿ ಯೋಧ.",
            "ರಾಣಿ ಚೆನ್ನಮ್ಮ ಬಂಧನದ ನಂತರ ಹೋರಾಟ ಮುಂದುವರಿಸಿದರು.",
            "ಅವರು ಬ್ರಿಟಿಷರ ವಿರುದ್ಧ ಹೋರಾಡಿದರು.",
            "ಗ್ರಾಮಸ್ಥರನ್ನು ಹೋರಾಟಕ್ಕೆ ಪ್ರೇರೇಪಿಸಿದರು.",
            "ದೇಶಕ್ಕಾಗಿ ತಮ್ಮ ಜೀವ ತ್ಯಾಗ ಮಾಡಿದರು.",
            "ಅವರ ಸಾಹಸ ಇಂದಿಗೂ ಪ್ರಸಿದ್ಧವಾಗಿದೆ.",

            "Sangolli Rayanna Memorial"
        )
    )

    when (screen) {

        "home" -> {

            HomeScreen(
                isKannada = isKannada,

                onLanguageToggle = {
                    isKannada = !isKannada
                },

                onExplore = {
                    screen = "heroes"
                },

                onQuiz = {
                    screen = "quiz"
                }
            )
        }

        "heroes" -> {

            HeroListScreen(
                heroes = heroes,
                isKannada = isKannada,

                onHeroClick = {
                    selectedHero = it
                    screen = "story"
                },

                onBack = {
                    screen = "home"
                }
            )
        }

        "story" -> {

            selectedHero?.let {

                StoryScreen(
                    hero = it,
                    isKannada = isKannada,

                    onBack = {
                        screen = "heroes"
                    }
                )
            }
        }

        "quiz" -> {

            QuizScreen(
                isKannada = isKannada,

                onBack = {
                    screen = "home"
                }
            )
        }
    }
}

@Composable
fun HomeScreen(
    isKannada: Boolean,
    onLanguageToggle: () -> Unit,
    onExplore: () -> Unit,
    onQuiz: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFE082),
                        Color(0xFFFFCC80),
                        Color(0xFFFFAB91)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Namma-Kathey 📚",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text =
                    if (isKannada)
                        "ಕರ್ನಾಟಕದ ವೀರರ ಕಥೆಗಳು"
                    else
                        "Stories of Karnataka Heroes",

                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onLanguageToggle,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "Switch to English"
                    else
                        "ಕನ್ನಡ"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onExplore,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಕಥೆಗಳನ್ನು ನೋಡಿ"
                    else
                        "Explore Stories"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onQuiz,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಹೀರೋ ಕ್ವಿಜ್"
                    else
                        "Hero Quiz"
                )
            }
        }
    }
}

@Composable
fun HeroListScreen(
    heroes: List<Hero>,
    isKannada: Boolean,
    onHeroClick: (Hero) -> Unit,
    onBack: () -> Unit
) {

    Column {

        Text(
            text =
                if (isKannada)
                    "ಐತಿಹಾಸಿಕ ವೀರರು"
                else
                    "Historical Heroes",

            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn {

            items(heroes) { hero ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text =
                                if (isKannada)
                                    hero.nameKn
                                else
                                    hero.nameEn,

                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("District: ${hero.district}")

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                onHeroClick(hero)
                            }
                        ) {

                            Text(
                                if (isKannada)
                                    "ಕಥೆ ಓದಿ"
                                else
                                    "Read Story"
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {

            Text("Back")
        }
    }
}

@Composable
fun StoryScreen(
    hero: Hero,
    isKannada: Boolean,
    onBack: () -> Unit
) {

    val context = LocalContext.current

    var tts: TextToSpeech? by remember {
        mutableStateOf(null)
    }

    LaunchedEffect(Unit) {

        tts = TextToSpeech(context) {

            if (it == TextToSpeech.SUCCESS) {

                tts?.language =
                    if (isKannada)
                        Locale("kn", "IN")
                    else
                        Locale.ENGLISH
            }
        }
    }

    val pages =
        if (isKannada)
            listOf(
                hero.page1Kn,
                hero.page2Kn,
                hero.page3Kn,
                hero.page4Kn,
                hero.page5Kn,
                hero.page6Kn
            )
        else
            listOf(
                hero.page1En,
                hero.page2En,
                hero.page3En,
                hero.page4En,
                hero.page5En,
                hero.page6En
            )

    val pagerState = rememberPagerState(
        pageCount = { pages.size }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text =
                if (isKannada)
                    hero.nameKn
                else
                    hero.nameEn,

            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        HorizontalPager(
            state = pagerState
        ) { page ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),

                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),

                    verticalArrangement = Arrangement.Center,

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "📖 Page ${page + 1}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = pages[page],
                        fontSize = 20.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text =
                if (isKannada)
                    "ಸ್ಮಾರಕ ಸ್ಥಳ: ${hero.statue}"
                else
                    "Nearest Statue: ${hero.statue}"
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                tts?.speak(
                    pages.joinToString(" "),
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    null
                )
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (isKannada)
                    "ಓದಿ ಕೇಳಿಸಿ"
                else
                    "Read Aloud"
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Back")
        }
    }
}

@Composable
fun QuizScreen(
    isKannada: Boolean,
    onBack: () -> Unit
) {

    var score by remember {
        mutableStateOf(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text =
                if (isKannada)
                    "ಹೀರೋ ಕ್ವಿಜ್"
                else
                    "Hero Quiz",

            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { score++ },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Rani Abbakka")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { score++ },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Kuvempu")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { score++ },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Sangolli Rayanna")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text =
                if (score >= 3)
                    "🏅 Heritage Badge Earned!"
                else
                    "Score: $score"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Back")
        }
    }
}