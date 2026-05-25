package com.example.spring_security_application.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="userlist")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserList {

    @Id
    private Integer id;
    @Column(name="user_name")
    private String username;
    @Column(name="user_password")
    private String userpassword;

}
