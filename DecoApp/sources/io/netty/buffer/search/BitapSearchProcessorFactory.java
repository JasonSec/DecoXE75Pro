package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

public class BitapSearchProcessorFactory extends AbstractSearchProcessorFactory {
    private final long[] bitMasks = new long[256];
    private final long successBit;

    public static class Processor implements SearchProcessor {
        private final long[] bitMasks;
        private long currentMask;
        private final long successBit;

        Processor(long[] jArr, long j10) {
            this.bitMasks = jArr;
            this.successBit = j10;
        }

        public boolean process(byte b10) {
            long j10 = ((this.currentMask << 1) | 1) & PlatformDependent.getLong(this.bitMasks, ((long) b10) & 255);
            this.currentMask = j10;
            return (j10 & this.successBit) == 0;
        }

        public void reset() {
            this.currentMask = 0;
        }
    }

    BitapSearchProcessorFactory(byte[] bArr) {
        if (bArr.length <= 64) {
            long j10 = 1;
            for (byte b10 : bArr) {
                long[] jArr = this.bitMasks;
                byte b11 = b10 & 255;
                jArr[b11] = jArr[b11] | j10;
                j10 <<= 1;
            }
            this.successBit = 1 << (bArr.length - 1);
            return;
        }
        throw new IllegalArgumentException("Maximum supported search pattern length is 64, got " + bArr.length);
    }

    public Processor newSearchProcessor() {
        return new Processor(this.bitMasks, this.successBit);
    }
}
