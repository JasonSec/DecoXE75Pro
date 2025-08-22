package io.netty.handler.codec;

public class TooLongFrameException extends DecoderException {
    private static final long serialVersionUID = -1995801950698951640L;

    public TooLongFrameException() {
    }

    public TooLongFrameException(String str) {
        super(str);
    }

    public TooLongFrameException(String str, Throwable th2) {
        super(str, th2);
    }

    public TooLongFrameException(Throwable th2) {
        super(th2);
    }
}
