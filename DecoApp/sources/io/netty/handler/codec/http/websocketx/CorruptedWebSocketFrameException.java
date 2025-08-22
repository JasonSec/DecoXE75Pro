package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.CorruptedFrameException;

public final class CorruptedWebSocketFrameException extends CorruptedFrameException {
    private static final long serialVersionUID = 3918055132492988338L;
    private final WebSocketCloseStatus closeStatus;

    public CorruptedWebSocketFrameException() {
        this(WebSocketCloseStatus.PROTOCOL_ERROR, (String) null, (Throwable) null);
    }

    public CorruptedWebSocketFrameException(WebSocketCloseStatus webSocketCloseStatus, String str) {
        this(webSocketCloseStatus, str, (Throwable) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CorruptedWebSocketFrameException(WebSocketCloseStatus webSocketCloseStatus, String str, Throwable th2) {
        super(str == null ? webSocketCloseStatus.reasonText() : str, th2);
        this.closeStatus = webSocketCloseStatus;
    }

    public CorruptedWebSocketFrameException(WebSocketCloseStatus webSocketCloseStatus, Throwable th2) {
        this(webSocketCloseStatus, (String) null, th2);
    }

    public WebSocketCloseStatus closeStatus() {
        return this.closeStatus;
    }
}
