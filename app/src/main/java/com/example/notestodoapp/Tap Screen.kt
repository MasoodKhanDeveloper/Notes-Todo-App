package com.example.notestodoapp

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notestodoapp.ui.theme.BackGround
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TapScreen() {
    var openDialog by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "What Notes \nDo You Want??",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 28.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0XFFFFFFFF))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: Action on FAB click */ },
                containerColor = Color(0xFF5F5AC9), // custom purple
                shape = RoundedCornerShape(12.dp)   // rounded rectangle
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.add_fill0_wght400_grad0_opsz48_1__1_),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(30.dp)
                        .clickable(onClick = {})
                )
            }
        }) {
        Column(
            modifier = Modifier
                .padding(top = it.calculateTopPadding())
                .fillMaxSize()
                .background(color = Color(0XFFFFFFFF))
        ) {

            Card(
                modifier = Modifier
                    .padding(20.dp)
                    .height(500.dp)
                    .width(388.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0XFFF3F5F8))
            ) {
                Row(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 10.dp)
                        .clickable(onClick = {})
                ) {
                    Icon(
                        painter = painterResource(R.drawable.vector),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = 24.dp, height = 26.dp), tint = Color(0XFF5F5AC9)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))
                    Text("Camera")
                    Icon(
                        painter = painterResource(R.drawable.expand),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 150.dp),
                        tint = Color(0XFF888888)
                    )
                }
                Row(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 10.dp)
                        .clickable(onClick = {})
                ) {

                    Icon(
                        painter = painterResource(R.drawable.gesture),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = 24.dp, height = 26.dp),
                        tint = Color(0XFF5F5AC9)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))
                    Text("Camera")
                    Icon(
                        painter = painterResource(R.drawable.expand),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 150.dp),
                        tint = Color(0XFF888888)
                    )
                }

                Row(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 10.dp)
                        .clickable(onClick = {})
                ) {
                    Icon(
                        painter = painterResource(R.drawable.vector__1_),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = 24.dp, height = 26.dp),
                        tint = Color(0XFF5F5AC9)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))
                    Text("Camera")
                    Icon(
                        painter = painterResource(R.drawable.expand),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 150.dp),
                        tint = Color(0XFF888888)
                    )
                }
                Row(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 10.dp)
                        .clickable(onClick = {})
                ) {
                    Icon(
                        painter = painterResource(R.drawable.vector__2_),
                        contentDescription = null,
                        modifier = Modifier,
                        tint = Color(0XFF5F5AC9)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))
                    Text("Camera")
                    Icon(
                        painter = painterResource(R.drawable.expand),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 150.dp),
                        tint = Color(0XFF888888)
                    )

                }

                Row(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 10.dp)
                        .clickable(onClick = {})
                ) {
                    Icon(
                        painter = painterResource(R.drawable.lock),
                        contentDescription = null,
                        modifier = Modifier,
                        tint = Color(0XFF5F5AC9)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))
                    Text("Camera")
                    Icon(
                        painter = painterResource(R.drawable.expand),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 150.dp),
                        tint = Color(0XFF888888)
                    )


                }
                Spacer(modifier = Modifier.padding(5.dp))
                Divider(modifier = Modifier.background(color = Color.White))
                Row(
                    modifier = Modifier.padding(top = 5.dp, start = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp) // ✅ spacing buttons ke beech
                ) {
                    // First Button (Green)
                    Button(
                        onClick = { openDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF7DB634),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.size(width = 140.dp, height = 60.dp) // ✅ fixed size
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.group),
                            contentDescription = "Group Icon",
                            tint = Color.White,
                            modifier = Modifier.size(80.dp)
                        )
                    }

                    // Second Button (Purple)
                    Button(
                        onClick = { /* TODO */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF873AB6),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(width = 140.dp, height = 60.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.group_3),
                            contentDescription = "Notes Icon",
                            tint = Color.White,
                            modifier = Modifier.size(60.dp)
                        )
                    }
                }

            }


            if (openDialog) {
                AlertDialog(
                    onDismissRequest = { openDialog = false },
                    confirmButton = {
                        Button(
                            onClick = {

                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0XFFE8505B))
                        ) {
                            Text("Save", color = Color.White)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { openDialog = false }) {
                            Text("Cancel")
                        }
                    },
                    title = { Text("Add Note") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = title,
                                onValueChange = { title = it },
                                label = { Text("Title") },
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = description,
                                onValueChange = { description = it },
                                label = { Text("Description") },
                                maxLines = 4
                            )
                        }
                    }
                )
            }


        }

    }

}

