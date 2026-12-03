package com.techweb.regexriddle;

import com.nimbusds.jose.shaded.gson.JsonArray;
import com.nimbusds.jose.shaded.gson.JsonObject;
import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.dto.guess.GuessPlayerDto;
import com.techweb.regexriddle.dto.player.PlayerChallengesDto;
import com.techweb.regexriddle.dto.player.PlayerGuessesDto;
import com.techweb.regexriddle.dto.player.PlayerInfoDto;
import com.techweb.regexriddle.dto.player.PlayerUserInfoDto;
import com.techweb.regexriddle.service.player.PlayerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class PlayerControllerTest
{
    @Autowired
    private MockMvc mvc;

    @Autowired
    PlayerService playerService;

    private int nRecords = 0;

    @BeforeEach
    void setUp()
    {
        playerService.insertPlayer(new PlayerUserInfoDto("Gino", "gino123"));
        playerService.insertPlayer(new PlayerUserInfoDto("Mario", "mario123"));

        playerService.updatePlayer("Gino", new PlayerInfoDto(null, "gino", null));

        ChallengeControlStringsDto challenge = new ChallengeControlStringsDto();
        challenge.setRegex("test");
        challenge.setExample("test");
        challenge.setCounterExample("notTest");

        List<ChallengeControlStringsDto> challenges = new ArrayList<>();
        challenges.add(challenge);

        playerService.insertChallenge("Gino", new PlayerChallengesDto(challenges));

        GuessPlayerDto guess = new GuessPlayerDto();
        guess.setContent("test");
        guess.setChallenge(new ChallengeInfoDto(1L, null, null));

        List<GuessPlayerDto> guesses = new ArrayList<>();
        guesses.add(guess);

        playerService.insertGuess("Mario", new PlayerGuessesDto(guesses));

        nRecords = 2;
    }

    @Test
    void getAllPlayersTest() throws Exception
    {
        mvc.perform(get("/api/players")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(nRecords)))
                .andDo(print());
    }

    @Test
    void getPlayerTest() throws Exception
    {
        mvc.perform(get("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.*", hasSize(4)))
                .andExpect(jsonPath("$.displayName").value("gino"))
                .andDo(print());

        mvc.perform(get("/api/players/")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());
    }

    @Test
    void getPlayerChallengesTest() throws Exception
    {
        mvc.perform(get("/api/players/challenges/Mario")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.challenges", hasSize(0)))
                .andDo(print());

        mvc.perform(get("/api/players/challenges/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.challenges", hasSize(1)))
                .andExpect(jsonPath("$.challenges[0].id").value(1))
                .andExpect(jsonPath("$.challenges[0].regex").value("test"))
                .andExpect(jsonPath("$.challenges[0].creator").value("Gino"))
                .andDo(print());

        mvc.perform(get("/api/players/challenges/")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());
    }

    @Test
    void getPlayerGuessesTest() throws Exception
    {
        mvc.perform(get("/api/players/guesses/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.guesses", hasSize(0)))
                .andDo(print());

        mvc.perform(get("/api/players/guesses/Mario")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.guesses", hasSize(1)))
                .andExpect(jsonPath("$.guesses[0].content").value("test"))
                .andExpect(jsonPath("$.guesses[0].challenge.id").value(1))
                .andExpect(jsonPath("$.guesses[0].challenge.regex").value("test"))
                .andExpect(jsonPath("$.guesses[0].challenge.creator").value("Gino"))
                .andDo(print());

        mvc.perform(get("/api/players/guesses/")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());
    }

    @Test
    void getPlayerGuessesChallengeTest() throws Exception
    {
        mvc.perform(get("/api/players/guesses?username=Gino&id=1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.guesses", hasSize(0)))
                .andDo(print());

        mvc.perform(get("/api/players/guesses?username=Mario&id=1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.guesses", hasSize(1)))
                .andExpect(jsonPath("$.guesses[0].regex").value("test"))
                .andExpect(jsonPath("$.guesses[0].challenge.id").value(1))
                .andExpect(jsonPath("$.guesses[0].challenge.regex").value("test"))
                .andExpect(jsonPath("$.guesses[0].challenge.creator").value("Gino"))
                .andDo(print());

        mvc.perform(get("/api/players/guesses?username= &id=1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());
    }

    @Test
    void postChallengeTest() throws Exception
    {
        JsonObject challenge = new JsonObject();
        challenge.addProperty("regex", "test2");
        challenge.addProperty("example", "test2");
        challenge.addProperty("counterExample", "notTest2");

        JsonArray challenges = new JsonArray();
        challenges.add(challenge);

        JsonObject player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andDo(print());

        mvc.perform(get("/api/players/challenges/Mario")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.challenges", hasSize(1)))
                .andExpect(jsonPath("$.challenges[0].id").value(2))
                .andExpect(jsonPath("$.challenges[0].regex").value("test2"))
                .andExpect(jsonPath("$.challenges[0].creator").value("Mario"))
                .andDo(print());

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test3");
        challenge.addProperty("example", "test3");
        challenge.addProperty("counterExample", "notTest3");

        challenges = new JsonArray();
        challenges.add(challenge);
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(get("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andDo(print());

        mvc.perform(post("/api/players/challenges/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test3");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("example", "test3");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("counterExample", "notTest3");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        player = new JsonObject();

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "*");
        challenge.addProperty("example", "test4");
        challenge.addProperty("counterExample", "notTest4");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(get("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test4");
        challenge.addProperty("example", "notTest4");
        challenge.addProperty("counterExample", "notTest4");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(get("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test4");
        challenge.addProperty("example", "test4");
        challenge.addProperty("counterExample", "test4");

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(get("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test5");
        challenge.addProperty("example", "test5");
        challenge.addProperty("counterExample", "notTest5");

        JsonObject correctString = new JsonObject();
        correctString.addProperty("content", "test5");

        JsonObject incorrectString = new JsonObject();
        incorrectString.addProperty("content", "notTest5");

        JsonArray correctStrings = new JsonArray();
        correctStrings.add(correctString);

        JsonArray incorrectStrings = new JsonArray();
        incorrectStrings.add(incorrectString);

        challenge.add("correctStrings", correctStrings);
        challenge.add("incorrectStrings", incorrectStrings);

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test5");
        challenge.addProperty("example", "test5");
        challenge.addProperty("counterExample", "notTest5");

        correctString = new JsonObject();
        correctString.addProperty("content", "notTest5");

        incorrectString = new JsonObject();
        incorrectString.addProperty("content", "notTest5");

        correctStrings = new JsonArray();
        correctStrings.add(correctString);

        incorrectStrings = new JsonArray();
        incorrectStrings.add(incorrectString);

        challenge.add("correctStrings", correctStrings);
        challenge.add("incorrectStrings", incorrectStrings);

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test5");
        challenge.addProperty("example", "test5");
        challenge.addProperty("counterExample", "notTest5");

        correctString = new JsonObject();
        correctString.addProperty("content", "test5");

        incorrectString = new JsonObject();
        incorrectString.addProperty("content", "test5");

        correctStrings = new JsonArray();
        correctStrings.add(correctString);

        incorrectStrings = new JsonArray();
        incorrectStrings.add(incorrectString);

        challenge.add("correctStrings", correctStrings);
        challenge.add("incorrectStrings", incorrectStrings);

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());

        challenge = new JsonObject();
        challenge.addProperty("regex", "test5+");
        challenge.addProperty("example", "test5");
        challenge.addProperty("counterExample", "notTest5");

        correctString = new JsonObject();
        correctString.addProperty("content", "test5");
        correctString.addProperty("content", "test55");
        correctString.addProperty("content", "test555");
        correctString.addProperty("content", "test5555");
        correctString.addProperty("content", "test55555");
        correctString.addProperty("content", "test555555");

        correctStrings = new JsonArray();
        correctStrings.add(correctString);

        challenge.add("correctStrings", correctStrings);

        challenges = new JsonArray();
        challenges.add(challenge);

        player = new JsonObject();
        player.add("challenges", challenges);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());
    }

    @Test
    void makeGuessTest() throws Exception
    {
        JsonObject guess = new JsonObject();
        guess.addProperty("content", "test2");

        JsonObject challenge = new JsonObject();
        challenge.addProperty("id", 1);
        guess.add("challenge", challenge);

        JsonArray guesses = new JsonArray();
        guesses.add(guess);

        JsonObject player = new JsonObject();
        player.add("guesses", guesses);

        mvc.perform(post("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andDo(print());

        mvc.perform(get("/api/players/guesses/Mario")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.guesses", hasSize(2)))
                .andExpect(jsonPath("$.guesses[1].content").value("test2"))
                .andExpect(jsonPath("$.guesses[1].challenge.id").value(1))
                .andDo(print());

        mvc.perform(post("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andDo(print());

        guess = new JsonObject();
        guess.addProperty("content", "test3");

        challenge = new JsonObject();
        challenge.addProperty("id", 1);
        guess.add("challenge", challenge);

        guesses = new JsonArray();
        guesses.add(guess);
        guesses.add(guess);

        player = new JsonObject();
        player.add("guesses", guesses);

        mvc.perform(get("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andDo(print());

        mvc.perform(post("/api/players/guesses/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());

        guess = new JsonObject();
        guess.addProperty("content", "test4");

        guesses = new JsonArray();
        guesses.add(guess);

        player = new JsonObject();
        player.add("guesses", guesses);

        mvc.perform(post("/api/players/challenges/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        guess = new JsonObject();
        challenge = new JsonObject();
        challenge.addProperty("id", 1);
        guess.add("challenge", challenge);

        guesses = new JsonArray();
        guesses.add(guess);

        player = new JsonObject();
        player.add("guesses", guesses);

        mvc.perform(post("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        player = new JsonObject();

        mvc.perform(post("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        guess = new JsonObject();
        guess.addProperty("content", "*");

        challenge = new JsonObject();
        challenge.addProperty("id", 1);
        guess.add("challenge", challenge);

        guesses = new JsonArray();
        guesses.add(guess);

        player = new JsonObject();
        player.add("guesses", guesses);

        mvc.perform(get("/api/players/guesses/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotAcceptable())
                .andDo(print());
    }

    @Test
    void changePasswordTest() throws Exception
    {
        JsonObject player = new JsonObject();
        player.addProperty("password", "Mario456");

        mvc.perform(put("/api/players/password/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isAccepted())
                .andDo(print());

        mvc.perform(put("/api/players/password/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());

        player = new JsonObject();
        player.addProperty("username", "Mario");

        mvc.perform(put("/api/players/password/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());

        player = new JsonObject();

        mvc.perform(put("/api/players/password/Mario")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());
    }

    @Test
    void changePlayerInfoTest() throws Exception
    {
        JsonObject player = new JsonObject();
        player.addProperty("displayName", "gino2");

        mvc.perform(get("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.*", hasSize(4)))
                .andExpect(jsonPath("$.displayName").value("gino"))
                .andDo(print());

        mvc.perform(put("/api/players/Gino")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isAccepted())
                .andDo(print());

        mvc.perform(get("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.*", hasSize(4)))
                .andExpect(jsonPath("$.displayName").value("gino2"))
                .andDo(print());

        player = new JsonObject();
        player.addProperty("icon", "FFFFFFFF");

        mvc.perform(put("/api/players/Gino")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isAccepted())
                .andDo(print());

        mvc.perform(get("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.*", hasSize(4)))
                .andExpect(jsonPath("$.displayName").value("gino2"))
                .andExpect(jsonPath("$.icon").value("FFFFFFFF"))
                .andDo(print());

        mvc.perform(put("/api/players/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());

        player = new JsonObject();

        mvc.perform(put("/api/players/Gino")
                .contentType(MediaType.APPLICATION_JSON)
                .content(player.toString())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andDo(print());
    }

    @Test
    void removePlayerTest() throws Exception
    {
        mvc.perform(get("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.*", hasSize(4)))
                .andExpect(jsonPath("$.displayName").value("gino"))
                .andDo(print());

        mvc.perform(delete("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andDo(print());

        mvc.perform(delete("/api/players/Gino")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());

        mvc.perform(delete("/api/players/")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(print());
    }
}
