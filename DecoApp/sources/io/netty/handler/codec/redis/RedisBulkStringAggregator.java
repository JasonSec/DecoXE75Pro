package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageAggregator;

public final class RedisBulkStringAggregator extends MessageAggregator<a, BulkStringHeaderRedisMessage, BulkStringRedisContent, FullBulkStringRedisMessage> {
    public RedisBulkStringAggregator() {
        super(536870912);
    }

    /* access modifiers changed from: protected */
    public FullBulkStringRedisMessage beginAggregation(BulkStringHeaderRedisMessage bulkStringHeaderRedisMessage, ByteBuf byteBuf) throws Exception {
        return new FullBulkStringRedisMessage(byteBuf);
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
        return aVar instanceof FullBulkStringRedisMessage;
    }

    /* access modifiers changed from: protected */
    public boolean isContentLengthInvalid(BulkStringHeaderRedisMessage bulkStringHeaderRedisMessage, int i10) throws Exception {
        return bulkStringHeaderRedisMessage.bulkStringLength() > i10;
    }

    /* access modifiers changed from: protected */
    public boolean isContentMessage(a aVar) throws Exception {
        return aVar instanceof BulkStringRedisContent;
    }

    /* access modifiers changed from: protected */
    public boolean isLastContentMessage(BulkStringRedisContent bulkStringRedisContent) throws Exception {
        return bulkStringRedisContent instanceof LastBulkStringRedisContent;
    }

    /* access modifiers changed from: protected */
    public boolean isStartMessage(a aVar) throws Exception {
        return (aVar instanceof BulkStringHeaderRedisMessage) && !isAggregated(aVar);
    }

    /* access modifiers changed from: protected */
    public Object newContinueResponse(BulkStringHeaderRedisMessage bulkStringHeaderRedisMessage, int i10, ChannelPipeline channelPipeline) throws Exception {
        return null;
    }
}
