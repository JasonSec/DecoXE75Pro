package io.netty.handler.codec.redis;

public class BulkStringHeaderRedisMessage implements a {
    private final int bulkStringLength;

    public BulkStringHeaderRedisMessage(int i10) {
        if (i10 > 0) {
            this.bulkStringLength = i10;
            return;
        }
        throw new RedisCodecException("bulkStringLength: " + i10 + " (expected: > 0)");
    }

    public final int bulkStringLength() {
        return this.bulkStringLength;
    }

    public boolean isNull() {
        return this.bulkStringLength == -1;
    }
}
