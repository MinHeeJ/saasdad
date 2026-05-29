# CMS MVP Implementation Plan

**Goal**: Spring Boot + React + PostgreSQL CMS MVP 신규 구축. `docker-compose up` 으로 즉시 실행 가능.

## Project Structure

```
cms-project/
├── docker-compose.yml
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/cms/
│       │   ├── CmsApplication.java
│       │   ├── common/
│       │   │   ├── Result.java
│       │   │   └── GlobalExceptionHandler.java
│       │   ├── folder/
│       │   │   ├── FolderController.java
│       │   │   ├── FolderService.java
│       │   │   ├── FolderServiceImpl.java
│       │   │   ├── FolderMapper.java
│       │   │   ├── Folder.java (Entity)
│       │   │   ├── FolderVO.java
│       │   │   ├── FolderTreeVO.java
│       │   │   ├── FolderCreateDTO.java
│       │   │   └── FolderUpdateDTO.java
│       │   ├── article/
│       │   │   ├── ArticleController.java
│       │   │   ├── ArticleService.java
│       │   │   ├── ArticleServiceImpl.java
│       │   │   ├── ArticleMapper.java
│       │   │   ├── Article.java (Entity)
│       │   │   ├── ArticleVO.java
│       │   │   ├── ArticleStatus.java (Enum)
│       │   │   ├── ArticleCreateDTO.java
│       │   │   └── ArticleUpdateDTO.java
│       │   └── config/
│       │       └── WebConfig.java (SPA 포워딩)
│       └── resources/
│           ├── application.yml
│           ├── application-docker.yml
│           ├── schema.sql
│           └── data.sql
└── frontend/
    ├── package.json
    ├── vite.config.js
    ├── index.html
    └── src/
        ├── main.jsx
        ├── App.jsx
        ├── api.js
        ├── components/
        │   ├── Layout.jsx (공용 레이아웃)
        │   ├── Header.jsx
        │   └── Sidebar.jsx (폴더 트리)
        └── pages/
            ├── portal/
            │   ├── PortalPage.jsx
            │   ├── FolderBrowsePage.jsx
            │   └── ArticleReadPage.jsx
            └── admin/
                ├── AdminPage.jsx
                ├── FolderViewPage.jsx
                ├── ArticleEditPage.jsx
                └── ArticleNewPage.jsx
```

## Backend Implementation

### 1. pom.xml 의존성
```xml
- spring-boot-starter-web
- spring-boot-starter-jdbc (MyBatis-Plus 대신 순수 MyBatis 또는 JdbcTemplate 사용 가능)
- mybatis-spring-boot-starter
- postgresql
- lombok
- spring-boot-starter-validation
```

### 2. application.yml
```yaml
server:
  port: 8080
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/cmsdb
    username: cms
    password: cms1234
  sql:
    init:
      mode: always
      schema-locations: classpath:schema.sql
      data-locations: classpath:data.sql
```

### 3. application-docker.yml
```yaml
spring:
  datasource:
    url: jdbc:postgresql://postgres:5432/cmsdb
```

### 4. Result<T> 공통 응답
```java
public class Result<T> {
  private int code;
  private String message;
  private T data;
  public static <T> Result<T> ok(T data) { ... }
  public static <T> Result<T> fail(int code, String message) { ... }
}
```

### 5. 폴더 코드 생성
- UUID로 folder_code 자동 생성
- parent_folder_code = "-1" → 루트 폴더

### 6. 게시글 상태 전환
```
DRAFT → PUBLISHED (publish API)
PUBLISHED → OFFLINE (offline API)
PUBLISHED → DRAFT (수정 시 자동)
DRAFT → OFFLINE 불가
```

### 7. SPA 포워딩
```java
// /api/**, /uploads/** 제외하고 모두 index.html로 포워딩
@Controller
public class SpaController {
  @RequestMapping(value = {"/", "/portal/**", "/admin/**"})
  public String forward() { return "forward:/index.html"; }
}
```

## Frontend Implementation

### 1. React Router 구조
```jsx
<Routes>
  <Route path="/" element={<Navigate to="/portal" />} />
  <Route path="/portal" element={<Layout />}>
    <Route index element={<PortalPage />} />
    <Route path="folder/:folderCode" element={<FolderBrowsePage />} />
    <Route path="article/:articleCode" element={<ArticleReadPage />} />
  </Route>
  <Route path="/admin" element={<Layout isAdmin />}>
    <Route index element={<AdminPage />} />
    <Route path="folder/:folderCode" element={<FolderViewPage />} />
    <Route path="article/new" element={<ArticleNewPage />} />
    <Route path="article/:articleCode" element={<ArticleEditPage />} />
  </Route>
</Routes>
```

### 2. API 클라이언트 (api.js)
```js
const BASE = '/api';
// 공통 fetch 래퍼 — Result<T> 응답 처리
async function request(method, path, body) { ... }

export const folderApi = {
  getRoot: () => request('GET', '/folders/root'),
  getChildren: (code) => request('GET', `/folders/${code}/children`),
  create: (dto) => request('POST', '/folders', dto),
  update: (dto) => request('PUT', '/folders', dto),
  delete: (code) => request('DELETE', `/folders/${code}`),
};

export const articleApi = {
  get: (code) => request('GET', `/articles/${code}`),
  create: (dto) => request('POST', '/articles', dto),
  update: (dto) => request('PUT', '/articles', dto),
  publish: (code) => request('PUT', `/articles/${code}/publish`),
  offline: (code) => request('PUT', `/articles/${code}/offline`),
  delete: (code) => request('DELETE', `/articles/${code}`),
};
```

### 3. Sidebar 폴더 트리
- 루트 폴더 목록 로드
- 폴더 클릭 시 하위 폴더/게시글 로드 (지연 로딩)
- 현재 선택 폴더 하이라이트

### 4. Markdown 에디터/렌더러
- 에디터: `textarea` 기반 (MVP는 단순하게)
- 렌더러: `react-markdown` 사용

## Docker Setup

### docker-compose.yml
```yaml
version: '3.8'
services:
  postgres:
    image: postgres:16
    environment:
      POSTGRES_DB: cmsdb
      POSTGRES_USER: cms
      POSTGRES_PASSWORD: cms1234
    volumes:
      - postgres_data:/var/lib/postgresql/data
    ports:
      - "5432:5432"

  cms-app:
    build: ./backend
    ports:
      - "8080:8080"
    environment:
      SPRING_PROFILES_ACTIVE: docker
    depends_on:
      - postgres

volumes:
  postgres_data:
```

### backend/Dockerfile
```dockerfile
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## Validation Plan

1. `docker-compose up` → 8080 포트 접속
2. `/portal` 화면 표시 확인
3. `/admin` → 폴더 생성 → 게시글 작성 → 발행
4. `/portal` → 발행된 게시글 확인
5. `GET /api/health` → `{ code: 200 }` 확인
