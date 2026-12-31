package io.github.joaocastro0429;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void shouldRejectProprietarioWithoutTelefone() throws Exception {
        mockMvc.perform(post("/proprietarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Marcos","email":"marcos@example.com"}
                                """))
                .andExpect(status().isBadRequest());
    }

}
