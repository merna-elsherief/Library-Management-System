package com.library.librarymanagementsystem.entity;

import com.library.librarymanagementsystem.entity.base.SoftDeleteEntity;
import com.library.librarymanagementsystem.entity.enums.BookCopyStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "book_copy")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookCopy extends SoftDeleteEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true, length = 100)
    private String barcode;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookCopyStatus status;


    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

}