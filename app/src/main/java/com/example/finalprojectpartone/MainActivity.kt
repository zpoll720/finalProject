package com.example.finalprojectpartone

import android.graphics.Color.red
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.resolveDefaults
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finalprojectpartone.ui.theme.FinalProjectPartOneTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinalProjectPartOneTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var box1Color by remember { mutableIntStateOf(0) }
    var box2Color by remember { mutableIntStateOf(0) }
    var box3Color by remember { mutableIntStateOf(0) }
    var box4Color by remember { mutableIntStateOf(0) }
    var newColor by remember { mutableIntStateOf(R.drawable.dom) }

    var i = 0
    var start by remember { mutableIntStateOf(1) }

    val coroutine = rememberCoroutineScope()
    var startButtonJob: Job? by remember { mutableStateOf(null) }
    var randButtonJob: Job? by remember { mutableStateOf(null) }

    var points by remember { mutableIntStateOf(0 )}
    var numHits by remember { mutableIntStateOf(0)}
    var numMisses by remember { mutableIntStateOf(0)}

    var alreadyClicked1 by remember { mutableStateOf(false) }
    var alreadyClicked2 by remember { mutableStateOf(false) }
    var alreadyClicked3 by remember { mutableStateOf(false) }
    var alreadyClicked4 by remember { mutableStateOf(false) }

    //DONE: i want to make it so that you can only click each dom once
    //i want to make it so multiple doms can show up at the same time. (what if multiple corotuines and if both doms on same square times 3 points. or a boomerang dom appears)
    //stats screen. but fade that idea
    Column (
        verticalArrangement = Arrangement.Top,
        modifier = modifier.fillMaxSize().padding(start = 5.dp)
    ) {
        Row (
            modifier = Modifier.fillMaxWidth().padding(bottom = 35.dp)
        ) {
            Text (
                text = "Whack-A-DOM",
                fontSize = 80.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 80.sp
            )
        }

        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            //top left square
            Box (
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Image ( //background
                    painter = painterResource(R.drawable.junglesquare),
                    contentDescription = "Welcome To The Jungle!",
                    modifier = Modifier.fillMaxSize()
                        .clickable(
                            onClick = {
                                points -= 100
                                numMisses++
                            }
                        )
                )
                if (box1Color != 0) {
                    Image ( //DOM
                        painter = painterResource(box1Color),
                        contentDescription = "Welcome To The Jungle!",
                        modifier = Modifier.size(120.dp)
                            .clickable(
                                onClick = {
                                    if (box1Color == newColor && !alreadyClicked1) {
                                        points += 20
                                        numHits += 1
                                    } else if (box1Color == 0) {
                                        points -= 100
                                        numMisses += 1
                                    }
                                    alreadyClicked1 = true
                                }
                            )
                    )
                }

            }

            //top right square
            Box (
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Image (
                    painter = painterResource(R.drawable.junglesquare),
                    contentDescription = "Welcome To The Jungle!",
                    modifier = Modifier.fillMaxSize()
                        .clickable(
                            onClick = {
                                points -= 100
                                numMisses++
                            }
                        )
                )
                if (box2Color != 0) {
                    Image (
                        painter = painterResource(box2Color),
                        contentDescription = "Welcome To The Jungle!",
                        modifier = Modifier.size(120.dp)
                            .clickable(
                                onClick = {
                                    if (box2Color == newColor && !alreadyClicked2) {
                                        points += 20
                                        numHits += 1
                                    } else if (box2Color == 0) {
                                        points -= 100
                                        numMisses += 1
                                    }
                                    alreadyClicked2 = true
                                }
                            )
                    )
                }
            }
        }
        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
        ) {
            //bottom left square
            Box (
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Image (
                    painter = painterResource(R.drawable.junglesquare),
                    contentDescription = "Welcome To The Jungle!",
                    modifier = Modifier.fillMaxSize()
                        .clickable(
                            onClick = {
                                points -= 100
                                numMisses++
                            }
                        )
                )
                if (box3Color != 0) {
                    Image(
                        painter = painterResource(box3Color),
                        contentDescription = "Welcome To The Jungle!",
                        modifier = Modifier.size(120.dp)
                            .clickable(
                                onClick = {
                                    if (box3Color == newColor && !alreadyClicked3) {
                                        points += 20
                                        numHits += 1
                                    } else if (box3Color == 0) {
                                        points -= 100
                                        numMisses += 1
                                    }
                                    alreadyClicked3 = true
                                }
                            )
                    )
                }
            }
            Box (
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Image (
                    painter = painterResource(R.drawable.junglesquare),
                    contentDescription = "Welcome To The Jungle!",
                    modifier = Modifier.fillMaxSize()
                        .clickable(
                            onClick = {
                                points -= 100
                                numMisses++
                            }
                        )
                )
                if (box4Color != 0) {
                    Image(
                        painter = painterResource(box4Color),
                        contentDescription = "Welcome To The Jungle!",
                        modifier = Modifier.size(120.dp)
                            .clickable(
                                onClick = {
                                    if (box4Color == newColor && !alreadyClicked4) {
                                        points += 20
                                        numHits += 1
                                    } else if (box4Color == 0) {
                                        points -= 100
                                        numMisses += 1
                                    }
                                    alreadyClicked4 = true
                                }
                            )
                    )
                }
            }

        }


        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(top = 5.dp)
        ) {
            Text ("Points: $points")
            Text ("Moles hit: $numHits")
            Text ("Misses: $numMisses")
        }

        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.fillMaxSize()
        ) {
//            if (start == 1) {
//                Button (    //start button clockwise
//                    onClick = {
//                        start = 0
//                        startButtonJob = coroutine.launch(Dispatchers.Default) {
//                            while (true) {
//                                when (i) {      //repetitive if else statements
//                                    1 -> {
//                                        box1Color = newColor
//                                        delay(1000)
//                                        box1Color = Color.Red
//                                        delay(1000)
//                                    }
//                                    2 -> {
//                                        box2Color = newColor
//                                        delay(1000)
//                                        box2Color = Color.Blue
//                                        delay(1000)
//                                    }
//                                    3 -> {
//                                        box4Color = newColor
//                                        delay(1000)
//                                        box4Color = Color.Green
//                                        delay(1000)
//                                    }
//                                    4 -> {
//                                        box3Color = newColor
//                                        delay(1000)
//                                        box3Color = Color.Yellow
//                                        delay(1000)
//                                        i = 0
//                                    }
//                                }
//                                i++
//                            }
//                        }
//
//                    },
//                    modifier = Modifier.padding(end = 10.dp)
//                ) {
//                    Text ("Clockwise!")
//                }
            if (start == 1) {
                Button (
                    onClick = {
                        start = 0
                        randButtonJob = coroutine.launch(Dispatchers.Default) {
                            while (true) {
                                val rand = (1..4).random()
                                when (rand) {      //repetitive if else statements
                                                    //should make a loop for the following:
                                    1 -> {
                                        box1Color = newColor
                                        delay(1500)
                                        box1Color = 0
                                        alreadyClicked1 = false
                                        delay(500)
                                    }
                                    2 -> {
                                        box2Color = newColor
                                        delay(1500)
                                        box2Color = 0
                                        alreadyClicked2 = false
                                        delay(500)
                                    }
                                    3 -> {  //box 4 for some reason
                                        box4Color = newColor
                                        delay(1500)
                                        box4Color = 0
                                        alreadyClicked4 = false
                                        delay(500)
                                    }
                                    4 -> {  //box 3 for some reason
                                        box3Color = newColor
                                        delay(1500)
                                        box3Color = 0
                                        alreadyClicked3 = false
                                        delay(500)
                                    }
                                }
                            }

                        }
                    },
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    Text("Play!")
                }
            } else if (start == 0) {
                Button (
                    onClick = {
                        start = 1
                        startButtonJob?.cancel()
                        randButtonJob?.cancel()
                    }
                ) {
                    Text("Stop!")
                }
            }
        }
    }
}
