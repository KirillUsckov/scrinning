package ru.kduskov.generator;

import ru.kduskov.enums.PostParams;
import ru.kduskov.models.Post;

import static ru.kduskov.enums.PostParams.TITLE;

public class PostGenerator {
    public static Post generateWithAllFields() {
        Post p = new Post();
        p.setBody("Generated body");
        p.setTitle("Generated title");
        p.setUserId(12);
        return p;
    }

    public static Post generateEmpty() {
        return new Post();
    }

    public static Post generateWithSingleParam(PostParams params) {
        Post p = new Post();
        switch (params) {
            case TITLE:
                p.setTitle("Generated title");
                break;
            case BODY:
                p.setBody("Generated body");
                break;
            case USER_ID:
                p.setUserId(12);
                break;
        }
        return p;
    }
}
