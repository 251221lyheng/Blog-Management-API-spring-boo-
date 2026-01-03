package com.telusko.Demoapp.payload;

import com.telusko.Demoapp.entity.Comment;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
public class PostDto {
    private Long id;
    //title should not be null or empty
    // title should have at least 2 characters
    @NotEmpty
    @Size(min = 2, message = "Post title should have at least 2 characters")
    private String title;

    //post description should not be null or empty
    // post description should have at least 10 characters
    @NotEmpty
    @Size(min = 10, message = "Post description should have at least 10 characters")
    private String description;

    //post content should not be null or empty
    @NotEmpty
    private String content;
    private Set<CommentDto> commentDtos;

    private Long categoryId;
}
