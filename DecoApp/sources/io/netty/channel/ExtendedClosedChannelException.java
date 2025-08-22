package io.netty.channel;

import java.nio.channels.ClosedChannelException;

final class ExtendedClosedChannelException extends ClosedChannelException {
    ExtendedClosedChannelException(Throwable th2) {
        if (th2 != null) {
            initCause(th2);
        }
    }

    public Throwable fillInStackTrace() {
        return this;
    }
}
