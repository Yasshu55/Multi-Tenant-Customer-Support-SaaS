package com.yashwanth.customer_support_saas.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
public class Organisation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = false)
    private User admin;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "organisation")
    private List<Membership> memberships;
}
