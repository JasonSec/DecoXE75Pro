package io.netty.channel;

import io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;

public class AdaptiveRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
    @Deprecated
    public static final AdaptiveRecvByteBufAllocator DEFAULT = new AdaptiveRecvByteBufAllocator();
    static final int DEFAULT_INITIAL = 2048;
    static final int DEFAULT_MAXIMUM = 65536;
    static final int DEFAULT_MINIMUM = 64;
    private static final int INDEX_DECREMENT = 1;
    private static final int INDEX_INCREMENT = 4;
    /* access modifiers changed from: private */
    public static final int[] SIZE_TABLE;
    private final int initialIndex;
    private final int maxCapacity;
    private final int maxIndex;
    private final int minCapacity;
    private final int minIndex;

    private final class HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle {
        private boolean decreaseNow;
        private int index;
        private final int maxCapacity;
        private final int maxIndex;
        private final int minCapacity;
        private final int minIndex;
        private int nextReceiveBufferSize;

        HandleImpl(int i10, int i11, int i12, int i13, int i14) {
            super();
            this.minIndex = i10;
            this.maxIndex = i11;
            this.index = i12;
            this.nextReceiveBufferSize = Math.max(AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index], i13);
            this.minCapacity = i13;
            this.maxCapacity = i14;
        }

        private void record(int i10) {
            int i11;
            if (i10 <= AdaptiveRecvByteBufAllocator.SIZE_TABLE[Math.max(0, this.index - 1)]) {
                if (this.decreaseNow) {
                    this.index = Math.max(this.index - 1, this.minIndex);
                    i11 = Math.max(AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index], this.minCapacity);
                } else {
                    this.decreaseNow = true;
                    return;
                }
            } else if (i10 >= this.nextReceiveBufferSize) {
                this.index = Math.min(this.index + 4, this.maxIndex);
                i11 = Math.min(AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index], this.maxCapacity);
            } else {
                return;
            }
            this.nextReceiveBufferSize = i11;
            this.decreaseNow = false;
        }

        public int guess() {
            return this.nextReceiveBufferSize;
        }

        public void lastBytesRead(int i10) {
            if (i10 == attemptedBytesRead()) {
                record(i10);
            }
            super.lastBytesRead(i10);
        }

        public void readComplete() {
            record(totalBytesRead());
        }
    }

    static {
        int i10;
        ArrayList arrayList = new ArrayList();
        int i11 = 16;
        while (true) {
            if (i11 >= 512) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
            i11 += 16;
        }
        for (i10 = 512; i10 > 0; i10 <<= 1) {
            arrayList.add(Integer.valueOf(i10));
        }
        SIZE_TABLE = new int[arrayList.size()];
        int i12 = 0;
        while (true) {
            int[] iArr = SIZE_TABLE;
            if (i12 < iArr.length) {
                iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
                i12++;
            } else {
                return;
            }
        }
    }

    public AdaptiveRecvByteBufAllocator() {
        this(64, 2048, 65536);
    }

    public AdaptiveRecvByteBufAllocator(int i10, int i11, int i12) {
        ObjectUtil.checkPositive(i10, "minimum");
        if (i11 < i10) {
            throw new IllegalArgumentException("initial: " + i11);
        } else if (i12 >= i11) {
            int sizeTableIndex = getSizeTableIndex(i10);
            int[] iArr = SIZE_TABLE;
            this.minIndex = iArr[sizeTableIndex] < i10 ? sizeTableIndex + 1 : sizeTableIndex;
            int sizeTableIndex2 = getSizeTableIndex(i12);
            this.maxIndex = iArr[sizeTableIndex2] > i12 ? sizeTableIndex2 - 1 : sizeTableIndex2;
            int sizeTableIndex3 = getSizeTableIndex(i11);
            this.initialIndex = iArr[sizeTableIndex3] > i11 ? sizeTableIndex3 - 1 : sizeTableIndex3;
            this.minCapacity = i10;
            this.maxCapacity = i12;
        } else {
            throw new IllegalArgumentException("maximum: " + i12);
        }
    }

    private static int getSizeTableIndex(int i10) {
        int length = SIZE_TABLE.length - 1;
        int i11 = 0;
        while (length >= i11) {
            if (length == i11) {
                return length;
            }
            int i12 = (i11 + length) >>> 1;
            int[] iArr = SIZE_TABLE;
            int i13 = iArr[i12];
            int i14 = i12 + 1;
            if (i10 > iArr[i14]) {
                i11 = i14;
            } else if (i10 >= i13) {
                return i10 == i13 ? i12 : i14;
            } else {
                length = i12 - 1;
            }
        }
        return i11;
    }

    public RecvByteBufAllocator.Handle newHandle() {
        return new HandleImpl(this.minIndex, this.maxIndex, this.initialIndex, this.minCapacity, this.maxCapacity);
    }

    public AdaptiveRecvByteBufAllocator respectMaybeMoreData(boolean z10) {
        super.respectMaybeMoreData(z10);
        return this;
    }
}
