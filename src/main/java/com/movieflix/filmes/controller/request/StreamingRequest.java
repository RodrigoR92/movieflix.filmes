package com.movieflix.filmes.controller.request;

import jakarta.validation.constraints.NotEmpty;

public record StreamingRequest(@NotEmpty(message = "Nome da streaming é obrigatório!") String name) {
}
