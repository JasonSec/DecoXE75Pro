package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
    private final ArrayDeque<ToSend> messagesQueue = new ArrayDeque<>();
    private long queueSize;

    private static final class ToSend {
        final ChannelPromise promise;
        final long relativeTimeAction;
        final Object toSend;

        private ToSend(long j10, Object obj, ChannelPromise channelPromise) {
            this.relativeTimeAction = j10;
            this.toSend = obj;
            this.promise = channelPromise;
        }
    }

    public ChannelTrafficShapingHandler(long j10) {
        super(j10);
    }

    public ChannelTrafficShapingHandler(long j10, long j11) {
        super(j10, j11);
    }

    public ChannelTrafficShapingHandler(long j10, long j11, long j12) {
        super(j10, j11, j12);
    }

    public ChannelTrafficShapingHandler(long j10, long j11, long j12, long j13) {
        super(j10, j11, j12, j13);
    }

    /* access modifiers changed from: private */
    public void sendAllValid(ChannelHandlerContext channelHandlerContext, long j10) {
        synchronized (this) {
            Object pollFirst = this.messagesQueue.pollFirst();
            while (true) {
                ToSend toSend = (ToSend) pollFirst;
                if (toSend != null) {
                    if (toSend.relativeTimeAction > j10) {
                        this.messagesQueue.addFirst(toSend);
                        break;
                    }
                    long calculateSize = calculateSize(toSend.toSend);
                    this.trafficCounter.bytesRealWriteFlowControl(calculateSize);
                    this.queueSize -= calculateSize;
                    channelHandlerContext.write(toSend.toSend, toSend.promise);
                    pollFirst = this.messagesQueue.pollFirst();
                } else {
                    break;
                }
            }
            if (this.messagesQueue.isEmpty()) {
                releaseWriteSuspended(channelHandlerContext);
            }
        }
        channelHandlerContext.flush();
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        EventExecutor executor = channelHandlerContext.executor();
        TrafficCounter trafficCounter = new TrafficCounter(this, executor, "ChannelTC" + channelHandlerContext.channel().hashCode(), this.checkInterval);
        setTrafficCounter(trafficCounter);
        trafficCounter.start();
        super.handlerAdded(channelHandlerContext);
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.trafficCounter.stop();
        synchronized (this) {
            if (channelHandlerContext.channel().isActive()) {
                Iterator<ToSend> it2 = this.messagesQueue.iterator();
                while (it2.hasNext()) {
                    ToSend next = it2.next();
                    long calculateSize = calculateSize(next.toSend);
                    this.trafficCounter.bytesRealWriteFlowControl(calculateSize);
                    this.queueSize -= calculateSize;
                    channelHandlerContext.write(next.toSend, next.promise);
                }
            } else {
                Iterator<ToSend> it3 = this.messagesQueue.iterator();
                while (it3.hasNext()) {
                    Object obj = it3.next().toSend;
                    if (obj instanceof ByteBuf) {
                        ((ByteBuf) obj).release();
                    }
                }
            }
            this.messagesQueue.clear();
        }
        releaseWriteSuspended(channelHandlerContext);
        releaseReadSuspended(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    public long queueSize() {
        return this.queueSize;
    }

    /* access modifiers changed from: package-private */
    public void submitWrite(ChannelHandlerContext channelHandlerContext, Object obj, long j10, long j11, long j12, ChannelPromise channelPromise) {
        final ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
        long j13 = j10;
        long j14 = j11;
        synchronized (this) {
            if (j14 == 0) {
                if (this.messagesQueue.isEmpty()) {
                    this.trafficCounter.bytesRealWriteFlowControl(j13);
                    channelHandlerContext2.write(obj, channelPromise);
                    return;
                }
            }
            Object obj2 = obj;
            ChannelPromise channelPromise2 = channelPromise;
            ToSend toSend = new ToSend(j14 + j12, obj, channelPromise);
            this.messagesQueue.addLast(toSend);
            long j15 = this.queueSize + j13;
            this.queueSize = j15;
            ToSend toSend2 = toSend;
            checkWriteSuspend(channelHandlerContext, j11, j15);
            final long j16 = toSend2.relativeTimeAction;
            channelHandlerContext.executor().schedule((Runnable) new Runnable() {
                public void run() {
                    ChannelTrafficShapingHandler.this.sendAllValid(channelHandlerContext2, j16);
                }
            }, j14, TimeUnit.MILLISECONDS);
        }
    }
}
