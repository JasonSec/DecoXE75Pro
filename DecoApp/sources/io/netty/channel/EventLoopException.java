package io.netty.channel;

public class EventLoopException extends ChannelException {
    private static final long serialVersionUID = -8969100344583703616L;

    public EventLoopException() {
    }

    public EventLoopException(String str) {
        super(str);
    }

    public EventLoopException(String str, Throwable th2) {
        super(str, th2);
    }

    public EventLoopException(Throwable th2) {
        super(th2);
    }
}
