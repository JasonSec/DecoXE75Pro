package io.netty.channel.kqueue;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelOption;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.util.Map;

public final class KQueueSocketChannelConfig extends KQueueChannelConfig implements SocketChannelConfig {
    private volatile boolean allowHalfClosure;
    private volatile boolean tcpFastopen;

    KQueueSocketChannelConfig(KQueueSocketChannel kQueueSocketChannel) {
        super(kQueueSocketChannel);
        if (PlatformDependent.canEnableTcpNoDelayByDefault()) {
            setTcpNoDelay(true);
        }
        calculateMaxBytesPerGatheringWrite();
    }

    private void calculateMaxBytesPerGatheringWrite() {
        int sendBufferSize = getSendBufferSize() << 1;
        if (sendBufferSize > 0) {
            setMaxBytesPerGatheringWrite((long) sendBufferSize);
        }
    }

    public <T> T getOption(ChannelOption<T> channelOption) {
        return channelOption == ChannelOption.SO_RCVBUF ? Integer.valueOf(getReceiveBufferSize()) : channelOption == ChannelOption.SO_SNDBUF ? Integer.valueOf(getSendBufferSize()) : channelOption == ChannelOption.TCP_NODELAY ? Boolean.valueOf(isTcpNoDelay()) : channelOption == ChannelOption.SO_KEEPALIVE ? Boolean.valueOf(isKeepAlive()) : channelOption == ChannelOption.SO_REUSEADDR ? Boolean.valueOf(isReuseAddress()) : channelOption == ChannelOption.SO_LINGER ? Integer.valueOf(getSoLinger()) : channelOption == ChannelOption.IP_TOS ? Integer.valueOf(getTrafficClass()) : channelOption == ChannelOption.ALLOW_HALF_CLOSURE ? Boolean.valueOf(isAllowHalfClosure()) : channelOption == KQueueChannelOption.SO_SNDLOWAT ? Integer.valueOf(getSndLowAt()) : channelOption == KQueueChannelOption.TCP_NOPUSH ? Boolean.valueOf(isTcpNoPush()) : channelOption == ChannelOption.TCP_FASTOPEN_CONNECT ? Boolean.valueOf(isTcpFastOpenConnect()) : super.getOption(channelOption);
    }

    public Map<ChannelOption<?>, Object> getOptions() {
        return getOptions(super.getOptions(), ChannelOption.SO_RCVBUF, ChannelOption.SO_SNDBUF, ChannelOption.TCP_NODELAY, ChannelOption.SO_KEEPALIVE, ChannelOption.SO_REUSEADDR, ChannelOption.SO_LINGER, ChannelOption.IP_TOS, ChannelOption.ALLOW_HALF_CLOSURE, KQueueChannelOption.SO_SNDLOWAT, KQueueChannelOption.TCP_NOPUSH);
    }

    public int getReceiveBufferSize() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.getReceiveBufferSize();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getSendBufferSize() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.getSendBufferSize();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getSndLowAt() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.getSndLowAt();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getSoLinger() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.getSoLinger();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public int getTrafficClass() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.getTrafficClass();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isAllowHalfClosure() {
        return this.allowHalfClosure;
    }

    public boolean isKeepAlive() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.isKeepAlive();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isReuseAddress() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.isReuseAddress();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isTcpFastOpenConnect() {
        return this.tcpFastopen;
    }

    public boolean isTcpNoDelay() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.isTcpNoDelay();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public boolean isTcpNoPush() {
        try {
            return ((KQueueSocketChannel) this.channel).socket.isTcpNoPush();
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
        super.setAllocator(byteBufAllocator);
        return this;
    }

    public KQueueSocketChannelConfig setAllowHalfClosure(boolean z10) {
        this.allowHalfClosure = z10;
        return this;
    }

    public KQueueSocketChannelConfig setAutoClose(boolean z10) {
        super.setAutoClose(z10);
        return this;
    }

    public KQueueSocketChannelConfig setAutoRead(boolean z10) {
        super.setAutoRead(z10);
        return this;
    }

    public KQueueSocketChannelConfig setConnectTimeoutMillis(int i10) {
        super.setConnectTimeoutMillis(i10);
        return this;
    }

    public KQueueSocketChannelConfig setKeepAlive(boolean z10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setKeepAlive(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    @Deprecated
    public KQueueSocketChannelConfig setMaxMessagesPerRead(int i10) {
        super.setMaxMessagesPerRead(i10);
        return this;
    }

    public KQueueSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
        super.setMessageSizeEstimator(messageSizeEstimator);
        return this;
    }

    public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
        validate(channelOption, t10);
        if (channelOption == ChannelOption.SO_RCVBUF) {
            setReceiveBufferSize(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.SO_SNDBUF) {
            setSendBufferSize(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.TCP_NODELAY) {
            setTcpNoDelay(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.SO_KEEPALIVE) {
            setKeepAlive(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.SO_REUSEADDR) {
            setReuseAddress(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == ChannelOption.SO_LINGER) {
            setSoLinger(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.IP_TOS) {
            setTrafficClass(((Integer) t10).intValue());
            return true;
        } else if (channelOption == ChannelOption.ALLOW_HALF_CLOSURE) {
            setAllowHalfClosure(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption == KQueueChannelOption.SO_SNDLOWAT) {
            setSndLowAt(((Integer) t10).intValue());
            return true;
        } else if (channelOption == KQueueChannelOption.TCP_NOPUSH) {
            setTcpNoPush(((Boolean) t10).booleanValue());
            return true;
        } else if (channelOption != ChannelOption.TCP_FASTOPEN_CONNECT) {
            return super.setOption(channelOption, t10);
        } else {
            setTcpFastOpenConnect(((Boolean) t10).booleanValue());
            return true;
        }
    }

    public KQueueSocketChannelConfig setPerformancePreferences(int i10, int i11, int i12) {
        return this;
    }

    public KQueueSocketChannelConfig setRcvAllocTransportProvidesGuess(boolean z10) {
        super.setRcvAllocTransportProvidesGuess(z10);
        return this;
    }

    public KQueueSocketChannelConfig setReceiveBufferSize(int i10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setReceiveBufferSize(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
        super.setRecvByteBufAllocator(recvByteBufAllocator);
        return this;
    }

    public KQueueSocketChannelConfig setReuseAddress(boolean z10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setReuseAddress(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setSendBufferSize(int i10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setSendBufferSize(i10);
            calculateMaxBytesPerGatheringWrite();
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public void setSndLowAt(int i10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setSndLowAt(i10);
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setSoLinger(int i10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setSoLinger(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setTcpFastOpenConnect(boolean z10) {
        this.tcpFastopen = z10;
        return this;
    }

    public KQueueSocketChannelConfig setTcpNoDelay(boolean z10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setTcpNoDelay(z10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public void setTcpNoPush(boolean z10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setTcpNoPush(z10);
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    public KQueueSocketChannelConfig setTrafficClass(int i10) {
        try {
            ((KQueueSocketChannel) this.channel).socket.setTrafficClass(i10);
            return this;
        } catch (IOException e10) {
            throw new ChannelException((Throwable) e10);
        }
    }

    @Deprecated
    public KQueueSocketChannelConfig setWriteBufferHighWaterMark(int i10) {
        super.setWriteBufferHighWaterMark(i10);
        return this;
    }

    @Deprecated
    public KQueueSocketChannelConfig setWriteBufferLowWaterMark(int i10) {
        super.setWriteBufferLowWaterMark(i10);
        return this;
    }

    public KQueueSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
        super.setWriteBufferWaterMark(writeBufferWaterMark);
        return this;
    }

    public KQueueSocketChannelConfig setWriteSpinCount(int i10) {
        super.setWriteSpinCount(i10);
        return this;
    }
}
