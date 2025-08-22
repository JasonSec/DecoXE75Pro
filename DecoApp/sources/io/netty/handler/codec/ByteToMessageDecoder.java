package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;

public abstract class ByteToMessageDecoder extends ChannelInboundHandlerAdapter {
    public static final Cumulator COMPOSITE_CUMULATOR = new Cumulator() {
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0049  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public io.netty.buffer.ByteBuf cumulate(io.netty.buffer.ByteBufAllocator r5, io.netty.buffer.ByteBuf r6, io.netty.buffer.ByteBuf r7) {
            /*
                r4 = this;
                if (r6 != r7) goto L_0x0006
                r7.release()
                return r6
            L_0x0006:
                boolean r0 = r6.isReadable()
                if (r0 != 0) goto L_0x0010
                r6.release()
                return r7
            L_0x0010:
                r0 = 0
                boolean r1 = r6 instanceof io.netty.buffer.CompositeByteBuf     // Catch:{ all -> 0x0043 }
                r2 = 1
                if (r1 == 0) goto L_0x0033
                int r1 = r6.refCnt()     // Catch:{ all -> 0x0043 }
                if (r1 != r2) goto L_0x0033
                r5 = r6
                io.netty.buffer.CompositeByteBuf r5 = (io.netty.buffer.CompositeByteBuf) r5     // Catch:{ all -> 0x0043 }
                int r0 = r5.writerIndex()     // Catch:{ all -> 0x0031 }
                int r1 = r5.capacity()     // Catch:{ all -> 0x0031 }
                if (r0 == r1) goto L_0x003e
                int r0 = r5.writerIndex()     // Catch:{ all -> 0x0031 }
                r5.capacity((int) r0)     // Catch:{ all -> 0x0031 }
                goto L_0x003e
            L_0x0031:
                r0 = move-exception
                goto L_0x0047
            L_0x0033:
                r1 = 2147483647(0x7fffffff, float:NaN)
                io.netty.buffer.CompositeByteBuf r5 = r5.compositeBuffer(r1)     // Catch:{ all -> 0x0043 }
                io.netty.buffer.CompositeByteBuf r5 = r5.addFlattenedComponents(r2, r6)     // Catch:{ all -> 0x0043 }
            L_0x003e:
                r0 = r5
                r0.addFlattenedComponents(r2, r7)     // Catch:{ all -> 0x0043 }
                return r0
            L_0x0043:
                r5 = move-exception
                r3 = r0
                r0 = r5
                r5 = r3
            L_0x0047:
                if (r7 == 0) goto L_0x0053
                r7.release()
                if (r5 == 0) goto L_0x0053
                if (r5 == r6) goto L_0x0053
                r5.release()
            L_0x0053:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.ByteToMessageDecoder.AnonymousClass2.cumulate(io.netty.buffer.ByteBufAllocator, io.netty.buffer.ByteBuf, io.netty.buffer.ByteBuf):io.netty.buffer.ByteBuf");
        }
    };
    public static final Cumulator MERGE_CUMULATOR = new Cumulator() {
        public ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
            if (byteBuf == byteBuf2) {
                byteBuf2.release();
                return byteBuf;
            } else if (byteBuf.isReadable() || !byteBuf2.isContiguous()) {
                try {
                    int readableBytes = byteBuf2.readableBytes();
                    if (readableBytes <= byteBuf.maxWritableBytes() && (readableBytes <= byteBuf.maxFastWritableBytes() || byteBuf.refCnt() <= 1)) {
                        if (!byteBuf.isReadOnly()) {
                            byteBuf.writeBytes(byteBuf2, byteBuf2.readerIndex(), readableBytes);
                            byteBuf2.readerIndex(byteBuf2.writerIndex());
                            byteBuf2.release();
                            return byteBuf;
                        }
                    }
                    return ByteToMessageDecoder.expandCumulation(byteBufAllocator, byteBuf, byteBuf2);
                } finally {
                    byteBuf2.release();
                }
            } else {
                byteBuf.release();
                return byteBuf2;
            }
        }
    };
    private static final byte STATE_CALLING_CHILD_DECODE = 1;
    private static final byte STATE_HANDLER_REMOVED_PENDING = 2;
    private static final byte STATE_INIT = 0;
    ByteBuf cumulation;
    private Cumulator cumulator = MERGE_CUMULATOR;
    private byte decodeState = 0;
    private int discardAfterReads = 16;
    private boolean firedChannelRead;
    private boolean first;
    private int numReads;
    private boolean selfFiredChannelRead;
    private boolean singleDecode;

    public interface Cumulator {
        ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2);
    }

    protected ByteToMessageDecoder() {
        ensureNotSharable();
    }

    private void channelInputClosed(ChannelHandlerContext channelHandlerContext, boolean z10) {
        CodecOutputList newInstance = CodecOutputList.newInstance();
        try {
            channelInputClosed(channelHandlerContext, (List<Object>) newInstance);
            try {
                ByteBuf byteBuf = this.cumulation;
                if (byteBuf != null) {
                    byteBuf.release();
                    this.cumulation = null;
                }
                int size = newInstance.size();
                fireChannelRead(channelHandlerContext, newInstance, size);
                if (size > 0) {
                    channelHandlerContext.fireChannelReadComplete();
                }
                if (z10) {
                    channelHandlerContext.fireChannelInactive();
                }
            } finally {
                newInstance.recycle();
            }
        } catch (DecoderException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new DecoderException((Throwable) e11);
        } catch (Throwable th2) {
            newInstance.recycle();
            throw th2;
        }
    }

    static ByteBuf expandCumulation(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        int readableBytes = byteBuf.readableBytes();
        int readableBytes2 = byteBuf2.readableBytes();
        int i10 = readableBytes + readableBytes2;
        ByteBuf byteBuf3 = byteBufAllocator.buffer(byteBufAllocator.calculateNewCapacity(i10, Integer.MAX_VALUE));
        try {
            byteBuf3.setBytes(0, byteBuf3, byteBuf3.readerIndex(), readableBytes).setBytes(readableBytes, byteBuf2, byteBuf2.readerIndex(), readableBytes2).writerIndex(i10);
            byteBuf2.readerIndex(byteBuf2.writerIndex());
            return byteBuf3;
        } finally {
            byteBuf3.release();
        }
    }

    static void fireChannelRead(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            channelHandlerContext.fireChannelRead(codecOutputList.getUnsafe(i11));
        }
    }

    static void fireChannelRead(ChannelHandlerContext channelHandlerContext, List<Object> list, int i10) {
        if (list instanceof CodecOutputList) {
            fireChannelRead(channelHandlerContext, (CodecOutputList) list, i10);
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            channelHandlerContext.fireChannelRead(list.get(i11));
        }
    }

    /* access modifiers changed from: protected */
    public int actualReadableBytes() {
        return internalBuffer().readableBytes();
    }

    /* access modifiers changed from: protected */
    public void callDecode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        while (byteBuf.isReadable()) {
            try {
                int size = list.size();
                if (size > 0) {
                    fireChannelRead(channelHandlerContext, list, size);
                    list.clear();
                    if (channelHandlerContext.isRemoved()) {
                        return;
                    }
                }
                int readableBytes = byteBuf.readableBytes();
                decodeRemovalReentryProtection(channelHandlerContext, byteBuf, list);
                if (!channelHandlerContext.isRemoved()) {
                    if (list.isEmpty()) {
                        if (readableBytes == byteBuf.readableBytes()) {
                            return;
                        }
                    } else if (readableBytes == byteBuf.readableBytes()) {
                        throw new DecoderException(StringUtil.simpleClassName(getClass()) + ".decode() did not read anything but decoded a message.");
                    } else if (isSingleDecode()) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (DecoderException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new DecoderException((Throwable) e11);
            }
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelInputClosed(channelHandlerContext, true);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r0 == null) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void channelInputClosed(io.netty.channel.ChannelHandlerContext r2, java.util.List<java.lang.Object> r3) throws java.lang.Exception {
        /*
            r1 = this;
            io.netty.buffer.ByteBuf r0 = r1.cumulation
            if (r0 == 0) goto L_0x0011
            r1.callDecode(r2, r0, r3)
            boolean r0 = r2.isRemoved()
            if (r0 != 0) goto L_0x0016
            io.netty.buffer.ByteBuf r0 = r1.cumulation
            if (r0 != 0) goto L_0x0013
        L_0x0011:
            io.netty.buffer.ByteBuf r0 = io.netty.buffer.Unpooled.EMPTY_BUFFER
        L_0x0013:
            r1.decodeLast(r2, r0, r3)
        L_0x0016:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.ByteToMessageDecoder.channelInputClosed(io.netty.channel.ChannelHandlerContext, java.util.List):void");
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (obj instanceof ByteBuf) {
            this.selfFiredChannelRead = true;
            CodecOutputList newInstance = CodecOutputList.newInstance();
            try {
                this.first = this.cumulation == null;
                ByteBuf cumulate = this.cumulator.cumulate(channelHandlerContext.alloc(), this.first ? Unpooled.EMPTY_BUFFER : this.cumulation, (ByteBuf) obj);
                this.cumulation = cumulate;
                callDecode(channelHandlerContext, cumulate, newInstance);
                try {
                    ByteBuf byteBuf = this.cumulation;
                    if (byteBuf == null || byteBuf.isReadable()) {
                        int i10 = this.numReads + 1;
                        this.numReads = i10;
                        if (i10 >= this.discardAfterReads) {
                            this.numReads = 0;
                            discardSomeReadBytes();
                        }
                    } else {
                        this.numReads = 0;
                        this.cumulation.release();
                        this.cumulation = null;
                    }
                    int size = newInstance.size();
                    this.firedChannelRead |= newInstance.insertSinceRecycled();
                    fireChannelRead(channelHandlerContext, newInstance, size);
                    newInstance.recycle();
                } catch (IllegalReferenceCountException e10) {
                    throw new IllegalReferenceCountException(getClass().getSimpleName() + "#decode() might have released its input buffer, or passed it down the pipeline without a retain() call, which is not allowed.", (Throwable) e10);
                } catch (Throwable th2) {
                    newInstance.recycle();
                    throw th2;
                }
            } catch (IllegalReferenceCountException e11) {
                throw new IllegalReferenceCountException(getClass().getSimpleName() + "#decode() might have released its input buffer, or passed it down the pipeline without a retain() call, which is not allowed.", (Throwable) e11);
            } catch (DecoderException e12) {
                throw e12;
            } catch (Exception e13) {
                throw new DecoderException((Throwable) e13);
            } catch (Throwable th3) {
                newInstance.recycle();
                throw th3;
            }
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.numReads = 0;
        discardSomeReadBytes();
        if (this.selfFiredChannelRead && !this.firedChannelRead && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        this.firedChannelRead = false;
        this.selfFiredChannelRead = false;
        channelHandlerContext.fireChannelReadComplete();
    }

    /* access modifiers changed from: protected */
    public abstract void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception;

    /* access modifiers changed from: protected */
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (byteBuf.isReadable()) {
            decodeRemovalReentryProtection(channelHandlerContext, byteBuf, list);
        }
    }

    /* access modifiers changed from: package-private */
    public final void decodeRemovalReentryProtection(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        byte b10 = 1;
        this.decodeState = b10;
        try {
            decode(channelHandlerContext, byteBuf, list);
        } finally {
            if (this.decodeState != 2) {
                b10 = 0;
            }
            this.decodeState = 0;
            if (b10 != 0) {
                fireChannelRead(channelHandlerContext, list, list.size());
                list.clear();
                handlerRemoved(channelHandlerContext);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void discardSomeReadBytes() {
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf != null && !this.first && byteBuf.refCnt() == 1) {
            this.cumulation.discardSomeReadBytes();
        }
    }

    public final void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.decodeState == 1) {
            this.decodeState = 2;
            return;
        }
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf != null) {
            this.cumulation = null;
            this.numReads = 0;
            if (byteBuf.readableBytes() > 0) {
                channelHandlerContext.fireChannelRead(byteBuf);
                channelHandlerContext.fireChannelReadComplete();
            } else {
                byteBuf.release();
            }
        }
        handlerRemoved0(channelHandlerContext);
    }

    /* access modifiers changed from: protected */
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
    }

    /* access modifiers changed from: protected */
    public ByteBuf internalBuffer() {
        ByteBuf byteBuf = this.cumulation;
        return byteBuf != null ? byteBuf : Unpooled.EMPTY_BUFFER;
    }

    public boolean isSingleDecode() {
        return this.singleDecode;
    }

    public void setCumulator(Cumulator cumulator2) {
        this.cumulator = (Cumulator) ObjectUtil.checkNotNull(cumulator2, "cumulator");
    }

    public void setDiscardAfterReads(int i10) {
        ObjectUtil.checkPositive(i10, "discardAfterReads");
        this.discardAfterReads = i10;
    }

    public void setSingleDecode(boolean z10) {
        this.singleDecode = z10;
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (obj instanceof ChannelInputShutdownEvent) {
            channelInputClosed(channelHandlerContext, false);
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }
}
