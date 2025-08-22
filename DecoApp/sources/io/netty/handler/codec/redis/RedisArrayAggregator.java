package io.netty.handler.codec.redis;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import org.xbill.DNS.TTL;

public final class RedisArrayAggregator extends MessageToMessageDecoder<a> {
    private final Deque<AggregateState> depths = new ArrayDeque(4);

    private static final class AggregateState {
        /* access modifiers changed from: private */
        public final List<a> children;
        /* access modifiers changed from: private */
        public final int length;

        AggregateState(int i10) {
            this.length = i10;
            this.children = new ArrayList(i10);
        }
    }

    private a decodeRedisArrayHeader(ArrayHeaderRedisMessage arrayHeaderRedisMessage) {
        if (arrayHeaderRedisMessage.isNull()) {
            return ArrayRedisMessage.NULL_INSTANCE;
        }
        if (arrayHeaderRedisMessage.length() == 0) {
            return ArrayRedisMessage.EMPTY_INSTANCE;
        }
        if (arrayHeaderRedisMessage.length() <= 0) {
            throw new CodecException("bad length: " + arrayHeaderRedisMessage.length());
        } else if (arrayHeaderRedisMessage.length() <= TTL.MAX_VALUE) {
            this.depths.push(new AggregateState((int) arrayHeaderRedisMessage.length()));
            return null;
        } else {
            throw new CodecException("this codec doesn't support longer length than 2147483647");
        }
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, a aVar, List<Object> list) throws Exception {
        if (aVar instanceof ArrayHeaderRedisMessage) {
            aVar = decodeRedisArrayHeader((ArrayHeaderRedisMessage) aVar);
            if (aVar == null) {
                return;
            }
        } else {
            ReferenceCountUtil.retain(aVar);
        }
        while (!this.depths.isEmpty()) {
            AggregateState peek = this.depths.peek();
            peek.children.add(aVar);
            if (peek.children.size() == peek.length) {
                aVar = new ArrayRedisMessage((List<a>) peek.children);
                this.depths.pop();
            } else {
                return;
            }
        }
        list.add(aVar);
    }
}
