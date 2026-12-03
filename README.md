# 实验四：Android Intent

本仓库是 Android 应用开发课程实验四的完整实现，包含「Photo Picker 图片选择与预览」和
「隐式 Intent 工具箱」两个实验，使用 Kotlin + Jetpack Compose 编写。

## 实验一：Photo Picker 图片选择与预览

- 入口：首页「Photo Picker 图片选择」。
- 使用 `ActivityResultContracts.PickVisualMedia` 拉起系统照片选择器（Android 13+ 使用系统
  Photo Picker，低版本由 Activity Result 库自动回退）。
- 选择完成后得到 `content://` URI，在 IO 线程通过 `ImageDecoder`（API 28+，自动处理 EXIF
  旋转）或 `BitmapFactory` 解码，并按最长边 1600px 采样，避免大图占用过多内存。
- 图片在应用内以圆角卡片预览；再次点击「重新选择」会更新预览内容。
- 全程不需要申请存储权限；界面底部会展示照片选择器授予的临时读取权限与 URI，便于观察
  Android 的媒体访问隐私保护机制。
- 用户取消选择时保留上一次的预览。

## 实验二：隐式 Intent 工具箱

| 按钮 | Intent 关键信息 | 预期效果 |
| --- | --- | --- |
| 打开网页 | `ACTION_VIEW` + `https://www.fjnu.edu.cn` + `CATEGORY_BROWSABLE` | 浏览器打开学校主页 |
| 打开拨号界面 | `ACTION_DIAL` + `tel:10086` | 拨号界面预填号码，不直接拨出 |
| 编辑短信 | `ACTION_SENDTO` + `smsto:10086` + `sms_body` | 短信界面预填收件人与内容，不直接发送 |
| 打开地图 | `ACTION_VIEW` + `geo:0,0?q=福建师范大学旗山校区` | 地图搜索校区位置 |
| 编辑邮件 | `ACTION_SENDTO` + `mailto:...?subject=...&body=...` | 邮件界面预填收件人、主题与正文 |
| 分享文本 | `ACTION_SEND` + `text/plain` + `Intent.createChooser` | 打开系统分享面板 |
| 打开系统设置 | `ACTION_SETTINGS` | 进入系统设置页 |

每个按钮都通过隐式 Intent 交给系统匹配目标应用，不指定具体组件。`startActivity()` 被包在
`try/catch` 中：没有应用可以处理时捕获 `ActivityNotFoundException`，权限不足时捕获
`SecurityException`，并通过 Toast 提示，不会导致应用崩溃。

## 代码结构

```
app/src/main/java/com/fjnu/test04/
├── MainActivity.kt             # 实验入口与首页
├── PhotoPickerActivity.kt      # 实验一：照片选择、解码与预览
├── IntentToolboxActivity.kt    # 实验二：隐式 Intent 工具箱
└── ui/
    ├── HomeScreen.kt           # 首页 UI
    ├── LabTopBar.kt            # 统一顶部栏
    └── theme/                  # 青绿色 Material 3 主题
```

## 构建与运行

- 工具链：AGP 9.3.3、Gradle 9.5、Kotlin 2.2.10，JDK 17 及以上。
- 在 Android Studio 中直接打开并运行，或执行：

```bat
gradlew.bat :app:assembleDebug
```

生成的 APK 位于 `app/build/outputs/apk/debug/app-debug.apk`，最低支持 Android 7.0（API 24）。

> 项目目录名包含中文，AGP 默认会拒绝构建；`gradle.properties` 中已设置
> `android.overridePathCheck=true` 以允许在当前目录构建。

## 验证

已在 Android 模拟器（API 37）上验证：

- 照片选择器可正常拉起、选择并返回，预览显示所选图片；重新选择后预览更新。
- 拨号界面预填 10086；短信界面预填 10086 与短信正文；分享面板显示待分享文本。
- 浏览器成功打开学校主页；地图、邮件应用被正确调起；系统设置正常进入。
- 临时停用浏览器后再点击「打开网页」，应用通过 Toast 提示
  「未找到可处理“打开网页”的应用」，验证了目标应用缺失时的异常处理。
