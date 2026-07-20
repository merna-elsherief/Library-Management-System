package com.library.librarymanagementsystem.entity;

import com.library.librarymanagementsystem.entity.base.BaseEntity;
import com.library.librarymanagementsystem.entity.enums.BorrowStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "borrow_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowRecord extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_copy_id", nullable = false)
    private BookCopy bookCopy;


    @Column(nullable = false)
    private LocalDateTime borrowDate;


    @Column(nullable = false)
    private LocalDateTime dueDate;


    private LocalDateTime returnDate;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BorrowStatus status;

}