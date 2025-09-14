package ru.kduskov;

import io.restassured.response.Response;
import net.bytebuddy.asm.MemberSubstitution;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import ru.kduskov.enums.PostParams;
import ru.kduskov.generator.PostGenerator;
import ru.kduskov.models.Post;
import ru.kduskov.service.RestService;
import ru.kduskov.utils.TestDataParser;

import java.util.stream.Stream;

import static ru.kduskov.enums.PostParams.*;

public class UpdatePostsTests {
    private RestService restService;

    public UpdatePostsTests() {
        restService = new RestService();
    }

    @Test
    @DisplayName("Проверка отсутсвия обнолвения записи для пустого запроса")
    public void checkPostWasntUpdatedForEmptyRequest() {
        String postId = "1";
        Post postForRequest = PostGenerator.generateEmpty();
        Response response = restService.updatePost(postForRequest, postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);

        Post actualResult = response.as(Post.class);
        Post expectedPost = TestDataParser.getExpectedPost(postId);

        Assertions.assertThat(actualResult.getBody()).withFailMessage("Body is not equals").isEqualTo(expectedPost.getBody());
        Assertions.assertThat(actualResult.getTitle()).withFailMessage("Title is not equals").isEqualTo(expectedPost.getTitle());
        Assertions.assertThat(actualResult.getUserId()).withFailMessage("UserId is not equals").isEqualTo(expectedPost.getUserId());
        Assertions.assertThat(actualResult.getId()).withFailMessage("Id is not set").isEqualTo(expectedPost.getId());
    }

    @Test
    @DisplayName("Проверка обнолвения записи для полного запроса")
    public void checkPostUpdatedSuccessfully() {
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

    @ParameterizedTest
    @EnumSource(PostParams.class)
    @DisplayName("Проверка частичного обнолвения записи")
    public void checkPostPartiallyUpdatedSuccessfully(PostParams param) {
        String postId = "1";
        Post postForRequest = PostGenerator.generateWithSingleParam(param);
        Response response = restService.updatePost(postForRequest, postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);

        Post actualResult = response.as(Post.class);

        Post expectedPost = TestDataParser.getExpectedPost(postId);

        String expectedBody = param == BODY ? postForRequest.getBody() : expectedPost.getBody();
        String expectedTitle = param == TITLE ? postForRequest.getTitle() : expectedPost.getTitle();
        int expectedUserId = param == USER_ID ? postForRequest.getUserId() : expectedPost.getUserId();
        Assertions.assertThat(actualResult.getBody()).withFailMessage("Body is not equals").isEqualTo(expectedBody);
        Assertions.assertThat(actualResult.getTitle()).withFailMessage("Title is not equals").isEqualTo(expectedTitle);
        Assertions.assertThat(actualResult.getUserId()).withFailMessage("UserId is not equals").isEqualTo(expectedUserId);
        Assertions.assertThat(actualResult.getId()).withFailMessage("Id is not set").isNotNull();
    }
}
