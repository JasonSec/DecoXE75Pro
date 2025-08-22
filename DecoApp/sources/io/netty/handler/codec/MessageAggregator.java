package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.CompositeByteBuf;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;

public abstract class MessageAggregator<I, S, C extends ByteBufHolder, O extends ByteBufHolder> extends MessageToMessageDecoder<I> {
    private static final int DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS = 1024;
    private boolean aggregating;
    private ChannelFutureListener continueResponseWriteListener;
    private ChannelHandlerContext ctx;
    private O currentMessage;
    private boolean handleIncompleteAggregateDuringClose = true;
    private boolean handlingOversizedMessage;
    private final int maxContentLength;
    private int maxCumulationBufferComponents = 1024;

    protected MessageAggregator(int i10) {
        validateMaxContentLength(i10);
        this.maxContentLength = i10;
    }

    protected MessageAggregator(int i10, Class<? extends I> cls) {
        super(cls);
        validateMaxContentLength(i10);
        this.maxContentLength = i10;
    }

    private static void appendPartialContent(CompositeByteBuf compositeByteBuf, ByteBuf byteBuf) {
        if (byteBuf.isReadable()) {
            compositeByteBuf.addComponent(true, byteBuf.retain());
        }
    }

    private void finishAggregation0(O o10) throws Exception {
        this.aggregating = false;
        finishAggregation(o10);
    }

    private void invokeHandleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s10) throws Exception {
        this.handlingOversizedMessage = true;
        this.currentMessage = null;
        this.handleIncompleteAggregateDuringClose = false;
        try {
            handleOversizedMessage(channelHandlerContext, s10);
        } finally {
            ReferenceCountUtil.release(s10);
        }
    }

    private void releaseCurrentMessage() {
        O o10 = this.currentMessage;
        if (o10 != null) {
            o10.release();
            this.currentMessage = null;
            this.handlingOversizedMessage = false;
            this.aggregating = false;
        }
    }

    private static void validateMaxContentLength(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "maxContentLength");
    }

    public boolean acceptInboundMessage(Object obj) throws Exception {
        if (!super.acceptInboundMessage(obj) || isAggregated(obj)) {
            return false;
        }
        if (isStartMessage(obj)) {
            return true;
        }
        return this.aggregating && isContentMessage(obj);
    }

    /* access modifiers changed from: protected */
    public void aggregate(O o10, C c10) throws Exception {
    }

    /* access modifiers changed from: protected */
    public abstract O beginAggregation(S s10, ByteBuf byteBuf) throws Exception;

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.aggregating && this.handleIncompleteAggregateDuringClose) {
            channelHandlerContext.fireExceptionCaught(new PrematureChannelClosureException("Channel closed while still aggregating message"));
        }
        try {
            super.channelInactive(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.currentMessage != null && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    /* access modifiers changed from: protected */
    public abstract boolean closeAfterContinueResponse(Object obj) throws Exception;

    /* access modifiers changed from: protected */
    public final ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline yet");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(final io.netty.channel.ChannelHandlerContext r7, I r8, java.util.List<java.lang.Object> r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r6.isStartMessage(r8)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00ae
            r6.aggregating = r2
            r0 = 0
            r6.handlingOversizedMessage = r0
            O r2 = r6.currentMessage
            if (r2 != 0) goto L_0x00a3
            int r1 = r6.maxContentLength
            io.netty.channel.ChannelPipeline r2 = r7.pipeline()
            java.lang.Object r1 = r6.newContinueResponse(r8, r1, r2)
            if (r1 == 0) goto L_0x0049
            io.netty.channel.ChannelFutureListener r2 = r6.continueResponseWriteListener
            if (r2 != 0) goto L_0x0028
            io.netty.handler.codec.MessageAggregator$1 r2 = new io.netty.handler.codec.MessageAggregator$1
            r2.<init>(r7)
            r6.continueResponseWriteListener = r2
        L_0x0028:
            boolean r3 = r6.closeAfterContinueResponse(r1)
            boolean r4 = r6.ignoreContentAfterContinueResponse(r1)
            r6.handlingOversizedMessage = r4
            io.netty.channel.ChannelFuture r1 = r7.writeAndFlush(r1)
            io.netty.channel.ChannelFuture r1 = r1.addListener(r2)
            if (r3 == 0) goto L_0x0044
            r6.handleIncompleteAggregateDuringClose = r0
            io.netty.channel.ChannelFutureListener r7 = io.netty.channel.ChannelFutureListener.CLOSE
            r1.addListener(r7)
            return
        L_0x0044:
            boolean r0 = r6.handlingOversizedMessage
            if (r0 == 0) goto L_0x0055
            return
        L_0x0049:
            int r0 = r6.maxContentLength
            boolean r0 = r6.isContentLengthInvalid(r8, r0)
            if (r0 == 0) goto L_0x0055
            r6.invokeHandleOversizedMessage(r7, r8)
            return
        L_0x0055:
            boolean r0 = r8 instanceof io.netty.handler.codec.DecoderResultProvider
            if (r0 == 0) goto L_0x0083
            r0 = r8
            io.netty.handler.codec.DecoderResultProvider r0 = (io.netty.handler.codec.DecoderResultProvider) r0
            io.netty.handler.codec.DecoderResult r0 = r0.decoderResult()
            boolean r0 = r0.isSuccess()
            if (r0 != 0) goto L_0x0083
            boolean r7 = r8 instanceof io.netty.buffer.ByteBufHolder
            if (r7 == 0) goto L_0x0076
            r7 = r8
            io.netty.buffer.ByteBufHolder r7 = (io.netty.buffer.ByteBufHolder) r7
            io.netty.buffer.ByteBuf r7 = r7.content()
            io.netty.buffer.ByteBuf r7 = r7.retain()
            goto L_0x0078
        L_0x0076:
            io.netty.buffer.ByteBuf r7 = io.netty.buffer.Unpooled.EMPTY_BUFFER
        L_0x0078:
            io.netty.buffer.ByteBufHolder r7 = r6.beginAggregation(r8, r7)
            r6.finishAggregation0(r7)
            r9.add(r7)
            return
        L_0x0083:
            io.netty.buffer.ByteBufAllocator r7 = r7.alloc()
            int r9 = r6.maxCumulationBufferComponents
            io.netty.buffer.CompositeByteBuf r7 = r7.compositeBuffer(r9)
            boolean r9 = r8 instanceof io.netty.buffer.ByteBufHolder
            if (r9 == 0) goto L_0x009b
            r9 = r8
            io.netty.buffer.ByteBufHolder r9 = (io.netty.buffer.ByteBufHolder) r9
            io.netty.buffer.ByteBuf r9 = r9.content()
            appendPartialContent(r7, r9)
        L_0x009b:
            io.netty.buffer.ByteBufHolder r7 = r6.beginAggregation(r8, r7)
            r6.currentMessage = r7
            goto L_0x011b
        L_0x00a3:
            r2.release()
            r6.currentMessage = r1
            io.netty.handler.codec.MessageAggregationException r7 = new io.netty.handler.codec.MessageAggregationException
            r7.<init>()
            throw r7
        L_0x00ae:
            boolean r0 = r6.isContentMessage(r8)
            if (r0 == 0) goto L_0x011c
            O r0 = r6.currentMessage
            if (r0 != 0) goto L_0x00b9
            return
        L_0x00b9:
            io.netty.buffer.ByteBuf r0 = r0.content()
            io.netty.buffer.CompositeByteBuf r0 = (io.netty.buffer.CompositeByteBuf) r0
            io.netty.buffer.ByteBufHolder r8 = (io.netty.buffer.ByteBufHolder) r8
            int r3 = r0.readableBytes()
            int r4 = r6.maxContentLength
            io.netty.buffer.ByteBuf r5 = r8.content()
            int r5 = r5.readableBytes()
            int r4 = r4 - r5
            if (r3 <= r4) goto L_0x00d8
            O r8 = r6.currentMessage
            r6.invokeHandleOversizedMessage(r7, r8)
            return
        L_0x00d8:
            io.netty.buffer.ByteBuf r7 = r8.content()
            appendPartialContent(r0, r7)
            O r7 = r6.currentMessage
            r6.aggregate(r7, r8)
            boolean r7 = r8 instanceof io.netty.handler.codec.DecoderResultProvider
            if (r7 == 0) goto L_0x0109
            r7 = r8
            io.netty.handler.codec.DecoderResultProvider r7 = (io.netty.handler.codec.DecoderResultProvider) r7
            io.netty.handler.codec.DecoderResult r7 = r7.decoderResult()
            boolean r0 = r7.isSuccess()
            if (r0 != 0) goto L_0x0109
            O r8 = r6.currentMessage
            boolean r0 = r8 instanceof io.netty.handler.codec.DecoderResultProvider
            if (r0 == 0) goto L_0x010d
            io.netty.handler.codec.DecoderResultProvider r8 = (io.netty.handler.codec.DecoderResultProvider) r8
            java.lang.Throwable r7 = r7.cause()
            io.netty.handler.codec.DecoderResult r7 = io.netty.handler.codec.DecoderResult.failure(r7)
            r8.setDecoderResult(r7)
            goto L_0x010d
        L_0x0109:
            boolean r2 = r6.isLastContentMessage(r8)
        L_0x010d:
            if (r2 == 0) goto L_0x011b
            O r7 = r6.currentMessage
            r6.finishAggregation0(r7)
            O r7 = r6.currentMessage
            r9.add(r7)
            r6.currentMessage = r1
        L_0x011b:
            return
        L_0x011c:
            io.netty.handler.codec.MessageAggregationException r7 = new io.netty.handler.codec.MessageAggregationException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.MessageAggregator.decode(io.netty.channel.ChannelHandlerContext, java.lang.Object, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public void finishAggregation(O o10) throws Exception {
    }

    /* access modifiers changed from: protected */
    public void handleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s10) throws Exception {
        channelHandlerContext.fireExceptionCaught(new TooLongFrameException("content length exceeded " + maxContentLength() + " bytes."));
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            super.handlerRemoved(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    /* access modifiers changed from: protected */
    public abstract boolean ignoreContentAfterContinueResponse(Object obj) throws Exception;

    /* access modifiers changed from: protected */
    public abstract boolean isAggregated(I i10) throws Exception;

    /* access modifiers changed from: protected */
    public abstract boolean isContentLengthInvalid(S s10, int i10) throws Exception;

    /* access modifiers changed from: protected */
    public abstract boolean isContentMessage(I i10) throws Exception;

    @Deprecated
    public final boolean isHandlingOversizedMessage() {
        return this.handlingOversizedMessage;
    }

    /* access modifiers changed from: protected */
    public abstract boolean isLastContentMessage(C c10) throws Exception;

    /* access modifiers changed from: protected */
    public abstract boolean isStartMessage(I i10) throws Exception;

    public final int maxContentLength() {
        return this.maxContentLength;
    }

    public final int maxCumulationBufferComponents() {
        return this.maxCumulationBufferComponents;
    }

    /* access modifiers changed from: protected */
    public abstract Object newContinueResponse(S s10, int i10, ChannelPipeline channelPipeline) throws Exception;

    public final void setMaxCumulationBufferComponents(int i10) {
        if (i10 < 2) {
            throw new IllegalArgumentException("maxCumulationBufferComponents: " + i10 + " (expected: >= 2)");
        } else if (this.ctx == null) {
            this.maxCumulationBufferComponents = i10;
        } else {
            throw new IllegalStateException("decoder properties cannot be changed once the decoder is added to a pipeline.");
        }
    }
}
