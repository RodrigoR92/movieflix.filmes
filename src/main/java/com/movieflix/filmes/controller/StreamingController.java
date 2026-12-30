package com.movieflix.filmes.controller;

import com.movieflix.filmes.controller.request.StreamingRequest;
import com.movieflix.filmes.controller.response.StreamingResponse;
import com.movieflix.filmes.entity.Streaming;
import com.movieflix.filmes.mapper.StreamingMapper;
import com.movieflix.filmes.service.StreamingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movieflix/streaming")
@RequiredArgsConstructor
public class StreamingController {

    private final StreamingService streamingService;

    @GetMapping
    public ResponseEntity<List<StreamingResponse>> listStreaming() {
        List<StreamingResponse> streaming = streamingService.listStreaming()
                .stream()
                .map(StreamingMapper::toStremingResponse)
                .toList();

        return ResponseEntity.ok(streaming);
    }

    @PostMapping
    public ResponseEntity<StreamingResponse> saveStreaming(@Valid @RequestBody StreamingRequest resquest) {
        Streaming savedStreaming = streamingService.saveStreaming(StreamingMapper.toStreaming(resquest));
        return ResponseEntity.status(HttpStatus.CREATED).body(StreamingMapper.toStremingResponse(savedStreaming));
    }

    @GetMapping("{id}")
    public ResponseEntity<StreamingResponse> listStreamingId(@PathVariable Long id) {
        return streamingService.listStreamingId(id)
                .map(category-> ResponseEntity.ok(StreamingMapper.toStremingResponse(category)))
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteStreamingId(@PathVariable Long id) {
        streamingService.deleteStreamingId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
