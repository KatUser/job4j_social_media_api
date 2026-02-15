package ru.job4j.socialmediaapi.controller.post;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.job4j.socialmediaapi.model.Post;
import ru.job4j.socialmediaapi.service.post.PostService;

import java.util.List;

@Tag(name = "PostsController", description = "Метод(ы) для взаимодействия с PostsController API")
@AllArgsConstructor
@RestController
@RequestMapping("/api/posts")
public class PostsController {

    private final PostService postService;

    @Operation(
            summary = "Получение всех постов пользователя в приложении",
            description = """
                    Получение всех постов пользователя в приложении.
                    При успешном выполнении метода возвращается код 200
                    и список с объектами типа Post в теле ответа.""")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema
                    (implementation = Post.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "400", content = { @Content(schema = @Schema()) }) })
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Post>> getAllPosts(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(postService.getAllPostsByUserId(id));
    }
}
