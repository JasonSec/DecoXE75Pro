package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelPromise;
import io.netty.util.internal.PlatformDependent;
import java.util.Comparator;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

final class SpdySession {
    private final AtomicInteger activeLocalStreams = new AtomicInteger();
    private final AtomicInteger activeRemoteStreams = new AtomicInteger();
    /* access modifiers changed from: private */
    public final Map<Integer, StreamState> activeStreams = PlatformDependent.newConcurrentHashMap();
    private final AtomicInteger receiveWindowSize;
    private final AtomicInteger sendWindowSize;
    private final StreamComparator streamComparator = new StreamComparator();

    public static final class PendingWrite {
        final ChannelPromise promise;
        final SpdyDataFrame spdyDataFrame;

        PendingWrite(SpdyDataFrame spdyDataFrame2, ChannelPromise channelPromise) {
            this.spdyDataFrame = spdyDataFrame2;
            this.promise = channelPromise;
        }

        /* access modifiers changed from: package-private */
        public void fail(Throwable th2) {
            this.spdyDataFrame.release();
            this.promise.setFailure(th2);
        }
    }

    private final class StreamComparator implements Comparator<Integer> {
        StreamComparator() {
        }

        public int compare(Integer num, Integer num2) {
            int priority = ((StreamState) SpdySession.this.activeStreams.get(num)).getPriority() - ((StreamState) SpdySession.this.activeStreams.get(num2)).getPriority();
            return priority != 0 ? priority : num.intValue() - num2.intValue();
        }
    }

    private static final class StreamState {
        private boolean localSideClosed;
        private final Queue<PendingWrite> pendingWriteQueue = new ConcurrentLinkedQueue();
        private final byte priority;
        private final AtomicInteger receiveWindowSize;
        private int receiveWindowSizeLowerBound;
        private boolean receivedReply;
        private boolean remoteSideClosed;
        private final AtomicInteger sendWindowSize;

        StreamState(byte b10, boolean z10, boolean z11, int i10, int i11) {
            this.priority = b10;
            this.remoteSideClosed = z10;
            this.localSideClosed = z11;
            this.sendWindowSize = new AtomicInteger(i10);
            this.receiveWindowSize = new AtomicInteger(i11);
        }

        /* access modifiers changed from: package-private */
        public void clearPendingWrites(Throwable th2) {
            while (true) {
                PendingWrite poll = this.pendingWriteQueue.poll();
                if (poll != null) {
                    poll.fail(th2);
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void closeLocalSide() {
            this.localSideClosed = true;
        }

        /* access modifiers changed from: package-private */
        public void closeRemoteSide() {
            this.remoteSideClosed = true;
        }

        /* access modifiers changed from: package-private */
        public PendingWrite getPendingWrite() {
            return this.pendingWriteQueue.peek();
        }

        /* access modifiers changed from: package-private */
        public byte getPriority() {
            return this.priority;
        }

        /* access modifiers changed from: package-private */
        public int getReceiveWindowSizeLowerBound() {
            return this.receiveWindowSizeLowerBound;
        }

        /* access modifiers changed from: package-private */
        public int getSendWindowSize() {
            return this.sendWindowSize.get();
        }

        /* access modifiers changed from: package-private */
        public boolean hasReceivedReply() {
            return this.receivedReply;
        }

        /* access modifiers changed from: package-private */
        public boolean isLocalSideClosed() {
            return this.localSideClosed;
        }

        /* access modifiers changed from: package-private */
        public boolean isRemoteSideClosed() {
            return this.remoteSideClosed;
        }

        /* access modifiers changed from: package-private */
        public boolean putPendingWrite(PendingWrite pendingWrite) {
            return this.pendingWriteQueue.offer(pendingWrite);
        }

        /* access modifiers changed from: package-private */
        public void receivedReply() {
            this.receivedReply = true;
        }

        /* access modifiers changed from: package-private */
        public PendingWrite removePendingWrite() {
            return this.pendingWriteQueue.poll();
        }

        /* access modifiers changed from: package-private */
        public void setReceiveWindowSizeLowerBound(int i10) {
            this.receiveWindowSizeLowerBound = i10;
        }

        /* access modifiers changed from: package-private */
        public int updateReceiveWindowSize(int i10) {
            return this.receiveWindowSize.addAndGet(i10);
        }

        /* access modifiers changed from: package-private */
        public int updateSendWindowSize(int i10) {
            return this.sendWindowSize.addAndGet(i10);
        }
    }

    SpdySession(int i10, int i11) {
        this.sendWindowSize = new AtomicInteger(i10);
        this.receiveWindowSize = new AtomicInteger(i11);
    }

    private StreamState removeActiveStream(int i10, boolean z10) {
        StreamState remove = this.activeStreams.remove(Integer.valueOf(i10));
        if (remove != null) {
            (z10 ? this.activeRemoteStreams : this.activeLocalStreams).decrementAndGet();
        }
        return remove;
    }

    /* access modifiers changed from: package-private */
    public void acceptStream(int i10, byte b10, boolean z10, boolean z11, int i11, int i12, boolean z12) {
        if ((!z10 || !z11) && this.activeStreams.put(Integer.valueOf(i10), new StreamState(b10, z10, z11, i11, i12)) == null) {
            (z12 ? this.activeRemoteStreams : this.activeLocalStreams).incrementAndGet();
        }
    }

    /* access modifiers changed from: package-private */
    public Map<Integer, StreamState> activeStreams() {
        TreeMap treeMap = new TreeMap(this.streamComparator);
        treeMap.putAll(this.activeStreams);
        return treeMap;
    }

    /* access modifiers changed from: package-private */
    public void closeLocalSide(int i10, boolean z10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            streamState.closeLocalSide();
            if (streamState.isRemoteSideClosed()) {
                removeActiveStream(i10, z10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void closeRemoteSide(int i10, boolean z10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            streamState.closeRemoteSide();
            if (streamState.isLocalSideClosed()) {
                removeActiveStream(i10, z10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public PendingWrite getPendingWrite(int i10) {
        PendingWrite pendingWrite;
        if (i10 == 0) {
            for (Map.Entry<Integer, StreamState> value : activeStreams().entrySet()) {
                StreamState streamState = (StreamState) value.getValue();
                if (streamState.getSendWindowSize() > 0 && (pendingWrite = streamState.getPendingWrite()) != null) {
                    return pendingWrite;
                }
            }
            return null;
        }
        StreamState streamState2 = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState2 != null) {
            return streamState2.getPendingWrite();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int getReceiveWindowSizeLowerBound(int i10) {
        StreamState streamState;
        if (i10 == 0 || (streamState = this.activeStreams.get(Integer.valueOf(i10))) == null) {
            return 0;
        }
        return streamState.getReceiveWindowSizeLowerBound();
    }

    /* access modifiers changed from: package-private */
    public int getSendWindowSize(int i10) {
        if (i10 == 0) {
            return this.sendWindowSize.get();
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            return streamState.getSendWindowSize();
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public boolean hasReceivedReply(int i10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        return streamState != null && streamState.hasReceivedReply();
    }

    /* access modifiers changed from: package-private */
    public boolean isActiveStream(int i10) {
        return this.activeStreams.containsKey(Integer.valueOf(i10));
    }

    /* access modifiers changed from: package-private */
    public boolean isLocalSideClosed(int i10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        return streamState == null || streamState.isLocalSideClosed();
    }

    /* access modifiers changed from: package-private */
    public boolean isRemoteSideClosed(int i10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        return streamState == null || streamState.isRemoteSideClosed();
    }

    /* access modifiers changed from: package-private */
    public boolean noActiveStreams() {
        return this.activeStreams.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public int numActiveStreams(boolean z10) {
        return (z10 ? this.activeRemoteStreams : this.activeLocalStreams).get();
    }

    /* access modifiers changed from: package-private */
    public boolean putPendingWrite(int i10, PendingWrite pendingWrite) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        return streamState != null && streamState.putPendingWrite(pendingWrite);
    }

    /* access modifiers changed from: package-private */
    public void receivedReply(int i10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            streamState.receivedReply();
        }
    }

    /* access modifiers changed from: package-private */
    public PendingWrite removePendingWrite(int i10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            return streamState.removePendingWrite();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void removeStream(int i10, Throwable th2, boolean z10) {
        StreamState removeActiveStream = removeActiveStream(i10, z10);
        if (removeActiveStream != null) {
            removeActiveStream.clearPendingWrites(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public void updateAllReceiveWindowSizes(int i10) {
        for (StreamState next : this.activeStreams.values()) {
            next.updateReceiveWindowSize(i10);
            if (i10 < 0) {
                next.setReceiveWindowSizeLowerBound(i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void updateAllSendWindowSizes(int i10) {
        for (StreamState updateSendWindowSize : this.activeStreams.values()) {
            updateSendWindowSize.updateSendWindowSize(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public int updateReceiveWindowSize(int i10, int i11) {
        if (i10 == 0) {
            return this.receiveWindowSize.addAndGet(i11);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState == null) {
            return -1;
        }
        if (i11 > 0) {
            streamState.setReceiveWindowSizeLowerBound(0);
        }
        return streamState.updateReceiveWindowSize(i11);
    }

    /* access modifiers changed from: package-private */
    public int updateSendWindowSize(int i10, int i11) {
        if (i10 == 0) {
            return this.sendWindowSize.addAndGet(i11);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i10));
        if (streamState != null) {
            return streamState.updateSendWindowSize(i11);
        }
        return -1;
    }
}
