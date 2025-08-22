package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.StreamByteDistributor;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Deque;

public final class UniformStreamByteDistributor implements StreamByteDistributor {
    private int minAllocationChunk = 1024;
    /* access modifiers changed from: private */
    public final Deque<State> queue = new ArrayDeque(4);
    /* access modifiers changed from: private */
    public final Http2Connection.a stateKey;
    /* access modifiers changed from: private */
    public long totalStreamableBytes;

    private final class State {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        boolean enqueued;
        final Http2Stream stream;
        int streamableBytes;
        boolean windowNegative;
        boolean writing;

        State(Http2Stream http2Stream) {
            this.stream = http2Stream;
        }

        /* access modifiers changed from: package-private */
        public void addToQueue() {
            if (!this.enqueued) {
                this.enqueued = true;
                UniformStreamByteDistributor.this.queue.addLast(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void close() {
            removeFromQueue();
            updateStreamableBytes(0, false, 0);
        }

        /* access modifiers changed from: package-private */
        public void removeFromQueue() {
            if (this.enqueued) {
                this.enqueued = false;
                UniformStreamByteDistributor.this.queue.remove(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void updateStreamableBytes(int i10, boolean z10, int i11) {
            int i12 = i10 - this.streamableBytes;
            if (i12 != 0) {
                this.streamableBytes = i10;
                UniformStreamByteDistributor uniformStreamByteDistributor = UniformStreamByteDistributor.this;
                long unused = uniformStreamByteDistributor.totalStreamableBytes = uniformStreamByteDistributor.totalStreamableBytes + ((long) i12);
            }
            this.windowNegative = i11 < 0;
            if (!z10) {
                return;
            }
            if (i11 > 0 || (i11 == 0 && !this.writing)) {
                addToQueue();
            }
        }

        /* access modifiers changed from: package-private */
        public void write(int i10, StreamByteDistributor.Writer writer) throws Http2Exception {
            this.writing = true;
            try {
                writer.write(this.stream, i10);
                this.writing = false;
            } catch (Throwable th2) {
                this.writing = false;
                throw th2;
            }
        }
    }

    public UniformStreamByteDistributor(Http2Connection http2Connection) {
        Http2Connection.a newKey = http2Connection.newKey();
        this.stateKey = newKey;
        Http2Stream connectionStream = http2Connection.connectionStream();
        connectionStream.setProperty(newKey, new State(connectionStream));
        http2Connection.addListener(new Http2ConnectionAdapter() {
            public void onStreamAdded(Http2Stream http2Stream) {
                http2Stream.setProperty(UniformStreamByteDistributor.this.stateKey, new State(http2Stream));
            }

            public void onStreamClosed(Http2Stream http2Stream) {
                UniformStreamByteDistributor.this.state(http2Stream).close();
            }
        });
    }

    /* access modifiers changed from: private */
    public State state(Http2Stream http2Stream) {
        return (State) ((Http2Stream) ObjectUtil.checkNotNull(http2Stream, "stream")).getProperty(this.stateKey);
    }

    public boolean distribute(int i10, StreamByteDistributor.Writer writer) throws Http2Exception {
        int size = this.queue.size();
        if (size == 0) {
            return this.totalStreamableBytes > 0;
        }
        int max = Math.max(this.minAllocationChunk, i10 / size);
        State pollFirst = this.queue.pollFirst();
        while (true) {
            pollFirst.enqueued = false;
            if (!pollFirst.windowNegative) {
                if (i10 == 0 && pollFirst.streamableBytes > 0) {
                    this.queue.addFirst(pollFirst);
                    pollFirst.enqueued = true;
                    break;
                }
                int min = Math.min(max, Math.min(i10, pollFirst.streamableBytes));
                i10 -= min;
                pollFirst.write(min, writer);
            }
            pollFirst = this.queue.pollFirst();
            if (pollFirst == null) {
                break;
            }
        }
        return this.totalStreamableBytes > 0;
    }

    public void minAllocationChunk(int i10) {
        ObjectUtil.checkPositive(i10, "minAllocationChunk");
        this.minAllocationChunk = i10;
    }

    public void updateDependencyTree(int i10, int i11, short s10, boolean z10) {
    }

    public void updateStreamableBytes(StreamByteDistributor.StreamState streamState) {
        state(streamState.stream()).updateStreamableBytes(Http2CodecUtil.streamableBytes(streamState), streamState.hasFrame(), streamState.windowSize());
    }
}
