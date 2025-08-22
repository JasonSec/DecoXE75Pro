package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.StreamByteDistributor;
import io.netty.util.collection.IntCollections;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.EmptyPriorityQueue;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.PriorityQueueNode;
import io.netty.util.internal.SystemPropertyUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.xbill.DNS.TTL;

public final class WeightedFairQueueByteDistributor implements StreamByteDistributor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_MAX_STATE_ONLY_SIZE = 5;
    static final int INITIAL_CHILDREN_MAP_SIZE = Math.max(1, SystemPropertyUtil.getInt("io.netty.http2.childrenMapSize", 2));
    private int allocationQuantum;
    private final Http2Connection connection;
    /* access modifiers changed from: private */
    public final State connectionState;
    /* access modifiers changed from: private */
    public final int maxStateOnlySize;
    /* access modifiers changed from: private */
    public final Http2Connection.a stateKey;
    /* access modifiers changed from: private */
    public final IntObjectMap<State> stateOnlyMap;
    /* access modifiers changed from: private */
    public final PriorityQueue<State> stateOnlyRemovalQueue;

    /* renamed from: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.handler.codec.http2.Http2Stream$State[] r0 = io.netty.handler.codec.http2.Http2Stream.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = r0
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.RESERVED_REMOTE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.RESERVED_LOCAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.AnonymousClass2.<clinit>():void");
        }
    }

    private static final class ParentChangedEvent {
        final State oldParent;
        final State state;

        ParentChangedEvent(State state2, State state3) {
            this.state = state2;
            this.oldParent = state3;
        }
    }

    private final class State implements PriorityQueueNode {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte STATE_IS_ACTIVE = 1;
        private static final byte STATE_IS_DISTRIBUTING = 2;
        private static final byte STATE_STREAM_ACTIVATED = 4;
        int activeCountForTree;
        IntObjectMap<State> children;
        int dependencyTreeDepth;
        private byte flags;
        State parent;
        long pseudoTime;
        private final PriorityQueue<State> pseudoTimeQueue;
        private int pseudoTimeQueueIndex;
        long pseudoTimeToWrite;
        private int stateOnlyQueueIndex;
        Http2Stream stream;
        final int streamId;
        int streamableBytes;
        long totalQueuedWeights;
        short weight;

        State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, int i10) {
            this(i10, (Http2Stream) null, 0);
        }

        State(int i10, Http2Stream http2Stream, int i11) {
            this.children = IntCollections.emptyMap();
            this.pseudoTimeQueueIndex = -1;
            this.stateOnlyQueueIndex = -1;
            this.weight = 16;
            this.stream = http2Stream;
            this.streamId = i10;
            this.pseudoTimeQueue = new DefaultPriorityQueue(StatePseudoTimeComparator.INSTANCE, i11);
        }

        State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, Http2Stream http2Stream) {
            this(weightedFairQueueByteDistributor, http2Stream, 0);
        }

        State(WeightedFairQueueByteDistributor weightedFairQueueByteDistributor, Http2Stream http2Stream, int i10) {
            this(http2Stream.id(), http2Stream, i10);
        }

        private long getTotalWeight() {
            long j10 = 0;
            for (State state : this.children.values()) {
                j10 += (long) state.weight;
            }
            return j10;
        }

        private void initChildren() {
            this.children = new IntObjectHashMap(WeightedFairQueueByteDistributor.INITIAL_CHILDREN_MAP_SIZE);
        }

        private void initChildrenIfEmpty() {
            if (this.children == IntCollections.emptyMap()) {
                initChildren();
            }
        }

        private IntObjectMap<State> removeAllChildrenExcept(State state) {
            State remove = this.children.remove(state.streamId);
            IntObjectMap<State> intObjectMap = this.children;
            initChildren();
            if (remove != null) {
                this.children.put(remove.streamId, remove);
            }
            return intObjectMap;
        }

        private void setActive() {
            this.flags = (byte) (this.flags | 1);
        }

        private void setParent(State state) {
            State state2;
            if (!(this.activeCountForTree == 0 || (state2 = this.parent) == null)) {
                state2.removePseudoTimeQueue(this);
                this.parent.activeCountChangeForTree(-this.activeCountForTree);
            }
            this.parent = state;
            this.dependencyTreeDepth = state == null ? Integer.MAX_VALUE : state.dependencyTreeDepth + 1;
        }

        private void toString(StringBuilder sb2) {
            sb2.append("{streamId ");
            sb2.append(this.streamId);
            sb2.append(" streamableBytes ");
            sb2.append(this.streamableBytes);
            sb2.append(" activeCountForTree ");
            sb2.append(this.activeCountForTree);
            sb2.append(" pseudoTimeQueueIndex ");
            sb2.append(this.pseudoTimeQueueIndex);
            sb2.append(" pseudoTimeToWrite ");
            sb2.append(this.pseudoTimeToWrite);
            sb2.append(" pseudoTime ");
            sb2.append(this.pseudoTime);
            sb2.append(" flags ");
            sb2.append(this.flags);
            sb2.append(" pseudoTimeQueue.size() ");
            sb2.append(this.pseudoTimeQueue.size());
            sb2.append(" stateOnlyQueueIndex ");
            sb2.append(this.stateOnlyQueueIndex);
            sb2.append(" parent.streamId ");
            State state = this.parent;
            sb2.append(state == null ? -1 : state.streamId);
            sb2.append("} [");
            if (!this.pseudoTimeQueue.isEmpty()) {
                for (State state2 : this.pseudoTimeQueue) {
                    state2.toString(sb2);
                    sb2.append(", ");
                }
                sb2.setLength(sb2.length() - 2);
            }
            sb2.append(']');
        }

        private void unsetActive() {
            this.flags = (byte) (this.flags & -2);
        }

        /* access modifiers changed from: package-private */
        public void activeCountChangeForTree(int i10) {
            int i11 = this.activeCountForTree + i10;
            this.activeCountForTree = i11;
            State state = this.parent;
            if (state != null) {
                if (i11 == 0) {
                    state.removePseudoTimeQueue(this);
                } else if (i11 == i10 && !isDistributing()) {
                    this.parent.offerAndInitializePseudoTime(this);
                }
                this.parent.activeCountChangeForTree(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void close() {
            updateStreamableBytes(0, false);
            this.stream = null;
        }

        /* access modifiers changed from: package-private */
        public boolean isActive() {
            return (this.flags & 1) != 0;
        }

        /* access modifiers changed from: package-private */
        public boolean isDescendantOf(State state) {
            for (State state2 = this.parent; state2 != null; state2 = state2.parent) {
                if (state2 == state) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean isDistributing() {
            return (this.flags & 2) != 0;
        }

        /* access modifiers changed from: package-private */
        public void offerAndInitializePseudoTime(State state) {
            state.pseudoTimeToWrite = this.pseudoTime;
            offerPseudoTimeQueue(state);
        }

        /* access modifiers changed from: package-private */
        public void offerPseudoTimeQueue(State state) {
            this.pseudoTimeQueue.offer(state);
            this.totalQueuedWeights += (long) state.weight;
        }

        /* access modifiers changed from: package-private */
        public State peekPseudoTimeQueue() {
            return (State) this.pseudoTimeQueue.peek();
        }

        /* access modifiers changed from: package-private */
        public State pollPseudoTimeQueue() {
            State state = (State) this.pseudoTimeQueue.poll();
            this.totalQueuedWeights -= (long) state.weight;
            return state;
        }

        public int priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue) {
            return defaultPriorityQueue == WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue ? this.stateOnlyQueueIndex : this.pseudoTimeQueueIndex;
        }

        public void priorityQueueIndex(DefaultPriorityQueue<?> defaultPriorityQueue, int i10) {
            if (defaultPriorityQueue == WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue) {
                this.stateOnlyQueueIndex = i10;
            } else {
                this.pseudoTimeQueueIndex = i10;
            }
        }

        /* access modifiers changed from: package-private */
        public void removeChild(State state) {
            if (this.children.remove(state.streamId) != null) {
                ArrayList arrayList = new ArrayList(state.children.size() + 1);
                arrayList.add(new ParentChangedEvent(state, state.parent));
                state.setParent((State) null);
                if (!state.children.isEmpty()) {
                    Iterator<IntObjectMap.PrimitiveEntry<State>> it2 = state.children.entries().iterator();
                    long totalWeight = state.getTotalWeight();
                    do {
                        State state2 = (State) it2.next().value();
                        state2.weight = (short) ((int) Math.max(1, ((long) (state2.weight * state.weight)) / totalWeight));
                        takeChild(it2, state2, false, arrayList);
                    } while (it2.hasNext());
                }
                WeightedFairQueueByteDistributor.this.notifyParentChanged(arrayList);
            }
        }

        /* access modifiers changed from: package-private */
        public void removePseudoTimeQueue(State state) {
            if (this.pseudoTimeQueue.removeTyped(state)) {
                this.totalQueuedWeights -= (long) state.weight;
            }
        }

        /* access modifiers changed from: package-private */
        public void setDistributing() {
            this.flags = (byte) (this.flags | 2);
        }

        /* access modifiers changed from: package-private */
        public void setStreamReservedOrActivated() {
            this.flags = (byte) (this.flags | 4);
        }

        /* access modifiers changed from: package-private */
        public void takeChild(State state, boolean z10, List<ParentChangedEvent> list) {
            takeChild((Iterator<IntObjectMap.PrimitiveEntry<State>>) null, state, z10, list);
        }

        /* access modifiers changed from: package-private */
        public void takeChild(Iterator<IntObjectMap.PrimitiveEntry<State>> it2, State state, boolean z10, List<ParentChangedEvent> list) {
            State state2 = state.parent;
            if (state2 != this) {
                list.add(new ParentChangedEvent(state, state2));
                state.setParent(this);
                if (it2 != null) {
                    it2.remove();
                } else if (state2 != null) {
                    state2.children.remove(state.streamId);
                }
                initChildrenIfEmpty();
                State put = this.children.put(state.streamId, state);
            }
            if (z10 && !this.children.isEmpty()) {
                Iterator<IntObjectMap.PrimitiveEntry<State>> it3 = removeAllChildrenExcept(state).entries().iterator();
                while (it3.hasNext()) {
                    state.takeChild(it3, (State) it3.next().value(), false, list);
                }
            }
        }

        public String toString() {
            int i10 = this.activeCountForTree;
            if (i10 <= 0) {
                i10 = 1;
            }
            StringBuilder sb2 = new StringBuilder(i10 * 256);
            toString(sb2);
            return sb2.toString();
        }

        /* access modifiers changed from: package-private */
        public void unsetDistributing() {
            this.flags = (byte) (this.flags & -3);
        }

        /* access modifiers changed from: package-private */
        public void updatePseudoTime(State state, int i10, long j10) {
            this.pseudoTimeToWrite = Math.min(this.pseudoTimeToWrite, state.pseudoTime) + ((((long) i10) * j10) / ((long) this.weight));
        }

        /* access modifiers changed from: package-private */
        public void updateStreamableBytes(int i10, boolean z10) {
            if (isActive() != z10) {
                if (z10) {
                    activeCountChangeForTree(1);
                    setActive();
                } else {
                    activeCountChangeForTree(-1);
                    unsetActive();
                }
            }
            this.streamableBytes = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean wasStreamReservedOrActivated() {
            return (this.flags & 4) != 0;
        }

        /* access modifiers changed from: package-private */
        public void write(int i10, StreamByteDistributor.Writer writer) throws Http2Exception {
            try {
                writer.write(this.stream, i10);
            } catch (Throwable th2) {
                throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th2, "byte distribution write error", new Object[0]);
            }
        }
    }

    private static final class StateOnlyComparator implements Comparator<State>, Serializable {
        static final StateOnlyComparator INSTANCE = new StateOnlyComparator();
        private static final long serialVersionUID = -4806936913002105966L;

        private StateOnlyComparator() {
        }

        public int compare(State state, State state2) {
            boolean wasStreamReservedOrActivated = state.wasStreamReservedOrActivated();
            if (wasStreamReservedOrActivated != state2.wasStreamReservedOrActivated()) {
                return wasStreamReservedOrActivated ? -1 : 1;
            }
            int i10 = state2.dependencyTreeDepth - state.dependencyTreeDepth;
            return i10 != 0 ? i10 : state.streamId - state2.streamId;
        }
    }

    private static final class StatePseudoTimeComparator implements Comparator<State>, Serializable {
        static final StatePseudoTimeComparator INSTANCE = new StatePseudoTimeComparator();
        private static final long serialVersionUID = -1437548640227161828L;

        private StatePseudoTimeComparator() {
        }

        public int compare(State state, State state2) {
            return MathUtil.compare(state.pseudoTimeToWrite, state2.pseudoTimeToWrite);
        }
    }

    public WeightedFairQueueByteDistributor(Http2Connection http2Connection) {
        this(http2Connection, 5);
    }

    public WeightedFairQueueByteDistributor(Http2Connection http2Connection, int i10) {
        PriorityQueue<State> priorityQueue;
        this.allocationQuantum = 1024;
        ObjectUtil.checkPositiveOrZero(i10, "maxStateOnlySize");
        if (i10 == 0) {
            this.stateOnlyMap = IntCollections.emptyMap();
            priorityQueue = EmptyPriorityQueue.instance();
        } else {
            this.stateOnlyMap = new IntObjectHashMap(i10);
            priorityQueue = new DefaultPriorityQueue<>(StateOnlyComparator.INSTANCE, i10 + 2);
        }
        this.stateOnlyRemovalQueue = priorityQueue;
        this.maxStateOnlySize = i10;
        this.connection = http2Connection;
        Http2Connection.a newKey = http2Connection.newKey();
        this.stateKey = newKey;
        Http2Stream connectionStream = http2Connection.connectionStream();
        State state = new State(this, connectionStream, 16);
        this.connectionState = state;
        connectionStream.setProperty(newKey, state);
        http2Connection.addListener(new Http2ConnectionAdapter() {
            public void onStreamActive(Http2Stream http2Stream) {
                WeightedFairQueueByteDistributor.this.state(http2Stream).setStreamReservedOrActivated();
            }

            public void onStreamAdded(Http2Stream http2Stream) {
                State state = (State) WeightedFairQueueByteDistributor.this.stateOnlyMap.remove(http2Stream.id());
                if (state == null) {
                    state = new State(WeightedFairQueueByteDistributor.this, http2Stream);
                    ArrayList arrayList = new ArrayList(1);
                    WeightedFairQueueByteDistributor.this.connectionState.takeChild(state, false, arrayList);
                    WeightedFairQueueByteDistributor.this.notifyParentChanged(arrayList);
                } else {
                    WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue.removeTyped(state);
                    state.stream = http2Stream;
                }
                int i10 = AnonymousClass2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
                if (i10 == 1 || i10 == 2) {
                    state.setStreamReservedOrActivated();
                }
                http2Stream.setProperty(WeightedFairQueueByteDistributor.this.stateKey, state);
            }

            public void onStreamClosed(Http2Stream http2Stream) {
                WeightedFairQueueByteDistributor.this.state(http2Stream).close();
            }

            public void onStreamRemoved(Http2Stream http2Stream) {
                State access$400 = WeightedFairQueueByteDistributor.this.state(http2Stream);
                access$400.stream = null;
                if (WeightedFairQueueByteDistributor.this.maxStateOnlySize == 0) {
                    access$400.parent.removeChild(access$400);
                    return;
                }
                if (WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue.size() == WeightedFairQueueByteDistributor.this.maxStateOnlySize) {
                    State state = (State) WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue.peek();
                    if (StateOnlyComparator.INSTANCE.compare(state, access$400) >= 0) {
                        access$400.parent.removeChild(access$400);
                        return;
                    }
                    WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue.poll();
                    state.parent.removeChild(state);
                    WeightedFairQueueByteDistributor.this.stateOnlyMap.remove(state.streamId);
                }
                WeightedFairQueueByteDistributor.this.stateOnlyRemovalQueue.add(access$400);
                WeightedFairQueueByteDistributor.this.stateOnlyMap.put(access$400.streamId, access$400);
            }
        });
    }

    private int distribute(int i10, StreamByteDistributor.Writer writer, State state) throws Http2Exception {
        if (!state.isActive()) {
            return distributeToChildren(i10, writer, state);
        }
        int min = Math.min(i10, state.streamableBytes);
        state.write(min, writer);
        if (min == 0 && i10 != 0) {
            state.updateStreamableBytes(state.streamableBytes, false);
        }
        return min;
    }

    private int distributeToChildren(int i10, StreamByteDistributor.Writer writer, State state) throws Http2Exception {
        long j10 = state.totalQueuedWeights;
        State pollPseudoTimeQueue = state.pollPseudoTimeQueue();
        State peekPseudoTimeQueue = state.peekPseudoTimeQueue();
        pollPseudoTimeQueue.setDistributing();
        if (peekPseudoTimeQueue != null) {
            try {
                i10 = Math.min(i10, (int) Math.min((((peekPseudoTimeQueue.pseudoTimeToWrite - pollPseudoTimeQueue.pseudoTimeToWrite) * ((long) pollPseudoTimeQueue.weight)) / j10) + ((long) this.allocationQuantum), TTL.MAX_VALUE));
            } catch (Throwable th2) {
                pollPseudoTimeQueue.unsetDistributing();
                if (pollPseudoTimeQueue.activeCountForTree != 0) {
                    state.offerPseudoTimeQueue(pollPseudoTimeQueue);
                }
                throw th2;
            }
        }
        int distribute = distribute(i10, writer, pollPseudoTimeQueue);
        state.pseudoTime += (long) distribute;
        pollPseudoTimeQueue.updatePseudoTime(state, distribute, j10);
        pollPseudoTimeQueue.unsetDistributing();
        if (pollPseudoTimeQueue.activeCountForTree != 0) {
            state.offerPseudoTimeQueue(pollPseudoTimeQueue);
        }
        return distribute;
    }

    private State state(int i10) {
        Http2Stream stream = this.connection.stream(i10);
        return stream != null ? state(stream) : this.stateOnlyMap.get(i10);
    }

    /* access modifiers changed from: private */
    public State state(Http2Stream http2Stream) {
        return (State) http2Stream.getProperty(this.stateKey);
    }

    public void allocationQuantum(int i10) {
        ObjectUtil.checkPositive(i10, "allocationQuantum");
        this.allocationQuantum = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean distribute(int r4, io.netty.handler.codec.http2.StreamByteDistributor.Writer r5) throws io.netty.handler.codec.http2.Http2Exception {
        /*
            r3 = this;
            io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State r0 = r3.connectionState
            int r0 = r0.activeCountForTree
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State r0 = r3.connectionState
            int r2 = r0.activeCountForTree
            int r0 = r3.distributeToChildren(r4, r5, r0)
            int r4 = r4 - r0
            io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State r0 = r3.connectionState
            int r0 = r0.activeCountForTree
            if (r0 == 0) goto L_0x001b
            if (r4 > 0) goto L_0x0008
            if (r2 != r0) goto L_0x0008
        L_0x001b:
            if (r0 == 0) goto L_0x001e
            r1 = 1
        L_0x001e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.distribute(int, io.netty.handler.codec.http2.StreamByteDistributor$Writer):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean isChild(int i10, int i11, short s10) {
        State state = state(i11);
        if (state.children.containsKey(i10)) {
            State state2 = state(i10);
            return state2.parent == state && state2.weight == s10;
        }
    }

    /* access modifiers changed from: package-private */
    public void notifyParentChanged(List<ParentChangedEvent> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            ParentChangedEvent parentChangedEvent = list.get(i10);
            this.stateOnlyRemovalQueue.priorityChanged(parentChangedEvent.state);
            State state = parentChangedEvent.state;
            State state2 = state.parent;
            if (!(state2 == null || state.activeCountForTree == 0)) {
                state2.offerAndInitializePseudoTime(state);
                State state3 = parentChangedEvent.state;
                state3.parent.activeCountChangeForTree(state3.activeCountForTree);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int numChildren(int i10) {
        State state = state(i10);
        if (state == null) {
            return 0;
        }
        return state.children.size();
    }

    public void updateDependencyTree(int i10, int i11, short s10, boolean z10) {
        ArrayList arrayList;
        State state;
        State state2 = state(i10);
        if (state2 == null) {
            if (this.maxStateOnlySize != 0) {
                state2 = new State(this, i10);
                this.stateOnlyRemovalQueue.add(state2);
                this.stateOnlyMap.put(i10, state2);
            } else {
                return;
            }
        }
        State state3 = state(i11);
        int i12 = 0;
        if (state3 == null) {
            if (this.maxStateOnlySize != 0) {
                state3 = new State(this, i11);
                this.stateOnlyRemovalQueue.add(state3);
                this.stateOnlyMap.put(i11, state3);
                ArrayList arrayList2 = new ArrayList(1);
                this.connectionState.takeChild(state3, false, arrayList2);
                notifyParentChanged(arrayList2);
            } else {
                return;
            }
        }
        if (!(state2.activeCountForTree == 0 || (state = state2.parent) == null)) {
            state.totalQueuedWeights += (long) (s10 - state2.weight);
        }
        state2.weight = s10;
        if (state3 != state2.parent || (z10 && state3.children.size() != 1)) {
            if (state3.isDescendantOf(state2)) {
                arrayList = new ArrayList((z10 ? state3.children.size() : 0) + 2);
                state2.parent.takeChild(state3, false, arrayList);
            } else {
                if (z10) {
                    i12 = state3.children.size();
                }
                arrayList = new ArrayList(i12 + 1);
            }
            state3.takeChild(state2, z10, arrayList);
            notifyParentChanged(arrayList);
        }
        while (this.stateOnlyRemovalQueue.size() > this.maxStateOnlySize) {
            State state4 = (State) this.stateOnlyRemovalQueue.poll();
            state4.parent.removeChild(state4);
            this.stateOnlyMap.remove(state4.streamId);
        }
    }

    public void updateStreamableBytes(StreamByteDistributor.StreamState streamState) {
        state(streamState.stream()).updateStreamableBytes(Http2CodecUtil.streamableBytes(streamState), streamState.hasFrame() && streamState.windowSize() >= 0);
    }
}
