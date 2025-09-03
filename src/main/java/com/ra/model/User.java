package com.ra.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "user")


public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
            @Column(name = "user_id")
   private Long id;
    @Column(name = "userName",columnDefinition = "varchar(100)",nullable = false)
    private String  userName;
    @Column(name = "passWord",nullable = false)
    private String  passWord;
    @Column(name = "email",nullable = false,unique = true)
    private String  email;
    @Column(name = "avatar")
    private String  avatarUrl;

}
