package io.netty.channel;

import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Queue;

public final class ChannelFlushPromiseNotifier {
    private final Queue<FlushCheckpoint> flushCheckpoints;
    private final boolean tryNotify;
    private long writeCounter;

    private static class DefaultFlushCheckpoint implements FlushCheckpoint {
        private long checkpoint;
        private final ChannelPromise future;

        DefaultFlushCheckpoint(long j10, ChannelPromise channelPromise) {
            this.checkpoint = j10;
            this.future = channelPromise;
        }

        public long flushCheckpoint() {
            return this.checkpoint;
        }

        public void flushCheckpoint(long j10) {
            this.checkpoint = j10;
        }

        public ChannelPromise promise() {
            return this.future;
        }
    }

    interface FlushCheckpoint {
        long flushCheckpoint();

        void flushCheckpoint(long j10);

        ChannelPromise promise();
    }

    public ChannelFlushPromiseNotifier() {
        this(false);
    }

    public ChannelFlushPromiseNotifier(boolean z10) {
        this.flushCheckpoints = new ArrayDeque();
        this.tryNotify = z10;
    }

    private void notifyPromises0(Throwable th2) {
        if (this.flushCheckpoints.isEmpty()) {
            this.writeCounter = 0;
            return;
        }
        long j10 = this.writeCounter;
        while (true) {
            FlushCheckpoint peek = this.flushCheckpoints.peek();
            if (peek == null) {
                this.writeCounter = 0;
                break;
            } else if (peek.flushCheckpoint() <= j10) {
                this.flushCheckpoints.remove();
                ChannelPromise promise = peek.promise();
                boolean z10 = this.tryNotify;
                if (th2 == null) {
                    if (z10) {
                        promise.trySuccess();
                    } else {
                        promise.setSuccess();
                    }
                } else if (z10) {
                    promise.tryFailure(th2);
                } else {
                    promise.setFailure(th2);
                }
            } else if (j10 > 0 && this.flushCheckpoints.size() == 1) {
                this.writeCounter = 0;
                peek.flushCheckpoint(peek.flushCheckpoint() - j10);
            }
        }
        long j11 = this.writeCounter;
        if (j11 >= 549755813888L) {
            this.writeCounter = 0;
            for (FlushCheckpoint next : this.flushCheckpoints) {
                next.flushCheckpoint(next.flushCheckpoint() - j11);
            }
        }
    }

    @Deprecated
    public ChannelFlushPromiseNotifier add(ChannelPromise channelPromise, int i10) {
        return add(channelPromise, (long) i10);
    }

    public ChannelFlushPromiseNotifier add(ChannelPromise channelPromise, long j10) {
        ObjectUtil.checkNotNull(channelPromise, "promise");
        ObjectUtil.checkPositiveOrZero(j10, "pendingDataSize");
        long j11 = this.writeCounter + j10;
        if (channelPromise instanceof FlushCheckpoint) {
            FlushCheckpoint flushCheckpoint = (FlushCheckpoint) channelPromise;
            flushCheckpoint.flushCheckpoint(j11);
            this.flushCheckpoints.add(flushCheckpoint);
        } else {
            this.flushCheckpoints.add(new DefaultFlushCheckpoint(j11, channelPromise));
        }
        return this;
    }

    public ChannelFlushPromiseNotifier increaseWriteCounter(long j10) {
        ObjectUtil.checkPositiveOrZero(j10, "delta");
        this.writeCounter += j10;
        return this;
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures() {
        return notifyPromises();
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable th2) {
        return notifyPromises(th2);
    }

    @Deprecated
    public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable th2, Throwable th3) {
        return notifyPromises(th2, th3);
    }

    public ChannelFlushPromiseNotifier notifyPromises() {
        notifyPromises0((Throwable) null);
        return this;
    }

    public ChannelFlushPromiseNotifier notifyPromises(Throwable th2) {
        notifyPromises();
        while (true) {
            FlushCheckpoint poll = this.flushCheckpoints.poll();
            if (poll == null) {
                return this;
            }
            boolean z10 = this.tryNotify;
            ChannelPromise promise = poll.promise();
            if (z10) {
                promise.tryFailure(th2);
            } else {
                promise.setFailure(th2);
            }
        }
    }

    public ChannelFlushPromiseNotifier notifyPromises(Throwable th2, Throwable th3) {
        notifyPromises0(th2);
        while (true) {
            FlushCheckpoint poll = this.flushCheckpoints.poll();
            if (poll == null) {
                return this;
            }
            boolean z10 = this.tryNotify;
            ChannelPromise promise = poll.promise();
            if (z10) {
                promise.tryFailure(th3);
            } else {
                promise.setFailure(th3);
            }
        }
    }

    public long writeCounter() {
        return this.writeCounter;
    }
}
