package com.iwbar.microtask.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name= "Document")
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doc_id")
    Integer docId;

    @Column(name = "owner_username")
    String ownerUsername;

    @Column(name = "uuid_of_doc")
    String uuidOfDoc;
}
