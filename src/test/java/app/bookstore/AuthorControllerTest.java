package app.bookstore;


import app.bookstore.authors.Author;
import app.bookstore.authors.AuthorController;
import app.bookstore.authors.AuthorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


import java.util.ArrayList;
import java.util.List;

@WebMvcTest(AuthorController.class)
@AutoConfigureMockMvc
public class AuthorControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    AuthorService authorService;

    @Autowired
    ObjectMapper objectMapper;

    List<Author> authors = new ArrayList<>();

    @Test
    public void addAuthorToDatabaseWhenValidAuthor() throws Exception {

        Author author = Author.builder()
                .firstName("firstName")
                .lastName("lastName")
                .build();




        when(authorService.createAuthor(any(Author.class))).thenReturn(author);

        mockMvc.perform(post("/api/authors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(author)))
                .andExpect(status().isCreated());

    }
}
