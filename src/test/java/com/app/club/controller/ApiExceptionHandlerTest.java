package com.app.club.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.club.exception.BusinessRuleException;
import com.app.club.exception.ConflictException;
import com.app.club.exception.NotFoundException;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

class ApiExceptionHandlerTest {

    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new FailingController())
            .setControllerAdvice(new ApiExceptionHandler()).build();

    @ParameterizedTest
    @CsvSource({"missing,404,MISSING", "conflict,409,CONFLICT", "rule,400,RULE"})
    void businessError_ShouldGiveItsCodeAndMessage(String error, int status, String code) throws Exception {
        mockMvc.perform(get("/fail/" + error))
                .andExpect(status().is(status))
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value(code))
                .andExpect(jsonPath("$.detail").value("message"));
    }

    @Test
    void unexpectedError_ShouldHideDetails() throws Exception {
        mockMvc.perform(get("/fail/other"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"))
                .andExpect(jsonPath("$.detail").value("Une erreur imprévue est survenue."));
    }

    @Test
    void invalidBody_ShouldListFields() throws Exception {
        mockMvc.perform(post("/fail").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.errors[0].field").value("level"))
                .andExpect(jsonPath("$.errors[1].field").value("name"));
    }

    record Body(@NotBlank String name, @NotNull Integer level) {}

    @RestController
    static class FailingController {

        @GetMapping("/fail/{error}")
        void fail(@PathVariable String error) {
            throw switch (error) {
                case "missing" -> new NotFoundException("MISSING", "message");
                case "conflict" -> new ConflictException("CONFLICT", "message");
                case "rule" -> new BusinessRuleException("RULE", "message");
                default -> new IllegalStateException("détail interne");
            };
        }

        @PostMapping("/fail")
        void validate(@Valid @RequestBody Body body) {
            // Seule la validation du corps est testée
        }
    }
}
