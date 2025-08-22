package io.netty.channel.unix;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface DomainDatagramChannelConfig extends ChannelConfig {
    int getSendBufferSize();

    DomainDatagramChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    DomainDatagramChannelConfig setAutoClose(boolean z10);

    DomainDatagramChannelConfig setAutoRead(boolean z10);

    DomainDatagramChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    DomainDatagramChannelConfig setMaxMessagesPerRead(int i10);

    DomainDatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    DomainDatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    DomainDatagramChannelConfig setSendBufferSize(int i10);

    DomainDatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    DomainDatagramChannelConfig setWriteSpinCount(int i10);
}
