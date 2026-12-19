package aoicia.awmusic.com

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextOverflow

private val Violet = Color(0xFF8B5CF6)
private val Ink = Color(0xFF09090B)
private val Panel = Color(0xFF1D1B20)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AWMusicApp() }
    }
}

@Composable
fun AWMusicApp() {
    var onboarding by remember { mutableStateOf(true) }
    var dark by remember { mutableStateOf(true) }
    var ui by remember { mutableStateOf("Apple Music") }
    var accent by remember { mutableStateOf("紫色") }
    var language by remember { mutableStateOf("简体中文 🇨🇳") }
    var page by remember { mutableStateOf("主页") }
    var device by remember { mutableStateOf("手机") }
    var settingPage by remember { mutableStateOf<String?>(null) }
    var fontScale by remember { mutableFloatStateOf(1f) }
    val colors = if (dark) darkColorScheme(
        primary = Violet, background = Ink, surface = Panel,
        onBackground = Color.White, onSurface = Color.White
    ) else lightColorScheme(primary = Violet)

    MaterialTheme(colorScheme = colors) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            when {
                onboarding -> OnboardingScreen(
                    dark, { dark = it }, ui, { ui = it }, language, { language = it },
                    accent, { accent = it }, device, { device = it }, onFinish = { onboarding = false }
                )
                settingPage != null -> SettingDetail(
                    title = settingPage!!,
                    dark = dark, onDark = { dark = it },
                    ui = ui, onUi = { ui = it },
                    language = language, onLanguage = { language = it },
                    accent = accent, onAccent = { accent = it },
                    fontScale = fontScale, onFontScale = { fontScale = it },
                    onBack = { settingPage = null }
                )
                page == "设置" -> SettingsHome(onOpen = { settingPage = it })
                else -> MainShell(
                    page = page, onPage = { page = it }, ui = ui,
                    dark = dark, accent = accent, fontScale = fontScale,
                    onSettings = { page = "设置" }
                )
            }
        }
    }
}

@Composable
fun OnboardingScreen(
    dark: Boolean, onDark: (Boolean) -> Unit,
    ui: String, onUi: (String) -> Unit,
    language: String, onLanguage: (String) -> Unit,
    accent: String, onAccent: (String) -> Unit,
    device: String, onDevice: (String) -> Unit,
    onFinish: () -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    val titles = listOf("欢迎使用 AWMUSIC", "选择你的设备", "选择外观", "选择语言与主题", "连接网易云音乐")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween) {
        Column(verticalArrangement = Arrangement.spacedBy(22.dp)) {
            Spacer(Modifier.height(24.dp))
            Text("AWMUSIC", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            Text(titles[step], style = MaterialTheme.typography.headlineSmall)
            Text("版本 1.20.3", color = MaterialTheme.colorScheme.onSurfaceVariant)
            when (step) {
                0 -> {
                    Box(Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.awmusic_logo),
                            contentDescription = "AWMUSIC 图标",
                            modifier = Modifier.size(196.dp).clip(RoundedCornerShape(28.dp)),
                            contentScale = androidx.compose.ui.layout.ContentScale.Fit
                        )
                    }
                    Text("你的音乐，随时随地。", style = MaterialTheme.typography.titleLarge)
                    Text("为手机、平板和 Android 手表设计的音乐体验。")
                }
                1 -> listOf("手机", "平板", "安卓手表").forEach { ChoiceRow(it, device == it) { onDevice(it) } }
                2 -> {
                    Text("界面风格")
                    listOf("Apple Music", "Material Design 3").forEach { ChoiceRow(it, ui == it) { onUi(it) } }
                    Text("外观")
                    listOf("深色", "浅色").forEach { ChoiceRow(it, dark == (it == "深色")) { onDark(it == "深色") } }
                }
                3 -> {
                    Text("语言")
                    listOf("简体中文 🇨🇳", "繁體中文 🇭🇰", "日本語 🇯🇵", "English 🇺🇸", "한국어 🇰🇷")
                        .forEach { ChoiceRow(it, language == it) { onLanguage(it) } }
                    Text("主题色")
                    listOf("蓝色", "灰色", "红色", "黄色", "绿色", "紫色").forEach {
                        ChoiceRow(it, accent == it) { onAccent(it) }
                    }
                }
                4 -> {
                    Text("可以先以游客模式体验。登录功能将在接口服务配置完成后启用。")
                    Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                        Text("手机号验证码登录（接口待配置）")
                    }
                    OutlinedButton(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                        Text("扫码登录（接口待配置）")
                    }
                    Text("不会要求你在这里输入网易云密码。", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (step > 0) OutlinedButton(onClick = { step-- }, modifier = Modifier.weight(1f)) { Text("上一步") }
            Button(onClick = { if (step < 4) step++ else onFinish() }, modifier = Modifier.weight(1f)) {
                Text(if (step == 4) "开始使用" else "继续")
            }
        }
    }
}

@Composable
fun ChoiceRow(text: String, selected: Boolean, onClick: () -> Unit = {}) {
    Surface(onClick = onClick, shape = RoundedCornerShape(18.dp),
        color = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = .18f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.primary else Color.Transparent),
        modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text, modifier = Modifier.weight(1f))
            if (selected) Icon(Icons.Default.CheckCircle, null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MainShell(page: String, onPage: (String) -> Unit, ui: String, dark: Boolean,
              accent: String, fontScale: Float, onSettings: () -> Unit) {
    var playing by remember { mutableStateOf(false) }
    val tabs = listOf("主页", "新发现", "广播", "资料库", "搜索")
    val tablet = LocalConfiguration.current.screenWidthDp >= 600
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text(page, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f))
            IconButton(onClick = onSettings) { Icon(Icons.Default.MoreVert, "设置") }
        }
        when (page) {
            "主页" -> HomeContent(fontScale)
            "搜索" -> SearchContent()
            "资料库" -> LibraryContent()
            "新发现" -> DiscoveryContent()
            else -> RadioContent()
        }
        Spacer(Modifier.weight(1f))
        if (page != "搜索") MiniPlayer(playing) { playing = !playing }
        NavigationBar(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = .96f)) {
            tabs.forEachIndexed { index, tab ->
                NavigationBarItem(selected = page == tab, onClick = { onPage(tab) },
                    icon = { Icon(listOf(Icons.Default.Home, Icons.Default.GridView, Icons.Default.Podcasts,
                        Icons.Default.LibraryMusic, Icons.Default.Search)[index], null) },
                    label = { Text(tab, fontSize = 10.sp) })
            }
        }
    }
}

@Composable
fun HomeContent(fontScale: Float) {
    LazyColumn(contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)) {
        item {
            Text("专属精选推荐", fontWeight = FontWeight.SemiBold, fontSize = (17 * fontScale).sp)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                FeatureCard("喜爱歌曲", "由你创作的音乐空间", Modifier.weight(1f))
                FeatureCard("音乐新发现", "发现下一首喜欢的歌", Modifier.weight(1f))
            }
        }
        item { Text("最近播放", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) }
        items(8) { i ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                AlbumTile(i, Modifier.size(68.dp))
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Text(listOf("まゆのおと", "Hot Baby", "YOASOBI", "夜に駆ける")[i % 4],
                        fontWeight = FontWeight.Medium)
                    Text(listOf("SEDO Sounder", "BESTie", "Apple Music", "YOASOBI")[i % 4],
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(Icons.Default.MoreHoriz, null)
            }
        }
    }
}

@Composable
fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(modifier.clip(RoundedCornerShape(26.dp)).background(MaterialTheme.colorScheme.surface).padding(16.dp)) {
        Box(Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFB58BFF), Color(0xFF5A2DE2)))),
            contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Star, null, tint = Color.White, modifier = Modifier.size(64.dp))
        }
        Spacer(Modifier.height(16.dp))
        Text(title, fontWeight = FontWeight.Bold)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
    }
}

@Composable
fun AlbumTile(i: Int, modifier: Modifier = Modifier) {
    Box(modifier.clip(RoundedCornerShape(14.dp)).background(
        Brush.linearGradient(listOf(Color(0xFF342A36 + (i * 0x00010101)), Color(0xFF15131A)))),
        contentAlignment = Alignment.Center) {
        Icon(Icons.Default.MusicNote, null, tint = Color.White.copy(alpha = .9f), modifier = Modifier.size(30.dp))
    }
}

@Composable
fun MiniPlayer(playing: Boolean, onToggle: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
        .clip(RoundedCornerShape(28.dp)).background(MaterialTheme.colorScheme.surface.copy(alpha = .96f))
        .clickable { onToggle() }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        AlbumTile(1, Modifier.size(42.dp))
        Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            Text("尚未播放", fontWeight = FontWeight.SemiBold)
            Text("选择一首歌曲开始", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        }
        IconButton(onClick = onToggle) { Icon(if (playing) Icons.Default.Pause else Icons.Default.PlayArrow, null) }
        Icon(Icons.Default.SkipNext, null, modifier = Modifier.padding(horizontal = 6.dp))
    }
}

@Composable fun SearchContent() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("搜索歌曲、专辑、艺人") }, leadingIcon = { Icon(Icons.Default.Search, null) },
            shape = RoundedCornerShape(24.dp))
        Spacer(Modifier.height(24.dp)); Text("热门搜索", style = MaterialTheme.typography.titleLarge)
        listOf("每日推荐", "华语流行", "J-Pop", "游戏音乐").forEach { Text(it, Modifier.padding(12.dp)) }
    }
}
@Composable fun LibraryContent() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("资料库", style = MaterialTheme.typography.headlineMedium)
        listOf("播放列表", "艺人", "专辑", "歌曲", "已下载").forEach { ChoiceRow(it, false) }
    }
}
@Composable fun DiscoveryContent() {
    Column(Modifier.fillMaxSize().padding(20.dp)) { Text("新发现", style = MaterialTheme.typography.headlineMedium); Text("探索新的音乐与专辑。") }
}
@Composable fun RadioContent() {
    Column(Modifier.fillMaxSize().padding(20.dp)) { Text("广播", style = MaterialTheme.typography.headlineMedium); Text("广播内容将在接口接入后提供。") }
}

@Composable
fun SettingsHome(onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("设置", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        listOf("界面风格", "字体大小", "外观", "语言", "个性化", "设备与布局", "网易云音乐账号", "下载与缓存", "隐私政策", "免责声明", "关于软件", "退出登录")
            .forEach { SettingRow(it) { onOpen(it) } }
    }
}
@Composable fun SettingRow(title: String, onClick: () -> Unit) {
    Surface(onClick = onClick, color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(title, Modifier.weight(1f)); Icon(Icons.Default.ChevronRight, null)
        }
    }
}
@Composable
fun SettingDetail(title: String, dark: Boolean, onDark: (Boolean) -> Unit,
                  ui: String, onUi: (String) -> Unit, language: String, onLanguage: (String) -> Unit,
                  accent: String, onAccent: (String) -> Unit, fontScale: Float,
                  onFontScale: (Float) -> Unit, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(20.dp))
        when (title) {
            "界面风格" -> listOf("Apple Music", "Material Design 3").forEach { ChoiceRow(it, ui == it) { onUi(it) } }
            "外观" -> listOf("深色", "浅色").forEach { ChoiceRow(it, dark == (it == "深色")) { onDark(it == "深色") } }
            "语言" -> listOf("简体中文 🇨🇳", "繁體中文 🇭🇰", "日本語 🇯🇵", "English 🇺🇸", "한국어 🇰🇷")
                .forEach { ChoiceRow(it, language == it) { onLanguage(it) } }
            "个性化" -> listOf("蓝色", "灰色", "红色", "黄色", "绿色", "紫色", "反转色")
                .forEach { ChoiceRow(it, accent == it) { onAccent(it) } }
            "字体大小" -> {
                Text("字体缩放：${(fontScale * 100).toInt()}%")
                Slider(value = fontScale, onValueChange = onFontScale, valueRange = .85f..1.3f)
            }
            "关于软件" -> {
                Spacer(Modifier.height(36.dp))
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(id = R.drawable.awmusic_logo),
                        contentDescription = "AWMUSIC 图标",
                        modifier = Modifier.size(132.dp).clip(RoundedCornerShape(24.dp)),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                }
                Text("AWMUSIC", Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text("开发者：Aoicia", Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                Text("联系邮箱：aoicia@outlook.com", Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                Text("版本：1.20.3", Modifier.fillMaxWidth().padding(top = 30.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            }
            "网易云音乐账号" -> Text("接口地址尚未配置。请勿向未知服务器提交账号或验证码。")
            "退出登录" -> Text("当前为游客模式，没有已保存的网易云账号。")
            "隐私政策" -> Text("登录信息仅在启用安全存储后保存。网络请求将发送至你配置的 API 服务。")
            "免责声明" -> Text("AWMUSIC 为个人学习项目，非网易云音乐官方应用。音乐版权及账号服务由相应权利方提供。")
            else -> Text("此页面将在后续开发阶段完善。")
        }
    }
}
