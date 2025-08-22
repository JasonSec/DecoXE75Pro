package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageAggregator;
import org.xbill.DNS.TTL;

public class StompSubframeAggregator extends MessageAggregator<a, StompHeadersSubframe, StompContentSubframe, StompFrame> {
    public StompSubframeAggregator(int i10) {
        super(i10);
    }

    /* access modifiers changed from: protected */
    public StompFrame beginAggregation(StompHeadersSubframe stompHeadersSubframe, ByteBuf byteBuf) throws Exception {
        DefaultStompFrame defaultStompFrame = new DefaultStompFrame(stompHeadersSubframe.command(), byteBuf);
        defaultStompFrame.headers().set(stompHeadersSubframe.headers());
        return defaultStompFrame;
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
        return aVar instanceof StompFrame;
    }

    /* access modifiers changed from: protected */
    public boolean isContentLengthInvalid(StompHeadersSubframe stompHeadersSubframe, int i10) {
        return ((int) Math.min(TTL.MAX_VALUE, stompHeadersSubframe.headers().getLong(StompHeaders.CONTENT_LENGTH, -1))) > i10;
    }

    /* access modifiers changed from: protected */
    public boolean isContentMessage(a aVar) throws Exception {
        return aVar instanceof StompContentSubframe;
    }

    /* access modifiers changed from: protected */
    public boolean isLastContentMessage(StompContentSubframe stompContentSubframe) throws Exception {
        return stompContentSubframe instanceof LastStompContentSubframe;
    }

    /* access modifiers changed from: protected */
    public boolean isStartMessage(a aVar) throws Exception {
        return aVar instanceof StompHeadersSubframe;
    }

    /* access modifiers changed from: protected */
    public Object newContinueResponse(StompHeadersSubframe stompHeadersSubframe, int i10, ChannelPipeline channelPipeline) {
        return null;
    }
}
