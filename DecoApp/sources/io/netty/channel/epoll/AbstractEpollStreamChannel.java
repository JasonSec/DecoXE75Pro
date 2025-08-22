package io.netty.channel.epoll;

import android.support.v4.media.session.PlaybackStateCompat;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultFileRegion;
import io.netty.channel.EventLoop;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.epoll.AbstractEpollChannel;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.SocketWritableByteChannel;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.util.Queue;
import java.util.concurrent.Executor;

public abstract class AbstractEpollStreamChannel extends AbstractEpollChannel implements DuplexChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String EXPECTED_TYPES = (" (expected: " + StringUtil.simpleClassName((Class<?>) ByteBuf.class) + ", " + StringUtil.simpleClassName((Class<?>) DefaultFileRegion.class) + ')');
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractEpollStreamChannel.class);
    private WritableByteChannel byteChannel;
    private final Runnable flushTask;
    /* access modifiers changed from: private */
    public FileDescriptor pipeIn;
    /* access modifiers changed from: private */
    public FileDescriptor pipeOut;
    /* access modifiers changed from: private */
    public volatile Queue<SpliceInTask> spliceQueue;

    private final class EpollSocketWritableByteChannel extends SocketWritableByteChannel {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        EpollSocketWritableByteChannel() {
            super(AbstractEpollStreamChannel.this.socket);
        }

        /* access modifiers changed from: protected */
        public ByteBufAllocator alloc() {
            return AbstractEpollStreamChannel.this.alloc();
        }

        /* access modifiers changed from: protected */
        public int write(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
            return AbstractEpollStreamChannel.this.socket.send(byteBuffer, i10, i11);
        }
    }

    class EpollStreamUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
        EpollStreamUnsafe() {
            super();
        }

        private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th2, boolean z10, EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle) {
            if (byteBuf != null) {
                if (byteBuf.isReadable()) {
                    this.readPending = false;
                    channelPipeline.fireChannelRead(byteBuf);
                } else {
                    byteBuf.release();
                }
            }
            epollRecvByteAllocatorHandle.readComplete();
            channelPipeline.fireChannelReadComplete();
            channelPipeline.fireExceptionCaught(th2);
            if (z10 || (th2 instanceof OutOfMemoryError) || (th2 instanceof IOException)) {
                shutdownInput(false);
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0062, code lost:
            r5 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0077, code lost:
            r8.release();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x007e, code lost:
            if (r7.lastBytesRead() >= 0) goto L_0x0081;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0081, code lost:
            r5 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0082, code lost:
            if (r5 == false) goto L_0x009f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            r10.readPending = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b4, code lost:
            r1 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b5, code lost:
            r6 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
            if (r4 != null) goto L_0x003f;
         */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x00ca  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x0062 A[EDGE_INSN: B:70:0x0062->B:19:0x0062 ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void epollInReady() {
            /*
                r10 = this;
                io.netty.channel.epoll.AbstractEpollStreamChannel r0 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                io.netty.channel.epoll.EpollChannelConfig r0 = r0.config()
                io.netty.channel.epoll.AbstractEpollStreamChannel r1 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                boolean r1 = r1.shouldBreakEpollInReady(r0)
                if (r1 == 0) goto L_0x0012
                r10.clearEpollIn0()
                return
            L_0x0012:
                io.netty.channel.epoll.EpollRecvByteAllocatorHandle r7 = r10.recvBufAllocHandle()
                io.netty.channel.epoll.AbstractEpollStreamChannel r1 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                int r2 = io.netty.channel.epoll.Native.EPOLLET
                boolean r1 = r1.isFlagSet(r2)
                r7.edgeTriggered(r1)
                io.netty.channel.epoll.AbstractEpollStreamChannel r1 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                io.netty.channel.ChannelPipeline r3 = r1.pipeline()
                io.netty.buffer.ByteBufAllocator r1 = r0.getAllocator()
                r7.reset(r0)
                r10.epollInBefore()
                r2 = 0
                r4 = r2
            L_0x0033:
                r5 = 1
                r6 = 0
                if (r4 != 0) goto L_0x003f
                io.netty.channel.epoll.AbstractEpollStreamChannel r8 = io.netty.channel.epoll.AbstractEpollStreamChannel.this     // Catch:{ all -> 0x00bc }
                java.util.Queue r4 = r8.spliceQueue     // Catch:{ all -> 0x00bc }
                if (r4 == 0) goto L_0x0064
            L_0x003f:
                java.lang.Object r8 = r4.peek()     // Catch:{ all -> 0x00bc }
                io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask r8 = (io.netty.channel.epoll.AbstractEpollStreamChannel.SpliceInTask) r8     // Catch:{ all -> 0x00bc }
                if (r8 == 0) goto L_0x0064
                boolean r8 = r8.spliceIn(r7)     // Catch:{ all -> 0x00bc }
                boolean r9 = r7.isReceivedRdHup()     // Catch:{ all -> 0x00bc }
                if (r9 == 0) goto L_0x0054
                r10.shutdownInput(r5)     // Catch:{ all -> 0x00bc }
            L_0x0054:
                if (r8 == 0) goto L_0x0062
                io.netty.channel.epoll.AbstractEpollStreamChannel r5 = io.netty.channel.epoll.AbstractEpollStreamChannel.this     // Catch:{ all -> 0x00bc }
                boolean r5 = r5.isActive()     // Catch:{ all -> 0x00bc }
                if (r5 == 0) goto L_0x0098
                r4.remove()     // Catch:{ all -> 0x00bc }
                goto L_0x0098
            L_0x0062:
                r5 = r6
                goto L_0x009f
            L_0x0064:
                io.netty.buffer.ByteBuf r8 = r7.allocate(r1)     // Catch:{ all -> 0x00bc }
                io.netty.channel.epoll.AbstractEpollStreamChannel r9 = io.netty.channel.epoll.AbstractEpollStreamChannel.this     // Catch:{ all -> 0x00b7 }
                int r9 = r9.doReadBytes(r8)     // Catch:{ all -> 0x00b7 }
                r7.lastBytesRead(r9)     // Catch:{ all -> 0x00b7 }
                int r9 = r7.lastBytesRead()     // Catch:{ all -> 0x00b7 }
                if (r9 > 0) goto L_0x0087
                r8.release()     // Catch:{ all -> 0x00b7 }
                int r1 = r7.lastBytesRead()     // Catch:{ all -> 0x00bc }
                if (r1 >= 0) goto L_0x0081
                goto L_0x0082
            L_0x0081:
                r5 = r6
            L_0x0082:
                if (r5 == 0) goto L_0x009f
                r10.readPending = r6     // Catch:{ all -> 0x00b4 }
                goto L_0x009f
            L_0x0087:
                r7.incMessagesRead(r5)     // Catch:{ all -> 0x00b7 }
                r10.readPending = r6     // Catch:{ all -> 0x00b7 }
                r3.fireChannelRead(r8)     // Catch:{ all -> 0x00b7 }
                io.netty.channel.epoll.AbstractEpollStreamChannel r5 = io.netty.channel.epoll.AbstractEpollStreamChannel.this     // Catch:{ all -> 0x00bc }
                boolean r5 = r5.shouldBreakEpollInReady(r0)     // Catch:{ all -> 0x00bc }
                if (r5 == 0) goto L_0x0098
                goto L_0x0062
            L_0x0098:
                boolean r5 = r7.continueReading()     // Catch:{ all -> 0x00bc }
                if (r5 != 0) goto L_0x0033
                goto L_0x0062
            L_0x009f:
                r7.readComplete()     // Catch:{ all -> 0x00b4 }
                r3.fireChannelReadComplete()     // Catch:{ all -> 0x00b4 }
                if (r5 == 0) goto L_0x00aa
                r10.shutdownInput(r6)     // Catch:{ all -> 0x00b4 }
            L_0x00aa:
                if (r4 != 0) goto L_0x00ad
                goto L_0x00c6
            L_0x00ad:
                boolean r0 = r0.isAutoRead()
                if (r0 != 0) goto L_0x00d5
                goto L_0x00d0
            L_0x00b4:
                r1 = move-exception
                r6 = r5
                goto L_0x00bd
            L_0x00b7:
                r1 = move-exception
                r5 = r1
                r1 = r4
                r4 = r8
                goto L_0x00c0
            L_0x00bc:
                r1 = move-exception
            L_0x00bd:
                r5 = r1
                r1 = r4
                r4 = r2
            L_0x00c0:
                r2 = r10
                r2.handleReadException(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00d6 }
                if (r1 != 0) goto L_0x00ca
            L_0x00c6:
                r10.epollInFinally(r0)
                goto L_0x00d5
            L_0x00ca:
                boolean r0 = r0.isAutoRead()
                if (r0 != 0) goto L_0x00d5
            L_0x00d0:
                io.netty.channel.epoll.AbstractEpollStreamChannel r0 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                r0.clearEpollIn()
            L_0x00d5:
                return
            L_0x00d6:
                r2 = move-exception
                if (r1 == 0) goto L_0x00e5
                boolean r0 = r0.isAutoRead()
                if (r0 != 0) goto L_0x00e8
                io.netty.channel.epoll.AbstractEpollStreamChannel r0 = io.netty.channel.epoll.AbstractEpollStreamChannel.this
                r0.clearEpollIn()
                goto L_0x00e8
            L_0x00e5:
                r10.epollInFinally(r0)
            L_0x00e8:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.epoll.AbstractEpollStreamChannel.EpollStreamUnsafe.epollInReady():void");
        }

        /* access modifiers changed from: package-private */
        public EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator.ExtendedHandle extendedHandle) {
            return new EpollRecvByteAllocatorStreamingHandle(extendedHandle);
        }

        /* access modifiers changed from: protected */
        public Executor prepareToClose() {
            return super.prepareToClose();
        }
    }

    private final class SpliceFdTask extends SpliceInTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        /* renamed from: fd  reason: collision with root package name */
        private final FileDescriptor f33209fd;
        private int offset;
        private final ChannelPromise promise;

        SpliceFdTask(FileDescriptor fileDescriptor, int i10, int i11, ChannelPromise channelPromise) {
            super(i11, channelPromise);
            this.f33209fd = fileDescriptor;
            this.promise = channelPromise;
            this.offset = i10;
        }

        public boolean spliceIn(RecvByteBufAllocator.Handle handle) {
            FileDescriptor fileDescriptor;
            FileDescriptor fileDescriptor2;
            if (this.len == 0) {
                this.promise.trySuccess();
                return true;
            }
            try {
                FileDescriptor[] pipe = FileDescriptor.pipe();
                fileDescriptor = pipe[0];
                fileDescriptor2 = pipe[1];
                int spliceIn = spliceIn(fileDescriptor2, handle);
                if (spliceIn > 0) {
                    int i10 = this.len;
                    if (i10 != Integer.MAX_VALUE) {
                        this.len = i10 - spliceIn;
                    }
                    do {
                        int splice = Native.splice(fileDescriptor.intValue(), -1, this.f33209fd.intValue(), (long) this.offset, (long) spliceIn);
                        this.offset += splice;
                        spliceIn -= splice;
                    } while (spliceIn > 0);
                    if (this.len == 0) {
                        this.promise.trySuccess();
                        AbstractEpollStreamChannel.safeClosePipe(fileDescriptor);
                        AbstractEpollStreamChannel.safeClosePipe(fileDescriptor2);
                        return true;
                    }
                }
                AbstractEpollStreamChannel.safeClosePipe(fileDescriptor);
                AbstractEpollStreamChannel.safeClosePipe(fileDescriptor2);
                return false;
            } catch (Throwable th2) {
                this.promise.tryFailure(th2);
                return true;
            }
        }
    }

    private final class SpliceInChannelTask extends SpliceInTask implements ChannelFutureListener {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        /* renamed from: ch  reason: collision with root package name */
        private final AbstractEpollStreamChannel f33210ch;

        SpliceInChannelTask(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, ChannelPromise channelPromise) {
            super(i10, channelPromise);
            this.f33210ch = abstractEpollStreamChannel;
        }

        public void operationComplete(ChannelFuture channelFuture) throws Exception {
            if (!channelFuture.isSuccess()) {
                this.promise.tryFailure(channelFuture.cause());
            }
        }

        public boolean spliceIn(RecvByteBufAllocator.Handle handle) {
            if (this.len == 0) {
                this.promise.trySuccess();
                return true;
            }
            try {
                FileDescriptor access$500 = this.f33210ch.pipeOut;
                if (access$500 == null) {
                    FileDescriptor[] pipe = FileDescriptor.pipe();
                    FileDescriptor unused = this.f33210ch.pipeIn = pipe[0];
                    access$500 = this.f33210ch.pipeOut = pipe[1];
                }
                int spliceIn = spliceIn(access$500, handle);
                if (spliceIn > 0) {
                    int i10 = this.len;
                    if (i10 != Integer.MAX_VALUE) {
                        this.len = i10 - spliceIn;
                    }
                    ChannelPromise addListener = this.len == 0 ? this.promise : this.f33210ch.newPromise().addListener(this);
                    boolean isAutoRead = AbstractEpollStreamChannel.this.config().isAutoRead();
                    this.f33210ch.unsafe().write(new SpliceOutTask(this.f33210ch, spliceIn, isAutoRead), addListener);
                    this.f33210ch.unsafe().flush();
                    if (isAutoRead && !addListener.isDone()) {
                        AbstractEpollStreamChannel.this.config().setAutoRead(false);
                    }
                }
                return this.len == 0;
            } catch (Throwable th2) {
                this.promise.tryFailure(th2);
                return true;
            }
        }
    }

    protected abstract class SpliceInTask {
        int len;
        final ChannelPromise promise;

        protected SpliceInTask(int i10, ChannelPromise channelPromise) {
            this.promise = channelPromise;
            this.len = i10;
        }

        /* access modifiers changed from: protected */
        public final int spliceIn(FileDescriptor fileDescriptor, RecvByteBufAllocator.Handle handle) throws IOException {
            int min = Math.min(handle.guess(), this.len);
            int i10 = 0;
            while (true) {
                int splice = Native.splice(AbstractEpollStreamChannel.this.socket.intValue(), -1, fileDescriptor.intValue(), -1, (long) min);
                handle.lastBytesRead(splice);
                if (splice == 0) {
                    return i10;
                }
                i10 += splice;
                min -= splice;
            }
        }

        /* access modifiers changed from: package-private */
        public abstract boolean spliceIn(RecvByteBufAllocator.Handle handle);
    }

    private final class SpliceOutTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final boolean autoRead;

        /* renamed from: ch  reason: collision with root package name */
        private final AbstractEpollStreamChannel f33211ch;
        private int len;

        SpliceOutTask(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, boolean z10) {
            this.f33211ch = abstractEpollStreamChannel;
            this.len = i10;
            this.autoRead = z10;
        }

        public boolean spliceOut() throws Exception {
            try {
                int splice = this.len - Native.splice(this.f33211ch.pipeIn.intValue(), -1, this.f33211ch.socket.intValue(), -1, (long) this.len);
                this.len = splice;
                if (splice != 0) {
                    return false;
                }
                if (this.autoRead) {
                    AbstractEpollStreamChannel.this.config().setAutoRead(true);
                }
                return true;
            } catch (IOException e10) {
                if (this.autoRead) {
                    AbstractEpollStreamChannel.this.config().setAutoRead(true);
                }
                throw e10;
            }
        }
    }

    protected AbstractEpollStreamChannel(int i10) {
        this(new LinuxSocket(i10));
    }

    protected AbstractEpollStreamChannel(Channel channel, int i10) {
        this(channel, new LinuxSocket(i10));
    }

    AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket) {
        super(channel, linuxSocket, true);
        this.flushTask = new Runnable() {
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    protected AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket, SocketAddress socketAddress) {
        super(channel, linuxSocket, socketAddress);
        this.flushTask = new Runnable() {
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    AbstractEpollStreamChannel(LinuxSocket linuxSocket) {
        this(linuxSocket, AbstractEpollChannel.isSoErrorZero(linuxSocket));
    }

    protected AbstractEpollStreamChannel(LinuxSocket linuxSocket, boolean z10) {
        super((Channel) null, linuxSocket, z10);
        this.flushTask = new Runnable() {
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    private void addToSpliceQueue(SpliceInTask spliceInTask) {
        Queue<SpliceInTask> queue = this.spliceQueue;
        if (queue == null) {
            synchronized (this) {
                queue = this.spliceQueue;
                if (queue == null) {
                    queue = PlatformDependent.newMpscQueue();
                    this.spliceQueue = queue;
                }
            }
        }
        queue.add(spliceInTask);
    }

    private void adjustMaxBytesPerGatheringWrite(long j10, long j11, long j12) {
        long j13;
        if (j10 == j11) {
            j13 = j10 << 1;
            if (j13 <= j12) {
                return;
            }
        } else if (j10 > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j13 = j10 >>> 1;
            if (j11 >= j13) {
                return;
            }
        } else {
            return;
        }
        config().setMaxBytesPerGatheringWrite(j13);
    }

    /* access modifiers changed from: private */
    public void clearSpliceQueue(ClosedChannelException closedChannelException) {
        Queue<SpliceInTask> queue = this.spliceQueue;
        if (queue != null) {
            while (true) {
                SpliceInTask poll = queue.poll();
                if (poll != null) {
                    if (closedChannelException == null) {
                        closedChannelException = new ClosedChannelException();
                    }
                    poll.promise.tryFailure(closedChannelException);
                } else {
                    return;
                }
            }
        }
    }

    private int doWriteMultiple(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        long maxBytesPerGatheringWrite = config().getMaxBytesPerGatheringWrite();
        IovArray cleanIovArray = ((EpollEventLoop) eventLoop()).cleanIovArray();
        cleanIovArray.maxBytes(maxBytesPerGatheringWrite);
        channelOutboundBuffer.forEachFlushedMessage(cleanIovArray);
        if (cleanIovArray.count() >= 1) {
            return writeBytesMultiple(channelOutboundBuffer, cleanIovArray);
        }
        channelOutboundBuffer.removeBytes(0);
        return 0;
    }

    private void failSpliceIfClosed(ChannelPromise channelPromise) {
        if (!isOpen() && !channelPromise.isDone()) {
            final ClosedChannelException closedChannelException = new ClosedChannelException();
            if (channelPromise.tryFailure(closedChannelException)) {
                eventLoop().execute(new Runnable() {
                    public void run() {
                        AbstractEpollStreamChannel.this.clearSpliceQueue(closedChannelException);
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    public static void safeClosePipe(FileDescriptor fileDescriptor) {
        if (fileDescriptor != null) {
            try {
                fileDescriptor.close();
            } catch (IOException e10) {
                logger.warn("Error while closing a pipe", (Throwable) e10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static void shutdownDone(ChannelFuture channelFuture, ChannelFuture channelFuture2, ChannelPromise channelPromise) {
        Throwable cause = channelFuture.cause();
        Throwable cause2 = channelFuture2.cause();
        if (cause != null) {
            if (cause2 != null) {
                logger.debug("Exception suppressed because a previous exception occurred.", cause2);
            }
            channelPromise.setFailure(cause);
        } else if (cause2 != null) {
            channelPromise.setFailure(cause2);
        } else {
            channelPromise.setSuccess();
        }
    }

    /* access modifiers changed from: private */
    public void shutdownInput0(ChannelPromise channelPromise) {
        try {
            this.socket.shutdown(true, false);
            channelPromise.setSuccess();
        } catch (Throwable th2) {
            channelPromise.setFailure(th2);
        }
    }

    /* access modifiers changed from: private */
    public void shutdownOutputDone(final ChannelFuture channelFuture, final ChannelPromise channelPromise) {
        ChannelFuture shutdownInput = shutdownInput();
        if (shutdownInput.isDone()) {
            shutdownDone(channelFuture, shutdownInput, channelPromise);
        } else {
            shutdownInput.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    AbstractEpollStreamChannel.shutdownDone(channelFuture, channelFuture, channelPromise);
                }
            });
        }
    }

    private int writeBytes(ChannelOutboundBuffer channelOutboundBuffer, ByteBuf byteBuf) throws Exception {
        int readableBytes = byteBuf.readableBytes();
        if (readableBytes == 0) {
            channelOutboundBuffer.remove();
            return 0;
        } else if (byteBuf.hasMemoryAddress() || byteBuf.nioBufferCount() == 1) {
            return doWriteBytes(channelOutboundBuffer, byteBuf);
        } else {
            ByteBuffer[] nioBuffers = byteBuf.nioBuffers();
            return writeBytesMultiple(channelOutboundBuffer, nioBuffers, nioBuffers.length, (long) readableBytes, config().getMaxBytesPerGatheringWrite());
        }
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, IovArray iovArray) throws IOException {
        long size = iovArray.size();
        long writevAddresses = this.socket.writevAddresses(iovArray.memoryAddress(0), iovArray.count());
        if (writevAddresses <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(size, writevAddresses, iovArray.maxBytes());
        channelOutboundBuffer.removeBytes(writevAddresses);
        return 1;
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, ByteBuffer[] byteBufferArr, int i10, long j10, long j11) throws IOException {
        if (j10 > j11) {
            j10 = j11;
        }
        long writev = this.socket.writev(byteBufferArr, 0, i10, j10);
        if (writev <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(j10, writev, j11);
        channelOutboundBuffer.removeBytes(writev);
        return 1;
    }

    private int writeDefaultFileRegion(ChannelOutboundBuffer channelOutboundBuffer, DefaultFileRegion defaultFileRegion) throws Exception {
        long transferred = defaultFileRegion.transferred();
        long count = defaultFileRegion.count();
        if (transferred >= count) {
            channelOutboundBuffer.remove();
            return 0;
        }
        long sendFile = this.socket.sendFile(defaultFileRegion, defaultFileRegion.position(), transferred, count - transferred);
        int i10 = (sendFile > 0 ? 1 : (sendFile == 0 ? 0 : -1));
        if (i10 > 0) {
            channelOutboundBuffer.progress(sendFile);
            if (defaultFileRegion.transferred() < count) {
                return 1;
            }
            channelOutboundBuffer.remove();
            return 1;
        } else if (i10 != 0) {
            return Integer.MAX_VALUE;
        } else {
            validateFileRegion(defaultFileRegion, transferred);
            return Integer.MAX_VALUE;
        }
    }

    private int writeFileRegion(ChannelOutboundBuffer channelOutboundBuffer, FileRegion fileRegion) throws Exception {
        if (fileRegion.transferred() >= fileRegion.count()) {
            channelOutboundBuffer.remove();
            return 0;
        }
        if (this.byteChannel == null) {
            this.byteChannel = new EpollSocketWritableByteChannel();
        }
        long transferTo = fileRegion.transferTo(this.byteChannel, fileRegion.transferred());
        if (transferTo <= 0) {
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.progress(transferTo);
        if (fileRegion.transferred() < fileRegion.count()) {
            return 1;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        try {
            super.doClose();
        } finally {
            safeClosePipe(this.pipeIn);
            safeClosePipe(this.pipeOut);
            clearSpliceQueue((ClosedChannelException) null);
        }
    }

    /* access modifiers changed from: protected */
    public final void doShutdownOutput() throws Exception {
        this.socket.shutdown(false, true);
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        int i10;
        int writeSpinCount = config().getWriteSpinCount();
        do {
            int size = channelOutboundBuffer.size();
            if (size > 1 && (channelOutboundBuffer.current() instanceof ByteBuf)) {
                i10 = doWriteMultiple(channelOutboundBuffer);
            } else if (size == 0) {
                clearFlag(Native.EPOLLOUT);
                return;
            } else {
                i10 = doWriteSingle(channelOutboundBuffer);
            }
            writeSpinCount -= i10;
        } while (writeSpinCount > 0);
        int i11 = Native.EPOLLOUT;
        if (writeSpinCount == 0) {
            clearFlag(i11);
            eventLoop().execute(this.flushTask);
            return;
        }
        setFlag(i11);
    }

    /* access modifiers changed from: protected */
    public int doWriteSingle(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object current = channelOutboundBuffer.current();
        if (current instanceof ByteBuf) {
            return writeBytes(channelOutboundBuffer, (ByteBuf) current);
        }
        if (current instanceof DefaultFileRegion) {
            return writeDefaultFileRegion(channelOutboundBuffer, (DefaultFileRegion) current);
        }
        if (current instanceof FileRegion) {
            return writeFileRegion(channelOutboundBuffer, (FileRegion) current);
        }
        if (!(current instanceof SpliceOutTask)) {
            throw new Error();
        } else if (!((SpliceOutTask) current).spliceOut()) {
            return Integer.MAX_VALUE;
        } else {
            channelOutboundBuffer.remove();
            return 1;
        }
    }

    /* access modifiers changed from: protected */
    public Object filterOutboundMessage(Object obj) {
        if (obj instanceof ByteBuf) {
            ByteBuf byteBuf = (ByteBuf) obj;
            return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf) ? newDirectBuffer(byteBuf) : byteBuf;
        } else if ((obj instanceof FileRegion) || (obj instanceof SpliceOutTask)) {
            return obj;
        } else {
            throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPES);
        }
    }

    public /* bridge */ /* synthetic */ boolean isActive() {
        return super.isActive();
    }

    public boolean isInputShutdown() {
        return this.socket.isInputShutdown();
    }

    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    public boolean isOutputShutdown() {
        return this.socket.isOutputShutdown();
    }

    public boolean isShutdown() {
        return this.socket.isShutdown();
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    /* access modifiers changed from: protected */
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollStreamUnsafe();
    }

    public ChannelFuture shutdown() {
        return shutdown(newPromise());
    }

    public ChannelFuture shutdown(final ChannelPromise channelPromise) {
        ChannelFuture shutdownOutput = shutdownOutput();
        if (shutdownOutput.isDone()) {
            shutdownOutputDone(shutdownOutput, channelPromise);
        } else {
            shutdownOutput.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    AbstractEpollStreamChannel.this.shutdownOutputDone(channelFuture, channelPromise);
                }
            });
        }
        return channelPromise;
    }

    public ChannelFuture shutdownInput() {
        return shutdownInput(newPromise());
    }

    public ChannelFuture shutdownInput(final ChannelPromise channelPromise) {
        Runnable r12;
        EventLoop eventLoop;
        Executor prepareToClose = ((EpollStreamUnsafe) unsafe()).prepareToClose();
        if (prepareToClose != null) {
            r12 = new Runnable() {
                public void run() {
                    AbstractEpollStreamChannel.this.shutdownInput0(channelPromise);
                }
            };
            eventLoop = prepareToClose;
        } else {
            EventLoop eventLoop2 = eventLoop();
            if (eventLoop2.inEventLoop()) {
                shutdownInput0(channelPromise);
                return channelPromise;
            }
            r12 = new Runnable() {
                public void run() {
                    AbstractEpollStreamChannel.this.shutdownInput0(channelPromise);
                }
            };
            eventLoop = eventLoop2;
        }
        eventLoop.execute(r12);
        return channelPromise;
    }

    public ChannelFuture shutdownOutput() {
        return shutdownOutput(newPromise());
    }

    public ChannelFuture shutdownOutput(final ChannelPromise channelPromise) {
        EventLoop eventLoop = eventLoop();
        if (eventLoop.inEventLoop()) {
            ((AbstractChannel.AbstractUnsafe) unsafe()).shutdownOutput(channelPromise);
        } else {
            eventLoop.execute(new Runnable() {
                public void run() {
                    ((AbstractChannel.AbstractUnsafe) AbstractEpollStreamChannel.this.unsafe()).shutdownOutput(channelPromise);
                }
            });
        }
        return channelPromise;
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10) {
        return spliceTo(abstractEpollStreamChannel, i10, newPromise());
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, ChannelPromise channelPromise) {
        if (abstractEpollStreamChannel.eventLoop() == eventLoop()) {
            ObjectUtil.checkPositiveOrZero(i10, "len");
            EpollMode epollMode = abstractEpollStreamChannel.config().getEpollMode();
            EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
            if (epollMode == epollMode2 && config().getEpollMode() == epollMode2) {
                ObjectUtil.checkNotNull(channelPromise, "promise");
                if (!isOpen()) {
                    channelPromise.tryFailure(new ClosedChannelException());
                } else {
                    addToSpliceQueue(new SpliceInChannelTask(abstractEpollStreamChannel, i10, channelPromise));
                    failSpliceIfClosed(channelPromise);
                }
                return channelPromise;
            }
            throw new IllegalStateException("spliceTo() supported only when using " + epollMode2);
        }
        throw new IllegalArgumentException("EventLoops are not the same.");
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i10, int i11) {
        return spliceTo(fileDescriptor, i10, i11, newPromise());
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i10, int i11, ChannelPromise channelPromise) {
        ObjectUtil.checkPositiveOrZero(i11, "len");
        ObjectUtil.checkPositiveOrZero(i10, "offset");
        EpollMode epollMode = config().getEpollMode();
        EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
        if (epollMode == epollMode2) {
            ObjectUtil.checkNotNull(channelPromise, "promise");
            if (!isOpen()) {
                channelPromise.tryFailure(new ClosedChannelException());
            } else {
                addToSpliceQueue(new SpliceFdTask(fileDescriptor, i10, i11, channelPromise));
                failSpliceIfClosed(channelPromise);
            }
            return channelPromise;
        }
        throw new IllegalStateException("spliceTo() supported only when using " + epollMode2);
    }
}
