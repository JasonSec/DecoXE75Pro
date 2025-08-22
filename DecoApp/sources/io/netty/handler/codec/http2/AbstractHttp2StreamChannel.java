package io.netty.handler.codec.http2;

import androidx.core.app.NotificationCompat;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.VoidChannelPromise;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.channel.socket.ChannelOutputShutdownEvent;
import io.netty.handler.codec.http2.Http2FrameCodec;
import io.netty.handler.ssl.SslCloseCompletionEvent;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kl.a;
import org.xbill.DNS.TTL;

abstract class AbstractHttp2StreamChannel extends DefaultAttributeMap implements Http2StreamChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Http2FrameStreamVisitor CHANNEL_INPUT_SHUTDOWN_READ_COMPLETE_VISITOR = new UserEventStreamVisitor(ChannelInputShutdownReadComplete.INSTANCE);
    static final Http2FrameStreamVisitor CHANNEL_OUTPUT_SHUTDOWN_EVENT_VISITOR = new UserEventStreamVisitor(ChannelOutputShutdownEvent.INSTANCE);
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final int MIN_HTTP2_FRAME_SIZE = 9;
    static final Http2FrameStreamVisitor SSL_CLOSE_COMPLETION_EVENT_VISITOR = new UserEventStreamVisitor(SslCloseCompletionEvent.SUCCESS);
    private static final AtomicLongFieldUpdater<AbstractHttp2StreamChannel> TOTAL_PENDING_SIZE_UPDATER;
    private static final AtomicIntegerFieldUpdater<AbstractHttp2StreamChannel> UNWRITABLE_UPDATER;
    static final Http2FrameStreamVisitor WRITABLE_VISITOR = new Http2FrameStreamVisitor() {
        public boolean visit(Http2FrameStream http2FrameStream) {
            ((AbstractHttp2StreamChannel) ((Http2FrameCodec.DefaultHttp2FrameStream) http2FrameStream).attachment).trySetWritable();
            return true;
        }
    };
    /* access modifiers changed from: private */
    public static final InternalLogger logger;
    private final ChannelId channelId;
    /* access modifiers changed from: private */
    public final ChannelPromise closePromise;
    /* access modifiers changed from: private */
    public final Http2StreamChannelConfig config = new Http2StreamChannelConfig(this);
    private Runnable fireChannelWritabilityChangedTask;
    /* access modifiers changed from: private */
    public boolean firstFrameWritten;
    /* access modifiers changed from: private */
    public int flowControlledBytes;
    /* access modifiers changed from: private */
    public Queue<Object> inboundBuffer;
    /* access modifiers changed from: private */
    public boolean outboundClosed;
    /* access modifiers changed from: private */
    public final ChannelPipeline pipeline;
    /* access modifiers changed from: private */
    public boolean readCompletePending;
    /* access modifiers changed from: private */
    public ReadStatus readStatus = ReadStatus.IDLE;
    /* access modifiers changed from: private */
    public volatile boolean registered;
    /* access modifiers changed from: private */
    public final Http2FrameCodec.DefaultHttp2FrameStream stream;
    private volatile long totalPendingSize;
    /* access modifiers changed from: private */
    public final Http2ChannelUnsafe unsafe = new Http2ChannelUnsafe();
    private volatile int unwritable;
    /* access modifiers changed from: private */
    public final ChannelFutureListener windowUpdateFrameWriteListener = new ChannelFutureListener() {
        public void operationComplete(ChannelFuture channelFuture) {
            AbstractHttp2StreamChannel.windowUpdateFrameWriteComplete(channelFuture, AbstractHttp2StreamChannel.this);
        }
    };

    /* renamed from: io.netty.handler.codec.http2.AbstractHttp2StreamChannel$5  reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$AbstractHttp2StreamChannel$ReadStatus;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.handler.codec.http2.AbstractHttp2StreamChannel$ReadStatus[] r0 = io.netty.handler.codec.http2.AbstractHttp2StreamChannel.ReadStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$AbstractHttp2StreamChannel$ReadStatus = r0
                io.netty.handler.codec.http2.AbstractHttp2StreamChannel$ReadStatus r1 = io.netty.handler.codec.http2.AbstractHttp2StreamChannel.ReadStatus.IDLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$AbstractHttp2StreamChannel$ReadStatus     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http2.AbstractHttp2StreamChannel$ReadStatus r1 = io.netty.handler.codec.http2.AbstractHttp2StreamChannel.ReadStatus.IN_PROGRESS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.AbstractHttp2StreamChannel.AnonymousClass5.<clinit>():void");
        }
    }

    private static final class FlowControlledFrameSizeEstimator implements MessageSizeEstimator {
        /* access modifiers changed from: private */
        public static final MessageSizeEstimator.Handle HANDLE_INSTANCE = new MessageSizeEstimator.Handle() {
            public int size(Object obj) {
                if (obj instanceof Http2DataFrame) {
                    return (int) Math.min(TTL.MAX_VALUE, ((long) ((Http2DataFrame) obj).initialFlowControlledBytes()) + 9);
                }
                return 9;
            }
        };
        static final FlowControlledFrameSizeEstimator INSTANCE = new FlowControlledFrameSizeEstimator();

        private FlowControlledFrameSizeEstimator() {
        }

        public MessageSizeEstimator.Handle newHandle() {
            return HANDLE_INSTANCE;
        }
    }

    private final class Http2ChannelUnsafe implements Channel.Unsafe {
        private boolean closeInitiated;
        private boolean readEOS;
        private boolean receivedEndOfStream;
        private RecvByteBufAllocator.Handle recvHandle;
        private boolean sentEndOfStream;
        private final VoidChannelPromise unsafeVoidPromise;
        private boolean writeDoneAndNoFlush;

        private Http2ChannelUnsafe() {
            this.unsafeVoidPromise = new VoidChannelPromise(AbstractHttp2StreamChannel.this, false);
        }

        private void fireChannelInactiveAndDeregister(final ChannelPromise channelPromise, final boolean z10) {
            if (channelPromise.setUncancellable()) {
                if (!AbstractHttp2StreamChannel.this.registered) {
                    channelPromise.setSuccess();
                } else {
                    invokeLater(new Runnable() {
                        public void run() {
                            if (z10) {
                                AbstractHttp2StreamChannel.this.pipeline.fireChannelInactive();
                            }
                            if (AbstractHttp2StreamChannel.this.registered) {
                                boolean unused = AbstractHttp2StreamChannel.this.registered = false;
                                AbstractHttp2StreamChannel.this.pipeline.fireChannelUnregistered();
                            }
                            Http2ChannelUnsafe.this.safeSetSuccess(channelPromise);
                        }
                    });
                }
            }
        }

        /* access modifiers changed from: private */
        public void firstWriteComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
            Throwable cause = channelFuture.cause();
            if (cause == null) {
                channelPromise.setSuccess();
                return;
            }
            closeForcibly();
            channelPromise.setFailure(wrapStreamClosedError(cause));
        }

        private void invokeLater(Runnable runnable) {
            try {
                AbstractHttp2StreamChannel.this.eventLoop().execute(runnable);
            } catch (RejectedExecutionException e10) {
                AbstractHttp2StreamChannel.logger.warn("Can't invoke task later as EventLoop rejected it", (Throwable) e10);
            }
        }

        private boolean isEndOfStream(Http2Frame http2Frame) {
            if (http2Frame instanceof Http2HeadersFrame) {
                return ((Http2HeadersFrame) http2Frame).isEndStream();
            }
            if (http2Frame instanceof Http2DataFrame) {
                return ((Http2DataFrame) http2Frame).isEndStream();
            }
            return false;
        }

        private Object pollQueuedMessage() {
            if (AbstractHttp2StreamChannel.this.inboundBuffer == null) {
                return null;
            }
            return AbstractHttp2StreamChannel.this.inboundBuffer.poll();
        }

        private void resetReadStatus() {
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = AbstractHttp2StreamChannel.this;
            ReadStatus unused = abstractHttp2StreamChannel.readStatus = abstractHttp2StreamChannel.readStatus == ReadStatus.REQUESTED ? ReadStatus.IN_PROGRESS : ReadStatus.IDLE;
        }

        /* access modifiers changed from: private */
        public void safeSetSuccess(ChannelPromise channelPromise) {
            if (!(channelPromise instanceof VoidChannelPromise) && !channelPromise.trySuccess()) {
                AbstractHttp2StreamChannel.logger.warn("Failed to mark a promise as success because it is done already: {}", (Object) channelPromise);
            }
        }

        private void updateLocalWindowIfNeeded() {
            if (AbstractHttp2StreamChannel.this.flowControlledBytes != 0 && !AbstractHttp2StreamChannel.this.parentContext().isRemoved()) {
                int access$1600 = AbstractHttp2StreamChannel.this.flowControlledBytes;
                int unused = AbstractHttp2StreamChannel.this.flowControlledBytes = 0;
                AbstractHttp2StreamChannel abstractHttp2StreamChannel = AbstractHttp2StreamChannel.this;
                ChannelFuture write0 = abstractHttp2StreamChannel.write0(abstractHttp2StreamChannel.parentContext(), new DefaultHttp2WindowUpdateFrame(access$1600).stream((Http2FrameStream) AbstractHttp2StreamChannel.this.stream));
                this.writeDoneAndNoFlush = true;
                if (write0.isDone()) {
                    AbstractHttp2StreamChannel.windowUpdateFrameWriteComplete(write0, AbstractHttp2StreamChannel.this);
                } else {
                    write0.addListener(AbstractHttp2StreamChannel.this.windowUpdateFrameWriteListener);
                }
            }
        }

        private Http2StreamFrame validateStreamFrame(Http2StreamFrame http2StreamFrame) {
            if (http2StreamFrame.stream() == null || http2StreamFrame.stream() == AbstractHttp2StreamChannel.this.stream) {
                return http2StreamFrame;
            }
            String obj = http2StreamFrame.toString();
            ReferenceCountUtil.release(http2StreamFrame);
            throw new IllegalArgumentException("Stream " + http2StreamFrame.stream() + " must not be set on the frame: " + obj);
        }

        private Throwable wrapStreamClosedError(Throwable th2) {
            return (!(th2 instanceof Http2Exception) || ((Http2Exception) th2).error() != Http2Error.STREAM_CLOSED) ? th2 : new ClosedChannelException().initCause(th2);
        }

        /* access modifiers changed from: private */
        public void writeComplete(ChannelFuture channelFuture, ChannelPromise channelPromise) {
            Throwable cause = channelFuture.cause();
            if (cause == null) {
                channelPromise.setSuccess();
                return;
            }
            Throwable wrapStreamClosedError = wrapStreamClosedError(cause);
            if (wrapStreamClosedError instanceof IOException) {
                if (AbstractHttp2StreamChannel.this.config.isAutoClose()) {
                    closeForcibly();
                } else {
                    boolean unused = AbstractHttp2StreamChannel.this.outboundClosed = true;
                }
            }
            channelPromise.setFailure(wrapStreamClosedError);
        }

        private void writeHttp2StreamFrame(Http2StreamFrame http2StreamFrame, ChannelPromise channelPromise) {
            if (AbstractHttp2StreamChannel.this.firstFrameWritten || Http2CodecUtil.isStreamIdValid(AbstractHttp2StreamChannel.this.stream().id()) || (http2StreamFrame instanceof Http2HeadersFrame)) {
                final boolean access$1802 = AbstractHttp2StreamChannel.this.firstFrameWritten ? false : AbstractHttp2StreamChannel.this.firstFrameWritten = true;
                this.sentEndOfStream |= isEndOfStream(http2StreamFrame);
                AbstractHttp2StreamChannel abstractHttp2StreamChannel = AbstractHttp2StreamChannel.this;
                ChannelFuture write0 = abstractHttp2StreamChannel.write0(abstractHttp2StreamChannel.parentContext(), http2StreamFrame);
                if (!write0.isDone()) {
                    final long size = (long) FlowControlledFrameSizeEstimator.HANDLE_INSTANCE.size(http2StreamFrame);
                    AbstractHttp2StreamChannel.this.incrementPendingOutboundBytes(size, false);
                    final ChannelPromise channelPromise2 = channelPromise;
                    write0.addListener(new ChannelFutureListener() {
                        public void operationComplete(ChannelFuture channelFuture) {
                            if (access$1802) {
                                Http2ChannelUnsafe.this.firstWriteComplete(channelFuture, channelPromise2);
                            } else {
                                Http2ChannelUnsafe.this.writeComplete(channelFuture, channelPromise2);
                            }
                            AbstractHttp2StreamChannel.this.decrementPendingOutboundBytes(size, false);
                        }
                    });
                    this.writeDoneAndNoFlush = true;
                } else if (access$1802) {
                    firstWriteComplete(write0, channelPromise);
                } else {
                    writeComplete(write0, channelPromise);
                }
            } else {
                ReferenceCountUtil.release(http2StreamFrame);
                channelPromise.setFailure(new IllegalArgumentException("The first frame must be a headers frame. Was: " + http2StreamFrame.name()));
            }
        }

        public void beginRead() {
            if (AbstractHttp2StreamChannel.this.isActive()) {
                updateLocalWindowIfNeeded();
                int i10 = AnonymousClass5.$SwitchMap$io$netty$handler$codec$http2$AbstractHttp2StreamChannel$ReadStatus[AbstractHttp2StreamChannel.this.readStatus.ordinal()];
                if (i10 == 1) {
                    ReadStatus unused = AbstractHttp2StreamChannel.this.readStatus = ReadStatus.IN_PROGRESS;
                    doBeginRead();
                } else if (i10 == 2) {
                    ReadStatus unused2 = AbstractHttp2StreamChannel.this.readStatus = ReadStatus.REQUESTED;
                }
            }
        }

        public void bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
            if (channelPromise.setUncancellable()) {
                channelPromise.setFailure(new UnsupportedOperationException());
            }
        }

        public void close(ChannelPromise channelPromise) {
            close(channelPromise, Http2Error.CANCEL);
        }

        /* access modifiers changed from: package-private */
        public void close(final ChannelPromise channelPromise, Http2Error http2Error) {
            if (channelPromise.setUncancellable()) {
                if (!this.closeInitiated) {
                    this.closeInitiated = true;
                    boolean unused = AbstractHttp2StreamChannel.this.readCompletePending = false;
                    boolean isActive = AbstractHttp2StreamChannel.this.isActive();
                    if (AbstractHttp2StreamChannel.this.parent().isActive() && Http2CodecUtil.isStreamIdValid(AbstractHttp2StreamChannel.this.stream.id()) && !this.readEOS && (!this.receivedEndOfStream || !this.sentEndOfStream)) {
                        write(new DefaultHttp2ResetFrame(http2Error).stream(AbstractHttp2StreamChannel.this.stream()), AbstractHttp2StreamChannel.this.unsafe().voidPromise());
                        flush();
                    }
                    if (AbstractHttp2StreamChannel.this.inboundBuffer != null) {
                        while (true) {
                            Object poll = AbstractHttp2StreamChannel.this.inboundBuffer.poll();
                            if (poll == null) {
                                break;
                            }
                            ReferenceCountUtil.release(poll);
                        }
                        Queue unused2 = AbstractHttp2StreamChannel.this.inboundBuffer = null;
                    }
                    boolean unused3 = AbstractHttp2StreamChannel.this.outboundClosed = true;
                    AbstractHttp2StreamChannel.this.closePromise.setSuccess();
                    channelPromise.setSuccess();
                    fireChannelInactiveAndDeregister(voidPromise(), isActive);
                } else if (AbstractHttp2StreamChannel.this.closePromise.isDone()) {
                    channelPromise.setSuccess();
                } else if (!(channelPromise instanceof VoidChannelPromise)) {
                    AbstractHttp2StreamChannel.this.closePromise.addListener(new ChannelFutureListener() {
                        public void operationComplete(ChannelFuture channelFuture) {
                            channelPromise.setSuccess();
                        }
                    });
                }
            }
        }

        public void closeForcibly() {
            close(AbstractHttp2StreamChannel.this.unsafe().voidPromise());
        }

        public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            if (channelPromise.setUncancellable()) {
                channelPromise.setFailure(new UnsupportedOperationException());
            }
        }

        public void deregister(ChannelPromise channelPromise) {
            fireChannelInactiveAndDeregister(channelPromise, false);
        }

        public void disconnect(ChannelPromise channelPromise) {
            close(channelPromise);
        }

        /* access modifiers changed from: package-private */
        public void doBeginRead() {
            boolean z10;
            if (AbstractHttp2StreamChannel.this.readStatus != ReadStatus.IDLE) {
                do {
                    Object pollQueuedMessage = pollQueuedMessage();
                    if (pollQueuedMessage == null) {
                        flush();
                        if (!this.readEOS) {
                            return;
                        }
                    } else {
                        RecvByteBufAllocator.Handle recvBufAllocHandle = recvBufAllocHandle();
                        recvBufAllocHandle.reset(AbstractHttp2StreamChannel.this.config());
                        boolean z11 = false;
                        while (true) {
                            doRead0((Http2Frame) pollQueuedMessage, recvBufAllocHandle);
                            if (!this.readEOS) {
                                z10 = recvBufAllocHandle.continueReading();
                                if (!z10) {
                                    break;
                                }
                                z11 = z10;
                            }
                            pollQueuedMessage = pollQueuedMessage();
                            if (pollQueuedMessage == null) {
                                z10 = z11;
                                break;
                            }
                        }
                        if (!z10 || !AbstractHttp2StreamChannel.this.isParentReadInProgress() || this.readEOS) {
                            notifyReadComplete(recvBufAllocHandle, true, true);
                            resetReadStatus();
                        } else {
                            AbstractHttp2StreamChannel.this.maybeAddChannelToReadCompletePendingQueue();
                        }
                    }
                } while (AbstractHttp2StreamChannel.this.readStatus != ReadStatus.IDLE);
                return;
            } else if (!this.readEOS) {
                return;
            } else {
                if (AbstractHttp2StreamChannel.this.inboundBuffer == null || AbstractHttp2StreamChannel.this.inboundBuffer.isEmpty()) {
                    flush();
                } else {
                    return;
                }
            }
            AbstractHttp2StreamChannel.this.unsafe.closeForcibly();
        }

        /* access modifiers changed from: package-private */
        public void doRead0(Http2Frame http2Frame, RecvByteBufAllocator.Handle handle) {
            int i10;
            if (http2Frame instanceof Http2DataFrame) {
                i10 = ((Http2DataFrame) http2Frame).initialFlowControlledBytes();
                AbstractHttp2StreamChannel abstractHttp2StreamChannel = AbstractHttp2StreamChannel.this;
                int unused = abstractHttp2StreamChannel.flowControlledBytes = abstractHttp2StreamChannel.flowControlledBytes + i10;
            } else {
                i10 = 9;
            }
            this.receivedEndOfStream |= isEndOfStream(http2Frame);
            handle.attemptedBytesRead(i10);
            handle.lastBytesRead(i10);
            handle.incMessagesRead(1);
            AbstractHttp2StreamChannel.this.pipeline().fireChannelRead(http2Frame);
        }

        public void flush() {
            if (this.writeDoneAndNoFlush && !AbstractHttp2StreamChannel.this.isParentReadInProgress()) {
                this.writeDoneAndNoFlush = false;
                AbstractHttp2StreamChannel abstractHttp2StreamChannel = AbstractHttp2StreamChannel.this;
                abstractHttp2StreamChannel.flush0(abstractHttp2StreamChannel.parentContext());
            }
        }

        public SocketAddress localAddress() {
            return AbstractHttp2StreamChannel.this.parent().unsafe().localAddress();
        }

        /* access modifiers changed from: package-private */
        public void notifyReadComplete(RecvByteBufAllocator.Handle handle, boolean z10, boolean z11) {
            if (AbstractHttp2StreamChannel.this.readCompletePending || z10) {
                boolean unused = AbstractHttp2StreamChannel.this.readCompletePending = false;
                if (!z11) {
                    resetReadStatus();
                }
                handle.readComplete();
                AbstractHttp2StreamChannel.this.pipeline().fireChannelReadComplete();
                flush();
                if (this.readEOS) {
                    AbstractHttp2StreamChannel.this.unsafe.closeForcibly();
                }
            }
        }

        public ChannelOutboundBuffer outboundBuffer() {
            return null;
        }

        /* access modifiers changed from: package-private */
        public void readEOS() {
            this.readEOS = true;
        }

        public RecvByteBufAllocator.Handle recvBufAllocHandle() {
            if (this.recvHandle == null) {
                RecvByteBufAllocator.Handle newHandle = AbstractHttp2StreamChannel.this.config().getRecvByteBufAllocator().newHandle();
                this.recvHandle = newHandle;
                newHandle.reset(AbstractHttp2StreamChannel.this.config());
            }
            return this.recvHandle;
        }

        public void register(EventLoop eventLoop, ChannelPromise channelPromise) {
            if (channelPromise.setUncancellable()) {
                if (AbstractHttp2StreamChannel.this.registered) {
                    channelPromise.setFailure(new UnsupportedOperationException("Re-register is not supported"));
                    return;
                }
                boolean unused = AbstractHttp2StreamChannel.this.registered = true;
                channelPromise.setSuccess();
                AbstractHttp2StreamChannel.this.pipeline().fireChannelRegistered();
                if (AbstractHttp2StreamChannel.this.isActive()) {
                    AbstractHttp2StreamChannel.this.pipeline().fireChannelActive();
                }
            }
        }

        public SocketAddress remoteAddress() {
            return AbstractHttp2StreamChannel.this.parent().unsafe().remoteAddress();
        }

        public ChannelPromise voidPromise() {
            return this.unsafeVoidPromise;
        }

        public void write(Object obj, ChannelPromise channelPromise) {
            if (!channelPromise.setUncancellable()) {
                ReferenceCountUtil.release(obj);
            } else if (!AbstractHttp2StreamChannel.this.isActive() || (AbstractHttp2StreamChannel.this.outboundClosed && ((obj instanceof Http2HeadersFrame) || (obj instanceof Http2DataFrame)))) {
                ReferenceCountUtil.release(obj);
                channelPromise.setFailure(new ClosedChannelException());
            } else {
                try {
                    if (obj instanceof Http2StreamFrame) {
                        writeHttp2StreamFrame(validateStreamFrame((Http2StreamFrame) obj).stream(AbstractHttp2StreamChannel.this.stream()), channelPromise);
                        return;
                    }
                    String obj2 = obj.toString();
                    ReferenceCountUtil.release(obj);
                    channelPromise.setFailure(new IllegalArgumentException("Message must be an " + StringUtil.simpleClassName((Class<?>) Http2StreamFrame.class) + a.f87086c + obj2));
                } catch (Throwable th2) {
                    channelPromise.tryFailure(th2);
                }
            }
        }
    }

    private static final class Http2StreamChannelConfig extends DefaultChannelConfig {
        Http2StreamChannelConfig(Channel channel) {
            super(channel);
        }

        public MessageSizeEstimator getMessageSizeEstimator() {
            return FlowControlledFrameSizeEstimator.INSTANCE;
        }

        public ChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator) {
            throw new UnsupportedOperationException();
        }

        public ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator) {
            if (recvByteBufAllocator.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle) {
                super.setRecvByteBufAllocator(recvByteBufAllocator);
                return this;
            }
            throw new IllegalArgumentException("allocator.newHandle() must return an object of type: " + RecvByteBufAllocator.ExtendedHandle.class);
        }
    }

    private enum ReadStatus {
        IDLE,
        IN_PROGRESS,
        REQUESTED
    }

    private static final class UserEventStreamVisitor implements Http2FrameStreamVisitor {
        private final Object event;

        UserEventStreamVisitor(Object obj) {
            this.event = ObjectUtil.checkNotNull(obj, NotificationCompat.f8192u0);
        }

        public boolean visit(Http2FrameStream http2FrameStream) {
            ((AbstractHttp2StreamChannel) ((Http2FrameCodec.DefaultHttp2FrameStream) http2FrameStream).attachment).pipeline().fireUserEventTriggered(this.event);
            return true;
        }
    }

    static {
        Class<AbstractHttp2StreamChannel> cls = AbstractHttp2StreamChannel.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(cls, "totalPendingSize");
        UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "unwritable");
    }

    AbstractHttp2StreamChannel(Http2FrameCodec.DefaultHttp2FrameStream defaultHttp2FrameStream, int i10, ChannelHandler channelHandler) {
        this.stream = defaultHttp2FrameStream;
        defaultHttp2FrameStream.attachment = this;
        AnonymousClass3 r32 = new DefaultChannelPipeline(this) {
            /* access modifiers changed from: protected */
            public void decrementPendingOutboundBytes(long j10) {
                AbstractHttp2StreamChannel.this.decrementPendingOutboundBytes(j10, true);
            }

            /* access modifiers changed from: protected */
            public void incrementPendingOutboundBytes(long j10) {
                AbstractHttp2StreamChannel.this.incrementPendingOutboundBytes(j10, true);
            }

            /* access modifiers changed from: protected */
            public void onUnhandledInboundException(Throwable th2) {
                if (th2 instanceof Http2FrameStreamException) {
                    AbstractHttp2StreamChannel.this.closeWithError(((Http2FrameStreamException) th2).error());
                    return;
                }
                Http2Exception embeddedHttp2Exception = Http2CodecUtil.getEmbeddedHttp2Exception(th2);
                if (embeddedHttp2Exception != null) {
                    AbstractHttp2StreamChannel.this.closeWithError(embeddedHttp2Exception.error());
                } else {
                    super.onUnhandledInboundException(th2);
                }
            }
        };
        this.pipeline = r32;
        this.closePromise = r32.newPromise();
        this.channelId = new Http2StreamChannelId(parent().id(), i10);
        if (channelHandler != null) {
            r32.addLast(channelHandler);
        }
    }

    /* access modifiers changed from: private */
    public void decrementPendingOutboundBytes(long j10, boolean z10) {
        if (j10 != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -j10) < ((long) config().getWriteBufferLowWaterMark()) && parent().isWritable()) {
            setWritable(z10);
        }
    }

    private void fireChannelWritabilityChanged(boolean z10) {
        final ChannelPipeline pipeline2 = pipeline();
        if (z10) {
            Runnable runnable = this.fireChannelWritabilityChangedTask;
            if (runnable == null) {
                runnable = new Runnable() {
                    public void run() {
                        pipeline2.fireChannelWritabilityChanged();
                    }
                };
                this.fireChannelWritabilityChangedTask = runnable;
            }
            eventLoop().execute(runnable);
            return;
        }
        pipeline2.fireChannelWritabilityChanged();
    }

    /* access modifiers changed from: private */
    public void incrementPendingOutboundBytes(long j10, boolean z10) {
        if (j10 != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, j10) > ((long) config().getWriteBufferHighWaterMark())) {
            setUnwritable(z10);
        }
    }

    /* access modifiers changed from: private */
    public void maybeAddChannelToReadCompletePendingQueue() {
        if (!this.readCompletePending) {
            this.readCompletePending = true;
            addChannelToReadCompletePendingQueue();
        }
    }

    private void setUnwritable(boolean z10) {
        int i10;
        do {
            i10 = this.unwritable;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i10, i10 | 1));
        if (i10 == 0) {
            fireChannelWritabilityChanged(z10);
        }
    }

    private void setWritable(boolean z10) {
        int i10;
        int i11;
        do {
            i10 = this.unwritable;
            i11 = i10 & -2;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i10, i11));
        if (i10 != 0 && i11 == 0) {
            fireChannelWritabilityChanged(z10);
        }
    }

    /* access modifiers changed from: private */
    public static void windowUpdateFrameWriteComplete(ChannelFuture channelFuture, Channel channel) {
        Throwable cause;
        Throwable cause2 = channelFuture.cause();
        if (cause2 != null) {
            if ((cause2 instanceof Http2FrameStreamException) && (cause = cause2.getCause()) != null) {
                cause2 = cause;
            }
            channel.pipeline().fireExceptionCaught(cause2);
            channel.unsafe().close(channel.unsafe().voidPromise());
        }
    }

    /* access modifiers changed from: protected */
    public abstract void addChannelToReadCompletePendingQueue();

    public ByteBufAllocator alloc() {
        return config().getAllocator();
    }

    public ChannelFuture bind(SocketAddress socketAddress) {
        return pipeline().bind(socketAddress);
    }

    public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return pipeline().bind(socketAddress, channelPromise);
    }

    public long bytesBeforeUnwritable() {
        long writeBufferHighWaterMark = (((long) config().getWriteBufferHighWaterMark()) - this.totalPendingSize) + 1;
        if (writeBufferHighWaterMark <= 0 || !isWritable()) {
            return 0;
        }
        return writeBufferHighWaterMark;
    }

    public long bytesBeforeWritable() {
        long writeBufferLowWaterMark = (this.totalPendingSize - ((long) config().getWriteBufferLowWaterMark())) + 1;
        if (writeBufferLowWaterMark <= 0 || isWritable()) {
            return 0;
        }
        return writeBufferLowWaterMark;
    }

    public ChannelFuture close() {
        return pipeline().close();
    }

    public ChannelFuture close(ChannelPromise channelPromise) {
        return pipeline().close(channelPromise);
    }

    public ChannelFuture closeFuture() {
        return this.closePromise;
    }

    /* access modifiers changed from: package-private */
    public void closeOutbound() {
        this.outboundClosed = true;
    }

    /* access modifiers changed from: package-private */
    public final void closeWithError(Http2Error http2Error) {
        Http2ChannelUnsafe http2ChannelUnsafe = this.unsafe;
        http2ChannelUnsafe.close(http2ChannelUnsafe.voidPromise(), http2Error);
    }

    public int compareTo(Channel channel) {
        if (this == channel) {
            return 0;
        }
        return id().compareTo(channel.id());
    }

    public ChannelConfig config() {
        return this.config;
    }

    public ChannelFuture connect(SocketAddress socketAddress) {
        return pipeline().connect(socketAddress);
    }

    public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return pipeline().connect(socketAddress, channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return pipeline().connect(socketAddress, socketAddress2);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        return pipeline().connect(socketAddress, socketAddress2, channelPromise);
    }

    public ChannelFuture deregister() {
        return pipeline().deregister();
    }

    public ChannelFuture deregister(ChannelPromise channelPromise) {
        return pipeline().deregister(channelPromise);
    }

    public ChannelFuture disconnect() {
        return pipeline().disconnect();
    }

    public ChannelFuture disconnect(ChannelPromise channelPromise) {
        return pipeline().disconnect(channelPromise);
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public EventLoop eventLoop() {
        return parent().eventLoop();
    }

    /* access modifiers changed from: package-private */
    public void fireChildRead(Http2Frame http2Frame) {
        if (!isActive()) {
            ReferenceCountUtil.release(http2Frame);
        } else if (this.readStatus != ReadStatus.IDLE) {
            RecvByteBufAllocator.Handle recvBufAllocHandle = this.unsafe.recvBufAllocHandle();
            this.unsafe.doRead0(http2Frame, recvBufAllocHandle);
            if (recvBufAllocHandle.continueReading()) {
                maybeAddChannelToReadCompletePendingQueue();
            } else {
                this.unsafe.notifyReadComplete(recvBufAllocHandle, true, false);
            }
        } else {
            if (this.inboundBuffer == null) {
                this.inboundBuffer = new ArrayDeque(4);
            }
            this.inboundBuffer.add(http2Frame);
        }
    }

    /* access modifiers changed from: package-private */
    public void fireChildReadComplete() {
        Http2ChannelUnsafe http2ChannelUnsafe = this.unsafe;
        http2ChannelUnsafe.notifyReadComplete(http2ChannelUnsafe.recvBufAllocHandle(), false, false);
    }

    public Channel flush() {
        pipeline().flush();
        return this;
    }

    /* access modifiers changed from: protected */
    public void flush0(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.flush();
    }

    public int hashCode() {
        return id().hashCode();
    }

    public ChannelId id() {
        return this.channelId;
    }

    public boolean isActive() {
        return isOpen();
    }

    public boolean isOpen() {
        return !this.closePromise.isDone();
    }

    /* access modifiers changed from: protected */
    public abstract boolean isParentReadInProgress();

    public boolean isRegistered() {
        return this.registered;
    }

    public boolean isWritable() {
        return this.unwritable == 0;
    }

    public SocketAddress localAddress() {
        return parent().localAddress();
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    public ChannelFuture newFailedFuture(Throwable th2) {
        return pipeline().newFailedFuture(th2);
    }

    public ChannelProgressivePromise newProgressivePromise() {
        return pipeline().newProgressivePromise();
    }

    public ChannelPromise newPromise() {
        return pipeline().newPromise();
    }

    public ChannelFuture newSucceededFuture() {
        return pipeline().newSucceededFuture();
    }

    public Channel parent() {
        return parentContext().channel();
    }

    /* access modifiers changed from: protected */
    public abstract ChannelHandlerContext parentContext();

    public ChannelPipeline pipeline() {
        return this.pipeline;
    }

    public Channel read() {
        pipeline().read();
        return this;
    }

    public SocketAddress remoteAddress() {
        return parent().remoteAddress();
    }

    public Http2FrameStream stream() {
        return this.stream;
    }

    /* access modifiers changed from: package-private */
    public void streamClosed() {
        this.unsafe.readEOS();
        this.unsafe.doBeginRead();
    }

    public String toString() {
        return parent().toString() + "(H2 - " + this.stream + ')';
    }

    /* access modifiers changed from: package-private */
    public final void trySetWritable() {
        if (this.totalPendingSize < ((long) config().getWriteBufferLowWaterMark())) {
            setWritable(false);
        }
    }

    public Channel.Unsafe unsafe() {
        return this.unsafe;
    }

    public ChannelPromise voidPromise() {
        return pipeline().voidPromise();
    }

    public ChannelFuture write(Object obj) {
        return pipeline().write(obj);
    }

    public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        return pipeline().write(obj, channelPromise);
    }

    /* access modifiers changed from: protected */
    public ChannelFuture write0(ChannelHandlerContext channelHandlerContext, Object obj) {
        ChannelPromise newPromise = channelHandlerContext.newPromise();
        channelHandlerContext.write(obj, newPromise);
        return newPromise;
    }

    public ChannelFuture writeAndFlush(Object obj) {
        return pipeline().writeAndFlush(obj);
    }

    public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        return pipeline().writeAndFlush(obj, channelPromise);
    }
}
