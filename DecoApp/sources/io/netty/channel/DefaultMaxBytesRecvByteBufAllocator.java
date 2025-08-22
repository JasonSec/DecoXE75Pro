package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractMap;
import java.util.Map;

public class DefaultMaxBytesRecvByteBufAllocator implements MaxBytesRecvByteBufAllocator {
    private volatile int maxBytesPerIndividualRead;
    private volatile int maxBytesPerRead;

    private final class HandleImpl implements RecvByteBufAllocator.ExtendedHandle {
        /* access modifiers changed from: private */
        public int attemptBytesRead;
        private int bytesToRead;
        private final UncheckedBooleanSupplier defaultMaybeMoreSupplier;
        private int individualReadMax;
        /* access modifiers changed from: private */
        public int lastBytesRead;

        private HandleImpl() {
            this.defaultMaybeMoreSupplier = new UncheckedBooleanSupplier() {
                public boolean get() {
                    return HandleImpl.this.attemptBytesRead == HandleImpl.this.lastBytesRead;
                }
            };
        }

        public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
            return byteBufAllocator.ioBuffer(guess());
        }

        public int attemptedBytesRead() {
            return this.attemptBytesRead;
        }

        public void attemptedBytesRead(int i10) {
            this.attemptBytesRead = i10;
        }

        public boolean continueReading() {
            return continueReading(this.defaultMaybeMoreSupplier);
        }

        public boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
            return this.bytesToRead > 0 && uncheckedBooleanSupplier.get();
        }

        public int guess() {
            return Math.min(this.individualReadMax, this.bytesToRead);
        }

        public void incMessagesRead(int i10) {
        }

        public int lastBytesRead() {
            return this.lastBytesRead;
        }

        public void lastBytesRead(int i10) {
            this.lastBytesRead = i10;
            this.bytesToRead -= i10;
        }

        public void readComplete() {
        }

        public void reset(ChannelConfig channelConfig) {
            this.bytesToRead = DefaultMaxBytesRecvByteBufAllocator.this.maxBytesPerRead();
            this.individualReadMax = DefaultMaxBytesRecvByteBufAllocator.this.maxBytesPerIndividualRead();
        }
    }

    public DefaultMaxBytesRecvByteBufAllocator() {
        this(65536, 65536);
    }

    public DefaultMaxBytesRecvByteBufAllocator(int i10, int i11) {
        checkMaxBytesPerReadPair(i10, i11);
        this.maxBytesPerRead = i10;
        this.maxBytesPerIndividualRead = i11;
    }

    private static void checkMaxBytesPerReadPair(int i10, int i11) {
        ObjectUtil.checkPositive(i10, "maxBytesPerRead");
        ObjectUtil.checkPositive(i11, "maxBytesPerIndividualRead");
        if (i10 < i11) {
            throw new IllegalArgumentException("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (" + i11 + "): " + i10);
        }
    }

    public int maxBytesPerIndividualRead() {
        return this.maxBytesPerIndividualRead;
    }

    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i10) {
        ObjectUtil.checkPositive(i10, "maxBytesPerIndividualRead");
        synchronized (this) {
            int maxBytesPerRead2 = maxBytesPerRead();
            if (i10 <= maxBytesPerRead2) {
                this.maxBytesPerIndividualRead = i10;
            } else {
                throw new IllegalArgumentException("maxBytesPerIndividualRead cannot be greater than maxBytesPerRead (" + maxBytesPerRead2 + "): " + i10);
            }
        }
        return this;
    }

    public int maxBytesPerRead() {
        return this.maxBytesPerRead;
    }

    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerRead(int i10) {
        ObjectUtil.checkPositive(i10, "maxBytesPerRead");
        synchronized (this) {
            int maxBytesPerIndividualRead2 = maxBytesPerIndividualRead();
            if (i10 >= maxBytesPerIndividualRead2) {
                this.maxBytesPerRead = i10;
            } else {
                throw new IllegalArgumentException("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (" + maxBytesPerIndividualRead2 + "): " + i10);
            }
        }
        return this;
    }

    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i10, int i11) {
        checkMaxBytesPerReadPair(i10, i11);
        synchronized (this) {
            this.maxBytesPerRead = i10;
            this.maxBytesPerIndividualRead = i11;
        }
        return this;
    }

    public synchronized Map.Entry<Integer, Integer> maxBytesPerReadPair() {
        return new AbstractMap.SimpleEntry(Integer.valueOf(this.maxBytesPerRead), Integer.valueOf(this.maxBytesPerIndividualRead));
    }

    public RecvByteBufAllocator.Handle newHandle() {
        return new HandleImpl();
    }
}
