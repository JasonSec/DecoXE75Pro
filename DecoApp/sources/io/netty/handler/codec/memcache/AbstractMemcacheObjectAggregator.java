package io.netty.handler.codec.memcache;

import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageAggregator;
import io.netty.handler.codec.memcache.MemcacheMessage;

public abstract class AbstractMemcacheObjectAggregator<H extends MemcacheMessage> extends MessageAggregator<a, H, MemcacheContent, FullMemcacheMessage> {
    protected AbstractMemcacheObjectAggregator(int i10) {
        super(i10);
    }

    /* access modifiers changed from: protected */
    public boolean closeAfterContinueResponse(Object obj) throws Exception {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public boolean ignoreContentAfterContinueResponse(Object obj) throws Exception {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public boolean isAggregated(a aVar) throws Exception {
        return aVar instanceof FullMemcacheMessage;
    }

    /* access modifiers changed from: protected */
    public boolean isContentLengthInvalid(H h10, int i10) {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean isContentMessage(a aVar) throws Exception {
        return aVar instanceof MemcacheContent;
    }

    /* access modifiers changed from: protected */
    public boolean isLastContentMessage(MemcacheContent memcacheContent) throws Exception {
        return memcacheContent instanceof LastMemcacheContent;
    }

    /* access modifiers changed from: protected */
    public Object newContinueResponse(H h10, int i10, ChannelPipeline channelPipeline) {
        return null;
    }
}
