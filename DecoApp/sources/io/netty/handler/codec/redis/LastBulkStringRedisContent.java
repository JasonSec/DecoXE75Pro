package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

public interface LastBulkStringRedisContent extends BulkStringRedisContent {
    public static final LastBulkStringRedisContent EMPTY_LAST_CONTENT = new LastBulkStringRedisContent() {
        public ByteBuf content() {
            return Unpooled.EMPTY_BUFFER;
        }

        public LastBulkStringRedisContent copy() {
            return this;
        }

        public LastBulkStringRedisContent duplicate() {
            return this;
        }

        public int refCnt() {
            return 1;
        }

        public boolean release() {
            return false;
        }

        public boolean release(int i10) {
            return false;
        }

        public LastBulkStringRedisContent replace(ByteBuf byteBuf) {
            return new DefaultLastBulkStringRedisContent(byteBuf);
        }

        public LastBulkStringRedisContent retain() {
            return this;
        }

        public LastBulkStringRedisContent retain(int i10) {
            return this;
        }

        public LastBulkStringRedisContent retainedDuplicate() {
            return this;
        }

        public LastBulkStringRedisContent touch() {
            return this;
        }

        public LastBulkStringRedisContent touch(Object obj) {
            return this;
        }
    };

    LastBulkStringRedisContent copy();

    LastBulkStringRedisContent duplicate();

    LastBulkStringRedisContent replace(ByteBuf byteBuf);

    LastBulkStringRedisContent retain();

    LastBulkStringRedisContent retain(int i10);

    LastBulkStringRedisContent retainedDuplicate();

    LastBulkStringRedisContent touch();

    LastBulkStringRedisContent touch(Object obj);
}
