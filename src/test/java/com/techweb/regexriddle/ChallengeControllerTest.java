package com.techweb.regexriddle;

import com.techweb.regexriddle.service.challenge.ChallengeService;
import com.techweb.regexriddle.service.player.PlayerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class ChallengeControllerTest
{
    @Autowired
    private MockMvc mvc;

    @Autowired
    PlayerService playerService;

    @Autowired
    ChallengeService challengeService;

    private int nRecords = 0;

    @BeforeEach
    void setUp()
    {

        nRecords = 3;
    }

    @Test
    void getAllChallengesTest() throws Exception
    {

    }

    @Test
    void getChallengeByIdTest() throws Exception
    {

    }

    @Test
    void getChallengesByCreatorTest() throws Exception
    {

    }

    @Test
    void getChallengeGuessesTest() throws Exception
    {

    }

    @Test
    void getChallengeControlStringsTest() throws Exception
    {

    }

    @Test
    void checkGuessesChallengeTest() throws Exception
    {

    }

    @Test
    void removeChallengeTest() throws Exception
    {

    }
}
