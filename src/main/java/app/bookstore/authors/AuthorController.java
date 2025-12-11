package app.bookstore.authors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }


    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    Author create(@RequestBody Author author){
        return authorService.createAuthor(author);
    }
}
