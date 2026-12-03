package com.techweb.regexriddle.controller;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeDto;
import com.techweb.regexriddle.dto.challenge.ChallengeGuessesDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.service.challenge.ChallengeService;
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
@RequestMapping(value = "/api/challenges")
public class ChallengeController
{
    private static final Logger logger = LoggerFactory.getLogger(ChallengeController.class);

    private final ChallengeService challengeService;

    @Autowired
    public ChallengeController(
            final ChallengeService challengeService)
    {
        this.challengeService = challengeService;
    }

    @GetMapping(produces = "application/json")
    public ResponseEntity<List<ChallengeInfoDto>> getAllChallenges()
    {
        logger.info("****** Otteniamo tutti i giocatori *******");

        List<ChallengeInfoDto> challenges = challengeService.selectAllChallenges();

        logger.info("Numero dei record: {}.", challenges.size());

        return new ResponseEntity<>(challenges, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ChallengeDto> getChallengeById(
            @PathVariable("id") Long id)
    {
        logger.info("****** Cerchiamo la challenge con id {} *******", id);

        ChallengeDto challenge = challengeService.selectChallenge(id);

        logger.info("Challenge trovata.");

        return new ResponseEntity<>(challenge, HttpStatus.OK);
    }

    @GetMapping(params = "creator", produces = "application/json")
    public ResponseEntity<List<ChallengeInfoDto>> getChallengesByCreator(
            @RequestParam("creator") String creator)
    {
        logger.info("****** Cerchiamo le challenges create dall'utente {} *******", creator);

        List<ChallengeInfoDto> challenges = challengeService.selectChallengesByCreator(creator);

        logger.info("Challenge trovata.");

        return new ResponseEntity<>(challenges, HttpStatus.OK);
    }

    @GetMapping(value = "/guesses/{id}", produces = "application/json")
    public ResponseEntity<ChallengeGuessesDto> getChallengeGuesses(
            @PathVariable("id") Long id)
    {
        logger.info("****** Cerchiamo le guess della challenge con id {} *******", id);

        ChallengeGuessesDto challenge = challengeService.selectChallengeGuesses(id);

        logger.info("Guesses trovate.");

        return new ResponseEntity<>(challenge, HttpStatus.OK);
    }

    @GetMapping(value = "/strings/{id}", produces = "application/json")
    public ResponseEntity<ChallengeControlStringsDto> getChallengeControlStrings(
            @PathVariable("id") Long id)
    {
        logger.info("****** Cerchiamo le control strings della challenge con id {} *******", id);

        ChallengeControlStringsDto challenge = challengeService.selectChallengeControlStrings(id);

        logger.info("Control strings trovate.");

        return new ResponseEntity<>(challenge, HttpStatus.OK);
    }

    @PutMapping(value = "guesses/{id}")
    public ResponseEntity<Object> checkGuessesChallenge(
            @PathVariable("id") Long id)
    {
        logger.info("****** Aggiorniamo i valori delle guess fatte sulla challenge con id {} *******", id);

        challengeService.updateChallengeGuesses(id);

        logger.info("Guess aggiornate con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.ACCEPTED);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Object> removeChallenge(@PathVariable("id") Long id)
    {
        logger.info("****** Eliminiamo la challenge con id {} ******", id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode responseNode = mapper.createObjectNode();

        challengeService.deleteChallenge(id);

        responseNode.put("code", HttpStatus.OK.toString());
        responseNode.put("message", "Eliminazione issue " + id + " eseguita con successo!");

        return new ResponseEntity<>(responseNode, headers, HttpStatus.OK);
    }
}
