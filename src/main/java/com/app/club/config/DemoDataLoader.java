package com.app.club.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.app.club.entity.StudentGroup;
import com.app.club.repository.StudentGroupRepository;

/**
 * Charge un groupe fictif.
 * Désactivé par défaut : à activer seulement en développement (app.demo-data.enabled=true).
 */
@Component
@ConditionalOnProperty(name = "app.demo-data.enabled", havingValue = "true")
public class DemoDataLoader implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(DemoDataLoader.class);

    private final StudentGroupRepository studentGroupRepository;

    public DemoDataLoader(StudentGroupRepository studentGroupRepository) {
        this.studentGroupRepository = studentGroupRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (studentGroupRepository.count() > 0) {
            return;
        }
        StudentGroup group = studentGroupRepository.save(new StudentGroup("Les Pionniers", 2));
        LOGGER.info("Données de démo chargées : groupe {}", group.getName());
    }
}
