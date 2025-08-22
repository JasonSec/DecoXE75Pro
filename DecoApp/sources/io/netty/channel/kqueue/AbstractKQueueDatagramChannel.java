package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import java.io.IOException;

abstract class AbstractKQueueDatagramChannel extends AbstractKQueueChannel {
    private static final ChannelMetadata METADATA = new ChannelMetadata(true, 16);

    AbstractKQueueDatagramChannel(Channel channel, BsdSocket bsdSocket, boolean z10) {
        super(channel, bsdSocket, z10);
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object current;
        boolean z10;
        int maxMessagesPerWrite = maxMessagesPerWrite();
        while (maxMessagesPerWrite > 0 && (current = channelOutboundBuffer.current()) != null) {
            try {
                int writeSpinCount = config().getWriteSpinCount();
                while (true) {
                    if (writeSpinCount <= 0) {
                        z10 = false;
                        break;
                    } else if (doWriteMessage(current)) {
                        z10 = true;
                        break;
                    } else {
                        writeSpinCount--;
                    }
                }
                if (!z10) {
                    break;
                }
                channelOutboundBuffer.remove();
                maxMessagesPerWrite--;
            } catch (IOException e10) {
                maxMessagesPerWrite--;
                channelOutboundBuffer.remove(e10);
            }
        }
        writeFilter(!channelOutboundBuffer.isEmpty());
    }

    /* access modifiers changed from: protected */
    public abstract boolean doWriteMessage(Object obj) throws Exception;

    public ChannelMetadata metadata() {
        return METADATA;
    }
}
