# study-springboot

Spring Boot와 JPA 학습용 실습 모음입니다.
개념 정리는 [study-notes](https://github.com/terimu/study-notes)에 있습니다.

## 학습 강의

| 강의 | 강사 | 실습 폴더 |
|---|---|---|
| 뇌에 새겨지는 Spring Boot 인강 | 백엔드 도사 박매일 | 01, 02 |
| 자바 ORM 표준 JPA 프로그래밍 - 기본편 | 김영한 | 03 |

## 실습 목록

### 백엔드 도사 박매일의 뇌에 새겨지는 Spring Boot 인강

| 폴더 | 설명 | 주요 내용 |
|---|---|---|
| [01-hello-springboot](./01-hello-springboot) | Spring Initializr로 생성한 첫 프로젝트 | Thymeleaf, Spring Data JPA, H2, 회원 목록 조회 |
| [02-rest](./02-rest) | 도서 관리 REST API | CRUD API, Swagger(OpenAPI) 문서화, 이미지 업로드/조회 |

### 김영한의 자바 ORM 표준 JPA 프로그래밍 - 기본편

| 폴더 | 설명 | 주요 내용 |
|---|---|---|
| [03-jpa](./03-jpa) | JPA 기본편 실습 | (진행하면서 추가) |

## 02-rest API 요약

| Method | URL | 설명 |
|---|---|---|
| POST | `/api/books` | 도서 등록 |
| GET | `/api/books` | 도서 목록 조회 |
| GET | `/api/books/{id}` | 도서 단건 조회 |
| PUT | `/api/books/{id}` | 도서 수정 |
| DELETE | `/api/books/{id}` | 도서 삭제 |
| POST | `/api/{book_id}/{type}/upload` | 도서 이미지 업로드 (multipart) |
| GET | `/api/{image_id}/imageSrc` | 이미지 조회 |

## 개발 환경

| 폴더 | 빌드 도구 | 비고 |
|---|---|---|
| 01-hello-springboot | Maven | Java 21 |
| 02-rest | Gradle | Java 21 |
| 03-jpa | Gradle | |
