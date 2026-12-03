package com.techweb.regexriddle.controller;

import com.techweb.regexriddle.dto.player.*;
import com.techweb.regexriddle.service.player.PlayerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

import java.util.List;

@RestController
@RequestMapping(value = "/api/players")
public class PlayerController
{
    private static final Logger logger = LoggerFactory.getLogger(PlayerController.class);

    private final PlayerService playerService;

    @Autowired
    public PlayerController(
            final PlayerService playerService)
    {
        this.playerService = playerService;
    }

    @GetMapping(produces = "application/json")
    public ResponseEntity<List<PlayerInfoDto>> getAllPlayers()
    {
        logger.info("****** Otteniamo tutti i giocatori *******");

        List<PlayerInfoDto> players = playerService.selectAllPlayers();

        logger.info("Numero dei record: {}.", players.size());

        return new ResponseEntity<>(players, HttpStatus.OK);
    }

    @GetMapping(value = "/{username}", produces = "application/json")
    public ResponseEntity<PlayerDto> getPlayer(
            @PathVariable("username") String username)
    {
        logger.info("****** Cerchiamo l'utente {} *******", username);

        PlayerDto player = playerService.selectPlayer(username);

        logger.info("Utente trovato.");

        return new ResponseEntity<>(player, HttpStatus.OK);
    }

    @GetMapping(value = "challenges/{username}", produces = "application/json")
    public ResponseEntity<PlayerChallengesDto> getPlayerChallenges(
            @PathVariable("username") String username)
    {
        logger.info("****** Cerchiamo le challenge dell'utente {} *******", username);

        PlayerChallengesDto player = playerService.selectPlayerChallenges(username);

        logger.info("Challenge trovate.");

        return new ResponseEntity<>(player, HttpStatus.OK);
    }

    @GetMapping(value = "guesses/{username}", produces = "application/json")
    public ResponseEntity<PlayerGuessesDto> getPlayerGuesses(
            @PathVariable("username") String username)
    {
        logger.info("****** Cerchiamo le guess dell'utente {} *******", username);

        PlayerGuessesDto player = playerService.selectPlayerGuesses(username);

        logger.info("Guesses trovate.");

        return new ResponseEntity<>(player, HttpStatus.OK);
    }

    @GetMapping(value = "guesses", params = {"username", "id"}, produces = "application/json")
    public ResponseEntity<PlayerGuessesDto> getPlayerGuessesChallenge(
            @RequestParam("username") String username,
            @RequestParam("id") Long id)
    {
        logger.info("****** Cerchiamo le guess dell'utente {} alla challenge {} *******", username, id);

        PlayerGuessesDto player = playerService.selectPlayerGuessesChallenge(username, id);

        logger.info("Guesses trovate.");

        return new ResponseEntity<>(player, HttpStatus.OK);
    }

    @PostMapping(value = "/challenges/{username}")
    public ResponseEntity<PlayerChallengesDto> postChallenge(
            @PathVariable("username") String username,
            @RequestBody PlayerChallengesDto challenge)
    {
        logger.info("****** Inseriamo una nuova challenge *******");

        playerService.insertChallenge(username, challenge);

        logger.info("Challenge inserita con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.CREATED);
    }

    @PostMapping(value = "/guesses/{username}")
    public ResponseEntity<PlayerGuessesDto> makeGuess(
            @PathVariable("username") String username,
            @RequestBody PlayerGuessesDto guess)
    {
        logger.info("****** Inseriamo una nuova guess *******");

        playerService.insertGuess(username, guess);

        logger.info("Guess inserita con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.CREATED);
    }

    @PutMapping(value = "/password/{username}")
    public ResponseEntity<PlayerUserInfoDto> changePassword(
            @PathVariable("username") String username,
            @RequestBody PlayerUserInfoDto password)
    {
        logger.info("****** Cambiamo la password utente *******");

        playerService.updatePassword(username, password);

        logger.info("Password cambiata con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/{username}")
    public ResponseEntity<PlayerInfoDto> changePlayerInfo(
            @PathVariable("username") String username,
            @RequestBody PlayerInfoDto player)
    {
        logger.info("****** Modifichiamo le informazioni sull'utente *******");

        playerService.updatePlayer(username, player);

        logger.info("Informazioni modificate con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.ACCEPTED);
    }

    @DeleteMapping(value = "/{username}")
    public ResponseEntity<Object> removePlayer(
            @PathVariable("username") String username)
    {
        logger.info("****** Eliminiamo l'utente con username {} ******", username);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode responseNode = mapper.createObjectNode();

        playerService.deletePlayer(username);

        responseNode.put("code", HttpStatus.OK.toString());
        responseNode.put("message", "Eliminazione utente " + username + " eseguita con successo!");

        return new ResponseEntity<>(responseNode, headers, HttpStatus.OK);
    }
}
