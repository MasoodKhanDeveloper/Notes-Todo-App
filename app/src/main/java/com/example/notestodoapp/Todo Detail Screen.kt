import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.notestodoapp.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TodoDetailScreen() {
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

    }

}