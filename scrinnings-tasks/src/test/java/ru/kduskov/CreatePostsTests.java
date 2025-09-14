package ru.kduskov;

import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.kduskov.enums.PostParams;
import ru.kduskov.generator.PostGenerator;
import ru.kduskov.models.Post;
import ru.kduskov.service.RestService;

import java.util.stream.Stream;

public class CreatePostsTests {
    private RestService restService;
    public CreatePostsTests() {
        restService = new RestService();
    }
    @ParameterizedTest
    @MethodSource("postStream")
    @DisplayName("Проверка успешного создания поста")
    public void checkPostCreatedSuccessfully(Post expectedPost) {
        Response response = restService.createPost(expectedPost);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not CREATED").isEqualTo(201);
        Post actualResult = response.as(Post.class);

        Assertions.assertThat(actualResult.getBody()).withFailMessage("Body is not equals").isEqualTo(expectedPost.getBody());
        Assertions.assertThat(actualResult.getTitle()).withFailMessage("Title is not equals").isEqualTo(expectedPost.getTitle());
        Assertions.assertThat(actualResult.getUserId()).withFailMessage("UserId is not equals").isEqualTo(expectedPost.getUserId());
        Assertions.assertThat(actualResult.getId()).withFailMessage("Id is not set").isNotEqualTo(null);
    }

    private static Stream<Post> postStream() {
        return Stream.of(PostGenerator.generateEmpty(), PostGenerator.generateWithAllFields(), PostGenerator.generateWithSingleParam(PostParams.TITLE), PostGenerator.generateWithSingleParam(PostParams.BODY), PostGenerator.generateWithSingleParam(PostParams.USER_ID));
    }
}
