package io.netty.channel.sctp;

import com.sun.nio.sctp.SctpStandardSocketOptions;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface SctpChannelConfig extends ChannelConfig {
    SctpStandardSocketOptions.InitMaxStreams getInitMaxStreams();

    int getReceiveBufferSize();

    int getSendBufferSize();

    boolean isSctpNoDelay();

    SctpChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    SctpChannelConfig setAutoClose(boolean z10);

    SctpChannelConfig setAutoRead(boolean z10);

    SctpChannelConfig setConnectTimeoutMillis(int i10);

    SctpChannelConfig setInitMaxStreams(SctpStandardSocketOptions.InitMaxStreams initMaxStreams);

    @Deprecated
    SctpChannelConfig setMaxMessagesPerRead(int i10);

    SctpChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    SctpChannelConfig setReceiveBufferSize(int i10);

    SctpChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    SctpChannelConfig setSctpNoDelay(boolean z10);

    SctpChannelConfig setSendBufferSize(int i10);

    SctpChannelConfig setWriteBufferHighWaterMark(int i10);

    SctpChannelConfig setWriteBufferLowWaterMark(int i10);

    SctpChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    SctpChannelConfig setWriteSpinCount(int i10);
}
