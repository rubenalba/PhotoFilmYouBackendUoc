package edu.uoc.epcsd.catalog.integrationTests;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest
@AutoConfigureMockMvc
@EmbeddedKafka(topics = "product.unit_available",
        bootstrapServersProperty = "spring.kafka.bootstrap-servers")
class ItemRESTControllerTest {

  @Autowired
  protected MockMvc mockMvc;

  private final String ENCODING = "UTF-8";

  @Test
  void getAllItems() throws Exception {
    createItem();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/items")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void getItemById() throws Exception {
    createItem();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/items/NewItemSerial")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void setOperational() throws Exception {
    createItem();
    mockMvc.perform(
            MockMvcRequestBuilders.patch("/items/NewItemSerial")
                .content("true")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void createItem() throws Exception {
    String json = "{\n" +
        "    \"productId\": 1,\n" +
        "    \"serialNumber\": \"NewItemSerial\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.post("/items")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isCreated());
  }
}
