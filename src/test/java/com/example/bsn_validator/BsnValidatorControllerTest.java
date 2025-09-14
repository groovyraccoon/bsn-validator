package com.example.bsn_validator;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BsnValidatorController.class)
class BsnValidatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void Valid_bsn_returns_true() throws Exception {
        mockMvc.perform(get("/api/bsn/validate")
                        .param("bsn", "427313004"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(true))
                .andExpect(jsonPath("$.bsn").value("427313004"));
    }

    @Test
    void Invalid_bsn_wrong_checksum_returns_false() throws Exception {
        mockMvc.perform(get("/api/bsn/validate")
                        .param("bsn", "111111111"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(false))
                .andExpect(jsonPath("$.bsn").value("111111111"));
    }

    @Test
    void Empty_bsn_returns_false() throws Exception {
        mockMvc.perform(get("/api/bsn/validate")
                        .param("bsn", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(false))
                .andExpect(jsonPath("$.bsn").value(""));
    }

    @Test
    void Null_bsn_returns_false() throws Exception {
        mockMvc.perform(get("/api/bsn/validate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valid").value(false))
                .andExpect(jsonPath("$.bsn").value(""));
    }
}
