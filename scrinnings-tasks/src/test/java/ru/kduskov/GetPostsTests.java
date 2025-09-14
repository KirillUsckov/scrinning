package ru.kduskov;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.kduskov.models.Comment;
import ru.kduskov.models.Post;
import ru.kduskov.service.RestService;
import ru.kduskov.utils.TestDataParser;

import java.util.List;
/**
 * POST	/posts
 * PUT	/posts/1
 * PATCH	/posts/1
 * DELETE	/posts/1
 */
public class GetPostsTests {
    private RestService restService;
    public GetPostsTests() {
        restService = new RestService();
    }
    @Test
    @DisplayName("Проверка получения всех постов")
    public void checkAllPostsReceivedSuccessfully() {
        Response response = restService.getPosts();
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not OK");
        List<Post> actualResult = response.as(new TypeRef<List<Post>>() {});

        List<Post> expectedResponse = TestDataParser.getExpectedPosts();
        Assertions.assertThat(actualResult).isEqualTo(expectedResponse);

    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "100"})
    @DisplayName("Проверка получения существующего поста по айди")
    public void checkExistedPostReceivedSuccessfully(String postId) {
        Response response = restService.getPostById(postId);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not OK");

        Post actualPost = response.as(Post.class);

        Post expectedResponse = TestDataParser.getExpectedPost(postId);

        Assertions.assertThat(actualPost).isEqualTo(expectedResponse).withFailMessage( "expected post is not equal actual");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "0", "101"})
    @DisplayName("Проверка получения несуществующего поста по айди")
    public void checkAbsentPostReceivedSUnsuccessfully(String postId) {
        Response response = restService.getPostById(postId);
        Assertions.assertThat(response.getStatusCode()).isEqualTo( 404).withFailMessage( "Status code is not Not found");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "100"})
    @DisplayName("Проверка получения комменатриев для существующего поста по айди")
    public void checkExistedPostCommentsReceivedSuccessfully(String postId) {
        Response response = restService.getPostsComments(postId);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not OK");
        List<Comment> actualResult = response.as(new TypeRef<>() {});

        List<Comment> expectedResponse = TestDataParser.getExpectedComments(postId);

        Assertions.assertThat(actualResult).isEqualTo(expectedResponse).withFailMessage( "expected comments list is not equal actual");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "0", "101"})
    @DisplayName("Проверка получения комменатриев несуществующего поста по айди")
    public void checkAbsentPostCommentsReceivedSUnsuccessfully(String postId) {
        Response response = restService.getPostsComments(postId);
        Assertions.assertThat(response.getStatusCode()).isEqualTo( 200).withFailMessage( "Status code is not 200");
        List<Comment> actualResult = response.as(new TypeRef<>() {});

        Assertions.assertThat(actualResult).isEmpty();
    }
}
