package io.netty.handler.codec.http2;

public final class Http2MultiplexActiveStreamsException extends Exception {
    public Http2MultiplexActiveStreamsException(Throwable th2) {
        super(th2);
    }

    public Throwable fillInStackTrace() {
        return this;
    }
}
