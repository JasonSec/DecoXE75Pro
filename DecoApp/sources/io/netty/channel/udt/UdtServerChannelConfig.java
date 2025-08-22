package io.netty.channel.udt;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

@Deprecated
public interface UdtServerChannelConfig extends UdtChannelConfig {
    int getBacklog();

    UdtServerChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    UdtServerChannelConfig setAutoClose(boolean z10);

    UdtServerChannelConfig setAutoRead(boolean z10);

    UdtServerChannelConfig setBacklog(int i10);

    UdtServerChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    UdtServerChannelConfig setMaxMessagesPerRead(int i10);

    UdtServerChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    UdtServerChannelConfig setProtocolReceiveBufferSize(int i10);

    UdtServerChannelConfig setProtocolSendBufferSize(int i10);

    UdtServerChannelConfig setReceiveBufferSize(int i10);

    UdtServerChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    UdtServerChannelConfig setReuseAddress(boolean z10);

    UdtServerChannelConfig setSendBufferSize(int i10);

    UdtServerChannelConfig setSoLinger(int i10);

    UdtServerChannelConfig setSystemReceiveBufferSize(int i10);

    UdtServerChannelConfig setSystemSendBufferSize(int i10);

    UdtServerChannelConfig setWriteBufferHighWaterMark(int i10);

    UdtServerChannelConfig setWriteBufferLowWaterMark(int i10);

    UdtServerChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    UdtServerChannelConfig setWriteSpinCount(int i10);
}
