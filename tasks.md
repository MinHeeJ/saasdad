# Tasks: CMS MVP 초기 구축

**Issue Key**: CMS-MVP-001
**Mode**: create (신규 프로젝트 생성)

## Phase 1: 인프라 설정

### T001 - docker-compose.yml 생성
- [ ] PostgreSQL 16 서비스 정의 (cmsdb, cms/cms1234)
- [ ] cms-app 서비스 정의 (8080 포트, docker 프로파일)
- [ ] postgres_data 볼륨 정의
- [ ] depends_on으로 postgres 먼저 기동

### T002 - backend/Dockerfile 생성
- [ ] eclipse-temurin:17-jdk 빌드 스테이지
- [ ] mvnw package -DskipTests 실행
- [ ] eclipse-temurin:17-jre 런타임 스테이지
- [ ] app.jar 실행

---

## Phase 2: 백엔드 - 프로젝트 기반

### T003 - backend/pom.xml 생성
- [ ] Spring Boot 3.x parent
- [ ] spring-boot-starter-web
- [ ] mybatis-spring-boot-starter
- [ ] postgresql driver
- [ ] lombok
- [ ] spring-boot-starter-validation
- [ ] frontend-maven-plugin (React 빌드 → static 포함)

### T004 - application.yml + application-docker.yml 생성
- [ ] application.yml: localhost PostgreSQL 연결, schema/data 초기화 설정
- [ ] application-docker.yml: postgres 호스트명으로 오버라이드
- [ ] 날짜 형식: yyyy-MM-dd HH:mm:ss, 시간대: Asia/Seoul
- [ ] MyBatis mapper 위치 설정

### T005 - schema.sql + data.sql 생성
- [ ] cms_folder 테이블 DDL (folder_code UNIQUE, parent_folder_code, active, sort, 감사 필드, del_flag)
- [ ] cms_article 테이블 DDL (article_code UNIQUE, folder_code, status, published_at, sort, 감사 필드, del_flag)
- [ ] 인덱스 생성
- [ ] data.sql: 샘플 루트 폴더 2개, 하위 폴더 2개, PUBLISHED 게시글 3개, DRAFT 게시글 1개

### T006 - 공통 클래스 생성
- [ ] `Result<T>` 응답 래퍼 (code, message, data + ok/fail 팩토리)
- [ ] `GlobalExceptionHandler` (@RestControllerAdvice)
- [ ] `CmsApplication.java` 메인 클래스
- [ ] `WebConfig.java` SPA 포워딩 (/, /portal/**, /admin/** → index.html)
- [ ] CORS 설정 (개발용 localhost:3000 허용)

---

## Phase 3: 백엔드 - 폴더 기능

### T007 - 폴더 Entity + DTO + VO
- [ ] `Folder.java` Entity (MyBatis-Plus BaseEntity 또는 직접 매핑)
- [ ] `FolderVO.java` (id, folderCode, title, description, parentFolderCode, active, sort, childrenCount, articleCount)
- [ ] `FolderTreeVO.java` (folders: List<FolderVO>, articles: List<ArticleVO>)
- [ ] `FolderCreateDTO.java` (title, description, parentFolderCode)
- [ ] `FolderUpdateDTO.java` (folderCode, title, description, active)

### T008 - FolderMapper.java + FolderMapper.xml
- [ ] selectRootFolders (active=true, parent=-1, del_flag=false, sort ASC)
- [ ] selectByCode (folderCode, del_flag=false)
- [ ] selectChildren (parentFolderCode, del_flag=false)
- [ ] selectChildrenCount (parentFolderCode)
- [ ] selectArticleCount (folderCode, portalMode)
- [ ] insert, update, deleteByCode (del_flag=true)

### T009 - FolderServiceImpl.java
- [ ] getRootFolders(): 루트 폴더 목록 + childrenCount + articleCount
- [ ] getChildren(folderCode, portalMode): 하위 폴더 + 게시글 목록
- [ ] create(dto): UUID folderCode 생성, parentFolderCode 검증, sort 자동 설정
- [ ] update(dto): folderCode 존재 검증 후 수정
- [ ] delete(folderCode): 하위 폴더/게시글 존재 시 예외, 논리 삭제

### T010 - FolderController.java
- [ ] `GET /api/folders/root` → getRootFolders
- [ ] `GET /api/folders/{folderCode}` → getByCode
- [ ] `GET /api/folders/{folderCode}/children` → getChildren (portalMode 파라미터)
- [ ] `POST /api/folders` → create
- [ ] `PUT /api/folders` → update
- [ ] `DELETE /api/folders/{folderCode}` → delete
- [ ] 모든 응답 Result<T> 래핑

---

## Phase 4: 백엔드 - 게시글 기능

### T011 - 게시글 Entity + DTO + VO + Enum
- [ ] `ArticleStatus.java` Enum (DRAFT, PUBLISHED, OFFLINE)
- [ ] `Article.java` Entity
- [ ] `ArticleVO.java` (articleCode, folderCode, folderTitle, title, contentMd, status, publishedAt, createdAt, updatedAt)
- [ ] `ArticleCreateDTO.java` (title, contentMd, folderCode)
- [ ] `ArticleUpdateDTO.java` (articleCode, title, contentMd, folderCode)

### T012 - ArticleMapper.java + ArticleMapper.xml
- [ ] selectByCode (articleCode, del_flag=false)
- [ ] selectByFolderCode (folderCode, portalMode, del_flag=false, sort ASC)
- [ ] selectRecentPublished (limit, del_flag=false, status=PUBLISHED)
- [ ] insert, update, updateStatus, deleteByCode (del_flag=true)
- [ ] countByFolderCode (folderCode, del_flag=false)

### T013 - ArticleServiceImpl.java
- [ ] getDetail(articleCode): 게시글 + folderTitle 보강
- [ ] create(dto): UUID articleCode 생성, folderCode 활성 검증, DRAFT 저장
- [ ] update(dto): PUBLISHED → DRAFT 전환, publishedAt=null
- [ ] publish(articleCode): DRAFT → PUBLISHED, publishedAt=현재시각 (이미 PUBLISHED면 예외)
- [ ] offline(articleCode): PUBLISHED → OFFLINE (DRAFT → OFFLINE 불가)
- [ ] delete(articleCode): 논리 삭제

### T014 - ArticleController.java
- [ ] `GET /api/articles/{articleCode}` → getDetail
- [ ] `POST /api/articles` → create
- [ ] `PUT /api/articles` → update
- [ ] `PUT /api/articles/{articleCode}/publish` → publish
- [ ] `PUT /api/articles/{articleCode}/offline` → offline
- [ ] `DELETE /api/articles/{articleCode}` → delete
- [ ] `GET /api/health` → health check

---

## Phase 5: 프론트엔드 - 프로젝트 기반

### T015 - package.json + vite.config.js
- [ ] react, react-dom, react-router-dom
- [ ] react-markdown (Markdown 렌더링)
- [ ] vite 개발 서버 프록시 (/api → localhost:8080)
- [ ] 빌드 결과 ../backend/src/main/resources/static 으로 출력

### T016 - 공용 레이아웃 + 헤더 + 사이드바
- [ ] `Layout.jsx`: 헤더 + 사이드바 + 콘텐츠 영역 (isAdmin prop으로 구분)
- [ ] `Header.jsx`: 로고 (CMS), 포털/관리자 전환 링크
- [ ] `Sidebar.jsx`: 루트 폴더 목록 → 클릭 시 하위 로드 (지연 로딩), 현재 폴더 하이라이트
- [ ] `api.js`: fetch 기반 공통 요청 + folderApi + articleApi 정의

### T017 - React Router 설정
- [ ] `/` → `/portal` 리다이렉트
- [ ] `/portal` 레이아웃 하위: PortalPage, FolderBrowsePage, ArticleReadPage
- [ ] `/admin` 레이아웃 하위: AdminPage, FolderViewPage, ArticleEditPage, ArticleNewPage

---

## Phase 6: 프론트엔드 - 포털 화면

### T018 - PortalPage.jsx
- [ ] 루트 폴더 목록 카드 형태 표시
- [ ] 최근 발행 게시글 목록 (articleApi 또는 folderApi 활용)
- [ ] 폴더 클릭 → `/portal/folder/:folderCode` 이동

### T019 - FolderBrowsePage.jsx
- [ ] folderCode로 하위 폴더 + 게시글 조회 (portalMode=true)
- [ ] 하위 폴더 목록 표시
- [ ] PUBLISHED 게시글 목록 표시 (제목, 발행일)
- [ ] 게시글 클릭 → `/portal/article/:articleCode` 이동

### T020 - ArticleReadPage.jsx
- [ ] articleCode로 게시글 상세 조회
- [ ] 제목, 발행일, 폴더명 표시
- [ ] react-markdown으로 contentMd 렌더링
- [ ] 뒤로가기 버튼

---

## Phase 7: 프론트엔드 - 관리자 화면

### T021 - AdminPage.jsx
- [ ] 전체 폴더 수, 게시글 수 (상태별) 간단 표시
- [ ] 최근 수정 게시글 목록
- [ ] 빠른 폴더 생성 버튼

### T022 - FolderViewPage.jsx
- [ ] folderCode로 하위 폴더 + 게시글 조회 (portalMode=false)
- [ ] 폴더 생성/수정/삭제 버튼
- [ ] 폴더 생성/수정 모달 (FolderFormModal)
- [ ] 게시글 목록 (상태 배지 포함)
- [ ] 새 게시글 작성 버튼 → `/admin/article/new?folderCode=`

### T023 - ArticleNewPage.jsx + ArticleEditPage.jsx
- [ ] 제목 입력, Markdown 에디터 (textarea), 폴더 선택
- [ ] 저장 (DRAFT), 발행, 오프라인, 삭제 버튼
- [ ] 저장/발행 후 목록으로 이동


---

## Phase 8: UI/CSS 스타일링

### T025 - 전역 CSS 변수 및 레이아웃 기반 설정
- [ ] `frontend/src/styles/global.css` 생성
- [ ] CSS 변수 정의:
  - `--primary: #1a56db` (파란색 주조색)
  - `--primary-dark: #1340a8`
  - `--bg: #f9fafb` (전체 배경, 밝은 회색)
  - `--surface: #ffffff` (카드/패널 배경)
  - `--sidebar-bg: #1e2332` (사이드바 짙은 남색)
  - `--sidebar-text: #c9cdd8`
  - `--sidebar-active: #2563eb`
  - `--border: #e5e7eb`
  - `--text: #111827`
  - `--text-muted: #6b7280`
  - `--status-draft: #f59e0b`
  - `--status-published: #10b981`
  - `--status-offline: #ef4444`
- [ ] 전역 reset + base 스타일 적용 (box-sizing, font-family: Inter/system-ui)

### T026 - 공용 레이아웃 (Header + Sidebar)
- [ ] **Header** (`Header.jsx`):
  - 높이 56px, 흰 배경, 하단 border
  - 왼쪽: CMS 로고 아이콘(파란 원) + "CMS" 텍스트
  - 중앙: "포털" / "관리자" 탭 전환 버튼 (현재 탭 파란색 강조)
  - 오른쪽: 검색 입력창 (placeholder: "검색어를 입력하세요...") + 검색 버튼
- [ ] **Sidebar** (`Sidebar.jsx`):
  - 너비 220px, 짙은 남색 배경(`#1e2332`), 흰색 텍스트
  - 상단 "폴더" 섹션 타이틀
  - 폴더 목록: 폴더 아이콘(노란색) + 폴더명
  - 하위 폴더 들여쓰기(16px), 클릭 시 확장/축소
  - 현재 선택 폴더: 파란색 배경 강조
  - 관리자 사이드바: "대시보드", "폴더 관리", "게시글 관리" 메뉴 아이템
- [ ] **메인 레이아웃**: 사이드바(고정) + 콘텐츠 영역(flex-grow) 2단 구조

### T027 - 포털 화면 스타일
- [ ] **PortalPage** (`/portal`):
  - 상단 히어로 섹션: 파란 그라디언트 배경, "지식과 정보를 쉽게 찾아보세요." 타이틀, 검색창
  - 히어로 오른쪽: CMS 관련 일러스트 아이콘
  - "폴더 목록" 섹션: 카드 그리드(3열), 각 카드에 폴더 아이콘 + 이름 + 게시글 수 + 최근 수정일
  - "최근 게시글" 섹션: 목록형, 제목 + 폴더명 + 날짜
  - "더보기 →" 링크
- [ ] **FolderBrowsePage** (`/portal/folder/:folderCode`):
  - 상단 breadcrumb (홈 > 폴더명 > 하위폴더명)
  - 폴더명 + 설명 헤더
  - 검색창 (폴더 내 검색)
  - 하위 폴더 카드 그리드 (폴더 아이콘 + 이름 + 게시글 수)
  - 게시글 목록 테이블: 제목 / 작성일 / 상태(PUBLISHED 뱃지)
  - 목록/그리드 뷰 전환 버튼
- [ ] **ArticleReadPage** (`/portal/article/:articleCode`):
  - breadcrumb
  - 제목 (h1, 크고 굵게)
  - 발행일 + PUBLISHED 뱃지
  - "← 목록으로" 버튼
  - Markdown 렌더링 영역: 코드블록 하이라이트(어두운 배경), 헤딩 스타일, 목록 스타일

### T028 - 관리자 화면 스타일
- [ ] **AdminPage** (대시보드, `/admin`):
  - 상단 타이틀 "대시보드" + 설명
  - 통계 카드 5개 가로 나열: 전체 폴더 / 전체 게시글 / DRAFT 수 / PUBLISHED 수 / OFFLINE 수
  - 각 카드: 흰 배경, 둥근 모서리, 숫자 크게, 라벨 작게
  - "최근 수정된 게시글" 테이블: 제목 / 폴더 / 상태 뱃지 / 수정일
  - "빠른 작업" 섹션: "+ 새 폴더 만들기" 버튼
- [ ] **FolderViewPage** (폴더 관리, `/admin/folder/:folderCode`):
  - breadcrumb
  - 폴더명 헤더 + "수정" / "삭제" 버튼 (오른쪽 정렬)
  - 검색창
  - "+ 하위 폴더 만들기" 버튼
  - 하위 폴더 카드 그리드 (폴더 아이콘 + 이름 + 게시글 수)
  - 게시글 목록 테이블: 제목 / 폴더 / 상태 뱃지 / 수정일
  - "+ 새 게시글 작성" 파란색 버튼
- [ ] **ArticleEditPage** (게시글 편집, `/admin/article/:articleCode`):
  - 제목 입력 (placeholder: "제목을 입력하세요")
  - 폴더 선택 드롭다운
  - 상태 선택: DRAFT(노란색) / PUBLISHED(초록색) / OFFLINE(빨간색) 버튼 그룹
  - Markdown 툴바: B / I / H / 링크 / 코드 / 인용 / 목록 아이콘 버튼
  - Markdown 텍스트에어리어 (왼쪽) + 미리보기 패널 (오른쪽) 2단 분할
  - 하단 버튼: "취소" / "임시저장(DRAFT)" / "발행(PUBLISHED)" / "오프라인(OFFLINE)" / "삭제"

### T029 - 공용 컴포넌트 스타일
- [ ] **상태 뱃지** (`StatusBadge.jsx`):
  - DRAFT: 노란 배경(`#fef3c7`) + 노란 텍스트(`#d97706`)
  - PUBLISHED: 초록 배경(`#d1fae5`) + 초록 텍스트(`#059669`)
  - OFFLINE: 빨간 배경(`#fee2e2`) + 빨간 텍스트(`#dc2626`)
  - 둥근 모서리(4px), 패딩 2px 8px, 폰트 굵게
- [ ] **폴더 아이콘**: 노란색 폴더 SVG 아이콘 공용 컴포넌트
- [ ] **버튼 스타일**:
  - Primary: 파란 배경(`#1a56db`) + 흰 텍스트
  - Secondary: 흰 배경 + 파란 테두리 + 파란 텍스트
  - Danger: 빨간 배경(`#ef4444`) + 흰 텍스트
- [ ] **카드 컴포넌트**: 흰 배경, `border-radius: 8px`, `box-shadow: 0 1px 3px rgba(0,0,0,0.1)`, 패딩 16px
- [ ] **테이블 스타일**: 헤더 회색 배경, 행 hover 시 연한 파란 배경, border-bottom

---

## Phase 9: 검증

---

## Phase 9: 검증

### T024 - 전체 통합 테스트
- [ ] `docker-compose up` 실행
- [ ] `http://localhost:8080` 접속 → 포털 화면 표시
- [ ] `GET /api/health` → `{ code: 200 }`
- [ ] 관리자에서 폴더 생성 → 게시글 작성 → 발행
- [ ] 포털에서 발행 게시글 확인
- [ ] 게시글 수정 → DRAFT 전환 확인
- [ ] 오프라인 전환 → 포털에서 미노출 확인
- [ ] 폴더 삭제 제한 (하위 존재 시 오류) 확인