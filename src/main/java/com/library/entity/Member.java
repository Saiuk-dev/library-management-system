package com.library.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "members")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String membershipNumber;
    private String address;
    private String phone;
}