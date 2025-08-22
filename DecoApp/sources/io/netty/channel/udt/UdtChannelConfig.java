package io.netty.channel.udt;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

@Deprecated
public interface UdtChannelConfig extends ChannelConfig {
    int getProtocolReceiveBufferSize();

    int getProtocolSendBufferSize();

    int getReceiveBufferSize();

    int getSendBufferSize();

    int getSoLinger();

    int getSystemReceiveBufferSize();

    int getSystemSendBufferSize();

    boolean isReuseAddress();

    UdtChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    UdtChannelConfig setAutoClose(boolean z10);

    UdtChannelConfig setAutoRead(boolean z10);

    UdtChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    UdtChannelConfig setMaxMessagesPerRead(int i10);

    UdtChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    UdtChannelConfig setProtocolReceiveBufferSize(int i10);

    UdtChannelConfig setProtocolSendBufferSize(int i10);

    UdtChannelConfig setReceiveBufferSize(int i10);

    UdtChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    UdtChannelConfig setReuseAddress(boolean z10);

    UdtChannelConfig setSendBufferSize(int i10);

    UdtChannelConfig setSoLinger(int i10);

    UdtChannelConfig setSystemReceiveBufferSize(int i10);

    UdtChannelConfig setSystemSendBufferSize(int i10);

    UdtChannelConfig setWriteBufferHighWaterMark(int i10);

    UdtChannelConfig setWriteBufferLowWaterMark(int i10);

    UdtChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    UdtChannelConfig setWriteSpinCount(int i10);
}
