# Feature Specification: CMS MVP

**Issue Key**: `CMS-MVP-001`
**Issue Type**: 에픽
**Priority**: High

## Request Summary

Spring Boot + React + PostgreSQL 기반 CMS MVP를 신규 구축한다.
`docker-compose up` 한 번으로 전체 시스템이 실행되고 폴더/게시글 CRUD가 즉시 동작해야 한다.

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.x, MyBatis-Plus, PostgreSQL 16
- **Frontend**: React 18, Vite, React Router v6
- **Infrastructure**: Docker, Docker Compose
- **Build**: Maven (백엔드), npm (프론트엔드)

## Architecture

```
Browser
  ├── http://localhost:3000 (React Dev) or http://localhost:8080 (Prod)
  │     ├── /portal         → 포털 영역 (일반 사용자)
  │     └── /admin          → 관리자 영역
  │
  └── http://localhost:8080 (Spring Boot)
        ├── /api/**         → REST API
        └── /uploads/**     → 첨부파일 정적 서빙 (MVP에서는 로컬)
```

## Functional Requirements

### REQ-001: 포털/관리자 영역 분리
- `/` 접속 시 `/portal`로 리다이렉트
- `/portal/**` — 포털 영역 (게시글 읽기 전용)
- `/admin/**` — 관리자 영역 (폴더/게시글 CRUD)
- React SPA이므로 백엔드에서 `/**` → `index.html` 포워딩

### REQ-002: API 응답 표준화
```json
{ "code": 200, "message": "success", "data": {...} }
```
- 성공: code=200
- 실패: 업무 오류 code + message

### REQ-003: 헬스 체크
- `GET /api/health` → `{ code: 200, message: "ok" }`

### REQ-004: 공용 헤더 + 사이드바
- 헤더: 로고, 검색창 (MVP에서는 기본만)
- 사이드바: 폴더 트리 (루트 폴더 → 클릭 시 하위 로드)
- 포털/관리자 공통 레이아웃

### REQ-008~REQ-013: 폴더 CRUD
- 루트 폴더 조회: `GET /api/folders/root`
- 하위 폴더+게시글 조회: `GET /api/folders/{folderCode}/children`
- 폴더 생성: `POST /api/folders`
- 폴더 수정: `PUT /api/folders`
- 폴더 삭제: `DELETE /api/folders/{folderCode}` (하위 존재 시 거부)

### REQ-016~REQ-025: 게시글 CRUD
- 게시글 생성: `POST /api/articles` (DRAFT)
- 게시글 상세: `GET /api/articles/{articleCode}`
- 게시글 수정: `PUT /api/articles` (PUBLISHED → DRAFT 전환)
- 게시글 발행: `PUT /api/articles/{articleCode}/publish`
- 게시글 오프라인: `PUT /api/articles/{articleCode}/offline`
- 게시글 삭제: `DELETE /api/articles/{articleCode}`
- 포털에서는 PUBLISHED 게시글만 노출

### REQ-028: Markdown 렌더링
- 포털 읽기 화면에서 Markdown → HTML 렌더링
- react-markdown 또는 marked 사용

### REQ-035: 논리 삭제 + 감사 필드
- del_flag, created_by, created_at, updated_by, updated_at
- 삭제 시 del_flag=true

### REQ-036: Docker 기반 실행
- `docker-compose up` 으로 PostgreSQL + 앱 실행
- 앱은 8080 포트

## Data Model

### cms_folder
```sql
CREATE TABLE cms_folder (
  id BIGSERIAL PRIMARY KEY,
  folder_code VARCHAR(36) NOT NULL UNIQUE,
  title VARCHAR(200) NOT NULL,
  description TEXT,
  parent_folder_code VARCHAR(36) NOT NULL DEFAULT '-1',
  active BOOLEAN NOT NULL DEFAULT true,
  sort INTEGER NOT NULL DEFAULT 0,
  created_by VARCHAR(100) DEFAULT 'system',
  created_at TIMESTAMP DEFAULT NOW(),
  updated_by VARCHAR(100) DEFAULT 'system',
  updated_at TIMESTAMP DEFAULT NOW(),
  del_flag BOOLEAN NOT NULL DEFAULT false
);
```

### cms_article
```sql
CREATE TABLE cms_article (
  id BIGSERIAL PRIMARY KEY,
  article_code VARCHAR(36) NOT NULL UNIQUE,
  folder_code VARCHAR(36) NOT NULL,
  title VARCHAR(500) NOT NULL,
  content_md TEXT,
  status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
  published_at TIMESTAMP,
  sort INTEGER NOT NULL DEFAULT 0,
  created_by VARCHAR(100) DEFAULT 'system',
  created_at TIMESTAMP DEFAULT NOW(),
  updated_by VARCHAR(100) DEFAULT 'system',
  updated_at TIMESTAMP DEFAULT NOW(),
  del_flag BOOLEAN NOT NULL DEFAULT false
);
```

## Screens

| URL | 대상 | 목적 |
|---|---|---|
| `/portal` | 사용자 | 루트 폴더 목록 + 최근 게시글 |
| `/portal/folder/:folderCode` | 사용자 | 폴더별 게시글 목록 |
| `/portal/article/:articleCode` | 사용자 | 게시글 읽기 (Markdown 렌더링) |
| `/admin` | 관리자 | 관리자 홈 (폴더/게시글 현황) |
| `/admin/folder/:folderCode` | 관리자 | 폴더별 콘텐츠 관리 |
| `/admin/article/new` | 관리자 | 게시글 작성 |
| `/admin/article/:articleCode` | 관리자 | 게시글 수정/발행/삭제 |

## Success Criteria

- `docker-compose up` 후 `http://localhost:8080` 접속 시 포털 화면 표시
- 관리자에서 폴더 생성 → 게시글 작성 → 발행 → 포털에서 확인 가능
- 모든 API가 `{ code, message, data }` 형식으로 응답
- 포털에서 PUBLISHED 게시글만 노출
