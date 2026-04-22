# AI UI Automation MVP

`ai_automation_project.md`를 바탕으로 만든 실행 가능한 MVP입니다.

## 목표

- 자연어 기반 퍼블리싱 요구사항을 입력받습니다.
- Spring Boot로 Agent 스타일의 응답 파이프라인을 구성합니다.
- React 화면에서 생성 코드와 단계별 처리 흐름을 함께 보여줍니다.
- OpenAI API 키가 없어도 mock 응답으로 전체 흐름을 데모할 수 있습니다.

## 구조

```text
frontend/      React + Vite 입력/결과 화면
backend-java/  Spring Boot API 및 Agent 파이프라인
```

## 사용 모델

- 기본 모델: `gpt-5-codex`
- 환경변수 `OPENAI_MODEL`로 다른 OpenAI 모델로 변경할 수 있습니다.
- `OPENAI_API_KEY`가 없으면 실제 AI 호출 대신 mock 결과를 반환합니다.

## 실행 방법

### 1. 자바 백엔드

```powershell
cd backend-java
set OPENAI_API_KEY=발급받은_API_키
set OPENAI_MODEL=gpt-5-codex
.\gradlew.bat bootRun
```

`OPENAI_API_KEY`를 설정하지 않아도 mock 데이터로 기본 동작을 확인할 수 있습니다.

백엔드가 정상 실행되면 아래 주소가 응답합니다.

```text
http://localhost:8000/health
```

### 2. 프론트엔드

```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```

PowerShell에서는 `npm` 대신 `npm.cmd`를 쓰는 것이 안전합니다.

선택 가능한 프론트 환경변수:

```powershell
set VITE_API_BASE_URL=http://localhost:8000
```

## API 예시

`POST /generate`

```json
{
  "prompt": "이미지, 제목, 가격이 포함된 상품 카드 리스트를 만들어줘.",
  "styling": "tailwind",
  "framework": "react"
}
```

응답 예시:

```json
{
  "summary": "요약 문구",
  "steps": [
    { "name": "요구사항 분석", "output": "..." }
  ],
  "component_name": "ProductCardList",
  "code": "const items = [];",
  "files": [
    { "filename": "ProductCardList.jsx", "content": "...", "language": "jsx" }
  ]
}
```

## 현재 기능

- 5단계 Agent 흐름 기반 코드 생성
- React 입력/결과 대시보드
- API 키가 없을 때 mock 응답 fallback
- 파일 단위 결과 미리보기 및 다운로드
- 최근 생성 내역 저장
- LLM 파싱 실패 또는 API 실패 시 안전한 fallback
- Gradle Wrapper 기반 Spring Boot 백엔드
- Tailwind 정식 설치 기반 Vite 프론트엔드

## API 키 준비

이 프로젝트에서 실제 AI를 사용하려면 OpenAI API 키가 필요합니다.

1. OpenAI 플랫폼에서 API 키를 발급받습니다.
2. 백엔드 실행 전에 `OPENAI_API_KEY` 환경변수로 설정합니다.
3. 필요하면 `OPENAI_MODEL`도 같이 설정합니다.

예시:

```powershell
set OPENAI_API_KEY=sk-...
set OPENAI_MODEL=gpt-5-codex
```

## 다음 확장 아이디어

1. LLM JSON 응답이 깨질 때 재시도 및 검증 로직 강화
2. Tailwind/CSS 외에 semantic HTML 모드 추가
3. 프롬프트 템플릿과 생성 히스토리 확장
4. 반복 패턴 감지를 별도 Agent 단계로 분리
