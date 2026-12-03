package com.techweb.regexriddle.repository;

import com.techweb.regexriddle.entity.Challenge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ChallengeRepository extends JpaRepository<Challenge, Long>
{
    Challenge findByChallengeId(Long id);
    List<Challenge> findByCreatorUsername(String username);
}
