package io.netty.channel.socket.oio;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.ServerSocketChannelConfig;

@Deprecated
public interface OioServerSocketChannelConfig extends ServerSocketChannelConfig {
    int getSoTimeout();

    OioServerSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    OioServerSocketChannelConfig setAutoClose(boolean z10);

    OioServerSocketChannelConfig setAutoRead(boolean z10);

    OioServerSocketChannelConfig setBacklog(int i10);

    OioServerSocketChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    OioServerSocketChannelConfig setMaxMessagesPerRead(int i10);

    OioServerSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    OioServerSocketChannelConfig setPerformancePreferences(int i10, int i11, int i12);

    OioServerSocketChannelConfig setReceiveBufferSize(int i10);

    OioServerSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    OioServerSocketChannelConfig setReuseAddress(boolean z10);

    OioServerSocketChannelConfig setSoTimeout(int i10);

    OioServerSocketChannelConfig setWriteBufferHighWaterMark(int i10);

    OioServerSocketChannelConfig setWriteBufferLowWaterMark(int i10);

    OioServerSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    OioServerSocketChannelConfig setWriteSpinCount(int i10);
}
