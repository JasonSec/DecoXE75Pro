package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.handler.codec.http2.Http2Stream;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import org.xbill.DNS.TTL;

public class DefaultHttp2Connection implements Http2Connection {
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2Connection.class);
    final ActiveStreams activeStreams;
    Promise<Void> closePromise;
    final ConnectionStream connectionStream;
    final List<Http2Connection.Listener> listeners;
    final DefaultEndpoint<Http2LocalFlowController> localEndpoint;
    final PropertyKeyRegistry propertyKeyRegistry;
    final DefaultEndpoint<Http2RemoteFlowController> remoteEndpoint;
    final IntObjectMap<Http2Stream> streamMap;

    /* renamed from: io.netty.handler.codec.http2.DefaultHttp2Connection$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.http2.Http2Stream$State[] r0 = io.netty.handler.codec.http2.Http2Stream.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = r0
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.IDLE     // Catch:{ NoSuchFieldError -> 0x0012 }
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
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.RESERVED_REMOTE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.OPEN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.HALF_CLOSED_LOCAL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0049 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.HALF_CLOSED_REMOTE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.DefaultHttp2Connection.AnonymousClass2.<clinit>():void");
        }
    }

    private final class ActiveStreams {
        private final List<Http2Connection.Listener> listeners;
        private final Queue<Event> pendingEvents = new ArrayDeque(4);
        private int pendingIterations;
        private final Set<Http2Stream> streams = new LinkedHashSet();

        ActiveStreams(List<Http2Connection.Listener> list) {
            this.listeners = list;
        }

        public void activate(final DefaultStream defaultStream) {
            if (allowModifications()) {
                addToActiveStreams(defaultStream);
            } else {
                this.pendingEvents.add(new Event() {
                    public void process() {
                        ActiveStreams.this.addToActiveStreams(defaultStream);
                    }
                });
            }
        }

        /* access modifiers changed from: package-private */
        public void addToActiveStreams(DefaultStream defaultStream) {
            if (this.streams.add(defaultStream)) {
                defaultStream.createdBy().numActiveStreams++;
                for (int i10 = 0; i10 < this.listeners.size(); i10++) {
                    try {
                        this.listeners.get(i10).onStreamActive(defaultStream);
                    } catch (Throwable th2) {
                        DefaultHttp2Connection.logger.error("Caught Throwable from listener onStreamActive.", th2);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean allowModifications() {
            return this.pendingIterations == 0;
        }

        public void deactivate(final DefaultStream defaultStream, final Iterator<?> it2) {
            if (allowModifications() || it2 != null) {
                removeFromActiveStreams(defaultStream, it2);
            } else {
                this.pendingEvents.add(new Event() {
                    public void process() {
                        ActiveStreams.this.removeFromActiveStreams(defaultStream, it2);
                    }
                });
            }
        }

        /* access modifiers changed from: package-private */
        public void decrementPendingIterations() {
            this.pendingIterations--;
            if (allowModifications()) {
                while (true) {
                    Event poll = this.pendingEvents.poll();
                    if (poll != null) {
                        try {
                            poll.process();
                        } catch (Throwable th2) {
                            DefaultHttp2Connection.logger.error("Caught Throwable while processing pending ActiveStreams$Event.", th2);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public Http2Stream forEachActiveStream(Http2StreamVisitor http2StreamVisitor) throws Http2Exception {
            incrementPendingIterations();
            try {
                for (Http2Stream next : this.streams) {
                    if (!http2StreamVisitor.visit(next)) {
                        return next;
                    }
                }
                decrementPendingIterations();
                return null;
            } finally {
                decrementPendingIterations();
            }
        }

        /* access modifiers changed from: package-private */
        public void incrementPendingIterations() {
            this.pendingIterations++;
        }

        /* access modifiers changed from: package-private */
        public void removeFromActiveStreams(DefaultStream defaultStream, Iterator<?> it2) {
            if (this.streams.remove(defaultStream)) {
                DefaultEndpoint<? extends Http2FlowController> createdBy = defaultStream.createdBy();
                createdBy.numActiveStreams--;
                DefaultHttp2Connection.this.notifyClosed(defaultStream);
            }
            DefaultHttp2Connection.this.removeStream(defaultStream, it2);
        }

        public int size() {
            return this.streams.size();
        }
    }

    private final class ConnectionStream extends DefaultStream {
        ConnectionStream() {
            super(0, 0, Http2Stream.State.IDLE);
        }

        public Http2Stream close() {
            throw new UnsupportedOperationException();
        }

        public Http2Stream closeLocalSide() {
            throw new UnsupportedOperationException();
        }

        public Http2Stream closeRemoteSide() {
            throw new UnsupportedOperationException();
        }

        /* access modifiers changed from: package-private */
        public DefaultEndpoint<? extends Http2FlowController> createdBy() {
            return null;
        }

        public Http2Stream headersSent(boolean z10) {
            throw new UnsupportedOperationException();
        }

        public boolean isHeadersSent() {
            throw new UnsupportedOperationException();
        }

        public boolean isPushPromiseSent() {
            throw new UnsupportedOperationException();
        }

        public boolean isResetSent() {
            return false;
        }

        public Http2Stream open(boolean z10) {
            throw new UnsupportedOperationException();
        }

        public Http2Stream pushPromiseSent() {
            throw new UnsupportedOperationException();
        }

        public Http2Stream resetSent() {
            throw new UnsupportedOperationException();
        }
    }

    private final class DefaultEndpoint<F extends Http2FlowController> implements Http2Connection.Endpoint<F> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private F flowController;
        private long lastCreatedStreamIdentity = 0;
        /* access modifiers changed from: private */
        public int lastStreamKnownByPeer = -1;
        private int maxActiveStreams;
        private final int maxReservedStreams;
        private int maxStreams;
        private int nextReservationStreamId;
        private int nextStreamIdToCreate;
        int numActiveStreams;
        int numStreams;
        private boolean pushToAllowed;
        private final boolean server;

        DefaultEndpoint(boolean z10, int i10) {
            this.server = z10;
            if (z10) {
                this.nextStreamIdToCreate = 2;
                this.nextReservationStreamId = 0;
            } else {
                this.nextStreamIdToCreate = 1;
                this.nextReservationStreamId = 1;
            }
            this.pushToAllowed = true ^ z10;
            this.maxActiveStreams = Integer.MAX_VALUE;
            this.maxReservedStreams = ObjectUtil.checkPositiveOrZero(i10, "maxReservedStreams");
            updateMaxStreams();
        }

        private void addStream(DefaultStream defaultStream) {
            DefaultHttp2Connection.this.streamMap.put(defaultStream.id(), defaultStream);
            for (int i10 = 0; i10 < DefaultHttp2Connection.this.listeners.size(); i10++) {
                try {
                    DefaultHttp2Connection.this.listeners.get(i10).onStreamAdded(defaultStream);
                } catch (Throwable th2) {
                    DefaultHttp2Connection.logger.error("Caught Throwable from listener onStreamAdded.", th2);
                }
            }
        }

        private void checkNewStreamAllowed(int i10, Http2Stream.State state) throws Http2Exception {
            int i11 = this.lastStreamKnownByPeer;
            if (i11 >= 0 && i10 > i11) {
                throw Http2Exception.streamError(i10, Http2Error.REFUSED_STREAM, "Cannot create stream %d greater than Last-Stream-ID %d from GOAWAY.", Integer.valueOf(i10), Integer.valueOf(this.lastStreamKnownByPeer));
            } else if (isValidStreamId(i10)) {
                int i12 = this.nextStreamIdToCreate;
                if (i10 < i12) {
                    throw Http2Exception.closedStreamError(Http2Error.PROTOCOL_ERROR, "Request stream %d is behind the next expected stream %d", Integer.valueOf(i10), Integer.valueOf(this.nextStreamIdToCreate));
                } else if (i12 > 0) {
                    boolean z10 = state == Http2Stream.State.RESERVED_LOCAL || state == Http2Stream.State.RESERVED_REMOTE;
                    if ((!z10 && !canOpenStream()) || (z10 && this.numStreams >= this.maxStreams)) {
                        Http2Error http2Error = Http2Error.REFUSED_STREAM;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Maximum active streams violated for this endpoint: ");
                        sb2.append(z10 ? this.maxStreams : this.maxActiveStreams);
                        throw Http2Exception.streamError(i10, http2Error, sb2.toString(), new Object[0]);
                    } else if (DefaultHttp2Connection.this.isClosed()) {
                        throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Attempted to create stream id %d after connection was closed", Integer.valueOf(i10));
                    }
                } else {
                    throw new Http2Exception(Http2Error.REFUSED_STREAM, "Stream IDs are exhausted for this endpoint.", Http2Exception.ShutdownHint.GRACEFUL_SHUTDOWN);
                }
            } else if (i10 >= 0) {
                Http2Error http2Error2 = Http2Error.PROTOCOL_ERROR;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i10);
                objArr[1] = this.server ? "server" : "client";
                throw Http2Exception.connectionError(http2Error2, "Request stream %d is not correct for %s connection", objArr);
            } else {
                throw new Http2NoMoreStreamIdsException();
            }
        }

        private void incrementExpectedStreamId(int i10) {
            int i11 = this.nextReservationStreamId;
            if (i10 > i11 && i11 >= 0) {
                this.nextReservationStreamId = i10;
            }
            this.nextStreamIdToCreate = i10 + 2;
            this.numStreams++;
        }

        private boolean isLocal() {
            return this == DefaultHttp2Connection.this.localEndpoint;
        }

        /* access modifiers changed from: private */
        public void lastStreamKnownByPeer(int i10) {
            this.lastStreamKnownByPeer = i10;
        }

        private void updateMaxStreams() {
            this.maxStreams = (int) Math.min(TTL.MAX_VALUE, ((long) this.maxActiveStreams) + ((long) this.maxReservedStreams));
        }

        public void allowPushTo(boolean z10) {
            if (!z10 || !this.server) {
                this.pushToAllowed = z10;
                return;
            }
            throw new IllegalArgumentException("Servers do not allow push");
        }

        public boolean allowPushTo() {
            return this.pushToAllowed;
        }

        public boolean canOpenStream() {
            return this.numActiveStreams < this.maxActiveStreams;
        }

        public DefaultStream createStream(int i10, boolean z10) throws Http2Exception {
            Http2Stream.State activeState = DefaultHttp2Connection.activeState(i10, Http2Stream.State.IDLE, isLocal(), z10);
            checkNewStreamAllowed(i10, activeState);
            long j10 = this.lastCreatedStreamIdentity + 1;
            this.lastCreatedStreamIdentity = j10;
            DefaultStream defaultStream = new DefaultStream(j10, i10, activeState);
            incrementExpectedStreamId(i10);
            addStream(defaultStream);
            defaultStream.activate();
            return defaultStream;
        }

        public boolean created(Http2Stream http2Stream) {
            return (http2Stream instanceof DefaultStream) && ((DefaultStream) http2Stream).createdBy() == this;
        }

        public F flowController() {
            return this.flowController;
        }

        public void flowController(F f10) {
            this.flowController = (Http2FlowController) ObjectUtil.checkNotNull(f10, "flowController");
        }

        public int incrementAndGetNextStreamId() {
            int i10 = this.nextReservationStreamId;
            if (i10 < 0) {
                return i10;
            }
            int i11 = i10 + 2;
            this.nextReservationStreamId = i11;
            return i11;
        }

        public boolean isServer() {
            return this.server;
        }

        public boolean isValidStreamId(int i10) {
            if (i10 <= 0) {
                return false;
            }
            return this.server == ((i10 & 1) == 0);
        }

        public int lastStreamCreated() {
            return Math.max(0, this.nextStreamIdToCreate - 2);
        }

        public int lastStreamKnownByPeer() {
            return this.lastStreamKnownByPeer;
        }

        public int maxActiveStreams() {
            return this.maxActiveStreams;
        }

        public void maxActiveStreams(int i10) {
            this.maxActiveStreams = i10;
            updateMaxStreams();
        }

        public boolean mayHaveCreatedStream(int i10) {
            return isValidStreamId(i10) && i10 <= lastStreamCreated();
        }

        public int numActiveStreams() {
            return this.numActiveStreams;
        }

        public Http2Connection.Endpoint<? extends Http2FlowController> opposite() {
            return isLocal() ? DefaultHttp2Connection.this.remoteEndpoint : DefaultHttp2Connection.this.localEndpoint;
        }

        public DefaultStream reservePushStream(int i10, Http2Stream http2Stream) throws Http2Exception {
            if (http2Stream == null) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Parent stream missing", new Object[0]);
            } else if (!isLocal() ? !http2Stream.state().remoteSideOpen() : !http2Stream.state().localSideOpen()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d is not open for sending push promise", Integer.valueOf(http2Stream.id()));
            } else if (opposite().allowPushTo()) {
                Http2Stream.State state = isLocal() ? Http2Stream.State.RESERVED_LOCAL : Http2Stream.State.RESERVED_REMOTE;
                checkNewStreamAllowed(i10, state);
                long j10 = 1 + this.lastCreatedStreamIdentity;
                this.lastCreatedStreamIdentity = j10;
                DefaultStream defaultStream = new DefaultStream(j10, i10, state);
                incrementExpectedStreamId(i10);
                addStream(defaultStream);
                return defaultStream;
            } else {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server push not allowed to opposite endpoint", new Object[0]);
            }
        }
    }

    final class DefaultPropertyKey implements Http2Connection.a {
        final int index;

        DefaultPropertyKey(int i10) {
            this.index = i10;
        }

        /* access modifiers changed from: package-private */
        public DefaultPropertyKey verifyConnection(Http2Connection http2Connection) {
            if (http2Connection == DefaultHttp2Connection.this) {
                return this;
            }
            throw new IllegalArgumentException("Using a key that was not created by this connection");
        }
    }

    private class DefaultStream implements Http2Stream {
        private static final byte META_STATE_RECV_HEADERS = 16;
        private static final byte META_STATE_RECV_TRAILERS = 32;
        private static final byte META_STATE_SENT_HEADERS = 2;
        private static final byte META_STATE_SENT_PUSHPROMISE = 8;
        private static final byte META_STATE_SENT_RST = 1;
        private static final byte META_STATE_SENT_TRAILERS = 4;

        /* renamed from: id  reason: collision with root package name */
        private final int f87883id;
        private final long identity;
        private byte metaState;
        private final PropertyMap properties = new PropertyMap();
        private Http2Stream.State state;

        private class PropertyMap {
            Object[] values;

            private PropertyMap() {
                this.values = EmptyArrays.EMPTY_OBJECTS;
            }

            /* access modifiers changed from: package-private */
            public <V> V add(DefaultPropertyKey defaultPropertyKey, V v10) {
                resizeIfNecessary(defaultPropertyKey.index);
                V[] vArr = this.values;
                int i10 = defaultPropertyKey.index;
                V v11 = vArr[i10];
                vArr[i10] = v10;
                return v11;
            }

            /* access modifiers changed from: package-private */
            public <V> V get(DefaultPropertyKey defaultPropertyKey) {
                int i10 = defaultPropertyKey.index;
                V[] vArr = this.values;
                if (i10 >= vArr.length) {
                    return null;
                }
                return vArr[i10];
            }

            /* access modifiers changed from: package-private */
            public <V> V remove(DefaultPropertyKey defaultPropertyKey) {
                int i10 = defaultPropertyKey.index;
                V[] vArr = this.values;
                if (i10 >= vArr.length) {
                    return null;
                }
                V v10 = vArr[i10];
                vArr[i10] = null;
                return v10;
            }

            /* access modifiers changed from: package-private */
            public void resizeIfNecessary(int i10) {
                Object[] objArr = this.values;
                if (i10 >= objArr.length) {
                    this.values = Arrays.copyOf(objArr, DefaultHttp2Connection.this.propertyKeyRegistry.size());
                }
            }
        }

        DefaultStream(long j10, int i10, Http2Stream.State state2) {
            this.identity = j10;
            this.f87883id = i10;
            this.state = state2;
        }

        /* access modifiers changed from: package-private */
        public void activate() {
            Http2Stream.State state2 = this.state;
            if (state2 == Http2Stream.State.HALF_CLOSED_LOCAL) {
                headersSent(false);
            } else if (state2 == Http2Stream.State.HALF_CLOSED_REMOTE) {
                headersReceived(false);
            }
            DefaultHttp2Connection.this.activeStreams.activate(this);
        }

        public Http2Stream close() {
            return close((Iterator<?>) null);
        }

        /* access modifiers changed from: package-private */
        public Http2Stream close(Iterator<?> it2) {
            Http2Stream.State state2 = this.state;
            Http2Stream.State state3 = Http2Stream.State.CLOSED;
            if (state2 == state3) {
                return this;
            }
            this.state = state3;
            DefaultEndpoint<? extends Http2FlowController> createdBy = createdBy();
            createdBy.numStreams--;
            DefaultHttp2Connection.this.activeStreams.deactivate(this, it2);
            return this;
        }

        public Http2Stream closeLocalSide() {
            int i10 = AnonymousClass2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
            if (i10 == 4) {
                this.state = Http2Stream.State.HALF_CLOSED_LOCAL;
                DefaultHttp2Connection.this.notifyHalfClosed(this);
            } else if (i10 != 5) {
                close();
            }
            return this;
        }

        public Http2Stream closeRemoteSide() {
            int i10 = AnonymousClass2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
            if (i10 == 4) {
                this.state = Http2Stream.State.HALF_CLOSED_REMOTE;
                DefaultHttp2Connection.this.notifyHalfClosed(this);
            } else if (i10 != 6) {
                close();
            }
            return this;
        }

        /* access modifiers changed from: package-private */
        public DefaultEndpoint<? extends Http2FlowController> createdBy() {
            return DefaultHttp2Connection.this.localEndpoint.isValidStreamId(this.f87883id) ? DefaultHttp2Connection.this.localEndpoint : DefaultHttp2Connection.this.remoteEndpoint;
        }

        public boolean equals(Object obj) {
            return super.equals(obj);
        }

        public final <V> V getProperty(Http2Connection.a aVar) {
            return this.properties.get(DefaultHttp2Connection.this.verifyKey(aVar));
        }

        public int hashCode() {
            long j10 = this.identity;
            return j10 == 0 ? System.identityHashCode(this) : (int) (j10 ^ (j10 >>> 32));
        }

        public Http2Stream headersReceived(boolean z10) {
            if (!z10) {
                this.metaState = (byte) (this.metaState | (isHeadersReceived() ? (byte) 32 : 16));
            }
            return this;
        }

        public Http2Stream headersSent(boolean z10) {
            if (!z10) {
                this.metaState = (byte) (this.metaState | (isHeadersSent() ? (byte) 4 : 2));
            }
            return this;
        }

        public final int id() {
            return this.f87883id;
        }

        public boolean isHeadersReceived() {
            return (this.metaState & 16) != 0;
        }

        public boolean isHeadersSent() {
            return (this.metaState & 2) != 0;
        }

        /* access modifiers changed from: package-private */
        public final boolean isLocal() {
            return DefaultHttp2Connection.this.localEndpoint.isValidStreamId(this.f87883id);
        }

        public boolean isPushPromiseSent() {
            return (this.metaState & 8) != 0;
        }

        public boolean isResetSent() {
            return (this.metaState & 1) != 0;
        }

        public boolean isTrailersReceived() {
            return (this.metaState & 32) != 0;
        }

        public boolean isTrailersSent() {
            return (this.metaState & 4) != 0;
        }

        public Http2Stream open(boolean z10) throws Http2Exception {
            this.state = DefaultHttp2Connection.activeState(this.f87883id, this.state, isLocal(), z10);
            DefaultEndpoint<? extends Http2FlowController> createdBy = createdBy();
            if (createdBy.canOpenStream()) {
                activate();
                return this;
            }
            Http2Error http2Error = Http2Error.PROTOCOL_ERROR;
            throw Http2Exception.connectionError(http2Error, "Maximum active streams violated for this endpoint: " + createdBy.maxActiveStreams(), new Object[0]);
        }

        public Http2Stream pushPromiseSent() {
            this.metaState = (byte) (this.metaState | 8);
            return this;
        }

        public final <V> V removeProperty(Http2Connection.a aVar) {
            return this.properties.remove(DefaultHttp2Connection.this.verifyKey(aVar));
        }

        public Http2Stream resetSent() {
            this.metaState = (byte) (this.metaState | 1);
            return this;
        }

        public final <V> V setProperty(Http2Connection.a aVar, V v10) {
            return this.properties.add(DefaultHttp2Connection.this.verifyKey(aVar), v10);
        }

        public final Http2Stream.State state() {
            return this.state;
        }
    }

    interface Event {
        void process();
    }

    private final class PropertyKeyRegistry {
        final List<DefaultPropertyKey> keys;

        private PropertyKeyRegistry() {
            this.keys = new ArrayList(4);
        }

        /* access modifiers changed from: package-private */
        public DefaultPropertyKey newKey() {
            DefaultPropertyKey defaultPropertyKey = new DefaultPropertyKey(this.keys.size());
            this.keys.add(defaultPropertyKey);
            return defaultPropertyKey;
        }

        /* access modifiers changed from: package-private */
        public int size() {
            return this.keys.size();
        }
    }

    public DefaultHttp2Connection(boolean z10) {
        this(z10, 100);
    }

    public DefaultHttp2Connection(boolean z10, int i10) {
        IntObjectHashMap intObjectHashMap = new IntObjectHashMap();
        this.streamMap = intObjectHashMap;
        this.propertyKeyRegistry = new PropertyKeyRegistry();
        ConnectionStream connectionStream2 = new ConnectionStream();
        this.connectionStream = connectionStream2;
        ArrayList arrayList = new ArrayList(4);
        this.listeners = arrayList;
        this.activeStreams = new ActiveStreams(arrayList);
        this.localEndpoint = new DefaultEndpoint<>(z10, z10 ? Integer.MAX_VALUE : i10);
        this.remoteEndpoint = new DefaultEndpoint<>(!z10, i10);
        intObjectHashMap.put(connectionStream2.id(), connectionStream2);
    }

    static Http2Stream.State activeState(int i10, Http2Stream.State state, boolean z10, boolean z11) throws Http2Exception {
        int i11 = AnonymousClass2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[state.ordinal()];
        if (i11 == 1) {
            return z11 ? z10 ? Http2Stream.State.HALF_CLOSED_LOCAL : Http2Stream.State.HALF_CLOSED_REMOTE : Http2Stream.State.OPEN;
        }
        if (i11 == 2) {
            return Http2Stream.State.HALF_CLOSED_REMOTE;
        }
        if (i11 == 3) {
            return Http2Stream.State.HALF_CLOSED_LOCAL;
        }
        Http2Error http2Error = Http2Error.PROTOCOL_ERROR;
        throw Http2Exception.streamError(i10, http2Error, "Attempting to open a stream in an invalid state: " + state, new Object[0]);
    }

    private void closeStreamsGreaterThanLastKnownStreamId(final int i10, final DefaultEndpoint<?> defaultEndpoint) throws Http2Exception {
        forEachActiveStream(new Http2StreamVisitor() {
            public boolean visit(Http2Stream http2Stream) {
                if (http2Stream.id() <= i10 || !defaultEndpoint.isValidStreamId(http2Stream.id())) {
                    return true;
                }
                http2Stream.close();
                return true;
            }
        });
    }

    private boolean isStreamMapEmpty() {
        return this.streamMap.size() == 1;
    }

    public void addListener(Http2Connection.Listener listener) {
        this.listeners.add(listener);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.util.concurrent.Future<java.lang.Void> close(io.netty.util.concurrent.Promise<java.lang.Void> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "promise"
            io.netty.util.internal.ObjectUtil.checkNotNull(r3, r0)
            io.netty.util.concurrent.Promise<java.lang.Void> r0 = r2.closePromise
            if (r0 == 0) goto L_0x001f
            if (r0 != r3) goto L_0x000c
            goto L_0x0021
        L_0x000c:
            boolean r1 = r3 instanceof io.netty.channel.ChannelPromise
            if (r1 == 0) goto L_0x0019
            io.netty.channel.ChannelFuture r0 = (io.netty.channel.ChannelFuture) r0
            boolean r0 = r0.isVoid()
            if (r0 == 0) goto L_0x0019
            goto L_0x001f
        L_0x0019:
            io.netty.util.concurrent.Promise<java.lang.Void> r0 = r2.closePromise
            io.netty.util.concurrent.PromiseNotifier.cascade(r0, r3)
            goto L_0x0021
        L_0x001f:
            r2.closePromise = r3
        L_0x0021:
            boolean r0 = r2.isStreamMapEmpty()
            if (r0 == 0) goto L_0x002c
            r0 = 0
            r3.trySuccess(r0)
            return r3
        L_0x002c:
            io.netty.util.collection.IntObjectMap<io.netty.handler.codec.http2.Http2Stream> r3 = r2.streamMap
            java.lang.Iterable r3 = r3.entries()
            java.util.Iterator r3 = r3.iterator()
            io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams r0 = r2.activeStreams
            boolean r0 = r0.allowModifications()
            if (r0 == 0) goto L_0x006c
            io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams r0 = r2.activeStreams
            r0.incrementPendingIterations()
        L_0x0043:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x0065 }
            if (r0 == 0) goto L_0x005f
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x0065 }
            io.netty.util.collection.IntObjectMap$PrimitiveEntry r0 = (io.netty.util.collection.IntObjectMap.PrimitiveEntry) r0     // Catch:{ all -> 0x0065 }
            java.lang.Object r0 = r0.value()     // Catch:{ all -> 0x0065 }
            io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream r0 = (io.netty.handler.codec.http2.DefaultHttp2Connection.DefaultStream) r0     // Catch:{ all -> 0x0065 }
            int r1 = r0.id()     // Catch:{ all -> 0x0065 }
            if (r1 == 0) goto L_0x0043
            r0.close(r3)     // Catch:{ all -> 0x0065 }
            goto L_0x0043
        L_0x005f:
            io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams r3 = r2.activeStreams
            r3.decrementPendingIterations()
            goto L_0x0088
        L_0x0065:
            r3 = move-exception
            io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams r0 = r2.activeStreams
            r0.decrementPendingIterations()
            throw r3
        L_0x006c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x0088
            java.lang.Object r0 = r3.next()
            io.netty.util.collection.IntObjectMap$PrimitiveEntry r0 = (io.netty.util.collection.IntObjectMap.PrimitiveEntry) r0
            java.lang.Object r0 = r0.value()
            io.netty.handler.codec.http2.Http2Stream r0 = (io.netty.handler.codec.http2.Http2Stream) r0
            int r1 = r0.id()
            if (r1 == 0) goto L_0x006c
            r0.close()
            goto L_0x006c
        L_0x0088:
            io.netty.util.concurrent.Promise<java.lang.Void> r3 = r2.closePromise
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.DefaultHttp2Connection.close(io.netty.util.concurrent.Promise):io.netty.util.concurrent.Future");
    }

    public Http2Stream connectionStream() {
        return this.connectionStream;
    }

    public Http2Stream forEachActiveStream(Http2StreamVisitor http2StreamVisitor) throws Http2Exception {
        return this.activeStreams.forEachActiveStream(http2StreamVisitor);
    }

    public void goAwayReceived(int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
        if (this.localEndpoint.lastStreamKnownByPeer() < 0 || this.localEndpoint.lastStreamKnownByPeer() >= i10) {
            this.localEndpoint.lastStreamKnownByPeer(i10);
            for (int i11 = 0; i11 < this.listeners.size(); i11++) {
                try {
                    this.listeners.get(i11).onGoAwayReceived(i10, j10, byteBuf);
                } catch (Throwable th2) {
                    logger.error("Caught Throwable from listener onGoAwayReceived.", th2);
                }
            }
            closeStreamsGreaterThanLastKnownStreamId(i10, this.localEndpoint);
            return;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "lastStreamId MUST NOT increase. Current value: %d new value: %d", Integer.valueOf(this.localEndpoint.lastStreamKnownByPeer()), Integer.valueOf(i10));
    }

    public boolean goAwayReceived() {
        return this.localEndpoint.lastStreamKnownByPeer >= 0;
    }

    public boolean goAwaySent() {
        return this.remoteEndpoint.lastStreamKnownByPeer >= 0;
    }

    public boolean goAwaySent(int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
        if (this.remoteEndpoint.lastStreamKnownByPeer() >= 0) {
            if (i10 == this.remoteEndpoint.lastStreamKnownByPeer()) {
                return false;
            }
            if (i10 > this.remoteEndpoint.lastStreamKnownByPeer()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Last stream identifier must not increase between sending multiple GOAWAY frames (was '%d', is '%d').", Integer.valueOf(this.remoteEndpoint.lastStreamKnownByPeer()), Integer.valueOf(i10));
            }
        }
        this.remoteEndpoint.lastStreamKnownByPeer(i10);
        for (int i11 = 0; i11 < this.listeners.size(); i11++) {
            try {
                this.listeners.get(i11).onGoAwaySent(i10, j10, byteBuf);
            } catch (Throwable th2) {
                logger.error("Caught Throwable from listener onGoAwaySent.", th2);
            }
        }
        closeStreamsGreaterThanLastKnownStreamId(i10, this.remoteEndpoint);
        return true;
    }

    /* access modifiers changed from: package-private */
    public final boolean isClosed() {
        return this.closePromise != null;
    }

    public boolean isServer() {
        return this.localEndpoint.isServer();
    }

    public Http2Connection.Endpoint<Http2LocalFlowController> local() {
        return this.localEndpoint;
    }

    public Http2Connection.a newKey() {
        return this.propertyKeyRegistry.newKey();
    }

    /* access modifiers changed from: package-private */
    public void notifyClosed(Http2Stream http2Stream) {
        for (int i10 = 0; i10 < this.listeners.size(); i10++) {
            try {
                this.listeners.get(i10).onStreamClosed(http2Stream);
            } catch (Throwable th2) {
                logger.error("Caught Throwable from listener onStreamClosed.", th2);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void notifyHalfClosed(Http2Stream http2Stream) {
        for (int i10 = 0; i10 < this.listeners.size(); i10++) {
            try {
                this.listeners.get(i10).onStreamHalfClosed(http2Stream);
            } catch (Throwable th2) {
                logger.error("Caught Throwable from listener onStreamHalfClosed.", th2);
            }
        }
    }

    public int numActiveStreams() {
        return this.activeStreams.size();
    }

    public Http2Connection.Endpoint<Http2RemoteFlowController> remote() {
        return this.remoteEndpoint;
    }

    public void removeListener(Http2Connection.Listener listener) {
        this.listeners.remove(listener);
    }

    /* access modifiers changed from: package-private */
    public void removeStream(DefaultStream defaultStream, Iterator<?> it2) {
        boolean z10 = true;
        if (it2 != null) {
            it2.remove();
        } else if (this.streamMap.remove(defaultStream.id()) == null) {
            z10 = false;
        }
        if (z10) {
            for (int i10 = 0; i10 < this.listeners.size(); i10++) {
                try {
                    this.listeners.get(i10).onStreamRemoved(defaultStream);
                } catch (Throwable th2) {
                    logger.error("Caught Throwable from listener onStreamRemoved.", th2);
                }
            }
            if (this.closePromise != null && isStreamMapEmpty()) {
                this.closePromise.trySuccess(null);
            }
        }
    }

    public Http2Stream stream(int i10) {
        return this.streamMap.get(i10);
    }

    public boolean streamMayHaveExisted(int i10) {
        return this.remoteEndpoint.mayHaveCreatedStream(i10) || this.localEndpoint.mayHaveCreatedStream(i10);
    }

    /* access modifiers changed from: package-private */
    public final DefaultPropertyKey verifyKey(Http2Connection.a aVar) {
        return ((DefaultPropertyKey) ObjectUtil.checkNotNull((DefaultPropertyKey) aVar, "key")).verifyConnection(this);
    }
}
