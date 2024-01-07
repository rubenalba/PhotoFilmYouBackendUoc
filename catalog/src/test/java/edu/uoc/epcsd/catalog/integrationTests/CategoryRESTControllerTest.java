package edu.uoc.epcsd.catalog.integrationTests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;
@SpringBootTest
@AutoConfigureMockMvc
class CategoryRESTControllerTest {

  @Autowired
  protected MockMvc mockMvc;

  private final String ENCODING = "UTF-8";


    @Test
    void createCategory() throws Exception {
      String json = "{\n" +
          "    \"parentCategoryId\": 1,\n" +
          "    \"name\": \"NewCategory\",\n" +
          "    \"description\": \"New Category Description\"\n" +
          "}";
      mockMvc.perform(
              MockMvcRequestBuilders.post("/categories")
                  .content(json)
                  .contentType(MediaType.APPLICATION_JSON)
                  .characterEncoding(ENCODING))
          .andExpect(status().isCreated());
    }

  @Test
  void getAllCategories() throws Exception {
    mockMvc.perform(
            MockMvcRequestBuilders.get("/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void getCategoryById() throws Exception {
    createCategory();
    mockMvc.perform(
            MockMvcRequestBuilders.get("/categories/1")
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").exists());
  }

  @Test
  void findCategoriesByCriteria() throws Exception {
    String json = "{\n" +
        "    \"parentId\": 1,\n" +
        "    \"name\": \"Updated Category\",\n" +
        "    \"description\": \"Updated Category Description\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.get("/categories/search")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$[0]").exists());
  }

  @Test
  void updateCategory() throws Exception {
    String json = "{\n" +
        "    \"parentId\": 1,\n" +
        "    \"id\": 1,\n" +
        "    \"name\": \"Updated Category\",\n" +
        "    \"description\": \"Updated Category Description\"\n" +
        "}";
    mockMvc.perform(
            MockMvcRequestBuilders.put("/categories/1")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .characterEncoding(ENCODING))
        .andExpect(status().isNoContent());
  }

  @Test
  void deleteCategory() throws Exception {
    createCategory();

    mockMvc.perform(
                    MockMvcRequestBuilders.delete("/categories/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .characterEncoding(ENCODING))
            .andExpect(status().isOk());
  }

}
