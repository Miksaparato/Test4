package com.fjnu.test04

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fjnu.test04.ui.HomeScreen
import com.fjnu.test04.ui.theme.Test04Theme

/**
 * 实验入口：选择进入「Photo Picker 图片选择」或「Intent 工具箱」。
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 顶栏为深青色，状态栏图标固定使用浅色；导航栏颜色跟随系统明暗。
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            Test04Theme {
                HomeScreen(
                    onOpenPhotoPicker = {
                        startActivity(Intent(this@MainActivity, PhotoPickerActivity::class.java))
                    },
                    onOpenToolbox = {
                        startActivity(Intent(this@MainActivity, IntentToolboxActivity::class.java))
                    }
                )
            }
        }
    }
}
