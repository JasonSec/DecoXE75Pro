package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

public final class IntegerRedisMessage implements a {
    private final long value;

    public IntegerRedisMessage(long j10) {
        this.value = j10;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + '[' + "value=" + this.value + ']';
    }

    public long value() {
        return this.value;
    }
}
