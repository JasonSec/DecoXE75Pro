package io.netty.channel.socket.oio;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.SocketChannelConfig;

@Deprecated
public interface OioSocketChannelConfig extends SocketChannelConfig {
    int getSoTimeout();

    OioSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    OioSocketChannelConfig setAllowHalfClosure(boolean z10);

    OioSocketChannelConfig setAutoClose(boolean z10);

    OioSocketChannelConfig setAutoRead(boolean z10);

    OioSocketChannelConfig setConnectTimeoutMillis(int i10);

    OioSocketChannelConfig setKeepAlive(boolean z10);

    @Deprecated
    OioSocketChannelConfig setMaxMessagesPerRead(int i10);

    OioSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    OioSocketChannelConfig setPerformancePreferences(int i10, int i11, int i12);

    OioSocketChannelConfig setReceiveBufferSize(int i10);

    OioSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    OioSocketChannelConfig setReuseAddress(boolean z10);

    OioSocketChannelConfig setSendBufferSize(int i10);

    OioSocketChannelConfig setSoLinger(int i10);

    OioSocketChannelConfig setSoTimeout(int i10);

    OioSocketChannelConfig setTcpNoDelay(boolean z10);

    OioSocketChannelConfig setTrafficClass(int i10);

    OioSocketChannelConfig setWriteBufferHighWaterMark(int i10);

    OioSocketChannelConfig setWriteBufferLowWaterMark(int i10);

    OioSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    OioSocketChannelConfig setWriteSpinCount(int i10);
}
