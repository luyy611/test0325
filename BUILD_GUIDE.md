# 🦞 默契度测试 App - 快速构建指南

## ✅ 已完成
- 所有代码已写好
- 问题已配置：
  1. 最喜欢的歌？→ **唯一**
  2. 喜欢晴天还是雨天？→ **晴天**
  3. 最不喜欢星期几？→ **星期五**
- 信件内容已更新："王者人物里有我的名字"

---

## 📥 方案一：使用 Android Studio（推荐）

### 步骤：

1. **下载并安装 Android Studio**
   - 官网：https://developer.android.com/studio
   - 安装后首次启动会自动下载 SDK

2. **打开项目**
   - 启动 Android Studio
   - 选择 "Open an Existing Project"
   - 选择 `love-test-app` 文件夹

3. **等待 Gradle 同步**
   - 首次打开需要下载依赖（约 5-10 分钟）
   - 看到底部进度条完成即可

4. **连接手机或启动模拟器**
   - USB 连接安卓手机（开启 USB 调试）
   - 或使用内置的 Android 模拟器

5. **点击运行按钮** ▶️
   - 或按 `Shift + F10`
   - APK 会自动安装到设备

6. **导出 APK 文件**
   - 菜单：Build → Build Bundle(s) / APK(s) → Build APK(s)
   - APK 位置：`app/build/outputs/apk/debug/app-debug.apk`

---

## 📥 方案二：使用在线构建服务

### 选项 A：Replit（免费）
1. 访问 https://replit.com
2. 创建新 Repl，选择 "Android App" 模板
3. 上传项目文件
4. 点击 Run 构建

### 选项 B：GitHub Actions + 本地下载
1. 把代码推送到 GitHub
2. 添加 Android CI workflow
3. 自动构建后下载 APK

---

## 📥 方案三：命令行构建（如果你有 SDK）

```bash
# 进入项目目录
cd love-test-app

# 如果有 gradle wrapper
./gradlew assembleDebug

# APK 输出位置
ls app/build/outputs/apk/debug/app-debug.apk
```

---

## 🎮 使用说明

1. 安装 APK 到手机
2. 打开 "默契度测试" App
3. 依次回答 3 个问题
4. 全部答对 → 看到信件 💕
5. 有答错 → 退出应用

---

## ✏️ 如需修改

- **问题/答案**：编辑 `MainActivity.java` 中的 `questions` 和 `correctAnswers` 数组
- **信件内容**：编辑 `activity_letter.xml` 中的 TextView 文本
- **颜色/样式**：编辑对应的 XML 布局文件

---

**需要我帮你准备其他格式的项目文件吗？** 🦞
