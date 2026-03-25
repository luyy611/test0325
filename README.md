# 默契度测试 App

一个简单的安卓应用，测试情侣/朋友之间的默契度。

## 功能说明

1. 用户需要回答 3 个关于对方的问题
2. 全部答对 → 展示一封信
3. 任何一题答错 → 退出应用

## 自定义配置

### 修改问题
编辑 `app/src/main/java/com/lovetest/app/MainActivity.java` 中的问题数组：

```java
String[] questions = {
    "问题 1：...",
    "问题 2：...",
    "问题 3：..."
};

String[] correctAnswers = {
    "答案 1",
    "答案 2",
    "答案 3"
};
```

### 修改信件内容
编辑 `app/src/main/res/layout/activity_letter.xml` 中的信件文本。

## 构建方式

使用 Android Studio 打开项目，或使用命令行：
```bash
./gradlew assembleDebug
```

APK 输出位置：`app/build/outputs/apk/debug/app-debug.apk`
