package dev.xin.pracnullpointerexception.reviews;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ReviewService {
    // collection with nullable elements
    // list itself is non-nullable
    // customer might skip some questions
    public List<@Nullable String> getResponses(){
        List<@Nullable String> responses = new ArrayList<>();
        responses.add("review 1");
        responses.add(null);
        responses.add("review 3");

        return responses;
    }

    // null represent unanswered questions
    public int calculateResponseRate(List<@Nullable String> responses){
        long answered = responses.stream()
                .filter(Objects::nonNull)
                .count();

        return (int) ((answered * 100) / responses.size());
    }

}
