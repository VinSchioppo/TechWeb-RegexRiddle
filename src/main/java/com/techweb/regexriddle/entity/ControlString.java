package com.techweb.regexriddle.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.techweb.regexriddle.entity.compositeid.ControlStringId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@IdClass(ControlStringId.class)
@Table(name = "CONTROLSTRING")
@Data
public class ControlString
{
    @Id
    @Column(name = "CONTENT")
    private String content;

    @Id
    @Column(name = "TYPE")
    private Boolean type;

    @Id
    @ManyToOne
    @JoinColumn(name = "CHALLENGE", referencedColumnName = "id")
    @EqualsAndHashCode.Exclude
    @JsonBackReference
    private Challenge challenge;
}
