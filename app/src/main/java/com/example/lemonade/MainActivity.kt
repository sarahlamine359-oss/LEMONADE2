package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                LemonadeApp()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun LemonadeApp() {

    LemonWithButtonAndImage(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}


@Composable
fun LemonWithButtonAndImage(modifier: Modifier = Modifier) {

    var step by remember { mutableStateOf(1) }

    var squeezeCount by remember { mutableStateOf(0) }


    val imageResource = when (step) {

        1 -> R.drawable.`lemon_tree`

        2 -> R.drawable.`lemon_squeeze`

        3 -> R.drawable.`lemon_drink`

        else -> R.drawable.`lemon_restart`
    }


    val textResource = when (step) {

        1 -> R.string.lemon_tree_text

        2 -> R.string.lemon_squeeze_text

        3 -> R.string.lemon_drink_text

        else -> R.string.lemon_empty_glass_text
    }


    val descriptionResource = when (step) {

        1 -> R.string.lemon_tree_description

        2 -> R.string.lemon_squeeze_description

        3 -> R.string.lemon_drink_description

        else -> R.string.lemon_empty_glass_description
    }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {


        Image(
            painter = painterResource(imageResource),
            contentDescription = stringResource(descriptionResource)
        )


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        Button(
            onClick = {

                when (step) {

                    1 -> {
                        step = 2
                        squeezeCount = (2..4).random()
                    }


                    2 -> {
                        squeezeCount++

                        if (squeezeCount >= 3) {
                            step = 3
                        }
                    }


                    3 -> {
                        step = 4
                    }


                    4 -> {
                        step = 1
                    }
                }

            }
        ) {

            Text(
                text = stringResource(textResource)
            )
        }
    }
}