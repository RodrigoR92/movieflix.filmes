package com.movieflix.filmes.controller.request;

public record UserRequest(String name,
                          String email,
                          String password) {
}
