package io.netty.channel.udt;

import com.barchart.udt.nio.ChannelUDT;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelOption;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;
import java.io.IOException;
import java.util.Map;

@Deprecated
public class DefaultUdtServerChannelConfig extends DefaultUdtChannelConfig implements UdtServerChannelConfig {
    private volatile int backlog = 64;

    public DefaultUdtServerChannelConfig(UdtChannel udtChannel, ChannelUDT channelUDT, boolean z10) throws IOException {
        super(udtChannel, channelUDT, z10);
        if (z10) {
            apply(channelUDT);
        }
    }

    /* access modifiers changed from: protected */
    public void apply(ChannelUDT channelUDT) throws IOException {
    }

    public int getBacklog() {
        return this.backlog;
    }

    public <T> T getOption(ChannelOption<T> channelOption) {
        return channelOption == ChannelOption.SO_BACKLOG ? Integer.valueOf(getBacklog()) : super.getOption(channelOption);
    }

    public Map<ChannelOption<?>, Object> getOptions() {
        return getOptions(super.getOptions(), ChannelOption.SO_BACKLOG);
    }

    public UdtServerChannelConfig setAllocator(ByteBufAllocator byteBufAllocator) {
        super.setAllocator(byteBufAllocator);
        return this;
    }

    public UdtServerChannelConfig setAutoClose(boolean z10) {
        super.setAutoClose(z10);
        return this;
    }

    public UdtServerChannelConfig setAutoRead(boolean z10) {
        super.setAutoRead(z10);
        return this;
    }

    public UdtServerChannelConfig setBacklog(int i10) {
        this.backlog = i10;
        return this;
    }

    public UdtServerChannelConfig setConnectTimeoutMillis(int i10) {
        super.setConnectTimeoutMillis(i10);
        return this;
    }

    @Deprecated
    public UdtServerChannelConfig setMaxMessagesPerRead(int i10) {
        super.setMaxMessagesPerRead(i10);
        return this;
    }

    public UdtServerChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
        super.setMessageSizeEstimator(messageSizeEstimator);
        return this;
    }

    public <T> boolean setOption(ChannelOption<T> channelOption, T t10) {
        validate(channelOption, t10);
        if (channelOption != ChannelOption.SO_BACKLOG) {
            return super.setOption(channelOption, t10);
        }
        setBacklog(((Integer) t10).intValue());
        return true;
    }

    public UdtServerChannelConfig setProtocolReceiveBufferSize(int i10) {
        super.setProtocolReceiveBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setProtocolSendBufferSize(int i10) {
        super.setProtocolSendBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setReceiveBufferSize(int i10) {
        super.setReceiveBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
        super.setRecvByteBufAllocator(recvByteBufAllocator);
        return this;
    }

    public UdtServerChannelConfig setReuseAddress(boolean z10) {
        super.setReuseAddress(z10);
        return this;
    }

    public UdtServerChannelConfig setSendBufferSize(int i10) {
        super.setSendBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setSoLinger(int i10) {
        super.setSoLinger(i10);
        return this;
    }

    public UdtServerChannelConfig setSystemReceiveBufferSize(int i10) {
        super.setSystemReceiveBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setSystemSendBufferSize(int i10) {
        super.setSystemSendBufferSize(i10);
        return this;
    }

    public UdtServerChannelConfig setWriteBufferHighWaterMark(int i10) {
        super.setWriteBufferHighWaterMark(i10);
        return this;
    }

    public UdtServerChannelConfig setWriteBufferLowWaterMark(int i10) {
        super.setWriteBufferLowWaterMark(i10);
        return this;
    }

    public UdtServerChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark) {
        super.setWriteBufferWaterMark(writeBufferWaterMark);
        return this;
    }

    public UdtServerChannelConfig setWriteSpinCount(int i10) {
        super.setWriteSpinCount(i10);
        return this;
    }
}
