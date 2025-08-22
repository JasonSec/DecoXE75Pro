package io.netty.channel.rxtx;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

@Deprecated
public interface RxtxChannelConfig extends ChannelConfig {

    public enum Databits {
        DATABITS_5(5),
        DATABITS_6(6),
        DATABITS_7(7),
        DATABITS_8(8);
        
        private final int value;

        private Databits(int i10) {
            this.value = i10;
        }

        public static Databits valueOf(int i10) {
            for (Databits databits : values()) {
                if (databits.value == i10) {
                    return databits;
                }
            }
            throw new IllegalArgumentException("unknown " + Databits.class.getSimpleName() + " value: " + i10);
        }

        public int value() {
            return this.value;
        }
    }

    public enum Paritybit {
        NONE(0),
        ODD(1),
        EVEN(2),
        MARK(3),
        SPACE(4);
        
        private final int value;

        private Paritybit(int i10) {
            this.value = i10;
        }

        public static Paritybit valueOf(int i10) {
            for (Paritybit paritybit : values()) {
                if (paritybit.value == i10) {
                    return paritybit;
                }
            }
            throw new IllegalArgumentException("unknown " + Paritybit.class.getSimpleName() + " value: " + i10);
        }

        public int value() {
            return this.value;
        }
    }

    public enum Stopbits {
        STOPBITS_1(1),
        STOPBITS_2(2),
        STOPBITS_1_5(3);
        
        private final int value;

        private Stopbits(int i10) {
            this.value = i10;
        }

        public static Stopbits valueOf(int i10) {
            for (Stopbits stopbits : values()) {
                if (stopbits.value == i10) {
                    return stopbits;
                }
            }
            throw new IllegalArgumentException("unknown " + Stopbits.class.getSimpleName() + " value: " + i10);
        }

        public int value() {
            return this.value;
        }
    }

    int getBaudrate();

    Databits getDatabits();

    Paritybit getParitybit();

    int getReadTimeout();

    Stopbits getStopbits();

    int getWaitTimeMillis();

    boolean isDtr();

    boolean isRts();

    RxtxChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    RxtxChannelConfig setAutoClose(boolean z10);

    RxtxChannelConfig setAutoRead(boolean z10);

    RxtxChannelConfig setBaudrate(int i10);

    RxtxChannelConfig setConnectTimeoutMillis(int i10);

    RxtxChannelConfig setDatabits(Databits databits);

    RxtxChannelConfig setDtr(boolean z10);

    @Deprecated
    RxtxChannelConfig setMaxMessagesPerRead(int i10);

    RxtxChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    RxtxChannelConfig setParitybit(Paritybit paritybit);

    RxtxChannelConfig setReadTimeout(int i10);

    RxtxChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    RxtxChannelConfig setRts(boolean z10);

    RxtxChannelConfig setStopbits(Stopbits stopbits);

    RxtxChannelConfig setWaitTimeMillis(int i10);

    RxtxChannelConfig setWriteBufferHighWaterMark(int i10);

    RxtxChannelConfig setWriteBufferLowWaterMark(int i10);

    RxtxChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    RxtxChannelConfig setWriteSpinCount(int i10);
}
