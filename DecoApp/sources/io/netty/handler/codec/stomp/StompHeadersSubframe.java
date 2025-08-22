package io.netty.handler.codec.stomp;

public interface StompHeadersSubframe extends a {
    StompCommand command();

    StompHeaders headers();
}
