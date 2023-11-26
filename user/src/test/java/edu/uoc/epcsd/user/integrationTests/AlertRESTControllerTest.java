package edu.uoc.epcsd.user.integrationTests;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest
@AutoConfigureMockMvc
class AlertRESTControllerTest {


  @Autowired
  protected MockMvc mockMvc;


  private final String ENCODING = "UTF-8";

  @Test
  void getAllAlerts() throws Exception {
    mockMvc.perform(
            MockMvcRequestBuilders.get("/alerts")
                .contentType(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void getAlertById() throws Exception {
    createAlert();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/alerts/1")
                .contentType(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void getAlertsByProductAndDate() throws Exception {

    createAlert();

    mockMvc.perform(
            MockMvcRequestBuilders.get("/alerts/byProductAndDate")
                .param("productId","1")
                .param("availableOnDate","2024-12-06")
                .contentType(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void getAlertsByUserAndInterval() throws Exception {
  }

  @Test
  void getAlertsByUserId() throws Exception {
    createAlert();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/alerts/byUserId")
                .param("userId","1")
                .contentType(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void createAlert() throws Exception {
    String json = "{\n" + "    \"productId\": 1,\n" + "    \"userId\": 1,\n" + "    \"from\": \"2023-05-05\",\n"
        + "    \"to\": \"2025-12-06\"\n" + "}";
    mockMvc.perform(
            MockMvcRequestBuilders.post("/alerts")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(ENCODING))
        .andExpect(status().isCreated());
  }

  @Test
  void deleteAlert() throws Exception {
    createAlert();
    mockMvc.perform(
            MockMvcRequestBuilders.delete("/alerts/1")
                .characterEncoding(ENCODING))
        .andExpect(status().isOk());
  }
}
