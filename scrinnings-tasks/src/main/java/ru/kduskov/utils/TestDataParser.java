package ru.kduskov.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.kduskov.models.Comment;
import ru.kduskov.models.Post;

import java.io.InputStream;
import java.util.List;

public class TestDataParser {
    public static List<Post> getExpectedPosts() {
        return getListResource("td/getPostsExpected.json", Post.class);

    }

    public static Post getExpectedPost(String postId) {
        return getSingleObjectResource(String.format("td/%spost.json", postId), Post.class);
    }

    public static List<Comment> getExpectedComments(String postId) {
        return getListResource(String.format("td/%scomments.json", postId), Comment.class);
    }


    public static List<Comment> getExpectedCommentsByEmail() {
        return getListResource(String.format("td/commentsByEmail.json"), Comment.class);
    }

    private static <T> T getSingleObjectResource(String fileName, Class<T> type) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName)) {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readValue(in, JsonNode.class);
            if (jsonNode != null)
                return mapper.treeToValue(jsonNode, type);
            throw new RuntimeException("File is empty");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static <T> List<T> getListResource(String fileName, Class<T> type) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName)) {
            ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(in, mapper.getTypeFactory().constructCollectionType(List.class, type));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
