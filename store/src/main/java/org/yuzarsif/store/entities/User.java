package org.yuzarsif.store.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false,name="id")
    private Long id;
    @Column(nullable=false,name="name")
    private String name;
    @Column(nullable=false,name="email")
    private String email;
    @Column(nullable=false,name="password")
    private String password;


}
