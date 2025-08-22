package io.netty.handler.codec.http;

public interface HttpHeadersFactory {
    HttpHeaders newEmptyHeaders();

    HttpHeaders newHeaders();
}
