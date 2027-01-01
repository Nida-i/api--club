package com.app.club.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.app.club.TestcontainersConfiguration;
import com.app.club.entity.StudentGroup;
import com.app.club.repository.StudentGroupRepository;

@SpringBootTest(properties = "app.demo-data.enabled=true")
@Import(TestcontainersConfiguration.class)
class DemoDataLoaderTest {

    @Autowired
    private DemoDataLoader demoDataLoader;

    @Autowired
    private StudentGroupRepository studentGroupRepository;

    @Test
    void startup_ShouldLoadDemoGroupOnce_WhenEnabled() {
        demoDataLoader.run();

        assertThat(studentGroupRepository.findAll()).extracting(StudentGroup::getName).containsExactly("Les Pionniers");
    }
}
