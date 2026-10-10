package com.movieflix.filmes.service;

import com.movieflix.filmes.entity.Streaming;
import com.movieflix.filmes.repository.StreamingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {

    private final StreamingRepository streamingRepository;

    public List<Streaming> listStreaming() {
        return streamingRepository.findAll();
    }

    public Streaming saveStreaming(Streaming streaming) {
        return streamingRepository.save(streaming);
    }

    public Optional<Streaming> listStreamingId(Long id) {
        return streamingRepository.findById(id);
    }

    public void deleteStreamingId(Long id) {
        streamingRepository.deleteById(id);
    }
}
