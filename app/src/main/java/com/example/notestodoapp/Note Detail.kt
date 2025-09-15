import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notestodoapp.R
import com.example.notestodoapp.ui.theme.BackGround


data class Task(val id: Int, val title: String)

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreen() {
    var title by remember { mutableStateOf("") }
    var des by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                actions = {
                    Icon(
                        painter = painterResource(R.drawable.person),
                        contentDescription = null,
                        tint = Color(0XFF8F8F8F)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))

                    Icon(
                        painter = painterResource(R.drawable.label_fill),
                        contentDescription = null,
                        tint = Color(0XFF8F8F8F)
                    )
                    Spacer(modifier = Modifier.padding(10.dp))

                    Icon(
                        painter = painterResource(R.drawable.more_horiz),
                        contentDescription = null,
                        tint = Color(0XFF8F8F8F)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0XFFFFFFFF)),
                navigationIcon = {
                    Icon(
                        painter = painterResource(R.drawable.close_fill),
                        contentDescription = null,
                        tint = Color(0XFF8F8F8F)
                    )
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = it.calculateTopPadding())
                .background(color = BackGround)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("28 May, 2023 ")
                Icon(
                    painter = painterResource(R.drawable.dwonmore),
                    contentDescription = null,
                    modifier = Modifier,
                    tint = Color(0XFF888888)
                )

            }

            TextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors()
            )
            Spacer(modifier = Modifier.height(10.dp))
            TextField(value = des, onValueChange = { des = it }, modifier = Modifier.fillMaxWidth())


        }
    }
}

