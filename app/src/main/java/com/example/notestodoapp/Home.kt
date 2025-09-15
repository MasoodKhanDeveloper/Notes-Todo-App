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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notestodoapp.R
import com.example.notestodoapp.ui.theme.BackGround
import java.nio.file.WatchEvent


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Home() {
    var searchTitle by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Hello,\nMy Notes", fontWeight = FontWeight.SemiBold, fontSize = 24.sp)
                },
                actions = {
                    Icon(
                        painter = painterResource(id = R.drawable.tune),
                        contentDescription = null, modifier = Modifier.padding(top = 15.dp)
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
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.White
                )
            }



        }
    ) {
        Column(
            modifier = Modifier
                .background(color = BackGround)
                .padding(top = it.calculateTopPadding())
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchTitle,
                onValueChange = { searchTitle = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .shadow(6.dp, RoundedCornerShape(12.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0XFFF3F5F8),
                    unfocusedContainerColor = Color(0XFFF3F5F8),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text("Search notes...")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )


            CardItem()
            ListCard()

        }

    }
}


@Composable
fun CardItem() {

    Card(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .height(180.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0XFFF3F5F8)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            // Top Row: Dot + Date + Share icon
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(color = Color(0XFFEB6338), shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("24 May", fontSize = 14.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.ios_share),
                    contentDescription = "Share Icon",
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Title
            Text(
                "Task Management App Ui Design",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Description
            Text(
                "In publishing and graphic design, Lorem ipsum is a placeholder text commonly used.",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Bottom status row (optional: like "Just Now")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF7DB634), CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    "Just Now",
                    color = Color(0xFF7DB634),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }

}


@Composable
fun ListCard() {
    // Multiple checkboxes ke liye alag states
    var isAppleChecked by remember { mutableStateOf(false) }
    var isMangoChecked by remember { mutableStateOf(false) }
    var isBananaChecked by remember { mutableStateOf(false) }
    var isButterMilkChecked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0XFFF3F5F8)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Top Row (Date + Share Icon)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(color = Color(0XFFEB6338), shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("24 May", fontSize = 14.sp)
                }
                Icon(
                    painter = painterResource(id = R.drawable.ios_share),
                    contentDescription = "Share Icon",
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Shopping List",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )

            Spacer(modifier = Modifier.height(6.dp))

            // ✅ CheckBox Rows with Green color when checked
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isAppleChecked,
                    onCheckedChange = { isAppleChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),   // Green when checked
                        uncheckedColor = Color.Gray,         // Gray when unchecked
                        checkmarkColor = Color.White         // ✔ White tick mark
                    )
                )
                Text("Apple", fontSize = 16.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isMangoChecked,
                    onCheckedChange = { isMangoChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),
                        uncheckedColor = Color.Gray,
                        checkmarkColor = Color.White
                    )
                )
                Text("Mango Juice", fontSize = 16.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isBananaChecked,
                    onCheckedChange = { isBananaChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),
                        uncheckedColor = Color.Gray,
                        checkmarkColor = Color.White
                    )
                )
                Text("Banana 5 pcs", fontSize = 16.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isButterMilkChecked,
                    onCheckedChange = { isButterMilkChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),
                        uncheckedColor = Color.Gray,
                        checkmarkColor = Color.White
                    )
                )
                Text("ButterMilk", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(6.dp))

            // ✅ Bottom status row (Just Now)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF7DB634), CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    "Just Now",
                    color = Color(0xFF7DB634),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

