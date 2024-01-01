package edu.uoc.epcsd.user.integrationTests;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest
@AutoConfigureMockMvc
class UserRESTControllerTest {


  @Autowired
  protected MockMvc mockMvc;

  private final String ENCODING = "UTF-8";

  @Test
  void getAllUsers() throws Exception {
    mockMvc.perform(
            MockMvcRequestBuilders.get("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void getUserById() throws Exception {
    createUser();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void getUsersToAlert() throws Exception {

    mockMvc.perform(
            MockMvcRequestBuilders.get("/users/toAlert")
                .param("productId", "1")
                .param("availableOnDate", LocalDate.now().toString())
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON));
  }

  @Test
  void createUser() throws Exception {
    String json = "{\n" +
        "    \"email\": \"newuser@example.com\",\n" +
        "    \"fullName\": \"New User\",\n" +
        "    \"phoneNumber\": \"123456789\",\n" +
        "    \"password\": \"password123\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.post("/users")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk());
  }

  @Test
  void authenticateUser() throws Exception {
    mockMvc.perform(
            MockMvcRequestBuilders.post("/users/authenticate")
                .param("username", "juanpa@gmail.com")
                .param("password", "12345")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void resetPassword() throws Exception {
    String json = "{\n" +
        "    \"email\": \"test@example.com\",\n" +
        "    \"fullName\": \"user will delete\",\n" +
        "    \"phoneNumber\": \"123456789\",\n" +
        "    \"password\": \"1234\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.post("/users")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk());


    mockMvc.perform(
            MockMvcRequestBuilders.post("/6/8")
                .characterEncoding(ENCODING))
        .andExpect(status().isOk());
  }


  @Test
  void deleteUser() throws Exception {
    String json = "{\n" +
        "    \"email\": \"test@example.com\",\n" +
        "    \"fullName\": \"user will delete\",\n" +
        "    \"phoneNumber\": \"123456789\",\n" +
        "    \"password\": \"1234\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.post("/users")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk());

    mockMvc.perform(
            MockMvcRequestBuilders.delete("/users/6/8")
                .characterEncoding(ENCODING))
        .andExpect(status().isNoContent());
  }

}
