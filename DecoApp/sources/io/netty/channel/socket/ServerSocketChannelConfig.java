package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface ServerSocketChannelConfig extends ChannelConfig {
    int getBacklog();

    int getReceiveBufferSize();

    boolean isReuseAddress();

    ServerSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    ServerSocketChannelConfig setAutoRead(boolean z10);

    ServerSocketChannelConfig setBacklog(int i10);

    ServerSocketChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    ServerSocketChannelConfig setMaxMessagesPerRead(int i10);

    ServerSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    ServerSocketChannelConfig setPerformancePreferences(int i10, int i11, int i12);

    ServerSocketChannelConfig setReceiveBufferSize(int i10);

    ServerSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    ServerSocketChannelConfig setReuseAddress(boolean z10);

    ServerSocketChannelConfig setWriteBufferHighWaterMark(int i10);

    ServerSocketChannelConfig setWriteBufferLowWaterMark(int i10);

    ServerSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    ServerSocketChannelConfig setWriteSpinCount(int i10);
}
