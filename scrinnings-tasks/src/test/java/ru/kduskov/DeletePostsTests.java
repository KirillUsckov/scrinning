package ru.kduskov;

import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.kduskov.enums.PostParams;
import ru.kduskov.generator.PostGenerator;
import ru.kduskov.models.Post;
import ru.kduskov.service.RestService;

import java.util.stream.Stream;

public class DeletePostsTests {
    private RestService restService;
    public DeletePostsTests() {
        restService = new RestService();
    }
    @ParameterizedTest
    @ValueSource(strings= {"1", "100"})
    @DisplayName("Проверка успешного удаления поста")
    public void checkPostDeletedSuccessfully(String postId) {
        Response response = restService.deletePost(postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);
    }
    @ParameterizedTest
    @ValueSource(strings= {"-1", "101"})
    @DisplayName("Проверка успешного ответа на удаление несуществующего поста")
    public void checkAbsentPostDeletedSuccessfully(String postId) {
        Response response = restService.deletePost(postId);
        Assertions.assertThat(response.getStatusCode()).withFailMessage("Status code is not OK").isEqualTo(200);
    }
}
