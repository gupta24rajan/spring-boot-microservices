package com.lcom.user.service.entities;

import com.lcom.rating.Entities.Rating;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "micro_users")
public class User {

    @Id
    @Column(name = "ID")
    private String UserId;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Column(name = "ABOUT", nullable = false ,columnDefinition = "TEXT")
    private String about;

    @Transient
    private List<Rating> ratings=new ArrayList<>();
}
