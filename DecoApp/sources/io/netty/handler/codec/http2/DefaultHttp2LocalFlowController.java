package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.handler.codec.http2.Http2Stream;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import org.xbill.DNS.TTL;

public class DefaultHttp2LocalFlowController implements Http2LocalFlowController {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final float DEFAULT_WINDOW_UPDATE_RATIO = 0.5f;
    /* access modifiers changed from: private */
    public static final FlowState REDUCED_FLOW_STATE = new FlowState() {
        public boolean consumeBytes(int i10) throws Http2Exception {
            return false;
        }

        public void endOfStream(boolean z10) {
            throw new UnsupportedOperationException();
        }

        public void incrementFlowControlWindows(int i10) throws Http2Exception {
        }

        public void incrementInitialStreamWindow(int i10) {
        }

        public int initialWindowSize() {
            return 0;
        }

        public void receiveFlowControlledFrame(int i10) throws Http2Exception {
            throw new UnsupportedOperationException();
        }

        public int unconsumedBytes() {
            return 0;
        }

        public void window(int i10) {
            throw new UnsupportedOperationException();
        }

        public int windowSize() {
            return 0;
        }

        public float windowUpdateRatio() {
            throw new UnsupportedOperationException();
        }

        public void windowUpdateRatio(float f10) {
            throw new UnsupportedOperationException();
        }

        public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
            throw new UnsupportedOperationException();
        }
    };
    private final Http2Connection connection;
    /* access modifiers changed from: private */
    public ChannelHandlerContext ctx;
    /* access modifiers changed from: private */
    public Http2FrameWriter frameWriter;
    /* access modifiers changed from: private */
    public int initialWindowSize;
    /* access modifiers changed from: private */
    public final Http2Connection.a stateKey;
    /* access modifiers changed from: private */
    public float windowUpdateRatio;

    private final class AutoRefillState extends DefaultState {
        AutoRefillState(Http2Stream http2Stream, int i10) {
            super(http2Stream, i10);
        }

        public boolean consumeBytes(int i10) throws Http2Exception {
            return false;
        }

        public void receiveFlowControlledFrame(int i10) throws Http2Exception {
            super.receiveFlowControlledFrame(i10);
            super.consumeBytes(i10);
        }
    }

    private class DefaultState implements FlowState {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean endOfStream;
        private int initialStreamWindowSize;
        private int lowerBound;
        private int processedWindow;
        private final Http2Stream stream;
        private float streamWindowUpdateRatio;
        private int window;

        DefaultState(Http2Stream http2Stream, int i10) {
            this.stream = http2Stream;
            window(i10);
            this.streamWindowUpdateRatio = DefaultHttp2LocalFlowController.this.windowUpdateRatio;
        }

        private void returnProcessedBytes(int i10) throws Http2Exception {
            int i11 = this.processedWindow;
            if (i11 - i10 >= this.window) {
                this.processedWindow = i11 - i10;
                return;
            }
            throw Http2Exception.streamError(this.stream.id(), Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d", Integer.valueOf(this.stream.id()));
        }

        private void writeWindowUpdate() throws Http2Exception {
            int i10 = this.initialStreamWindowSize - this.processedWindow;
            try {
                incrementFlowControlWindows(i10);
                DefaultHttp2LocalFlowController.this.frameWriter.writeWindowUpdate(DefaultHttp2LocalFlowController.this.ctx, this.stream.id(), i10, DefaultHttp2LocalFlowController.this.ctx.newPromise());
            } catch (Throwable th2) {
                throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th2, "Attempting to return too many bytes for stream %d", Integer.valueOf(this.stream.id()));
            }
        }

        public boolean consumeBytes(int i10) throws Http2Exception {
            returnProcessedBytes(i10);
            return writeWindowUpdateIfNeeded();
        }

        public void endOfStream(boolean z10) {
            this.endOfStream = z10;
        }

        public void incrementFlowControlWindows(int i10) throws Http2Exception {
            if (i10 <= 0 || this.window <= Integer.MAX_VALUE - i10) {
                this.window += i10;
                this.processedWindow += i10;
                this.lowerBound = Math.min(i10, 0);
                return;
            }
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window overflowed for stream: %d", Integer.valueOf(this.stream.id()));
        }

        public void incrementInitialStreamWindow(int i10) {
            int min = (int) Math.min(TTL.MAX_VALUE, Math.max(0, ((long) this.initialStreamWindowSize) + ((long) i10)));
            int i11 = this.initialStreamWindowSize;
            this.initialStreamWindowSize = i11 + (min - i11);
        }

        public int initialWindowSize() {
            return this.initialStreamWindowSize;
        }

        public void receiveFlowControlledFrame(int i10) throws Http2Exception {
            int i11 = this.window - i10;
            this.window = i11;
            if (i11 < this.lowerBound) {
                throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window exceeded for stream: %d", Integer.valueOf(this.stream.id()));
            }
        }

        public int unconsumedBytes() {
            return this.processedWindow - this.window;
        }

        public void window(int i10) {
            this.initialStreamWindowSize = i10;
            this.processedWindow = i10;
            this.window = i10;
        }

        public int windowSize() {
            return this.window;
        }

        public float windowUpdateRatio() {
            return this.streamWindowUpdateRatio;
        }

        public void windowUpdateRatio(float f10) {
            this.streamWindowUpdateRatio = f10;
        }

        public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
            if (this.endOfStream || this.initialStreamWindowSize <= 0 || DefaultHttp2LocalFlowController.isClosed(this.stream) || this.processedWindow > ((int) (((float) this.initialStreamWindowSize) * this.streamWindowUpdateRatio))) {
                return false;
            }
            writeWindowUpdate();
            return true;
        }
    }

    private interface FlowState {
        boolean consumeBytes(int i10) throws Http2Exception;

        void endOfStream(boolean z10);

        void incrementFlowControlWindows(int i10) throws Http2Exception;

        void incrementInitialStreamWindow(int i10);

        int initialWindowSize();

        void receiveFlowControlledFrame(int i10) throws Http2Exception;

        int unconsumedBytes();

        void window(int i10);

        int windowSize();

        float windowUpdateRatio();

        void windowUpdateRatio(float f10);

        boolean writeWindowUpdateIfNeeded() throws Http2Exception;
    }

    private final class WindowUpdateVisitor implements Http2StreamVisitor {
        private Http2Exception.CompositeStreamException compositeException;
        private final int delta;

        WindowUpdateVisitor(int i10) {
            this.delta = i10;
        }

        public void throwIfError() throws Http2Exception.CompositeStreamException {
            Http2Exception.CompositeStreamException compositeStreamException = this.compositeException;
            if (compositeStreamException != null) {
                throw compositeStreamException;
            }
        }

        public boolean visit(Http2Stream http2Stream) throws Http2Exception {
            try {
                FlowState access$300 = DefaultHttp2LocalFlowController.this.state(http2Stream);
                access$300.incrementFlowControlWindows(this.delta);
                access$300.incrementInitialStreamWindow(this.delta);
                return true;
            } catch (Http2Exception.StreamException e10) {
                if (this.compositeException == null) {
                    this.compositeException = new Http2Exception.CompositeStreamException(e10.error(), 4);
                }
                this.compositeException.add(e10);
                return true;
            }
        }
    }

    public DefaultHttp2LocalFlowController(Http2Connection http2Connection) {
        this(http2Connection, 0.5f, false);
    }

    public DefaultHttp2LocalFlowController(Http2Connection http2Connection, float f10, boolean z10) {
        this.initialWindowSize = 65535;
        this.connection = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        windowUpdateRatio(f10);
        Http2Connection.a newKey = http2Connection.newKey();
        this.stateKey = newKey;
        http2Connection.connectionStream().setProperty(newKey, z10 ? new AutoRefillState(http2Connection.connectionStream(), this.initialWindowSize) : new DefaultState(http2Connection.connectionStream(), this.initialWindowSize));
        http2Connection.addListener(new Http2ConnectionAdapter() {
            public void onStreamActive(Http2Stream http2Stream) {
                Http2Connection.a access$000 = DefaultHttp2LocalFlowController.this.stateKey;
                DefaultHttp2LocalFlowController defaultHttp2LocalFlowController = DefaultHttp2LocalFlowController.this;
                http2Stream.setProperty(access$000, new DefaultState(http2Stream, defaultHttp2LocalFlowController.initialWindowSize));
            }

            public void onStreamAdded(Http2Stream http2Stream) {
                http2Stream.setProperty(DefaultHttp2LocalFlowController.this.stateKey, DefaultHttp2LocalFlowController.REDUCED_FLOW_STATE);
            }

            public void onStreamClosed(Http2Stream http2Stream) {
                try {
                    FlowState access$300 = DefaultHttp2LocalFlowController.this.state(http2Stream);
                    int unconsumedBytes = access$300.unconsumedBytes();
                    if (DefaultHttp2LocalFlowController.this.ctx != null && unconsumedBytes > 0 && DefaultHttp2LocalFlowController.this.consumeAllBytes(access$300, unconsumedBytes)) {
                        DefaultHttp2LocalFlowController.this.ctx.flush();
                    }
                } catch (Http2Exception e10) {
                    PlatformDependent.throwException(e10);
                } catch (Throwable th2) {
                    http2Stream.setProperty(DefaultHttp2LocalFlowController.this.stateKey, DefaultHttp2LocalFlowController.REDUCED_FLOW_STATE);
                    throw th2;
                }
                http2Stream.setProperty(DefaultHttp2LocalFlowController.this.stateKey, DefaultHttp2LocalFlowController.REDUCED_FLOW_STATE);
            }
        });
    }

    private static void checkValidRatio(float f10) {
        double d10 = (double) f10;
        if (Double.compare(d10, 0.0d) <= 0 || Double.compare(d10, 1.0d) >= 0) {
            throw new IllegalArgumentException("Invalid ratio: " + f10);
        }
    }

    private FlowState connectionState() {
        return (FlowState) this.connection.connectionStream().getProperty(this.stateKey);
    }

    /* access modifiers changed from: private */
    public boolean consumeAllBytes(FlowState flowState, int i10) throws Http2Exception {
        return flowState.consumeBytes(i10) | connectionState().consumeBytes(i10);
    }

    /* access modifiers changed from: private */
    public static boolean isClosed(Http2Stream http2Stream) {
        return http2Stream.state() == Http2Stream.State.CLOSED;
    }

    /* access modifiers changed from: private */
    public FlowState state(Http2Stream http2Stream) {
        return (FlowState) http2Stream.getProperty(this.stateKey);
    }

    public void channelHandlerContext(ChannelHandlerContext channelHandlerContext) {
        this.ctx = (ChannelHandlerContext) ObjectUtil.checkNotNull(channelHandlerContext, "ctx");
    }

    public boolean consumeBytes(Http2Stream http2Stream, int i10) throws Http2Exception {
        ObjectUtil.checkPositiveOrZero(i10, "numBytes");
        if (i10 == 0 || http2Stream == null || isClosed(http2Stream)) {
            return false;
        }
        if (http2Stream.id() != 0) {
            return consumeAllBytes(state(http2Stream), i10);
        }
        throw new UnsupportedOperationException("Returning bytes for the connection window is not supported");
    }

    public DefaultHttp2LocalFlowController frameWriter(Http2FrameWriter http2FrameWriter) {
        this.frameWriter = (Http2FrameWriter) ObjectUtil.checkNotNull(http2FrameWriter, "frameWriter");
        return this;
    }

    public void incrementWindowSize(Http2Stream http2Stream, int i10) throws Http2Exception {
        FlowState state = state(http2Stream);
        state.incrementInitialStreamWindow(i10);
        state.writeWindowUpdateIfNeeded();
    }

    public int initialWindowSize() {
        return this.initialWindowSize;
    }

    public int initialWindowSize(Http2Stream http2Stream) {
        return state(http2Stream).initialWindowSize();
    }

    public void initialWindowSize(int i10) throws Http2Exception {
        this.initialWindowSize = i10;
        WindowUpdateVisitor windowUpdateVisitor = new WindowUpdateVisitor(i10 - this.initialWindowSize);
        this.connection.forEachActiveStream(windowUpdateVisitor);
        windowUpdateVisitor.throwIfError();
    }

    public void receiveFlowControlledFrame(Http2Stream http2Stream, ByteBuf byteBuf, int i10, boolean z10) throws Http2Exception {
        int readableBytes = byteBuf.readableBytes() + i10;
        FlowState connectionState = connectionState();
        connectionState.receiveFlowControlledFrame(readableBytes);
        if (http2Stream != null && !isClosed(http2Stream)) {
            FlowState state = state(http2Stream);
            state.endOfStream(z10);
            state.receiveFlowControlledFrame(readableBytes);
        } else if (readableBytes > 0) {
            connectionState.consumeBytes(readableBytes);
        }
    }

    public int unconsumedBytes(Http2Stream http2Stream) {
        return state(http2Stream).unconsumedBytes();
    }

    public int windowSize(Http2Stream http2Stream) {
        return state(http2Stream).windowSize();
    }

    public float windowUpdateRatio() {
        return this.windowUpdateRatio;
    }

    public float windowUpdateRatio(Http2Stream http2Stream) throws Http2Exception {
        return state(http2Stream).windowUpdateRatio();
    }

    public void windowUpdateRatio(float f10) {
        checkValidRatio(f10);
        this.windowUpdateRatio = f10;
    }

    public void windowUpdateRatio(Http2Stream http2Stream, float f10) throws Http2Exception {
        checkValidRatio(f10);
        FlowState state = state(http2Stream);
        state.windowUpdateRatio(f10);
        state.writeWindowUpdateIfNeeded();
    }
}
