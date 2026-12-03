package com.techweb.regexriddle.repository;

import com.techweb.regexriddle.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface PlayerRepository extends JpaRepository<Player, String>
{
    Player findByUsername(String username);
    Player findByUsernameAndGuessesChallengeChallengeId(String username, Long challenge);
    boolean existsByUsername(String username);
}
