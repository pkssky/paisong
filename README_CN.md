# 快递配送记录 - Android App

## ⚡ 快速开始

### 环境要求

1. **Android Studio** (推荐 Hedgehog 或更新版本)
   - 下载地址: https://developer.android.com/studio

2. **JDK 17+**
   - Android Studio 自带，无需单独安装

3. **Android SDK** (API 24 - 34)
   - Android Studio 会自动配置

### 运行步骤

#### 方法一：使用 Android Studio（推荐）

1. 打开 Android Studio
2. 选择 `File -> Open`
3. 浏览并选择本项目根目录 `delivery-app`
4. 等待 Gradle 自动同步完成（底部状态栏显示进度）
5. 连接 Android 手机或启动模拟器
6. 点击顶部运行按钮 (▶ 或 `Shift + F10`)

#### 方法二：命令行构建

1. 双击运行 `build.bat`
2. 等待构建完成
3. APK 生成在 `app/build/outputs/apk/debug/app-debug.apk`
4. 安装到设备:
   ```bash
   adb install app\build\outputs\apk\debug\app-debug.apk
   ```

#### 方法三：Gradle Wrapper

```bash
# Windows
gradlew.bat assembleDebug

# Mac/Linux
./gradlew assembleDebug
```

## 📱 功能说明

- **添加订单**：输入收件人姓名和收货地址
- **标记派送**：点击按钮将订单标记为已派送
- **下拉刷新**：下拉页面刷新数据
- **本地存储**：使用 SharedPreferences 持久化保存数据
- **Material Design 3**：现代化 UI，紫色渐变主题

## 📂 项目结构

```
delivery-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/deliveryrecord/
│   │   │   ├── MainActivity.kt        # 主 Activity
│   │   │   ├── OrderAdapter.kt        # 订单列表适配器
│   │   │   └── OrderRepository.kt     # 数据仓储层
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml  # 主界面布局
│   │   │   │   └── item_order.xml     # 订单项布局
│   │   │   ├── values/
│   │   │   │   ├── colors.xml         # 颜色定义
│   │   │   │   └── themes.xml         # 主题样式
│   │   │   └── drawable/
│   │   │       └── ic_delivery.xml    # 应用图标
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle           # 项目级构建文件
├── settings.gradle        # 项目设置
├── gradlew / gradlew.bat  # Gradle Wrapper
├── build.bat              # Windows 快速构建脚本
└── README.md
```

## 🔧 常见问题

### Q: Gradle 同步失败

- 确保网络连接正常（需要下载依赖）
- 检查是否设置了代理
- 尝试 `File -> Sync Project with Gradle Files`

### Q: 编译报错

- 确保 Java 版本是 17+
- 清理缓存: `./gradlew clean`

### Q: 真机调试

1. 手机开启开发者选项和 USB 调试
2. 电脑安装对应驱动的 adb
3. `adb devices` 确认设备已连接
4. 在 Android Studio 中选择设备并运行

## 📝 技术栈

| 项目 | 版本 |
|------|------|
| 语言 | Kotlin |
| 最小 SDK | 24 (Android 7.0) |
| 目标 SDK | 34 (Android 14) |
| 构建系统 | Gradle 8.2 |
| UI 框架 | Material Design 3 |
| 数据存储 | SharedPreferences |
