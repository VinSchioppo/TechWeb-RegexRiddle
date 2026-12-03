package com.techweb.regexriddle.config;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.entity.Challenge;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig
{
    @Bean
    ModelMapper modelMapper()
    {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setSkipNullEnabled(true);
        modelMapper.getConfiguration().setFieldMatchingEnabled(true);
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        modelMapper.typeMap(Challenge.class, ChallengeInfoDto.class)
                .addMappings(m ->
                        m.map(Challenge::getChallengeId, ChallengeInfoDto::setId));
        modelMapper.typeMap(ChallengeInfoDto.class, Challenge.class)
                .addMappings(m ->
                        m.map(ChallengeInfoDto::getId, Challenge::setChallengeId));
        modelMapper.typeMap(Challenge.class, ChallengeControlStringsDto.class)
                .addMappings(m ->
                        m.map(Challenge::getChallengeId, ChallengeControlStringsDto::setId));
        modelMapper.typeMap(ChallengeControlStringsDto.class, Challenge.class)
                .addMappings(m ->
                        m.map(ChallengeControlStringsDto::getId, Challenge::setChallengeId));
        modelMapper.typeMap(Challenge.class, ChallengeInfoDto.class)
                .addMappings(m -> m.map(
                        challenge -> challenge.getCreator().getUsername(), ChallengeInfoDto::setCreator));

        return modelMapper;
    }
}
