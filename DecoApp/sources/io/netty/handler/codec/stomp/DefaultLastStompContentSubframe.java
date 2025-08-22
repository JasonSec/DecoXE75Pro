package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;

public class DefaultLastStompContentSubframe extends DefaultStompContentSubframe implements LastStompContentSubframe {
    public DefaultLastStompContentSubframe(ByteBuf byteBuf) {
        super(byteBuf);
    }

    public LastStompContentSubframe copy() {
        return (LastStompContentSubframe) super.copy();
    }

    public LastStompContentSubframe duplicate() {
        return (LastStompContentSubframe) super.duplicate();
    }

    public LastStompContentSubframe replace(ByteBuf byteBuf) {
        return new DefaultLastStompContentSubframe(byteBuf);
    }

    public DefaultLastStompContentSubframe retain() {
        super.retain();
        return this;
    }

    public LastStompContentSubframe retain(int i10) {
        super.retain(i10);
        return this;
    }

    public LastStompContentSubframe retainedDuplicate() {
        return (LastStompContentSubframe) super.retainedDuplicate();
    }

    public String toString() {
        return "DefaultLastStompContent{decoderResult=" + decoderResult() + '}';
    }

    public LastStompContentSubframe touch() {
        super.touch();
        return this;
    }

    public LastStompContentSubframe touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
