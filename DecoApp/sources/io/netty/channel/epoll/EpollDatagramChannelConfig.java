package io.netty.channel.epoll;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.DatagramChannelConfig;
import io.netty.channel.unix.UnixChannelOption;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Map;

public final class EpollDatagramChannelConfig extends EpollChannelConfig implements DatagramChannelConfig {
    private boolean activeOnOpen;
    private volatile boolean gro;
    private volatile int maxDatagramSize;

    EpollDatagramChannelConfig(EpollDatagramChannel epollDatagramChannel) {
        super(epollDatagramChannel, new FixedRecvByteBufAllocator(2048));
    }

    private void setActiveOnOpen(boolean z10) {
        if (!this.channel.isRegistered()) {
            this.activeOnOpen = z10;
            return;
        }
        throw new IllegalStateException("Can only changed before channel was registered");
    }

    /* access modifiers changed from: package-private */
    public boolean getActiveOnOpen() {
        return this.activeOnOpen;
    }

    public InetAddress getInterface() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getInterface();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getMaxDatagramPayloadSize() {
        return this.maxDatagramSize;
    }

    public NetworkInterface getNetworkInterface() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getNetworkInterface();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public <T> T getOption(ChannelOption<T> channelOption) {
        return channelOption == ChannelOption.SO_BROADCAST ? Boolean.valueOf(isBroadcast()) : channelOption == ChannelOption.SO_RCVBUF ? Integer.valueOf(getReceiveBufferSize()) : channelOption == ChannelOption.SO_SNDBUF ? Integer.valueOf(getSendBufferSize()) : channelOption == ChannelOption.SO_REUSEADDR ? Boolean.valueOf(isReuseAddress()) : channelOption == ChannelOption.IP_MULTICAST_LOOP_DISABLED ? Boolean.valueOf(isLoopbackModeDisabled()) : channelOption == ChannelOption.IP_MULTICAST_ADDR ? getInterface() : channelOption == ChannelOption.IP_MULTICAST_IF ? getNetworkInterface() : channelOption == ChannelOption.IP_MULTICAST_TTL ? Integer.valueOf(getTimeToLive()) : channelOption == ChannelOption.IP_TOS ? Integer.valueOf(getTrafficClass()) : channelOption == ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION ? Boolean.valueOf(this.activeOnOpen) : channelOption == UnixChannelOption.SO_REUSEPORT ? Boolean.valueOf(isReusePort()) : channelOption == EpollChannelOption.IP_TRANSPARENT ? Boolean.valueOf(isIpTransparent()) : channelOption == EpollChannelOption.IP_FREEBIND ? Boolean.valueOf(isFreeBind()) : channelOption == EpollChannelOption.IP_RECVORIGDSTADDR ? Boolean.valueOf(isIpRecvOrigDestAddr()) : channelOption == EpollChannelOption.MAX_DATAGRAM_PAYLOAD_SIZE ? Integer.valueOf(getMaxDatagramPayloadSize()) : channelOption == EpollChannelOption.UDP_GRO ? Boolean.valueOf(isUdpGro()) : super.getOption(channelOption);
    }

    public Map<ChannelOption<?>, Object> getOptions() {
        return getOptions(super.getOptions(), ChannelOption.SO_BROADCAST, ChannelOption.SO_RCVBUF, ChannelOption.SO_SNDBUF, ChannelOption.SO_REUSEADDR, ChannelOption.IP_MULTICAST_LOOP_DISABLED, ChannelOption.IP_MULTICAST_ADDR, ChannelOption.IP_MULTICAST_IF, ChannelOption.IP_MULTICAST_TTL, ChannelOption.IP_TOS, ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION, UnixChannelOption.SO_REUSEPORT, EpollChannelOption.IP_FREEBIND, EpollChannelOption.IP_TRANSPARENT, EpollChannelOption.IP_RECVORIGDSTADDR, EpollChannelOption.MAX_DATAGRAM_PAYLOAD_SIZE, EpollChannelOption.UDP_GRO);
    }

    public int getReceiveBufferSize() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getReceiveBufferSize();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getSendBufferSize() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getSendBufferSize();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getTimeToLive() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getTimeToLive();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getTrafficClass() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.getTrafficClass();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isBroadcast() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isBroadcast();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isFreeBind() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isIpFreeBind();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isIpRecvOrigDestAddr() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isIpRecvOrigDestAddr();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isIpTransparent() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isIpTransparent();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isLoopbackModeDisabled() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isLoopbackModeDisabled();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isReuseAddress() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isReuseAddress();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isReusePort() {
        try {
            return ((EpollDatagramChannel) this.channel).socket.isReusePort();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isUdpGro() {
        return this.gro;
    }

    public EpollDatagramChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
        super.setAllocator(byteBufAllocator);
        return this;
    }

    public EpollDatagramChannelConfig setAutoClose(boolean z10) {
        super.setAutoClose(z10);
        return this;
    }

    public EpollDatagramChannelConfig setAutoRead(boolean z10) {
        super.setAutoRead(z10);
        return this;
    }

    public EpollDatagramChannelConfig setBroadcast(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setBroadcast(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setConnectTimeoutMillis(int i10) {
        super.setConnectTimeoutMillis(i10);
        return this;
    }

    public EpollDatagramChannelConfig setEpollMode(EpollMode epollMode) {
        super.setEpollMode(epollMode);
        return this;
    }

    public EpollDatagramChannelConfig setFreeBind(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setIpFreeBind(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setInterface(InetAddress inetAddress) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setInterface(inetAddress);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setIpRecvOrigDestAddr(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setIpRecvOrigDestAddr(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setIpTransparent(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setIpTransparent(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public DatagramChannelConfig setLoopbackModeDisabled(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setLoopbackModeDisabled(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setMaxDatagramPayloadSize(int i10) {
        this.maxDatagramSize = ObjectUtil.checkPositiveOrZero(i10, "maxDatagramSize");
        return this;
    }

    @Deprecated
    public EpollDatagramChannelConfig setMaxMessagesPerRead(int i10) {
        super.setMaxMessagesPerRead(i10);
        return this;
    }

    public EpollDatagramChannelConfig setMaxMessagesPerWrite(int i10) {
        super.setMaxMessagesPerWrite(i10);
        return this;
    }

    public EpollDatagramChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
        super.setMessageSizeEstimator(messageSizeEstimator);
        return this;
    }

    public EpollDatagramChannelConfig setNetworkInterface(NetworkInterface networkInterface) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setNetworkInterface(networkInterface);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
        validate(channelOption, t10);
        if (channelOption == ChannelOption.SO_BROADCAST) {
            setBroadcast(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.SO_RCVBUF) {
            setReceiveBufferSize(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.SO_SNDBUF) {
            setSendBufferSize(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.SO_REUSEADDR) {
            setReuseAddress(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.IP_MULTICAST_LOOP_DISABLED) {
            setLoopbackModeDisabled(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.IP_MULTICAST_ADDR) {
            setInterface((InetAddress) t10);
            return true;
        } else if (channelOption == ChannelOption.IP_MULTICAST_IF) {
            setNetworkInterface((NetworkInterface) t10);
            return true;
        } else if (channelOption == ChannelOption.IP_MULTICAST_TTL) {
            setTimeToLive(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.IP_TOS) {
            setTrafficClass(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION) {
            setActiveOnOpen(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == UnixChannelOption.SO_REUSEPORT) {
            setReusePort(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == EpollChannelOption.IP_FREEBIND) {
            setFreeBind(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == EpollChannelOption.IP_TRANSPARENT) {
            setIpTransparent(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == EpollChannelOption.IP_RECVORIGDSTADDR) {
            setIpRecvOrigDestAddr(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == EpollChannelOption.MAX_DATAGRAM_PAYLOAD_SIZE) {
            setMaxDatagramPayloadSize(((Integer) t10).intValue());
            return true;
        } else if (channelOption != EpollChannelOption.UDP_GRO) {
            return super.setOption(channelOption, t10);
        } else {
            setUdpGro(((Boolean) t10).booleanValue());
            return true;
        }
    }

    public EpollDatagramChannelConfig setReceiveBufferSize(int i10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setReceiveBufferSize(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
        super.setRecvByteBufAllocator(recvByteBufAllocator);
        return this;
    }

    public EpollDatagramChannelConfig setReuseAddress(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setReuseAddress(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setReusePort(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setReusePort(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setSendBufferSize(int i10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setSendBufferSize(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setTimeToLive(int i10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setTimeToLive(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setTrafficClass(int i10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setTrafficClass(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public EpollDatagramChannelConfig setUdpGro(boolean z10) {
        try {
            ((EpollDatagramChannel) this.channel).socket.setUdpGro(z10);
            this.gro = z10;
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    @Deprecated
    public EpollDatagramChannelConfig setWriteBufferHighWaterMark(int i10) {
        super.setWriteBufferHighWaterMark(i10);
        return this;
    }

    @Deprecated
    public EpollDatagramChannelConfig setWriteBufferLowWaterMark(int i10) {
        super.setWriteBufferLowWaterMark(i10);
        return this;
    }

    public EpollDatagramChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
        super.setWriteBufferWaterMark(writeBufferWaterMark);
        return this;
    }

    public EpollDatagramChannelConfig setWriteSpinCount(int i10) {
        super.setWriteSpinCount(i10);
        return this;
    }
}
