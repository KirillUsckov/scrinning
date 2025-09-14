package ru.kduskov;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.kduskov.models.Comment;
import ru.kduskov.service.RestService;
import ru.kduskov.utils.TestDataParser;

import java.util.HashMap;
import java.util.List;

public class GetCommentsTests {
    private RestService restService;

    public GetCommentsTests() {
        restService = new RestService();
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "100"})
    @DisplayName("Проверка получения комменатриев для существующего поста по айди")
    public void checkExistedPostCommentsReceivedSuccessfully(String postId) {
        HashMap<String, String> params = new HashMap<>();
        params.put("postId", postId);
        Response response = restService.getComments(params);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not OK");
        List<Comment> actualResult = response.as(new TypeRef<>() {
        });

        List<Comment> expectedResponse = TestDataParser.getExpectedComments(postId);

        Assertions.assertThat(actualResult).isEqualTo(expectedResponse).withFailMessage("expected comments list is not equal actual");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "0", "101"})
    @DisplayName("Проверка получения комменатриев несуществующего поста по айди")
    public void checkAbsentPostCommentsReceivedSUnsuccessfully(String postId) {
        HashMap<String, String> params = new HashMap<>();
        params.put("postId", postId);
        Response response = restService.getComments(params);        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not 200");
        List<Comment> actualResult = response.as(new TypeRef<>() {
        });

        Assertions.assertThat(actualResult).isEmpty();
    }

    @Test
    @DisplayName("Проверка получения комменатриев для существующего пользователя")
    public void checkExistedUserCommentsReceivedSuccessfully() {
        HashMap<String, String> params = new HashMap<>();
        params.put("email", "Jayne_Kuhic@sydney.com");
        // email
        Response response = restService.getComments(params);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not OK");
        List<Comment> actualResult = response.as(new TypeRef<>() {
        });

        List<Comment> expectedResponse = TestDataParser.getExpectedCommentsByEmail();

        Assertions.assertThat(actualResult).isEqualTo(expectedResponse).withFailMessage("expected comments list is not equal actual");
    }

    @Test
    @DisplayName("Проверка получения комменатриев несуществующего пользователя")
    public void checkAbsentUserCommentsReceivedSUnsuccessfully() {
        HashMap<String, String> params = new HashMap<>();
        params.put("email", "doesntexist@gmail.com");
        Response response = restService.getComments(params);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(200).withFailMessage("Status code is not 200");
        List<Comment> actualResult = response.as(new TypeRef<>() {
        });
        Assertions.assertThat(actualResult).isEmpty();
    }
}
