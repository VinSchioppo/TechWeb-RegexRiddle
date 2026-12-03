package com.techweb.regexriddle.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.techweb.regexriddle.entity.compositeid.GuessId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@IdClass(GuessId.class)
@Table(name = "GUESS")
@Data
public class Guess
{
    @Id
    @Column(name = "CONTENT")
    private String content;

    @Column(name = "MATCHEDCORRECTSTRINGS")
    private Integer matchedCorrectStrings;

    @Column(name = "MATCHEDINCORRECTSTRINGS")
    private Integer matchedIncorrectStrings;

    @Column(name = "ISCORRECT")
    private Boolean isCorrect;

    @Id
    @ManyToOne
    @JoinColumn(name = "PLAYER", referencedColumnName = "username")
    @EqualsAndHashCode.Exclude
    @JsonBackReference
    private Player player;

    @Id
    @ManyToOne
    @JoinColumn(name = "CHALLENGE", referencedColumnName = "id")
    @EqualsAndHashCode.Exclude
    @JsonBackReference
    private Challenge challenge;
}
