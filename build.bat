@echo off
echo ================================
echo  快递配送记录 Android App 构建脚本
echo ================================
echo.

REM 检查 Java
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo [错误] 未检测到 Java，请先安装 JDK 17 或更高版本
    echo.
    echo 推荐安装：
    echo   1. 下载 JDK 17+: https://adoptium.net/
    echo   2. 设置 JAVA_HOME 环境变量指向 JDK 安装目录
    echo   3. 确保 javac 在 PATH 中
    echo.
    pause
    exit /b 1
)

echo [OK] Java 版本检查:
java -version
echo.

REM 检查 Android Studio / SDK
if not defined ANDROID_HOME (
    echo [警告] ANDROID_HOME 环境变量未设置
    echo        如果使用 Android Studio，通常位于:
    echo        C:\Users\你的用户名\AppData\Local\Android\Sdk
    echo.
)

echo [提示] 开始 Gradle 同步与构建...
echo.

REM 执行构建
if exist gradlew.bat (
    call gradlew.bat assembleDebug
) else (
    echo [错误] gradlew.bat 文件不存在
    pause
    exit /b 1
)

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================
    echo  构建成功!
    echo ================================
    echo.
    echo APK 位置:
    dir /s /b app\build\outputs\apk\debug\*.apk
    echo.
    echo 安装到设备:
    echo   adb install app\build\outputs\apk\debug\app-debug.apk
    echo.
) else (
    echo.
    echo [错误] 构建失败，请检查上述错误信息
    echo.
    echo 替代方案:
    echo   1. 在 Android Studio 中打开本项目
    echo   2. 等待 Gradle 同步完成
    echo   3. 点击 Run 按钮即可编译安装
    echo.
)

pause
