package com.example.affirmations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.affirmations.data.Datasource
import com.example.affirmations.model.Affirmation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AffirmationsApp()
        }
    }
}

// Ana uygulama bileşeni
@Composable
fun AffirmationsApp() {
    val affirmations = Datasource().loadAffirmations()
    AffirmationList(affirmationList = affirmations)
}

// Listeyi gösteren bileşen
@Composable
fun AffirmationList(affirmationList: List<Affirmation>) {
    LazyColumn {
        items(affirmationList) { affirmation ->
            AffirmationCard(affirmation = affirmation)
        }
    }
}

// Her bir affirmation için kart bileşeni
@Composable
fun AffirmationCard(
    affirmation: Affirmation,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.padding(8.dp)) {
        Column {
            Image(
                painter = painterResource(affirmation.imageResourceId),
                contentDescription = LocalContext.current.getString(affirmation.stringResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = LocalContext.current.getString(affirmation.stringResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

// ---------- Preview Fonksiyonları ----------

// Tek bir kartın önizlemesi
@Preview(showBackground = true)
@Composable
fun AffirmationCardPreview() {
    val sampleAffirmation = Affirmation(
        stringResourceId = R.string.affirmation1,
        imageResourceId = R.drawable.image1
    )
    AffirmationCard(affirmation = sampleAffirmation)
}

// Liste önizlemesi
@Preview(showBackground = true)
@Composable
fun AffirmationListPreview() {
    val affirmations = Datasource().loadAffirmations()
    AffirmationList(affirmationList = affirmations)
}
