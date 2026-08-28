# 🇰🇷 한국 종합소득세 계산기 프로젝트

본 프로젝트는 '에이전트 조직' 협업을 통해 구축된 안드로이드 앱입니다.

## 👥 에이전트 기여도
- **Product-Agent**: 사용자 경험(UX) 설계 및 3단계 입력 위저드 기획.
- **Dev-Agent**: Clean Architecture 기반의 도메인 로직 및 Jetpack Compose UI 구현.
- **Ops-Agent**: GitHub Actions를 통한 CI/CD 파이프라인 및 Release 자동화 설계.
- **QA-Agent**: 국세청 세율 기반의 4가지 핵심 시나리오 검증 및 Unit Test 완료.

## 🛠️ 기술 스택
- Language: Kotlin
- UI: Jetpack Compose
- Architecture: Clean Architecture (Domain/Data/UI)
- CI/CD: GitHub Actions

## 🚀 실행 방법
1. GitHub Repository 생성 후 코드 푸시.
2. GitHub Secrets에 `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` 설정.
3. `main` 브랜치 푸시 시 자동으로 Release APK가 생성됩니다.
