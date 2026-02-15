package com.example.composequadrantapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.FloatRange
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrantapp.ui.theme.ComposeQuadrantAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    ComposeQuadrantApp()
                }
            }
        }
    }
}

@Composable
fun ComposeQuadrantApp() {
    ComposeQuadrantCard(
        textCompose = stringResource(R.string.text_composable_text),
        textComposeDesc = stringResource(R.string.text_comp_desc_txt),
        imageCompose = stringResource(R.string.image_composable_txt),
        imageComposeDesc = stringResource(R.string.image_comp_desc_txt),
        rowCompose = stringResource(R.string.row_composable_txt),
        rowComposeDesc = stringResource(R.string.row_comp_desc_txt),
        columnCompose = stringResource(R.string.column_composable_txt),
        columnComposeDesc = stringResource(R.string.col_comp_desc_txt)
    )
}

@Composable
private fun ComposeQuadrantCard(
    textCompose: String,
    textComposeDesc: String,
    imageCompose: String,
    imageComposeDesc: String,
    rowCompose: String,
    rowComposeDesc: String,
    columnCompose: String,
    columnComposeDesc: String,
    modifier: Modifier = Modifier) {

    Column(modifier.fillMaxSize()) {
        Row(Modifier.weight(1f)) {
            Column(
                Modifier.weight(1f).fillMaxSize().background(Color(0xFFEADDFF)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Text(
                    text = textCompose,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = textComposeDesc,
                    textAlign = TextAlign.Justify,
                    modifier = modifier.padding(start = 10.dp, end = 10.dp)

                )
            }

            Column(
                Modifier.weight(1f).fillMaxSize().background(Color(0xFFD0BCFF)
                ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = imageCompose,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = imageComposeDesc,
                    textAlign = TextAlign.Justify,
                    modifier = modifier.padding(start = 10.dp, end = 10.dp)
                )
            }
        }

        Row(Modifier.weight(1f)) {
            Column(
                Modifier.weight(1f).fillMaxSize().background(Color(0xFFB69DF8)
                ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = rowCompose,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = rowComposeDesc,
                    textAlign = TextAlign.Justify,
                    modifier = modifier.padding(start = 10.dp, end = 10.dp)
                )
            }

            Column(
                Modifier.weight(1f).fillMaxSize().background(Color(0xFFF6EDFF)
                ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = columnCompose,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.padding(bottom = 16.dp)
                )
                Text(
                    text = columnComposeDesc,
                    textAlign = TextAlign.Justify,
                    modifier = modifier.padding(start = 10.dp, end = 10.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantAppTheme {
        ComposeQuadrantApp()
    }
}