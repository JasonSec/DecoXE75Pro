package io.netty.channel.socket.oio;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.DatagramChannelConfig;
import java.net.InetAddress;
import java.net.NetworkInterface;

@Deprecated
public interface OioDatagramChannelConfig extends DatagramChannelConfig {
    int getSoTimeout();

    OioDatagramChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    OioDatagramChannelConfig setAutoClose(boolean z10);

    OioDatagramChannelConfig setAutoRead(boolean z10);

    OioDatagramChannelConfig setBroadcast(boolean z10);

    OioDatagramChannelConfig setConnectTimeoutMillis(int i10);

    OioDatagramChannelConfig setInterface(InetAddress inetAddress);

    OioDatagramChannelConfig setLoopbackModeDisabled(boolean z10);

    OioDatagramChannelConfig setMaxMessagesPerRead(int i10);

    OioDatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    OioDatagramChannelConfig setNetworkInterface(NetworkInterface networkInterface);

    OioDatagramChannelConfig setReceiveBufferSize(int i10);

    OioDatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    OioDatagramChannelConfig setReuseAddress(boolean z10);

    OioDatagramChannelConfig setSendBufferSize(int i10);

    OioDatagramChannelConfig setSoTimeout(int i10);

    OioDatagramChannelConfig setTimeToLive(int i10);

    OioDatagramChannelConfig setTrafficClass(int i10);

    OioDatagramChannelConfig setWriteBufferHighWaterMark(int i10);

    OioDatagramChannelConfig setWriteBufferLowWaterMark(int i10);

    OioDatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    OioDatagramChannelConfig setWriteSpinCount(int i10);
}
