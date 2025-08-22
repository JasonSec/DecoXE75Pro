package io.netty.channel;

import io.netty.buffer.AbstractReferenceCountedByteBuf;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.xbill.DNS.TTL;

public final class ChannelOutboundBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.outboundBufferEntrySizeOverhead", 96);
    private static final FastThreadLocal<ByteBuffer[]> NIO_BUFFERS = new FastThreadLocal<ByteBuffer[]>() {
        /* access modifiers changed from: protected */
        public ByteBuffer[] initialValue() throws Exception {
            return new ByteBuffer[1024];
        }
    };
    private static final AtomicLongFieldUpdater<ChannelOutboundBuffer> TOTAL_PENDING_SIZE_UPDATER;
    private static final AtomicIntegerFieldUpdater<ChannelOutboundBuffer> UNWRITABLE_UPDATER;
    private static final InternalLogger logger;
    private final Channel channel;
    private volatile Runnable fireChannelWritabilityChangedTask;
    private int flushed;
    private Entry flushedEntry;
    private boolean inFail;
    private int nioBufferCount;
    private long nioBufferSize;
    private Entry tailEntry;
    private volatile long totalPendingSize;
    private Entry unflushedEntry;
    private volatile int unwritable;

    static final class Entry {
        private static final ObjectPool<Entry> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<Entry>() {
            public Entry newObject(ObjectPool.Handle<Entry> handle) {
                return new Entry(handle);
            }
        });
        ByteBuffer buf;
        ByteBuffer[] bufs;
        boolean cancelled;
        int count;
        private final Recycler.EnhancedHandle<Entry> handle;
        Object msg;
        Entry next;
        int pendingSize;
        long progress;
        ChannelPromise promise;
        long total;

        private Entry(ObjectPool.Handle<Entry> handle2) {
            this.count = -1;
            this.handle = (Recycler.EnhancedHandle) handle2;
        }

        static Entry newInstance(Object obj, int i10, long j10, ChannelPromise channelPromise) {
            Entry entry = RECYCLER.get();
            entry.msg = obj;
            entry.pendingSize = i10 + ChannelOutboundBuffer.CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
            entry.total = j10;
            entry.promise = channelPromise;
            return entry;
        }

        /* access modifiers changed from: package-private */
        public int cancel() {
            if (this.cancelled) {
                return 0;
            }
            this.cancelled = true;
            int i10 = this.pendingSize;
            ReferenceCountUtil.safeRelease(this.msg);
            this.msg = Unpooled.EMPTY_BUFFER;
            this.pendingSize = 0;
            this.total = 0;
            this.progress = 0;
            this.bufs = null;
            this.buf = null;
            return i10;
        }

        /* access modifiers changed from: package-private */
        public void unguardedRecycle() {
            this.next = null;
            this.bufs = null;
            this.buf = null;
            this.msg = null;
            this.promise = null;
            this.progress = 0;
            this.total = 0;
            this.pendingSize = 0;
            this.count = -1;
            this.cancelled = false;
            this.handle.unguardedRecycle(this);
        }

        /* access modifiers changed from: package-private */
        public Entry unguardedRecycleAndGetNext() {
            Entry entry = this.next;
            unguardedRecycle();
            return entry;
        }
    }

    public interface MessageProcessor {
        boolean processMessage(Object obj) throws Exception;
    }

    static {
        Class<ChannelOutboundBuffer> cls = ChannelOutboundBuffer.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(cls, "totalPendingSize");
        UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "unwritable");
    }

    ChannelOutboundBuffer(AbstractChannel abstractChannel) {
        this.channel = abstractChannel;
    }

    private void clearNioBuffers() {
        int i10 = this.nioBufferCount;
        if (i10 > 0) {
            this.nioBufferCount = 0;
            Arrays.fill((Object[]) NIO_BUFFERS.get(), 0, i10, (Object) null);
        }
    }

    private void clearUserDefinedWritability(int i10) {
        int i11;
        int i12;
        int writabilityMask = writabilityMask(i10);
        do {
            i11 = this.unwritable;
            i12 = i11 | writabilityMask;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i11, i12));
        if (i11 == 0 && i12 != 0) {
            fireChannelWritabilityChanged(true);
        }
    }

    private void decrementPendingOutboundBytes(long j10, boolean z10, boolean z11) {
        if (j10 != 0) {
            long addAndGet = TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -j10);
            if (z11 && addAndGet < ((long) this.channel.config().getWriteBufferLowWaterMark())) {
                setWritable(z10);
            }
        }
    }

    private static ByteBuffer[] expandNioBufferArray(ByteBuffer[] byteBufferArr, int i10, int i11) {
        int length = byteBufferArr.length;
        do {
            length <<= 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
        } while (i10 > length);
        ByteBuffer[] byteBufferArr2 = new ByteBuffer[length];
        System.arraycopy(byteBufferArr, 0, byteBufferArr2, 0, i11);
        return byteBufferArr2;
    }

    private void fireChannelWritabilityChanged(boolean z10) {
        final ChannelPipeline pipeline = this.channel.pipeline();
        if (z10) {
            Runnable runnable = this.fireChannelWritabilityChangedTask;
            if (runnable == null) {
                runnable = new Runnable() {
                    public void run() {
                        pipeline.fireChannelWritabilityChanged();
                    }
                };
                this.fireChannelWritabilityChangedTask = runnable;
            }
            this.channel.eventLoop().execute(runnable);
            return;
        }
        pipeline.fireChannelWritabilityChanged();
    }

    private void incrementPendingOutboundBytes(long j10, boolean z10) {
        if (j10 != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, j10) > ((long) this.channel.config().getWriteBufferHighWaterMark())) {
            setUnwritable(z10);
        }
    }

    private boolean isFlushedEntry(Entry entry) {
        return (entry == null || entry == this.unflushedEntry) ? false : true;
    }

    private static int nioBuffers(Entry entry, ByteBuf byteBuf, ByteBuffer[] byteBufferArr, int i10, int i11) {
        ByteBuffer byteBuffer;
        ByteBuffer[] byteBufferArr2 = entry.bufs;
        if (byteBufferArr2 == null) {
            byteBufferArr2 = byteBuf.nioBuffers();
            entry.bufs = byteBufferArr2;
        }
        int i12 = 0;
        while (i12 < byteBufferArr2.length && i10 < i11 && (byteBuffer = byteBufferArr2[i12]) != null) {
            if (byteBuffer.hasRemaining()) {
                byteBufferArr[i10] = byteBuffer;
                i10++;
            }
            i12++;
        }
        return i10;
    }

    private boolean remove0(Throwable th2, boolean z10) {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = entry.msg;
        ChannelPromise channelPromise = entry.promise;
        int i10 = entry.pendingSize;
        removeEntry(entry);
        if (!entry.cancelled) {
            ReferenceCountUtil.safeRelease(obj);
            safeFail(channelPromise, th2);
            decrementPendingOutboundBytes((long) i10, false, z10);
        }
        entry.unguardedRecycle();
        return true;
    }

    private void removeEntry(Entry entry) {
        int i10 = this.flushed - 1;
        this.flushed = i10;
        if (i10 == 0) {
            this.flushedEntry = null;
            if (entry == this.tailEntry) {
                this.tailEntry = null;
                this.unflushedEntry = null;
                return;
            }
            return;
        }
        this.flushedEntry = entry.next;
    }

    private static void safeFail(ChannelPromise channelPromise, Throwable th2) {
        PromiseNotificationUtil.tryFailure(channelPromise, th2, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    private static void safeSuccess(ChannelPromise channelPromise) {
        PromiseNotificationUtil.trySuccess(channelPromise, null, channelPromise instanceof VoidChannelPromise ? null : logger);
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

    private void setUserDefinedWritability(int i10) {
        int i11;
        int i12;
        int i13 = ~writabilityMask(i10);
        do {
            i11 = this.unwritable;
            i12 = i11 & i13;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i11, i12));
        if (i11 != 0 && i12 == 0) {
            fireChannelWritabilityChanged(true);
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

    private static long total(Object obj) {
        if (obj instanceof ByteBuf) {
            return (long) ((ByteBuf) obj).readableBytes();
        }
        if (obj instanceof FileRegion) {
            return ((FileRegion) obj).count();
        }
        if (obj instanceof ByteBufHolder) {
            return (long) ((ByteBufHolder) obj).content().readableBytes();
        }
        return -1;
    }

    private static int writabilityMask(int i10) {
        if (i10 >= 1 && i10 <= 31) {
            return 1 << i10;
        }
        throw new IllegalArgumentException("index: " + i10 + " (expected: 1~31)");
    }

    public void addFlush() {
        Entry entry = this.unflushedEntry;
        if (entry != null) {
            if (this.flushedEntry == null) {
                this.flushedEntry = entry;
            }
            do {
                this.flushed++;
                if (!entry.promise.setUncancellable()) {
                    decrementPendingOutboundBytes((long) entry.cancel(), false, true);
                }
                entry = entry.next;
            } while (entry != null);
            this.unflushedEntry = null;
        }
    }

    public void addMessage(Object obj, int i10, ChannelPromise channelPromise) {
        Entry newInstance = Entry.newInstance(obj, i10, total(obj), channelPromise);
        Entry entry = this.tailEntry;
        if (entry == null) {
            this.flushedEntry = null;
        } else {
            entry.next = newInstance;
        }
        this.tailEntry = newInstance;
        if (this.unflushedEntry == null) {
            this.unflushedEntry = newInstance;
        }
        if (obj instanceof AbstractReferenceCountedByteBuf) {
            ((AbstractReferenceCountedByteBuf) obj).touch();
        } else {
            ReferenceCountUtil.touch(obj);
        }
        incrementPendingOutboundBytes((long) newInstance.pendingSize, false);
    }

    public long bytesBeforeUnwritable() {
        long writeBufferHighWaterMark = (((long) this.channel.config().getWriteBufferHighWaterMark()) - this.totalPendingSize) + 1;
        if (writeBufferHighWaterMark <= 0 || !isWritable()) {
            return 0;
        }
        return writeBufferHighWaterMark;
    }

    public long bytesBeforeWritable() {
        long writeBufferLowWaterMark = (this.totalPendingSize - ((long) this.channel.config().getWriteBufferLowWaterMark())) + 1;
        if (writeBufferLowWaterMark <= 0 || isWritable()) {
            return 0;
        }
        return writeBufferLowWaterMark;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void close(final Throwable th2, final boolean z10) {
        if (this.inFail) {
            this.channel.eventLoop().execute(new Runnable() {
                public void run() {
                    ChannelOutboundBuffer.this.close(th2, z10);
                }
            });
            return;
        }
        this.inFail = true;
        if (!z10 && this.channel.isOpen()) {
            throw new IllegalStateException("close() must be invoked after the channel is closed.");
        } else if (isEmpty()) {
            try {
                for (Entry entry = this.unflushedEntry; entry != null; entry = entry.unguardedRecycleAndGetNext()) {
                    TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, (long) (-entry.pendingSize));
                    if (!entry.cancelled) {
                        ReferenceCountUtil.safeRelease(entry.msg);
                        safeFail(entry.promise, th2);
                    }
                }
                this.inFail = false;
                clearNioBuffers();
            } catch (Throwable th3) {
                this.inFail = false;
                throw th3;
            }
        } else {
            throw new IllegalStateException("close() must be invoked after all flushed writes are handled.");
        }
    }

    /* access modifiers changed from: package-private */
    public void close(ClosedChannelException closedChannelException) {
        close(closedChannelException, false);
    }

    public Object current() {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            return null;
        }
        return entry.msg;
    }

    public long currentProgress() {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            return 0;
        }
        return entry.progress;
    }

    /* access modifiers changed from: package-private */
    public void decrementPendingOutboundBytes(long j10) {
        decrementPendingOutboundBytes(j10, true, true);
    }

    /* access modifiers changed from: package-private */
    public void failFlushed(Throwable th2, boolean z10) {
        if (!this.inFail) {
            boolean z11 = true;
            z11 = false;
            try {
                do {
                } while (remove0(th2, z10));
                this.inFail = z11;
            } finally {
                this.inFail = z11;
            }
        }
    }

    public void forEachFlushedMessage(MessageProcessor messageProcessor) throws Exception {
        ObjectUtil.checkNotNull(messageProcessor, "processor");
        Entry entry = this.flushedEntry;
        if (entry != null) {
            do {
                if (entry.cancelled || messageProcessor.processMessage(entry.msg)) {
                    entry = entry.next;
                } else {
                    return;
                }
            } while (isFlushedEntry(entry));
        }
    }

    public boolean getUserDefinedWritability(int i10) {
        return (writabilityMask(i10) & this.unwritable) == 0;
    }

    /* access modifiers changed from: package-private */
    public void incrementPendingOutboundBytes(long j10) {
        incrementPendingOutboundBytes(j10, true);
    }

    public boolean isEmpty() {
        return this.flushed == 0;
    }

    public boolean isWritable() {
        return this.unwritable == 0;
    }

    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    public long nioBufferSize() {
        return this.nioBufferSize;
    }

    public ByteBuffer[] nioBuffers() {
        return nioBuffers(Integer.MAX_VALUE, TTL.MAX_VALUE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0024, code lost:
        r8 = (io.netty.buffer.ByteBuf) r8;
        r9 = r8.readerIndex();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.nio.ByteBuffer[] nioBuffers(int r16, long r17) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            io.netty.util.internal.InternalThreadLocalMap r2 = io.netty.util.internal.InternalThreadLocalMap.get()
            io.netty.util.concurrent.FastThreadLocal<java.nio.ByteBuffer[]> r3 = NIO_BUFFERS
            java.lang.Object r3 = r3.get(r2)
            java.nio.ByteBuffer[] r3 = (java.nio.ByteBuffer[]) r3
            io.netty.channel.ChannelOutboundBuffer$Entry r4 = r0.flushedEntry
            r5 = 0
            r7 = 0
        L_0x0014:
            boolean r8 = r15.isFlushedEntry(r4)
            if (r8 == 0) goto L_0x0076
            java.lang.Object r8 = r4.msg
            boolean r9 = r8 instanceof io.netty.buffer.ByteBuf
            if (r9 == 0) goto L_0x0076
            boolean r9 = r4.cancelled
            if (r9 != 0) goto L_0x0073
            io.netty.buffer.ByteBuf r8 = (io.netty.buffer.ByteBuf) r8
            int r9 = r8.readerIndex()
            int r10 = r8.writerIndex()
            int r10 = r10 - r9
            if (r10 <= 0) goto L_0x0073
            long r11 = (long) r10
            long r13 = r17 - r11
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 >= 0) goto L_0x003b
            if (r7 == 0) goto L_0x003b
            goto L_0x0076
        L_0x003b:
            long r5 = r5 + r11
            int r11 = r4.count
            r12 = -1
            if (r11 != r12) goto L_0x0047
            int r11 = r8.nioBufferCount()
            r4.count = r11
        L_0x0047:
            int r12 = r7 + r11
            int r12 = java.lang.Math.min(r1, r12)
            int r13 = r3.length
            if (r12 <= r13) goto L_0x0059
            java.nio.ByteBuffer[] r3 = expandNioBufferArray(r3, r12, r7)
            io.netty.util.concurrent.FastThreadLocal<java.nio.ByteBuffer[]> r12 = NIO_BUFFERS
            r12.set(r2, r3)
        L_0x0059:
            r12 = 1
            if (r11 != r12) goto L_0x006c
            java.nio.ByteBuffer r11 = r4.buf
            if (r11 != 0) goto L_0x0066
            java.nio.ByteBuffer r11 = r8.internalNioBuffer(r9, r10)
            r4.buf = r11
        L_0x0066:
            int r8 = r7 + 1
            r3[r7] = r11
            r7 = r8
            goto L_0x0070
        L_0x006c:
            int r7 = nioBuffers(r4, r8, r3, r7, r1)
        L_0x0070:
            if (r7 < r1) goto L_0x0073
            goto L_0x0076
        L_0x0073:
            io.netty.channel.ChannelOutboundBuffer$Entry r4 = r4.next
            goto L_0x0014
        L_0x0076:
            r0.nioBufferCount = r7
            r0.nioBufferSize = r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.ChannelOutboundBuffer.nioBuffers(int, long):java.nio.ByteBuffer[]");
    }

    public void progress(long j10) {
        Entry entry = this.flushedEntry;
        ChannelPromise channelPromise = entry.promise;
        long j11 = entry.progress + j10;
        entry.progress = j11;
        Class<?> cls = channelPromise.getClass();
        if (cls != VoidChannelPromise.class && cls != DefaultChannelPromise.class) {
            if (channelPromise instanceof DefaultChannelProgressivePromise) {
                ((DefaultChannelProgressivePromise) channelPromise).tryProgress(j11, entry.total);
            } else if (channelPromise instanceof ChannelProgressivePromise) {
                ((ChannelProgressivePromise) channelPromise).tryProgress(j11, entry.total);
            }
        }
    }

    @Deprecated
    public void recycle() {
    }

    public boolean remove() {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = entry.msg;
        ChannelPromise channelPromise = entry.promise;
        int i10 = entry.pendingSize;
        removeEntry(entry);
        if (!entry.cancelled) {
            if (obj instanceof AbstractReferenceCountedByteBuf) {
                try {
                    ((AbstractReferenceCountedByteBuf) obj).release();
                } catch (Throwable th2) {
                    logger.warn("Failed to release a ByteBuf: {}", obj, th2);
                }
            } else {
                ReferenceCountUtil.safeRelease(obj);
            }
            safeSuccess(channelPromise);
            decrementPendingOutboundBytes((long) i10, false, true);
        }
        entry.unguardedRecycle();
        return true;
    }

    public boolean remove(Throwable th2) {
        return remove0(th2, true);
    }

    public void removeBytes(long j10) {
        while (true) {
            Object current = current();
            if (!(current instanceof ByteBuf)) {
                break;
            }
            ByteBuf byteBuf = (ByteBuf) current;
            int readerIndex = byteBuf.readerIndex();
            long writerIndex = (long) (byteBuf.writerIndex() - readerIndex);
            if (writerIndex <= j10) {
                if (j10 != 0) {
                    progress(writerIndex);
                    j10 -= writerIndex;
                }
                remove();
            } else if (j10 != 0) {
                byteBuf.readerIndex(readerIndex + ((int) j10));
                progress(j10);
            }
        }
        clearNioBuffers();
    }

    public void setUserDefinedWritability(int i10, boolean z10) {
        if (z10) {
            setUserDefinedWritability(i10);
        } else {
            clearUserDefinedWritability(i10);
        }
    }

    public int size() {
        return this.flushed;
    }

    public long totalPendingWriteBytes() {
        return this.totalPendingSize;
    }
}
