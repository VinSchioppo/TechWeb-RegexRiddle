package com.techweb.regexriddle.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "CHALLENGE")
@Data
public class Challenge
{
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long challengeId;

    @Column(name = "REGEX")
    @Basic(optional = false)
    private String regex;

    @Column(name = "EXAMPLE")
    @Basic(optional = false)
    private String example;

    @Column(name = "COUNTEREXAMPLE")
    @Basic(optional = false)
    private String counterExample;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
            mappedBy = "challenge", orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @JsonManagedReference
    private List<ControlString> controlStrings = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
            mappedBy = "challenge", orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @JsonManagedReference
    private List<Guess> guesses = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "CREATOR", referencedColumnName = "username")
    @EqualsAndHashCode.Exclude
    @JsonBackReference
    private Player creator;
}
