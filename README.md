# Spring CRUD API (MySQL)

간단한 사용자(User) 정보를 관리하는 Spring Boot CRUD API입니다.  
Java 백엔드 및 Spring 학습을 위해 직접 구현한 프로젝트입니다.

## 기술 스택

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Gradle
- MySQL
- Lombok

## 기능

- `POST /users` : 사용자 생성
- `GET /users` : 전체 사용자 조회
- `GET /users/{id}` : 단일 사용자 조회
- `PUT /users/{id}` : 사용자 수정
- `DELETE /users/{id}` : 사용자 삭제

## 주요 구조

- `controller` : HTTP 요청/응답 처리
- `service` : 비즈니스 로직
- `repository` : JPA Repository, DB 접근
- `dto` : 요청/응답 DTO
- `entity` : User 엔티티
- `exception` : 예외 및 글로벌 예외 처리

## 실행 방법

1. 레포 클론
   ```bash
   git clone https://github.com/chanhongkwak/spring-crud-mysql.git
   cd spring-crud-mysql
