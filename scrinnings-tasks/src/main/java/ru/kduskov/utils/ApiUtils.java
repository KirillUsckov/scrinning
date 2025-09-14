package ru.kduskov.utils;

import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ru.kduskov.models.Post;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ApiUtils {

    public static Response get(String url) {
        return given()
                .when()
                .get(url)
                .then()
                .extract()
                .response();
    }

    public static Response getSingle(String url) {
        return given()
                .when()
                .get(url)
                .then()
                .extract()
                .response();
    }

    public static Response post(String url, Post post) {
        return given()
                .contentType(ContentType.JSON)
                .body(post)
                .when()
                .post(url);
    }

    public static Response patch(String url, Post post) {
        return given()
                .contentType(ContentType.JSON)
                .body(post)
                .when()
                .patch(url);
    }

    public static Response put(String url, Post post) {
        return given()
                .contentType(ContentType.JSON)
                .body(post)
                .when()
                .put(url);
    }

    public static Response delete(String url) {
        return given()
                .delete(url)
                .then()
                .extract()
                .response();
    }
}
