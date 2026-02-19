package com.practice.project.taskmanager.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

//@Entity
//@Table(name = "tasks")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class Task {

//    @Id
//    @GeneratedValue (strategy = GenerationType.IDENTITY)
//    private long id;
//
//    @Column(nullable = false, length = 200)
//    private String title;
//
//    @Column(columnDefinition = "TEXT")
//    private String description;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false, length = 20)
//    private TaskStatus status = TaskStatus.PENDING;
//
//    @Enumerated(EnumType.STRING)
//    @Column(length = 20)
//    private TaskPriority priority = TaskPriority.MEDIUM;
//
//    @Column(name = "due_date")
//    private LocalDateTime dueDate;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//
//    @CreationTimestamp
//    @Column(name = "created_at", updatable = false)
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    @Column(name = "updated_at")
//    private LocalDateTime updatedAt;

}
