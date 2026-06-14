package com.boris.moviecrud.websocket;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    public void sendMovieAddedNotification(String movieTitle) {

        messagingTemplate.convertAndSend(
                "/topic/movies",
                "New movie added: " + movieTitle
        );
    }
}