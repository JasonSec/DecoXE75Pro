package io.netty.channel;

import io.netty.channel.ChannelFlushPromiseNotifier;
import io.netty.util.concurrent.DefaultProgressivePromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

public class DefaultChannelProgressivePromise extends DefaultProgressivePromise<Void> implements ChannelProgressivePromise, ChannelFlushPromiseNotifier.FlushCheckpoint {
    private final Channel channel;
    private long checkpoint;

    public DefaultChannelProgressivePromise(Channel channel2) {
        this.channel = channel2;
    }

    public DefaultChannelProgressivePromise(Channel channel2, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.channel = channel2;
    }

    public ChannelProgressivePromise addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    public ChannelProgressivePromise addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    public ChannelProgressivePromise await() throws InterruptedException {
        super.await();
        return this;
    }

    public ChannelProgressivePromise awaitUninterruptibly() {
        super.awaitUninterruptibly();
        return this;
    }

    public Channel channel() {
        return this.channel;
    }

    /* access modifiers changed from: protected */
    public void checkDeadLock() {
        if (channel().isRegistered()) {
            super.checkDeadLock();
        }
    }

    /* access modifiers changed from: protected */
    public EventExecutor executor() {
        EventExecutor executor = super.executor();
        return executor == null ? channel().eventLoop() : executor;
    }

    public long flushCheckpoint() {
        return this.checkpoint;
    }

    public void flushCheckpoint(long j10) {
        this.checkpoint = j10;
    }

    public boolean isVoid() {
        return false;
    }

    public ChannelProgressivePromise promise() {
        return this;
    }

    public ChannelProgressivePromise removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    public ChannelProgressivePromise removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    public ChannelProgressivePromise setFailure(Throwable th2) {
        super.setFailure(th2);
        return this;
    }

    public ChannelProgressivePromise setProgress(long j10, long j11) {
        super.setProgress(j10, j11);
        return this;
    }

    public ChannelProgressivePromise setSuccess() {
        return setSuccess((Void) null);
    }

    public ChannelProgressivePromise setSuccess(Void voidR) {
        super.setSuccess(voidR);
        return this;
    }

    public ChannelProgressivePromise sync() throws InterruptedException {
        super.sync();
        return this;
    }

    public ChannelProgressivePromise syncUninterruptibly() {
        super.syncUninterruptibly();
        return this;
    }

    public boolean trySuccess() {
        return trySuccess(null);
    }

    public ChannelProgressivePromise unvoid() {
        return this;
    }
}
