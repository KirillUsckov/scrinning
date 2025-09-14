package ru.kduskov;

import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import ru.kduskov.enums.PostParams;
import ru.kduskov.generator.PostGenerator;
import ru.kduskov.models.Post;
import ru.kduskov.service.RestService;
import ru.kduskov.utils.TestDataParser;

import static ru.kduskov.enums.PostParams.*;

public class ReplacePostsTests {
    private RestService restService;

    public ReplacePostsTests() {
        restService = new RestService();
    }

    @Test
    @DisplayName("Проверка успешного ответа на пустой запрос перезаписи")
    public void checkPostWasntUpdatedForEmptyRequest() {
        String postId = "1";
        Post postForRequest = PostGenerator.generateEmpty();
        Response response = restService.replacePost(postForRequest, postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);

        Post actualResult = response.as(Post.class);
        Post expectedPost = TestDataParser.getExpectedPost(postId);

        Assertions.assertThat(actualResult.getBody()).withFailMessage("Body is not null").isNull();
        Assertions.assertThat(actualResult.getTitle()).withFailMessage("Title is not null").isNull();
        Assertions.assertThat(actualResult.getUserId()).withFailMessage("UserId is not null").isNull();
        Assertions.assertThat(actualResult.getId()).withFailMessage("Id is not set").isEqualTo(expectedPost.getId());
    }

    @Test
    @DisplayName("Проверка успешного ответа на запрос полной перезаписи")
    public void checkPostRewritedSuccessfully() {
        String postId = "1";
        Post postForRequest = PostGenerator.generateWithAllFields();
        Response response = restService.updatePost(postForRequest, postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);

        Post actualResult = response.as(Post.class);

        Assertions.assertThat(actualResult.getBody()).withFailMessage("Body is not equals").isEqualTo(postForRequest.getBody());
        Assertions.assertThat(actualResult.getTitle()).withFailMessage("Title is not equals").isEqualTo(postForRequest.getTitle());
        Assertions.assertThat(actualResult.getUserId()).withFailMessage("UserId is not equals").isEqualTo(postForRequest.getUserId());
        Assertions.assertThat(actualResult.getId()).withFailMessage("Id is not set").isNotNull();
    }
}
