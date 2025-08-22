package io.netty.handler.codec.http;

import io.netty.handler.codec.TooLongFrameException;

public final class TooLongHttpLineException extends TooLongFrameException {
    private static final long serialVersionUID = 1614751125592211890L;

    public TooLongHttpLineException() {
    }

    public TooLongHttpLineException(String str) {
        super(str);
    }

    public TooLongHttpLineException(String str, Throwable th2) {
        super(str, th2);
    }

    public TooLongHttpLineException(Throwable th2) {
        super(th2);
    }
}
