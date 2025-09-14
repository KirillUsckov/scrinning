package ru.kduskov.service;

import io.restassured.response.Response;
import ru.kduskov.models.Post;
import ru.kduskov.utils.ApiUtils;

import java.util.HashMap;

import static ru.kduskov.config.BaseConfiguration.BASE_URL;
import static ru.kduskov.utils.UrlUtils.buildUrlWithParams;

public class RestService {
    private static final String ID_PARAM = "id";
    private static final String EMAIL_PARAM = "emailEx";
    private static final String POSTS_PART = "/posts";
    private static final String POST_BY_ID_PART = "/posts/id";
    private static final String POST_COMMENTS_PART = "/posts/id/comments";
    private static final String COMMENTS_PART = "/comments";
    private static final String COMMENTS_BY_POST_ID_PART = "/comments?postId=id";
    private static final String COMMENTS_BY_EMAIL_PART = "/comments?email=emailEx";


    public Response getPosts() {
        return ApiUtils.get(buildUrl(POSTS_PART));
    }

    public Response getPostById(String postId) {
        String url = buildPostByIdUrl(postId);
        return ApiUtils.getSingle(url);
    }

    public Response getPostsComments(String postId) {
        return ApiUtils.get(buildUrl(POST_COMMENTS_PART.replace(ID_PARAM, postId)));
    }

    public Response getComments(HashMap<String, String> params) {
        return ApiUtils.get(buildUrl(buildUrlWithParams(COMMENTS_PART, params)));
    }

    public Response createPost(Post post) {
        return ApiUtils.post(buildUrl(POSTS_PART), post);
    }

    public Response replacePost(Post post, String postId) {
        return ApiUtils.put(buildPostByIdUrl(postId), post);
    }

    public Response updatePost(Post post, String postId) {
        return ApiUtils.patch(buildPostByIdUrl(postId), post);
    }

    public Response deletePost(String postId) {
        return ApiUtils.delete(buildPostByIdUrl(postId));
    }

    private String buildPostByIdUrl(String postId) {
        return buildUrl(POST_BY_ID_PART.replace(ID_PARAM, postId));
    }

    private String buildUrl(String part) {
        return BASE_URL + part;
    }
}
