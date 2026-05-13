# MockShot

MockShot은 Android 화면 위에 플로팅 버튼을 띄우고, 사용자가 버튼을 누르면 현재 화면을 캡처한 뒤 상단 상태바와 하단 Android 네비게이션바를 제거하고, 휴대폰 목업 프레임을 자동 합성하여 갤러리에 저장하는 앱입니다.

## 1차 MVP 범위
현재 1차 MVP는 다음 기능이 구현되어 있습니다:
- Android 프로젝트 기본 구조
- 다른 앱 위에 표시 권한 요청 (SYSTEM_ALERT_WINDOW)
- 사용자가 이동 가능한 플로팅 버튼 표시 (Foreground Service 사용)
- GitHub Actions를 통한 APK 자동 빌드

## 로컬 빌드 방법
1. Android Studio에서 이 프로젝트를 엽니다.
2. `Sync Project with Gradle Files`를 실행하여 의존성을 다운로드합니다.
3. 기기를 연결하거나 에뮬레이터를 실행합니다.
4. 상단 메뉴에서 `Run` -> `Run 'app'` (Shift + F10)을 클릭하여 빌드 및 실행합니다.

명령어로 빌드 시:
```bash
./gradlew assembleDebug
```

## APK 생성 방법
명령어로 빌드하면 다음 경로에 APK가 생성됩니다:
`app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions에서 APK 다운로드하는 방법
1. 코드를 GitHub 리포지토리에 푸시합니다.
2. 리포지토리의 `Actions` 탭으로 이동합니다.
3. 가장 최근에 실행된 `Build Android APK` 워크플로우를 클릭합니다.
4. 페이지 하단의 `Artifacts` 섹션에서 `MockShot-debug-apk`를 클릭하여 다운로드합니다.

## 다음 단계 (아직 구현되지 않음)
- MediaProjection 화면 캡처 기능
- 상태바/네비게이션바 크롭
- 폰 목업 자동 합성 기능
- 갤러리(MediaStore)에 최종 이미지 저장 기능
