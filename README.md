# Delivery Record App

一个用于管理快递配送记录的 Android 应用程序。

## 功能特性

- **添加订单**：输入收件人姓名和收货地址
- **标记派送**：点击按钮将订单标记为"已派送"
- **本地存储**：使用 SharedPreferences 持久化保存数据
- **下拉刷新**：支持下拉刷新订单列表
- **美观界面**：Material Design 设计风格，紫色渐变主题

## 技术栈

- **语言**：Kotlin
- **最小 SDK**：24 (Android 7.0)
- **目标 SDK**：34 (Android 14)
- **UI 组件**：Material Design Components
- **数据存储**：SharedPreferences + JSON

## 目录结构

```
delivery-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/deliveryrecord/
│   │   │   ├── MainActivity.kt       # 主界面
│   │   │   ├── OrderAdapter.kt       # 订单列表适配器
│   │   │   └── OrderRepository.kt    # 数据仓储层
│   │   ├── res/
│   │   │   ├── layout/               # 布局文件
│   │   │   ├── values/               # 颜色、主题
│   │   │   └── drawable/             # 图标
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradle/
```

## 构建说明

### 前提条件

- Android Studio Hedgehog 或更高版本
- JDK 17 或更高版本
- Android SDK 34

### 构建步骤

1. 打开 Android Studio
2. 选择 `File -> Open`，然后选择 `delivery-app` 目录
3. 等待 Gradle 同步完成
4. 连接 Android 设备或使用模拟器
5. 点击运行按钮 (Shift+F10) 或使用命令：
   ```bash
   ./gradlew assembleDebug
   ```
6. APK 文件将位于 `app/build/outputs/apk/debug/app-debug.apk`

## 使用说明

1. 打开应用
2. 在输入框中填写收件人姓名和收货地址
3. 点击"添加订单"按钮
4. 在订单列表中，点击"标记已派送"按钮完成派送
5. 已派送的订单会显示绿色"已派送"标签

## 许可证

MIT License
