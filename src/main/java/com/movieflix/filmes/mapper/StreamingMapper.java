package com.movieflix.filmes.mapper;

import com.movieflix.filmes.controller.request.StreamingRequest;
import com.movieflix.filmes.controller.response.StreamingResponse;
import com.movieflix.filmes.entity.Streaming;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {

    public static Streaming toStreaming(StreamingRequest request) {
        return Streaming.builder()
                .name(request.name())
                .build();
    }

    public static StreamingResponse toStremingResponse(Streaming streaming) {
        return StreamingResponse.builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}

