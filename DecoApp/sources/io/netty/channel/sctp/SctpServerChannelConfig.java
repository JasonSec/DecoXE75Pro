package io.netty.channel.sctp;

import com.sun.nio.sctp.SctpStandardSocketOptions;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

public interface SctpServerChannelConfig extends ChannelConfig {
    int getBacklog();

    SctpStandardSocketOptions.InitMaxStreams getInitMaxStreams();

    int getReceiveBufferSize();

    int getSendBufferSize();

    SctpServerChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    SctpServerChannelConfig setAutoClose(boolean z10);

    SctpServerChannelConfig setAutoRead(boolean z10);

    SctpServerChannelConfig setBacklog(int i10);

    SctpServerChannelConfig setConnectTimeoutMillis(int i10);

    SctpServerChannelConfig setInitMaxStreams(SctpStandardSocketOptions.InitMaxStreams initMaxStreams);

    @Deprecated
    SctpServerChannelConfig setMaxMessagesPerRead(int i10);

    SctpServerChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    SctpServerChannelConfig setReceiveBufferSize(int i10);

    SctpServerChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    SctpServerChannelConfig setSendBufferSize(int i10);

    SctpServerChannelConfig setWriteBufferHighWaterMark(int i10);

    SctpServerChannelConfig setWriteBufferLowWaterMark(int i10);

    SctpServerChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    SctpServerChannelConfig setWriteSpinCount(int i10);
}
