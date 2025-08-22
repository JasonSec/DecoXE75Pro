package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;

public abstract class MessageToByteEncoder<I> extends ChannelOutboundHandlerAdapter {
    private final TypeParameterMatcher matcher;
    private final boolean preferDirect;

    protected MessageToByteEncoder() {
        this(true);
    }

    protected MessageToByteEncoder(Class<? extends I> cls) {
        this(cls, true);
    }

    protected MessageToByteEncoder(Class<? extends I> cls, boolean z10) {
        this.matcher = TypeParameterMatcher.get(cls);
        this.preferDirect = z10;
    }

    protected MessageToByteEncoder(boolean z10) {
        this.matcher = TypeParameterMatcher.find(this, MessageToByteEncoder.class, "I");
        this.preferDirect = z10;
    }

    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    /* access modifiers changed from: protected */
    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, I i10, boolean z10) throws Exception {
        ByteBufAllocator alloc = channelHandlerContext.alloc();
        return z10 ? alloc.ioBuffer() : alloc.heapBuffer();
    }

    /* access modifiers changed from: protected */
    public abstract void encode(ChannelHandlerContext channelHandlerContext, I i10, ByteBuf byteBuf) throws Exception;

    /* access modifiers changed from: protected */
    public boolean isPreferDirect() {
        return this.preferDirect;
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        ByteBuf byteBuf = null;
        try {
            if (acceptOutboundMessage(obj)) {
                byteBuf = allocateBuffer(channelHandlerContext, obj, this.preferDirect);
                encode(channelHandlerContext, obj, byteBuf);
                ReferenceCountUtil.release(obj);
                if (byteBuf.isReadable()) {
                    channelHandlerContext.write(byteBuf, channelPromise);
                    return;
                } else {
                    byteBuf.release();
                    obj = Unpooled.EMPTY_BUFFER;
                }
            }
            channelHandlerContext.write(obj, channelPromise);
        } catch (EncoderException e10) {
            throw e10;
        } catch (Throwable th2) {
            try {
                throw new EncoderException(th2);
            } catch (Throwable th3) {
                if (byteBuf != null) {
                    byteBuf.release();
                }
                throw th3;
            }
        }
    }
}
