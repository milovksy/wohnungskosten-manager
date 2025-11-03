package com.example.wohnungskosten_manager.configuration;

import org.hamcrest.Matchers;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityConfigurationTest {

    @Autowired
    MockMvc mvc;

    @Test
    void anonymous_isRedirectedToLogin_onUi() throws Exception {
        mvc.perform(get("/ui"))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().string("Location", Matchers.containsString("/login")));
    }

    @Test
    @WithMockUser
    void authenticated_ui_mayRedictToSlash() throws Exception {
        mvc.perform(get("/ui"))
                .andExpect(status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/ui/"));
    }

    @Test
    @WithMockUser
    void authenticated_canOpenUiSlash() throws Exception {
        var result = mvc.perform(get("/ui")).andReturn();
        Assertions.assertThat(result.getResponse().getStatus()).isNotIn(401, 403);
    }
}
