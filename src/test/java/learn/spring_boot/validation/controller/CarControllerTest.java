package learn.spring_boot.validation.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.ResponseEntity.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(CarController.class)
class CarControllerTest {
    @Autowired
    private MockMvc mockMvc;

    private final String json = """
            {
              "vin": "1HGCM82633A123456",
              "brand": "Toyota",
              "model": "Corolla",
              "year": 2023,
              "mileage": 100,
              "price": 25000.0
            }
            """;

    @Test
    void shouldReturnCarAdded() throws Exception
    {
        mockMvc.perform(post("/api/cars")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is2xxSuccessful())
                .andExpect(jsonPath("$.vin").value("1HGCM82633A123456"));

    }
}