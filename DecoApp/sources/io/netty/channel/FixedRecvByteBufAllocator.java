package io.netty.channel;

import io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.internal.ObjectUtil;

public class FixedRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
    private final int bufferSize;

    private final class HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle {
        private final int bufferSize;

        HandleImpl(int i10) {
            super();
            this.bufferSize = i10;
        }

        public int guess() {
            return this.bufferSize;
        }
    }

    public FixedRecvByteBufAllocator(int i10) {
        ObjectUtil.checkPositive(i10, "bufferSize");
        this.bufferSize = i10;
    }

    public RecvByteBufAllocator.Handle newHandle() {
        return new HandleImpl(this.bufferSize);
    }

    public FixedRecvByteBufAllocator respectMaybeMoreData(boolean z10) {
        super.respectMaybeMoreData(z10);
        return this;
    }
}
