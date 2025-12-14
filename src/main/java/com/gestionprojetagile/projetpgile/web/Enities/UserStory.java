package com.gestionprojetagile.projetpgile.web.Enities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    // nqssmo description L en tant que , je souhaite pour aue
    private String entanque;
    private String jesouhaite;
    private String afinde;

    private String priority;

    @Column(name = "status")
    private String status;

    @ManyToOne
    @JoinColumn(name = "epic_id")
    private Epic epic;

    @ManyToOne
    @JoinColumn(name = "springbacklog_id")
    private SprintBacklog sprintBacklog;

    @ManyToOne
    @JoinColumn(name = "productbacklog_id")
    private ProductBacklog productBacklog;

    @OneToMany(mappedBy = "userStory", fetch = FetchType.LAZY)
    private Collection<Task> tasks;
}
