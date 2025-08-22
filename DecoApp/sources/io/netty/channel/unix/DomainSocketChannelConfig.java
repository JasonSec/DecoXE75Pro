package io.netty.channel.unix;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface DomainSocketChannelConfig extends ChannelConfig {
    DomainSocketReadMode getReadMode();

    DomainSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    DomainSocketChannelConfig setAutoClose(boolean z10);

    DomainSocketChannelConfig setAutoRead(boolean z10);

    DomainSocketChannelConfig setConnectTimeoutMillis(int i10);

    @Deprecated
    DomainSocketChannelConfig setMaxMessagesPerRead(int i10);

    DomainSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    DomainSocketChannelConfig setReadMode(DomainSocketReadMode domainSocketReadMode);

    DomainSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    @Deprecated
    DomainSocketChannelConfig setWriteBufferHighWaterMark(int i10);

    @Deprecated
    DomainSocketChannelConfig setWriteBufferLowWaterMark(int i10);

    DomainSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    DomainSocketChannelConfig setWriteSpinCount(int i10);
}
