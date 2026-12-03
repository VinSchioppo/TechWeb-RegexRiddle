package com.techweb.regexriddle.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PLAYER")
@Data
public class Player
{
    @Id
    @Column(name = "USERNAME")
    private String username;

    @Column(name = "PASSWORD")
    @Basic(optional = false)
    private String password;

    @Column(name = "DISPLAYNAME")
    private String displayName;

    @Column(name = "ICON")
    private byte[] icon;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
            mappedBy = "creator", orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @JsonManagedReference
    private List<Challenge> challenges = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
            mappedBy = "player", orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @JsonManagedReference
    private List<Guess> guesses = new ArrayList<>();
}
