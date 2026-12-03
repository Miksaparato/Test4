package com.fjnu.test04

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.fjnu.test04.ui.LabTopBar
import com.fjnu.test04.ui.theme.Test04Theme

/**
 * 实验二：使用隐式 Intent 调用系统应用。
 *
 * 每个按钮构造一个隐式 Intent（Action + Data / MIME Type），交给系统匹配目标应用；
 * 如果没有任何应用可以处理，则捕获 ActivityNotFoundException 并给出提示。
 */
class IntentToolboxActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            Test04Theme {
                IntentToolboxScreen(onBack = { finish() })
            }
        }
    }
}

@Composable
private fun IntentToolboxScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val actions = remember { buildToolActions() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LabTopBar(
            title = stringResource(R.string.title_intent_toolbox),
            subtitle = "隐式 Intent · 调用系统应用",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .navigationBarsPadding(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "选择要调用的系统能力",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "通过 Action、Data 与 MIME Type 匹配目标应用。点击只会打开对应界面，不会直接拨号或发送。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(actions, key = { it.title }) { action ->
                ToolCard(action = action) { launchTool(context, action) }
            }

            item {
                Spacer(Modifier.height(2.dp))
                IntentNote()
            }
        }
    }
}

@Composable
private fun ToolCard(action: ToolAction, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.09f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(action.icon),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = action.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = action.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = action.spec,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.78f),
                    fontFamily = FontFamily.Monospace,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(6.dp))

            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun IntentNote() {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.06f)
    ) {
        Row(modifier = Modifier.padding(14.dp)) {
            Icon(
                painter = painterResource(R.drawable.ic_info),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "隐式 Intent 不指定目标组件，由系统根据 Action、Data、Category 与 MIME Type 匹配应用；" +
                    "没有匹配项时 startActivity() 会抛出 ActivityNotFoundException，本应用已捕获并提示。\n\n" +
                    "网页调用额外声明 CATEGORY_BROWSABLE；分享使用 ACTION_SEND + text/plain，并由系统分享面板完成。",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ---------------------------------------------------------------------------------------------
// Intent 构造
// ---------------------------------------------------------------------------------------------

private data class ToolAction(
    val title: String,
    val description: String,
    val spec: String,
    @param:DrawableRes val icon: Int,
    val buildIntent: () -> Intent
)

private fun buildToolActions(): List<ToolAction> {
    val smsBody = "你好，这是一条通过隐式 Intent 预填的短信。"
    val mailSubject = "Android Intent 实验"
    val mailBody = "老师您好：\n\n这是通过隐式 Intent 预填的邮件内容。\n\n此致\n学生"

    return listOf(
        ToolAction(
            title = "打开网页",
            description = "在浏览器中访问福建师范大学主页",
            spec = "ACTION_VIEW · https://www.fjnu.edu.cn",
            icon = R.drawable.ic_globe,
            buildIntent = {
                Intent(Intent.ACTION_VIEW, "https://www.fjnu.edu.cn/".toUri())
                    .addCategory(Intent.CATEGORY_BROWSABLE)
            }
        ),
        ToolAction(
            title = "打开拨号界面",
            description = "预填 10086，仅打开拨号界面",
            spec = "ACTION_DIAL · tel:10086",
            icon = R.drawable.ic_phone,
            buildIntent = {
                Intent(Intent.ACTION_DIAL, "tel:10086".toUri())
            }
        ),
        ToolAction(
            title = "编辑短信",
            description = "预填收件人与短信内容，不直接发送",
            spec = "ACTION_SENDTO · smsto:10086",
            icon = R.drawable.ic_sms,
            buildIntent = {
                Intent(Intent.ACTION_SENDTO, "smsto:10086".toUri())
                    .putExtra("sms_body", smsBody)
            }
        ),
        ToolAction(
            title = "打开地图",
            description = "在地图中搜索福建师范大学旗山校区",
            spec = "ACTION_VIEW · geo:0,0?q=…",
            icon = R.drawable.ic_map,
            buildIntent = {
                Intent(
                    Intent.ACTION_VIEW,
                    ("geo:0,0?q=" + Uri.encode("福建师范大学旗山校区")).toUri()
                )
            }
        ),
        ToolAction(
            title = "编辑邮件",
            description = "预填收件人、主题与正文",
            spec = "ACTION_SENDTO · mailto:…",
            icon = R.drawable.ic_email,
            buildIntent = {
                val uri = ("mailto:test@example.com" +
                    "?subject=" + Uri.encode(mailSubject) +
                    "&body=" + Uri.encode(mailBody)).toUri()
                Intent(Intent.ACTION_SENDTO, uri)
            }
        ),
        ToolAction(
            title = "分享文本",
            description = "打开系统分享面板，分享一段文本",
            spec = "ACTION_SEND · text/plain",
            icon = R.drawable.ic_share,
            buildIntent = {
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "Android Intent 实验")
                    putExtra(Intent.EXTRA_TEXT, "我正在完成 Android Intent 实验，这是通过隐式 Intent 分享的文本。")
                }
                Intent.createChooser(send, "分享文本")
            }
        ),
        ToolAction(
            title = "打开系统设置",
            description = "进入设备的系统设置页面",
            spec = "ACTION_SETTINGS",
            icon = R.drawable.ic_settings,
            buildIntent = {
                Intent(Settings.ACTION_SETTINGS)
            }
        )
    )
}

private fun launchTool(context: Context, action: ToolAction) {
    try {
        context.startActivity(action.buildIntent())
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "未找到可处理“${action.title}”的应用", Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, "没有权限执行“${action.title}”", Toast.LENGTH_SHORT).show()
    } catch (e: Exception) {
        Toast.makeText(
            context,
            "无法打开“${action.title}”：${e.message ?: "未知错误"}",
            Toast.LENGTH_LONG
        ).show()
    }
}
