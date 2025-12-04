package com.example.demo.entity; // ✅ 패키지 경로는 프로젝트 구조에 맞게 유지

// ✅ JSON 직렬화 시 무한 순환(순환 참조) 방지
import com.fasterxml.jackson.annotation.JsonIgnore;

// ✅ JPA 관련 import
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity // ✅ JPA 엔티티임을 표시
@Table(name = "users") // ✅ 매핑할 테이블 이름 (users)
public class User {

    @Id // ✅ 기본 키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ AUTO_INCREMENT
    private Long id; // ✅ 사용자 고유 ID

    private String name; // ✅ 사용자 이름

    // ✅ User 1명 : Post 여러 개 (1:N)
    @JsonIgnore // ✅ User -> posts -> user -> posts ... 무한 루프 방지
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Post> posts = new ArrayList<>(); // ✅ 이 유저가 작성한 게시글 목록

    // =========================
    // 🔹 생성자
    // =========================

    public User() {
        // ✅ JPA에서 기본 생성자는 필수 (public 또는 protected)
    }

    public User(Long id, String name) {
        this.id = id;     // ✅ id 필드 초기화
        this.name = name; // ✅ name 필드 초기화
    }

    // =========================
    // 🔹 Getter / Setter
    // =========================

    public Long getId() {       // ✅ id 읽기
        return id;
    }

    public void setId(Long id) { // ✅ id 설정
        this.id = id;
    }

    public String getName() {   // ✅ name 읽기
        return name;
    }

    public void setName(String name) { // ✅ name 설정
        this.name = name;
    }

    public List<Post> getPosts() { // ✅ posts 목록 읽기
        return posts;
    }

    public void setPosts(List<Post> posts) { // ✅ posts 목록 설정
        this.posts = posts;
    }
}
