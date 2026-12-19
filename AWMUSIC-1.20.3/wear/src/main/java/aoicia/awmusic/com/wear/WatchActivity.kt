package aoicia.awmusic.com.wear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.wear.compose.material.*

class WatchActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WatchHome() }
    }
}
@Composable
fun WatchHome() {
    MaterialTheme {
        Scaffold {
            Column(Modifier.fillMaxSize().padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Text("AWMUSIC")
                Text("尚未播放")
                Row {
                    Chip(onClick = {}, label = { Text("播放") })
                    Chip(onClick = {}, label = { Text("资料库") })
                }
            }
        }
    }
}
