package com.duoc.backend;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.http.*;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class PatientControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testLoginAndGetAllPatients() {
        String loginUrl = "http://localhost:" + port + "/login";
        String patientUrl = "http://localhost:" + port + "/patient";

        HttpHeaders loginHeaders = new HttpHeaders();
        loginHeaders.setContentType(MediaType.APPLICATION_JSON);
        String loginBody = """
            {
                "username": "prueba",
                "password": "123456"
            }
            """;

        HttpEntity<String> loginRequest = new HttpEntity<>(loginBody, loginHeaders);
        ResponseEntity<String> loginResponse = restTemplate.postForEntity(loginUrl, loginRequest, String.class);

        assertEquals(HttpStatus.OK, loginResponse.getStatusCode());
        assertNotNull(loginResponse.getBody());
        String tokenBody = loginResponse.getBody();
        String jwt = tokenBody.startsWith("Bearer ") ? tokenBody.substring(7).trim() : tokenBody;

        HttpHeaders patientHeaders = new HttpHeaders();
        patientHeaders.setContentType(MediaType.APPLICATION_JSON);
        patientHeaders.setBearerAuth(jwt);

        HttpEntity<String> patientRequest = new HttpEntity<>(patientHeaders);
        ResponseEntity<String> patientResponse = restTemplate.exchange(patientUrl, HttpMethod.GET, patientRequest, String.class);

        assertEquals(HttpStatus.OK, patientResponse.getStatusCode());
        assertNotNull(patientResponse.getBody());
    }

    @Test
    void testGetAllPatientsWithBearerToken() {
        String baseUrl = "http://localhost:" + port + "/patient";
        String json = restTemplate.getForObject(baseUrl, String.class);
        assertNotNull(json);
    }

    @WithMockUser
    @Test
    void getMvc() throws Exception {
        this.mvc.perform(get("/patient"))
            .andExpect(status().isOk());
    }
}
