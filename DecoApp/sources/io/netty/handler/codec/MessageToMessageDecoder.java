package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

public abstract class MessageToMessageDecoder<I> extends ChannelInboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    protected MessageToMessageDecoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageDecoder.class, "I");
    }

    protected MessageToMessageDecoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }

    public boolean acceptInboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        CodecOutputList newInstance = CodecOutputList.newInstance();
        int i10 = 0;
        try {
            if (acceptInboundMessage(obj)) {
                decode(channelHandlerContext, obj, newInstance);
                ReferenceCountUtil.release(obj);
            } else {
                newInstance.add(obj);
            }
            try {
                int size = newInstance.size();
                while (i10 < size) {
                    channelHandlerContext.fireChannelRead(newInstance.getUnsafe(i10));
                    i10++;
                }
            } finally {
                newInstance.recycle();
            }
        } catch (DecoderException e10) {
            throw e10;
        } catch (Exception e11) {
            try {
                throw new DecoderException((Throwable) e11);
            } catch (Throwable th2) {
                newInstance.recycle();
                throw th2;
            }
        } catch (Throwable th3) {
            ReferenceCountUtil.release(obj);
            throw th3;
        }
    }

    /* access modifiers changed from: protected */
    public abstract void decode(ChannelHandlerContext channelHandlerContext, I i10, List<Object> list) throws Exception;
}
