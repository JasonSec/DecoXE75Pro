package io.netty.handler.stream;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

public class ChunkedWriteHandler extends ChannelDuplexHandler {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChunkedWriteHandler.class);
    private volatile ChannelHandlerContext ctx;
    private Queue<PendingWrite> queue;

    private static final class PendingWrite {
        final Object msg;
        final ChannelPromise promise;

        PendingWrite(Object obj, ChannelPromise channelPromise) {
            this.msg = obj;
            this.promise = channelPromise;
        }

        /* access modifiers changed from: package-private */
        public void fail(Throwable th2) {
            ReferenceCountUtil.release(this.msg);
            this.promise.tryFailure(th2);
        }

        /* access modifiers changed from: package-private */
        public void progress(long j10, long j11) {
            ChannelPromise channelPromise = this.promise;
            if (channelPromise instanceof ChannelProgressivePromise) {
                ((ChannelProgressivePromise) channelPromise).tryProgress(j10, j11);
            }
        }

        /* access modifiers changed from: package-private */
        public void success(long j10) {
            if (!this.promise.isDone()) {
                progress(j10, j10);
                this.promise.trySuccess();
            }
        }
    }

    public ChunkedWriteHandler() {
    }

    @Deprecated
    public ChunkedWriteHandler(int i10) {
        ObjectUtil.checkPositive(i10, "maxPendingWrites");
    }

    private void allocateQueue() {
        if (this.queue == null) {
            this.queue = new ArrayDeque();
        }
    }

    private static void closeInput(ChunkedInput<?> chunkedInput) {
        try {
            chunkedInput.close();
        } catch (Throwable th2) {
            logger.warn("Failed to close a ChunkedInput.", th2);
        }
    }

    private void discard(Throwable th2) {
        if (!queueIsEmpty()) {
            while (true) {
                PendingWrite poll = this.queue.poll();
                if (poll != null) {
                    Object obj = poll.msg;
                    if (obj instanceof ChunkedInput) {
                        ChunkedInput chunkedInput = (ChunkedInput) obj;
                        try {
                            boolean isEndOfInput = chunkedInput.isEndOfInput();
                            long length = chunkedInput.length();
                            closeInput(chunkedInput);
                            if (isEndOfInput) {
                                poll.success(length);
                            } else if (th2 == null) {
                                th2 = new ClosedChannelException();
                            }
                        } catch (Exception e10) {
                            closeInput(chunkedInput);
                            poll.fail(e10);
                            logger.warn("ChunkedInput failed", (Throwable) e10);
                        }
                    } else if (th2 == null) {
                        th2 = new ClosedChannelException();
                    }
                    poll.fail(th2);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r5 = r11.queue.peek();
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void doFlush(io.netty.channel.ChannelHandlerContext r12) {
        /*
            r11 = this;
            io.netty.channel.Channel r0 = r12.channel()
            boolean r1 = r0.isActive()
            r2 = 0
            if (r1 != 0) goto L_0x000f
            r11.discard(r2)
            return
        L_0x000f:
            boolean r1 = r11.queueIsEmpty()
            if (r1 == 0) goto L_0x0019
            r12.flush()
            return
        L_0x0019:
            io.netty.buffer.ByteBufAllocator r1 = r12.alloc()
            r3 = 1
            r4 = r3
        L_0x001f:
            boolean r5 = r0.isWritable()
            if (r5 == 0) goto L_0x00c6
            java.util.Queue<io.netty.handler.stream.ChunkedWriteHandler$PendingWrite> r5 = r11.queue
            java.lang.Object r5 = r5.peek()
            io.netty.handler.stream.ChunkedWriteHandler$PendingWrite r5 = (io.netty.handler.stream.ChunkedWriteHandler.PendingWrite) r5
            if (r5 != 0) goto L_0x0031
            goto L_0x00c6
        L_0x0031:
            io.netty.channel.ChannelPromise r6 = r5.promise
            boolean r6 = r6.isDone()
            if (r6 == 0) goto L_0x003f
            java.util.Queue<io.netty.handler.stream.ChunkedWriteHandler$PendingWrite> r5 = r11.queue
            r5.remove()
            goto L_0x001f
        L_0x003f:
            java.lang.Object r6 = r5.msg
            boolean r7 = r6 instanceof io.netty.handler.stream.ChunkedInput
            if (r7 == 0) goto L_0x00ad
            io.netty.handler.stream.ChunkedInput r6 = (io.netty.handler.stream.ChunkedInput) r6
            java.lang.Object r7 = r6.readChunk((io.netty.buffer.ByteBufAllocator) r1)     // Catch:{ all -> 0x009b }
            boolean r8 = r6.isEndOfInput()     // Catch:{ all -> 0x0098 }
            r9 = 0
            if (r7 != 0) goto L_0x0056
            if (r8 != 0) goto L_0x0056
            r10 = r3
            goto L_0x0057
        L_0x0056:
            r10 = r9
        L_0x0057:
            if (r10 == 0) goto L_0x005b
            goto L_0x00c6
        L_0x005b:
            if (r7 != 0) goto L_0x005f
            io.netty.buffer.ByteBuf r7 = io.netty.buffer.Unpooled.EMPTY_BUFFER
        L_0x005f:
            if (r8 == 0) goto L_0x0066
            java.util.Queue<io.netty.handler.stream.ChunkedWriteHandler$PendingWrite> r4 = r11.queue
            r4.remove()
        L_0x0066:
            io.netty.channel.ChannelFuture r4 = r12.writeAndFlush(r7)
            if (r8 == 0) goto L_0x007f
            boolean r7 = r4.isDone()
            if (r7 == 0) goto L_0x0076
            handleEndOfInputFuture(r4, r6, r5)
            goto L_0x0096
        L_0x0076:
            io.netty.handler.stream.ChunkedWriteHandler$2 r7 = new io.netty.handler.stream.ChunkedWriteHandler$2
            r7.<init>(r6, r5)
            r4.addListener(r7)
            goto L_0x0096
        L_0x007f:
            boolean r7 = r0.isWritable()
            r7 = r7 ^ r3
            boolean r8 = r4.isDone()
            if (r8 == 0) goto L_0x008e
            r11.handleFuture(r4, r6, r5, r7)
            goto L_0x0096
        L_0x008e:
            io.netty.handler.stream.ChunkedWriteHandler$3 r8 = new io.netty.handler.stream.ChunkedWriteHandler$3
            r8.<init>(r6, r5, r7)
            r4.addListener(r8)
        L_0x0096:
            r4 = r9
            goto L_0x00b8
        L_0x0098:
            r0 = move-exception
            r2 = r7
            goto L_0x009c
        L_0x009b:
            r0 = move-exception
        L_0x009c:
            java.util.Queue<io.netty.handler.stream.ChunkedWriteHandler$PendingWrite> r1 = r11.queue
            r1.remove()
            if (r2 == 0) goto L_0x00a6
            io.netty.util.ReferenceCountUtil.release(r2)
        L_0x00a6:
            closeInput(r6)
            r5.fail(r0)
            goto L_0x00c6
        L_0x00ad:
            java.util.Queue<io.netty.handler.stream.ChunkedWriteHandler$PendingWrite> r4 = r11.queue
            r4.remove()
            io.netty.channel.ChannelPromise r4 = r5.promise
            r12.write(r6, r4)
            r4 = r3
        L_0x00b8:
            boolean r5 = r0.isActive()
            if (r5 != 0) goto L_0x001f
            java.nio.channels.ClosedChannelException r0 = new java.nio.channels.ClosedChannelException
            r0.<init>()
            r11.discard(r0)
        L_0x00c6:
            if (r4 == 0) goto L_0x00cb
            r12.flush()
        L_0x00cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.stream.ChunkedWriteHandler.doFlush(io.netty.channel.ChannelHandlerContext):void");
    }

    /* access modifiers changed from: private */
    public static void handleEndOfInputFuture(ChannelFuture channelFuture, ChunkedInput<?> chunkedInput, PendingWrite pendingWrite) {
        if (!channelFuture.isSuccess()) {
            closeInput(chunkedInput);
            pendingWrite.fail(channelFuture.cause());
            return;
        }
        long progress = chunkedInput.progress();
        long length = chunkedInput.length();
        closeInput(chunkedInput);
        pendingWrite.progress(progress, length);
        pendingWrite.success(length);
    }

    /* access modifiers changed from: private */
    public void handleFuture(ChannelFuture channelFuture, ChunkedInput<?> chunkedInput, PendingWrite pendingWrite, boolean z10) {
        if (!channelFuture.isSuccess()) {
            closeInput(chunkedInput);
            pendingWrite.fail(channelFuture.cause());
            return;
        }
        pendingWrite.progress(chunkedInput.progress(), chunkedInput.length());
        if (z10 && channelFuture.channel().isWritable()) {
            resumeTransfer();
        }
    }

    private boolean queueIsEmpty() {
        Queue<PendingWrite> queue2 = this.queue;
        return queue2 == null || queue2.isEmpty();
    }

    /* access modifiers changed from: private */
    public void resumeTransfer0(ChannelHandlerContext channelHandlerContext) {
        try {
            doFlush(channelHandlerContext);
        } catch (Exception e10) {
            logger.warn("Unexpected exception while sending chunks.", (Throwable) e10);
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        doFlush(channelHandlerContext);
        channelHandlerContext.fireChannelInactive();
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isWritable()) {
            doFlush(channelHandlerContext);
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        doFlush(channelHandlerContext);
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public void resumeTransfer() {
        final ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            if (channelHandlerContext.executor().inEventLoop()) {
                resumeTransfer0(channelHandlerContext);
            } else {
                channelHandlerContext.executor().execute(new Runnable() {
                    public void run() {
                        ChunkedWriteHandler.this.resumeTransfer0(channelHandlerContext);
                    }
                });
            }
        }
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (!queueIsEmpty() || (obj instanceof ChunkedInput)) {
            allocateQueue();
            this.queue.add(new PendingWrite(obj, channelPromise));
            return;
        }
        channelHandlerContext.write(obj, channelPromise);
    }
}
