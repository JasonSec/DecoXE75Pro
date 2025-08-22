package io.netty.channel.socket;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import java.net.InetAddress;
import java.net.NetworkInterface;

public interface DatagramChannelConfig extends ChannelConfig {
    InetAddress getInterface();

    NetworkInterface getNetworkInterface();

    int getReceiveBufferSize();

    int getSendBufferSize();

    int getTimeToLive();

    int getTrafficClass();

    boolean isBroadcast();

    boolean isLoopbackModeDisabled();

    boolean isReuseAddress();

    DatagramChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    DatagramChannelConfig setAutoClose(boolean z10);

    DatagramChannelConfig setAutoRead(boolean z10);

    DatagramChannelConfig setBroadcast(boolean z10);

    DatagramChannelConfig setConnectTimeoutMillis(int i10);

    DatagramChannelConfig setInterface(InetAddress inetAddress);

    DatagramChannelConfig setLoopbackModeDisabled(boolean z10);

    @Deprecated
    DatagramChannelConfig setMaxMessagesPerRead(int i10);

    DatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    DatagramChannelConfig setNetworkInterface(NetworkInterface networkInterface);

    DatagramChannelConfig setReceiveBufferSize(int i10);

    DatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    DatagramChannelConfig setReuseAddress(boolean z10);

    DatagramChannelConfig setSendBufferSize(int i10);

    DatagramChannelConfig setTimeToLive(int i10);

    DatagramChannelConfig setTrafficClass(int i10);

    DatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    DatagramChannelConfig setWriteSpinCount(int i10);
}
