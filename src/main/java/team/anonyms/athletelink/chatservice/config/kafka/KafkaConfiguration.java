package team.anonyms.athletelink.chatservice.config.kafka;

import java.util.List;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
@EnableConfigurationProperties(KafkaTopicsProperties.class)
public class KafkaConfiguration {}
