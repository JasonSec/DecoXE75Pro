package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.z0;
import org.xbill.DNS.TTL;

public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final ByteWrapper<byte[]> BYTE_ARRAY_WRAPPER = new ByteWrapper<byte[]>() {
        public boolean isEmpty(byte[] bArr) {
            return bArr.length == 0;
        }

        public ByteBuf wrap(byte[] bArr) {
            return Unpooled.wrappedBuffer(bArr);
        }
    };
    static final ByteWrapper<ByteBuffer> BYTE_BUFFER_WRAPPER = new ByteWrapper<ByteBuffer>() {
        public boolean isEmpty(ByteBuffer byteBuffer) {
            return !byteBuffer.hasRemaining();
        }

        public ByteBuf wrap(ByteBuffer byteBuffer) {
            return Unpooled.wrappedBuffer(byteBuffer);
        }
    };
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.emptyList().iterator();
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private final ByteBufAllocator alloc;
    private int componentCount;
    /* access modifiers changed from: private */
    public Component[] components;
    private final boolean direct;
    private boolean freed;
    private Component lastAccessed;
    private final int maxNumComponents;

    interface ByteWrapper<T> {
        boolean isEmpty(T t10);

        ByteBuf wrap(T t10);
    }

    private static final class Component {
        int adjustment;
        final ByteBuf buf;
        int endOffset;
        int offset;
        /* access modifiers changed from: private */
        public ByteBuf slice;
        int srcAdjustment;
        final ByteBuf srcBuf;

        Component(ByteBuf byteBuf, int i10, ByteBuf byteBuf2, int i11, int i12, int i13, ByteBuf byteBuf3) {
            this.srcBuf = byteBuf;
            this.srcAdjustment = i10 - i12;
            this.buf = byteBuf2;
            this.adjustment = i11 - i12;
            this.offset = i12;
            this.endOffset = i12 + i13;
            this.slice = byteBuf3;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf duplicate() {
            return this.srcBuf.duplicate();
        }

        /* access modifiers changed from: package-private */
        public void free() {
            this.slice = null;
            this.srcBuf.release();
        }

        /* access modifiers changed from: package-private */
        public int idx(int i10) {
            return i10 + this.adjustment;
        }

        /* access modifiers changed from: package-private */
        public ByteBuffer internalNioBuffer(int i10, int i11) {
            return this.srcBuf.internalNioBuffer(srcIdx(i10), i11);
        }

        /* access modifiers changed from: package-private */
        public int length() {
            return this.endOffset - this.offset;
        }

        /* access modifiers changed from: package-private */
        public void reposition(int i10) {
            int i11 = i10 - this.offset;
            this.endOffset += i11;
            this.srcAdjustment -= i11;
            this.adjustment -= i11;
            this.offset = i10;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf slice() {
            ByteBuf byteBuf = this.slice;
            if (byteBuf != null) {
                return byteBuf;
            }
            ByteBuf slice2 = this.srcBuf.slice(srcIdx(this.offset), length());
            this.slice = slice2;
            return slice2;
        }

        /* access modifiers changed from: package-private */
        public int srcIdx(int i10) {
            return i10 + this.srcAdjustment;
        }

        /* access modifiers changed from: package-private */
        public void transferTo(ByteBuf byteBuf) {
            byteBuf.writeBytes(this.buf, idx(this.offset), length());
            free();
        }
    }

    private final class CompositeByteBufIterator implements Iterator<ByteBuf> {
        private int index;
        private final int size;

        private CompositeByteBufIterator() {
            this.size = CompositeByteBuf.this.numComponents();
        }

        public boolean hasNext() {
            return this.size > this.index;
        }

        public ByteBuf next() {
            if (this.size != CompositeByteBuf.this.numComponents()) {
                throw new ConcurrentModificationException();
            } else if (hasNext()) {
                try {
                    Component[] access$200 = CompositeByteBuf.this.components;
                    int i10 = this.index;
                    this.index = i10 + 1;
                    return access$200[i10].slice();
                } catch (IndexOutOfBoundsException unused) {
                    throw new ConcurrentModificationException();
                }
            } else {
                throw new NoSuchElementException();
            }
        }

        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }
    }

    CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10) {
        this(byteBufAllocator, z10, i10, 0);
    }

    private CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10, int i11) {
        super(Integer.MAX_VALUE);
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        if (i10 >= 1) {
            this.direct = z10;
            this.maxNumComponents = i10;
            this.components = newCompArray(i11, i10);
            return;
        }
        throw new IllegalArgumentException("maxNumComponents: " + i10 + " (expected: >= 1)");
    }

    <T> CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10, ByteWrapper<T> byteWrapper, T[] tArr, int i11) {
        this(byteBufAllocator, z10, i10, tArr.length - i11);
        addComponents0(false, 0, byteWrapper, tArr, i11);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10, Iterable<ByteBuf> iterable) {
        this(byteBufAllocator, z10, i10, iterable instanceof Collection ? ((Collection) iterable).size() : 0);
        addComponents(false, 0, iterable);
        setIndex(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z10, i10, byteBufArr, 0);
    }

    CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i10, ByteBuf[] byteBufArr, int i11) {
        this(byteBufAllocator, z10, i10, byteBufArr.length - i11);
        addComponents0(false, 0, byteBufArr, i11);
        consolidateIfNeeded();
        setIndex0(0, capacity());
    }

    private void addComp(int i10, Component component) {
        shiftComps(i10, 1);
        this.components[i10] = component;
    }

    private int addComponent0(boolean z10, int i10, ByteBuf byteBuf) {
        try {
            checkComponentIndex(i10);
            Component newComponent = newComponent(ensureAccessible(byteBuf), 0);
            int length = newComponent.length();
            checkForOverflow(capacity(), length);
            addComp(i10, newComponent);
            if (length > 0 && i10 < this.componentCount - 1) {
                updateComponentOffsets(i10);
            } else if (i10 > 0) {
                newComponent.reposition(this.components[i10 - 1].endOffset);
            }
            if (z10) {
                this.writerIndex += length;
            }
            return i10;
        } catch (Throwable th2) {
            if (0 == 0) {
                byteBuf.release();
            }
            throw th2;
        }
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private io.netty.buffer.CompositeByteBuf addComponents(boolean r2, int r3, java.lang.Iterable<io.netty.buffer.ByteBuf> r4) {
        /*
            r1 = this;
            boolean r0 = r4 instanceof io.netty.buffer.ByteBuf
            if (r0 == 0) goto L_0x000b
            io.netty.buffer.ByteBuf r4 = (io.netty.buffer.ByteBuf) r4
            io.netty.buffer.CompositeByteBuf r2 = r1.addComponent(r2, r3, r4)
            return r2
        L_0x000b:
            java.lang.String r0 = "buffers"
            io.netty.util.internal.ObjectUtil.checkNotNull(r4, r0)
            java.util.Iterator r4 = r4.iterator()
            r1.checkComponentIndex(r3)     // Catch:{ all -> 0x0045 }
        L_0x0017:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x0045 }
            if (r0 == 0) goto L_0x0033
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x0045 }
            io.netty.buffer.ByteBuf r0 = (io.netty.buffer.ByteBuf) r0     // Catch:{ all -> 0x0045 }
            if (r0 != 0) goto L_0x0026
            goto L_0x0033
        L_0x0026:
            int r3 = r1.addComponent0(r2, r3, r0)     // Catch:{ all -> 0x0045 }
            int r3 = r3 + 1
            int r0 = r1.componentCount     // Catch:{ all -> 0x0045 }
            int r3 = java.lang.Math.min(r3, r0)     // Catch:{ all -> 0x0045 }
            goto L_0x0017
        L_0x0033:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L_0x0041
            java.lang.Object r2 = r4.next()
            io.netty.util.ReferenceCountUtil.safeRelease(r2)
            goto L_0x0033
        L_0x0041:
            r1.consolidateIfNeeded()
            return r1
        L_0x0045:
            r2 = move-exception
        L_0x0046:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L_0x0054
            java.lang.Object r3 = r4.next()
            io.netty.util.ReferenceCountUtil.safeRelease(r3)
            goto L_0x0046
        L_0x0054:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.addComponents(boolean, int, java.lang.Iterable):io.netty.buffer.CompositeByteBuf");
    }

    private <T> int addComponents0(boolean z10, int i10, ByteWrapper<T> byteWrapper, T[] tArr, int i11) {
        int i12;
        checkComponentIndex(i10);
        int length = tArr.length;
        while (i11 < length) {
            T t10 = tArr[i11];
            if (t10 == null) {
                break;
            }
            if (!byteWrapper.isEmpty(t10) && (i10 = addComponent0(z10, i10, byteWrapper.wrap(t10)) + 1) > (i12 = this.componentCount)) {
                i10 = i12;
            }
            i11++;
        }
        return i10;
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private io.netty.buffer.CompositeByteBuf addComponents0(boolean r8, int r9, io.netty.buffer.ByteBuf[] r10, int r11) {
        /*
            r7 = this;
            int r0 = r10.length
            int r1 = r0 - r11
            int r2 = r7.capacity()
            r3 = 0
            r4 = r11
            r5 = r3
        L_0x000a:
            int r6 = r10.length
            if (r4 >= r6) goto L_0x001d
            r6 = r10[r4]
            if (r6 != 0) goto L_0x0012
            goto L_0x001d
        L_0x0012:
            int r6 = r6.readableBytes()
            int r5 = r5 + r6
            checkForOverflow(r2, r5)
            int r4 = r4 + 1
            goto L_0x000a
        L_0x001d:
            r2 = 2147483647(0x7fffffff, float:NaN)
            r7.checkComponentIndex(r9)     // Catch:{ all -> 0x007d }
            r7.shiftComps(r9, r1)     // Catch:{ all -> 0x007d }
            if (r9 <= 0) goto L_0x0030
            io.netty.buffer.CompositeByteBuf$Component[] r3 = r7.components     // Catch:{ all -> 0x007d }
            int r4 = r9 + -1
            r3 = r3[r4]     // Catch:{ all -> 0x007d }
            int r3 = r3.endOffset     // Catch:{ all -> 0x007d }
        L_0x0030:
            r2 = r9
        L_0x0031:
            if (r11 >= r0) goto L_0x004b
            r4 = r10[r11]     // Catch:{ all -> 0x007d }
            if (r4 != 0) goto L_0x0038
            goto L_0x004b
        L_0x0038:
            io.netty.buffer.ByteBuf r4 = ensureAccessible(r4)     // Catch:{ all -> 0x007d }
            io.netty.buffer.CompositeByteBuf$Component r3 = r7.newComponent(r4, r3)     // Catch:{ all -> 0x007d }
            io.netty.buffer.CompositeByteBuf$Component[] r4 = r7.components     // Catch:{ all -> 0x007d }
            r4[r2] = r3     // Catch:{ all -> 0x007d }
            int r3 = r3.endOffset     // Catch:{ all -> 0x007d }
            int r11 = r11 + 1
            int r2 = r2 + 1
            goto L_0x0031
        L_0x004b:
            int r3 = r7.componentCount
            if (r2 >= r3) goto L_0x0062
            int r1 = r1 + r9
            if (r2 >= r1) goto L_0x005f
            r7.removeCompRange(r2, r1)
        L_0x0055:
            if (r11 >= r0) goto L_0x005f
            r1 = r10[r11]
            io.netty.util.ReferenceCountUtil.safeRelease(r1)
            int r11 = r11 + 1
            goto L_0x0055
        L_0x005f:
            r7.updateComponentOffsets(r2)
        L_0x0062:
            if (r8 == 0) goto L_0x007c
            if (r2 <= r9) goto L_0x007c
            int r8 = r7.componentCount
            if (r2 > r8) goto L_0x007c
            int r8 = r7.writerIndex
            io.netty.buffer.CompositeByteBuf$Component[] r10 = r7.components
            int r2 = r2 + -1
            r11 = r10[r2]
            int r11 = r11.endOffset
            r9 = r10[r9]
            int r9 = r9.offset
            int r11 = r11 - r9
            int r8 = r8 + r11
            r7.writerIndex = r8
        L_0x007c:
            return r7
        L_0x007d:
            r3 = move-exception
            int r4 = r7.componentCount
            if (r2 >= r4) goto L_0x0095
            int r1 = r1 + r9
            if (r2 >= r1) goto L_0x0092
            r7.removeCompRange(r2, r1)
        L_0x0088:
            if (r11 >= r0) goto L_0x0092
            r1 = r10[r11]
            io.netty.util.ReferenceCountUtil.safeRelease(r1)
            int r11 = r11 + 1
            goto L_0x0088
        L_0x0092:
            r7.updateComponentOffsets(r2)
        L_0x0095:
            if (r8 == 0) goto L_0x00af
            if (r2 <= r9) goto L_0x00af
            int r8 = r7.componentCount
            if (r2 > r8) goto L_0x00af
            int r8 = r7.writerIndex
            io.netty.buffer.CompositeByteBuf$Component[] r10 = r7.components
            int r2 = r2 + -1
            r11 = r10[r2]
            int r11 = r11.endOffset
            r9 = r10[r9]
            int r9 = r9.offset
            int r11 = r11 - r9
            int r8 = r8 + r11
            r7.writerIndex = r8
        L_0x00af:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.addComponents0(boolean, int, io.netty.buffer.ByteBuf[], int):io.netty.buffer.CompositeByteBuf");
    }

    private ByteBuf allocBuffer(int i10) {
        return this.direct ? alloc().directBuffer(i10) : alloc().heapBuffer(i10);
    }

    private void checkComponentIndex(int i10) {
        ensureAccessible();
        if (i10 < 0 || i10 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", new Object[]{Integer.valueOf(i10), Integer.valueOf(this.componentCount)}));
        }
    }

    private void checkComponentIndex(int i10, int i11) {
        ensureAccessible();
        if (i10 < 0 || i10 + i11 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(this.componentCount)}));
        }
    }

    private static void checkForOverflow(int i10, int i11) {
        if (i10 + i11 < 0) {
            throw new IllegalArgumentException("Can't increase by " + i11 + " as capacity(" + i10 + ") would overflow " + Integer.MAX_VALUE);
        }
    }

    private void clearComps() {
        removeCompRange(0, this.componentCount);
    }

    private void consolidate0(int i10, int i11) {
        if (i11 > 1) {
            int i12 = i10 + i11;
            ByteBuf allocBuffer = allocBuffer(this.components[i12 - 1].endOffset - (i10 != 0 ? this.components[i10].offset : 0));
            for (int i13 = i10; i13 < i12; i13++) {
                this.components[i13].transferTo(allocBuffer);
            }
            this.lastAccessed = null;
            removeCompRange(i10 + 1, i12);
            this.components[i10] = newComponent(allocBuffer, 0);
            if (i10 != 0 || i11 != this.componentCount) {
                updateComponentOffsets(i10);
            }
        }
    }

    private void consolidateIfNeeded() {
        int i10 = this.componentCount;
        if (i10 > this.maxNumComponents) {
            consolidate0(0, i10);
        }
    }

    private void copyTo(int i10, int i11, int i12, ByteBuf byteBuf) {
        int i13 = 0;
        while (i11 > 0) {
            Component component = this.components[i12];
            int min = Math.min(i11, component.endOffset - i10);
            component.buf.getBytes(component.idx(i10), byteBuf, i13, min);
            i10 += min;
            i13 += min;
            i11 -= min;
            i12++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    private static ByteBuf ensureAccessible(ByteBuf byteBuf) {
        if (!AbstractByteBuf.checkAccessible || byteBuf.isAccessible()) {
            return byteBuf;
        }
        throw new IllegalReferenceCountException(0);
    }

    private Component findComponent(int i10) {
        Component component = this.lastAccessed;
        if (component == null || i10 < component.offset || i10 >= component.endOffset) {
            checkIndex(i10);
            return findIt(i10);
        }
        ensureAccessible();
        return component;
    }

    private Component findComponent0(int i10) {
        Component component = this.lastAccessed;
        return (component == null || i10 < component.offset || i10 >= component.endOffset) ? findIt(i10) : component;
    }

    private Component findIt(int i10) {
        int i11 = this.componentCount;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            Component component = this.components[i13];
            if (component == null) {
                throw new IllegalStateException("No component found for offset. Composite buffer layout might be outdated, e.g. from a discardReadBytes call.");
            } else if (i10 >= component.endOffset) {
                i12 = i13 + 1;
            } else if (i10 < component.offset) {
                i11 = i13 - 1;
            } else {
                this.lastAccessed = component;
                return component;
            }
        }
        throw new Error("should not reach here");
    }

    private static Component[] newCompArray(int i10, int i11) {
        return new Component[Math.max(i10, Math.min(16, i11))];
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.buffer.CompositeByteBuf.Component newComponent(io.netty.buffer.ByteBuf r10, int r11) {
        /*
            r9 = this;
            int r2 = r10.readerIndex()
            int r6 = r10.readableBytes()
            r0 = r10
        L_0x0009:
            boolean r1 = r0 instanceof io.netty.buffer.WrappedByteBuf
            if (r1 != 0) goto L_0x0059
            boolean r1 = r0 instanceof io.netty.buffer.SwappedByteBuf
            if (r1 == 0) goto L_0x0012
            goto L_0x0059
        L_0x0012:
            boolean r1 = r0 instanceof io.netty.buffer.AbstractUnpooledSlicedByteBuf
            if (r1 == 0) goto L_0x0025
            r1 = r0
            io.netty.buffer.AbstractUnpooledSlicedByteBuf r1 = (io.netty.buffer.AbstractUnpooledSlicedByteBuf) r1
            r3 = 0
            int r1 = r1.idx(r3)
        L_0x001e:
            int r1 = r1 + r2
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
            r4 = r1
            goto L_0x003c
        L_0x0025:
            boolean r1 = r0 instanceof io.netty.buffer.PooledSlicedByteBuf
            if (r1 == 0) goto L_0x002f
            r1 = r0
            io.netty.buffer.PooledSlicedByteBuf r1 = (io.netty.buffer.PooledSlicedByteBuf) r1
            int r1 = r1.adjustment
            goto L_0x001e
        L_0x002f:
            boolean r1 = r0 instanceof io.netty.buffer.DuplicatedByteBuf
            if (r1 != 0) goto L_0x0037
            boolean r1 = r0 instanceof io.netty.buffer.PooledDuplicatedByteBuf
            if (r1 == 0) goto L_0x003b
        L_0x0037:
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
        L_0x003b:
            r4 = r2
        L_0x003c:
            int r1 = r10.capacity()
            if (r1 != r6) goto L_0x0044
            r7 = r10
            goto L_0x0046
        L_0x0044:
            r1 = 0
            r7 = r1
        L_0x0046:
            io.netty.buffer.CompositeByteBuf$Component r8 = new io.netty.buffer.CompositeByteBuf$Component
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            io.netty.buffer.ByteBuf r10 = r10.order(r1)
            io.netty.buffer.ByteBuf r3 = r0.order(r1)
            r0 = r8
            r1 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L_0x0059:
            io.netty.buffer.ByteBuf r0 = r0.unwrap()
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.newComponent(io.netty.buffer.ByteBuf, int):io.netty.buffer.CompositeByteBuf$Component");
    }

    private void removeComp(int i10) {
        removeCompRange(i10, i10 + 1);
    }

    private void removeCompRange(int i10, int i11) {
        if (i10 < i11) {
            int i12 = this.componentCount;
            if (i11 < i12) {
                Component[] componentArr = this.components;
                System.arraycopy(componentArr, i11, componentArr, i10, i12 - i11);
            }
            int i13 = (i12 - i11) + i10;
            for (int i14 = i13; i14 < i12; i14++) {
                this.components[i14] = null;
            }
            this.componentCount = i13;
        }
    }

    private void shiftComps(int i10, int i11) {
        Component[] componentArr;
        int i12 = this.componentCount;
        int i13 = i12 + i11;
        Component[] componentArr2 = this.components;
        if (i13 > componentArr2.length) {
            int max = Math.max((i12 >> 1) + i12, i13);
            if (i10 == i12) {
                componentArr = (Component[]) Arrays.copyOf(this.components, max, Component[].class);
            } else {
                Component[] componentArr3 = new Component[max];
                if (i10 > 0) {
                    System.arraycopy(this.components, 0, componentArr3, 0, i10);
                }
                if (i10 < i12) {
                    System.arraycopy(this.components, i10, componentArr3, i11 + i10, i12 - i10);
                }
                componentArr = componentArr3;
            }
            this.components = componentArr;
        } else if (i10 < i12) {
            System.arraycopy(componentArr2, i10, componentArr2, i11 + i10, i12 - i10);
        }
        this.componentCount = i13;
    }

    private int toComponentIndex0(int i10) {
        int i11 = this.componentCount;
        int i12 = 0;
        if (i10 == 0) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (this.components[i13].endOffset > 0) {
                    return i13;
                }
            }
        }
        if (i11 <= 2) {
            return (i11 == 1 || i10 < this.components[0].endOffset) ? 0 : 1;
        }
        while (i12 <= i11) {
            int i14 = (i12 + i11) >>> 1;
            Component component = this.components[i14];
            if (i10 >= component.endOffset) {
                i12 = i14 + 1;
            } else if (i10 >= component.offset) {
                return i14;
            } else {
                i11 = i14 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private void updateComponentOffsets(int i10) {
        int i11 = this.componentCount;
        if (i11 > i10) {
            int i12 = i10 > 0 ? this.components[i10 - 1].endOffset : 0;
            while (i10 < i11) {
                Component component = this.components[i10];
                component.reposition(i12);
                i12 = component.endOffset;
                i10++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        Component findComponent0 = findComponent0(i10);
        return findComponent0.buf.getByte(findComponent0.idx(i10));
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 4 <= findComponent0.endOffset) {
            return findComponent0.buf.getInt(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i10 + 2) & z0.f92958d) | ((_getShort(i10) & z0.f92958d) << 16);
        }
        return ((_getShort(i10 + 2) & z0.f92958d) << 16) | (_getShort(i10) & z0.f92958d);
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 4 <= findComponent0.endOffset) {
            return findComponent0.buf.getIntLE(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i10 + 2) & z0.f92958d) << 16) | (_getShortLE(i10) & z0.f92958d);
        }
        return (_getShortLE(i10 + 2) & z0.f92958d) | ((_getShortLE(i10) & z0.f92958d) << 16);
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        Component findComponent0 = findComponent0(i10);
        return i10 + 8 <= findComponent0.endOffset ? findComponent0.buf.getLong(findComponent0.idx(i10)) : order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i10)) & 4294967295L) << 32) | (((long) _getInt(i10 + 4)) & 4294967295L) : (((long) _getInt(i10)) & 4294967295L) | ((4294967295L & ((long) _getInt(i10 + 4))) << 32);
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        Component findComponent0 = findComponent0(i10);
        return i10 + 8 <= findComponent0.endOffset ? findComponent0.buf.getLongLE(findComponent0.idx(i10)) : order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i10)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i10 + 4))) << 32) : ((((long) _getIntLE(i10)) & 4294967295L) << 32) | (((long) _getIntLE(i10 + 4)) & 4294967295L);
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 2 <= findComponent0.endOffset) {
            return findComponent0.buf.getShort(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i10 + 1) & 255) | ((_getByte(i10) & 255) << 8));
        }
        return (short) (((_getByte(i10 + 1) & 255) << 8) | (_getByte(i10) & 255));
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 2 <= findComponent0.endOffset) {
            return findComponent0.buf.getShortLE(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i10 + 1) & 255) << 8) | (_getByte(i10) & 255));
        }
        return (short) ((_getByte(i10 + 1) & 255) | ((_getByte(i10) & 255) << 8));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 3 <= findComponent0.endOffset) {
            return findComponent0.buf.getUnsignedMedium(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i10 + 2) & 255) | ((_getShort(i10) & z0.f92958d) << 8);
        }
        return ((_getByte(i10 + 2) & 255) << 16) | (_getShort(i10) & z0.f92958d);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        Component findComponent0 = findComponent0(i10);
        if (i10 + 3 <= findComponent0.endOffset) {
            return findComponent0.buf.getUnsignedMediumLE(findComponent0.idx(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i10 + 2) & 255) << 16) | (_getShortLE(i10) & z0.f92958d);
        }
        return (_getByte(i10 + 2) & 255) | ((_getShortLE(i10) & z0.f92958d) << 8);
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        Component findComponent0 = findComponent0(i10);
        findComponent0.buf.setByte(findComponent0.idx(i10), i11);
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 4 <= findComponent0.endOffset) {
            findComponent0.buf.setInt(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i10, (short) (i11 >>> 16));
            i12 = i10 + 2;
        } else {
            _setShort(i10, (short) i11);
            i12 = i10 + 2;
            i11 >>>= 16;
        }
        _setShort(i12, (short) i11);
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 4 <= findComponent0.endOffset) {
            findComponent0.buf.setIntLE(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i10, (short) i11);
            i12 = i10 + 2;
            i11 >>>= 16;
        } else {
            _setShortLE(i10, (short) (i11 >>> 16));
            i12 = i10 + 2;
        }
        _setShortLE(i12, (short) i11);
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        int i11;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 8 <= findComponent0.endOffset) {
            findComponent0.buf.setLong(findComponent0.idx(i10), j10);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i10, (int) (j10 >>> 32));
            i11 = i10 + 4;
        } else {
            _setInt(i10, (int) j10);
            i11 = i10 + 4;
            j10 >>>= 32;
        }
        _setInt(i11, (int) j10);
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        int i11;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 8 <= findComponent0.endOffset) {
            findComponent0.buf.setLongLE(findComponent0.idx(i10), j10);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i10, (int) j10);
            i11 = i10 + 4;
            j10 >>>= 32;
        } else {
            _setIntLE(i10, (int) (j10 >>> 32));
            i11 = i10 + 4;
        }
        _setIntLE(i11, (int) j10);
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 3 <= findComponent0.endOffset) {
            findComponent0.buf.setMedium(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i10, (short) (i11 >> 8));
            i12 = i10 + 2;
        } else {
            _setShort(i10, (short) i11);
            i12 = i10 + 2;
            i11 >>>= 16;
        }
        _setByte(i12, (byte) i11);
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 3 <= findComponent0.endOffset) {
            findComponent0.buf.setMediumLE(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i10, (short) i11);
            i12 = i10 + 2;
            i11 >>>= 16;
        } else {
            _setShortLE(i10, (short) (i11 >> 8));
            i12 = i10 + 2;
        }
        _setByte(i12, (byte) i11);
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 2 <= findComponent0.endOffset) {
            findComponent0.buf.setShort(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i10, (byte) (i11 >>> 8));
            i12 = i10 + 1;
        } else {
            _setByte(i10, (byte) i11);
            i12 = i10 + 1;
            i11 >>>= 8;
        }
        _setByte(i12, (byte) i11);
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        int i12;
        Component findComponent0 = findComponent0(i10);
        if (i10 + 2 <= findComponent0.endOffset) {
            findComponent0.buf.setShortLE(findComponent0.idx(i10), i11);
            return;
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i10, (byte) i11);
            i12 = i10 + 1;
            i11 >>>= 8;
        } else {
            _setByte(i10, (byte) (i11 >>> 8));
            i12 = i10 + 1;
        }
        _setByte(i12, (byte) i11);
    }

    public CompositeByteBuf addComponent(int i10, ByteBuf byteBuf) {
        return addComponent(false, i10, byteBuf);
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public CompositeByteBuf addComponent(boolean z10, int i10, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z10, i10, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponent(boolean z10, ByteBuf byteBuf) {
        return addComponent(z10, this.componentCount, byteBuf);
    }

    public CompositeByteBuf addComponents(int i10, Iterable<ByteBuf> iterable) {
        return addComponents(false, i10, iterable);
    }

    public CompositeByteBuf addComponents(int i10, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(false, i10, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    public CompositeByteBuf addComponents(boolean z10, Iterable<ByteBuf> iterable) {
        return addComponents(z10, this.componentCount, iterable);
    }

    public CompositeByteBuf addComponents(boolean z10, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(z10, this.componentCount, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    public CompositeByteBuf addFlattenedComponents(boolean z10, ByteBuf byteBuf) {
        Component[] componentArr;
        int i10;
        int i11;
        boolean z11 = z10;
        ByteBuf byteBuf2 = byteBuf;
        ObjectUtil.checkNotNull(byteBuf2, "buffer");
        int readerIndex = byteBuf.readerIndex();
        int writerIndex = byteBuf.writerIndex();
        if (readerIndex == writerIndex) {
            byteBuf.release();
            return this;
        } else if (!(byteBuf2 instanceof CompositeByteBuf)) {
            addComponent0(z11, this.componentCount, byteBuf2);
            consolidateIfNeeded();
            return this;
        } else {
            CompositeByteBuf compositeByteBuf = byteBuf2 instanceof WrappedCompositeByteBuf ? (CompositeByteBuf) byteBuf.unwrap() : (CompositeByteBuf) byteBuf2;
            int i12 = writerIndex - readerIndex;
            compositeByteBuf.checkIndex(readerIndex, i12);
            Component[] componentArr2 = compositeByteBuf.components;
            int i13 = this.componentCount;
            int i14 = this.writerIndex;
            try {
                int componentIndex0 = compositeByteBuf.toComponentIndex0(readerIndex);
                int capacity = capacity();
                while (true) {
                    Component component = componentArr2[componentIndex0];
                    int max = Math.max(readerIndex, component.offset);
                    int min = Math.min(writerIndex, component.endOffset);
                    int i15 = min - max;
                    if (i15 > 0) {
                        int i16 = this.componentCount;
                        i10 = readerIndex;
                        Component component2 = r10;
                        componentArr = componentArr2;
                        i11 = min;
                        Component component3 = new Component(component.srcBuf.retain(), component.srcIdx(max), component.buf, component.idx(max), capacity, i15, (ByteBuf) null);
                        addComp(i16, component2);
                    } else {
                        i10 = readerIndex;
                        componentArr = componentArr2;
                        i11 = min;
                    }
                    if (writerIndex == i11) {
                        break;
                    }
                    capacity += i15;
                    componentIndex0++;
                    ByteBuf byteBuf3 = byteBuf;
                    readerIndex = i10;
                    componentArr2 = componentArr;
                }
                if (z11) {
                    this.writerIndex = i12 + i14;
                }
                consolidateIfNeeded();
                byteBuf.release();
                return this;
            } catch (Throwable th2) {
                if (z11) {
                    this.writerIndex = i14;
                }
                for (int i17 = this.componentCount - 1; i17 >= i13; i17--) {
                    this.components[i17].free();
                    removeComp(i17);
                }
                throw th2;
            }
        }
    }

    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    public byte[] array() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (i10 == 1) {
            return this.components[0].buf.array();
        }
        throw new UnsupportedOperationException();
    }

    public int arrayOffset() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            Component component = this.components[0];
            return component.idx(component.buf.arrayOffset());
        }
        throw new UnsupportedOperationException();
    }

    public int capacity() {
        int i10 = this.componentCount;
        if (i10 > 0) {
            return this.components[i10 - 1].endOffset;
        }
        return 0;
    }

    public CompositeByteBuf capacity(int i10) {
        checkNewCapacity(i10);
        int i11 = this.componentCount;
        int capacity = capacity();
        if (i10 > capacity) {
            int i12 = i10 - capacity;
            addComponent0(false, i11, allocBuffer(i12).setIndex(0, i12));
            if (this.componentCount >= this.maxNumComponents) {
                consolidateIfNeeded();
            }
        } else if (i10 < capacity) {
            this.lastAccessed = null;
            int i13 = i11 - 1;
            int i14 = capacity - i10;
            while (true) {
                if (i13 < 0) {
                    break;
                }
                Component component = this.components[i13];
                int length = component.length();
                if (i14 < length) {
                    component.endOffset -= i14;
                    ByteBuf access$100 = component.slice;
                    if (access$100 != null) {
                        ByteBuf unused = component.slice = access$100.slice(0, component.length());
                    }
                } else {
                    component.free();
                    i14 -= length;
                    i13--;
                }
            }
            removeCompRange(i13 + 1, i11);
            if (readerIndex() > i10) {
                setIndex0(i10, i10);
            } else if (this.writerIndex > i10) {
                this.writerIndex = i10;
            }
        }
        return this;
    }

    public CompositeByteBuf clear() {
        super.clear();
        return this;
    }

    public ByteBuf component(int i10) {
        checkComponentIndex(i10);
        return this.components[i10].duplicate();
    }

    public ByteBuf componentAtOffset(int i10) {
        return findComponent(i10).duplicate();
    }

    public CompositeByteBuf consolidate() {
        ensureAccessible();
        consolidate0(0, this.componentCount);
        return this;
    }

    public CompositeByteBuf consolidate(int i10, int i11) {
        checkComponentIndex(i10, i11);
        consolidate0(i10, i11);
        return this;
    }

    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        ByteBuf allocBuffer = allocBuffer(i11);
        if (i11 != 0) {
            copyTo(i10, i11, toComponentIndex0(i10), allocBuffer);
        }
        return allocBuffer;
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        if (!this.freed) {
            this.freed = true;
            int i10 = this.componentCount;
            for (int i11 = 0; i11 < i10; i11++) {
                this.components[i11].free();
            }
        }
    }

    public List<ByteBuf> decompose(int i10, int i11) {
        checkIndex(i10, i11);
        if (i11 == 0) {
            return Collections.emptyList();
        }
        int componentIndex0 = toComponentIndex0(i10);
        Component component = this.components[componentIndex0];
        ByteBuf slice = component.srcBuf.slice(component.srcIdx(i10), Math.min(component.endOffset - i10, i11));
        int readableBytes = i11 - slice.readableBytes();
        if (readableBytes == 0) {
            return Collections.singletonList(slice);
        }
        ArrayList arrayList = new ArrayList(this.componentCount - componentIndex0);
        arrayList.add(slice);
        do {
            componentIndex0++;
            Component component2 = this.components[componentIndex0];
            ByteBuf slice2 = component2.srcBuf.slice(component2.srcIdx(component2.offset), Math.min(component2.length(), readableBytes));
            readableBytes -= slice2.readableBytes();
            arrayList.add(slice2);
        } while (readableBytes > 0);
        return arrayList;
    }

    public CompositeByteBuf discardReadBytes() {
        ensureAccessible();
        int readerIndex = readerIndex();
        if (readerIndex == 0) {
            return this;
        }
        int writerIndex = writerIndex();
        if (readerIndex == writerIndex && writerIndex == capacity()) {
            int i10 = this.componentCount;
            for (int i11 = 0; i11 < i10; i11++) {
                this.components[i11].free();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
        } else {
            int i12 = this.componentCount;
            Component component = null;
            int i13 = 0;
            while (i13 < i12) {
                component = this.components[i13];
                if (component.endOffset > readerIndex) {
                    break;
                }
                component.free();
                i13++;
            }
            int i14 = readerIndex - component.offset;
            component.offset = 0;
            component.endOffset -= readerIndex;
            component.srcAdjustment += readerIndex;
            component.adjustment += readerIndex;
            ByteBuf access$100 = component.slice;
            if (access$100 != null) {
                ByteBuf unused = component.slice = access$100.slice(i14, component.length());
            }
            Component component2 = this.lastAccessed;
            if (component2 != null && component2.endOffset <= readerIndex) {
                this.lastAccessed = null;
            }
            removeCompRange(0, i13);
            updateComponentOffsets(0);
            setIndex(0, writerIndex - readerIndex);
        }
        adjustMarkers(readerIndex);
        return this;
    }

    public CompositeByteBuf discardReadComponents() {
        ensureAccessible();
        int readerIndex = readerIndex();
        if (readerIndex == 0) {
            return this;
        }
        int writerIndex = writerIndex();
        if (readerIndex == writerIndex && writerIndex == capacity()) {
            int i10 = this.componentCount;
            for (int i11 = 0; i11 < i10; i11++) {
                this.components[i11].free();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(readerIndex);
            return this;
        }
        int i12 = this.componentCount;
        Component component = null;
        int i13 = 0;
        while (i13 < i12) {
            component = this.components[i13];
            if (component.endOffset > readerIndex) {
                break;
            }
            component.free();
            i13++;
        }
        if (i13 == 0) {
            return this;
        }
        Component component2 = this.lastAccessed;
        if (component2 != null && component2.endOffset <= readerIndex) {
            this.lastAccessed = null;
        }
        removeCompRange(0, i13);
        int i14 = component.offset;
        updateComponentOffsets(0);
        setIndex(readerIndex - i14, writerIndex - i14);
        adjustMarkers(i14);
        return this;
    }

    public CompositeByteBuf discardSomeReadBytes() {
        return discardReadComponents();
    }

    public CompositeByteBuf ensureWritable(int i10) {
        super.ensureWritable(i10);
        return this;
    }

    /* access modifiers changed from: protected */
    public int forEachByteAsc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        if (i11 <= i10) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i10);
        int i12 = i11 - i10;
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int idx = component.idx(i10);
                int min = Math.min(i12, component.endOffset - i10);
                int forEachByteAsc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteAsc0(idx, idx + min, byteProcessor) : byteBuf.forEachByte(idx, min, byteProcessor);
                if (forEachByteAsc0 != -1) {
                    return forEachByteAsc0 - component.adjustment;
                }
                i10 += min;
                i12 -= min;
            }
            componentIndex0++;
        }
        return -1;
    }

    /* access modifiers changed from: protected */
    public int forEachByteDesc0(int i10, int i11, ByteProcessor byteProcessor) throws Exception {
        if (i11 > i10) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i10);
        int i12 = (i10 + 1) - i11;
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int idx = component.idx(i12 + i11);
                int min = Math.min(i12, idx);
                int i13 = idx - min;
                int forEachByteDesc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteDesc0(idx - 1, i13, byteProcessor) : byteBuf.forEachByteDesc(i13, min, byteProcessor);
                if (forEachByteDesc0 != -1) {
                    return forEachByteDesc0 - component.adjustment;
                }
                i12 -= min;
            }
            componentIndex0--;
        }
        return -1;
    }

    public byte getByte(int i10) {
        Component findComponent = findComponent(i10);
        return findComponent.buf.getByte(findComponent.idx(i10));
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i10, i11), j10);
        }
        long j11 = 0;
        for (ByteBuffer write : nioBuffers(i10, i11)) {
            j11 += (long) fileChannel.write(write, j10 + j11);
        }
        if (j11 > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) j11;
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i10, i11));
        }
        long write = gatheringByteChannel.write(nioBuffers(i10, i11));
        if (write > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) write;
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf) {
        return getBytes(i10, byteBuf, byteBuf.writableBytes());
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf, int i11) {
        getBytes(i10, byteBuf, byteBuf.writerIndex(), i11);
        byteBuf.writerIndex(byteBuf.writerIndex() + i11);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkDstIndex(i10, i12, i11, byteBuf.capacity());
        if (i12 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i12, component.endOffset - i10);
            component.buf.getBytes(component.idx(i10), byteBuf, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            componentIndex0++;
        }
        return this;
    }

    public CompositeByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        checkIndex(i10, i11);
        if (i11 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (i11 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i11, component.endOffset - i10);
            component.buf.getBytes(component.idx(i10), outputStream, min);
            i10 += min;
            i11 -= min;
            componentIndex0++;
        }
        return this;
    }

    /* JADX INFO: finally extract failed */
    public CompositeByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        if (remaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (remaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int min = Math.min(remaining, component.endOffset - i10);
                byteBuffer.limit(byteBuffer.position() + min);
                component.buf.getBytes(component.idx(i10), byteBuffer);
                i10 += min;
                remaining -= min;
                componentIndex0++;
            } catch (Throwable th2) {
                byteBuffer.limit(limit);
                throw th2;
            }
        }
        byteBuffer.limit(limit);
        return this;
    }

    public CompositeByteBuf getBytes(int i10, byte[] bArr) {
        return getBytes(i10, bArr, 0, bArr.length);
    }

    public CompositeByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkDstIndex(i10, i12, i11, bArr.length);
        if (i12 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i12, component.endOffset - i10);
            component.buf.getBytes(component.idx(i10), bArr, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            componentIndex0++;
        }
        return this;
    }

    public boolean hasArray() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        return this.components[0].buf.hasArray();
    }

    public boolean hasMemoryAddress() {
        ByteBuf byteBuf;
        int i10 = this.componentCount;
        if (i10 == 0) {
            byteBuf = Unpooled.EMPTY_BUFFER;
        } else if (i10 != 1) {
            return false;
        } else {
            byteBuf = this.components[0].buf;
        }
        return byteBuf.hasMemoryAddress();
    }

    public ByteBuf internalComponent(int i10) {
        checkComponentIndex(i10);
        return this.components[i10].slice();
    }

    public ByteBuf internalComponentAtOffset(int i10) {
        return findComponent(i10).slice();
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        int i12 = this.componentCount;
        if (i12 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i12 == 1) {
            return this.components[0].internalNioBuffer(i10, i11);
        }
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public boolean isAccessible() {
        return !this.freed;
    }

    public boolean isDirect() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!this.components[i11].buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    public Iterator<ByteBuf> iterator() {
        ensureAccessible();
        return this.componentCount == 0 ? EMPTY_ITERATOR : new CompositeByteBufIterator();
    }

    public CompositeByteBuf markReaderIndex() {
        super.markReaderIndex();
        return this;
    }

    public CompositeByteBuf markWriterIndex() {
        super.markWriterIndex();
        return this;
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    public long memoryAddress() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (i10 == 1) {
            Component component = this.components[0];
            return component.buf.memoryAddress() + ((long) component.adjustment);
        }
        throw new UnsupportedOperationException();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        int i12 = this.componentCount;
        if (i12 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i12 == 1) {
            Component component = this.components[0];
            ByteBuf byteBuf = component.buf;
            if (byteBuf.nioBufferCount() == 1) {
                return byteBuf.nioBuffer(component.idx(i10), i11);
            }
        }
        ByteBuffer[] nioBuffers = nioBuffers(i10, i11);
        if (nioBuffers.length == 1) {
            return nioBuffers[0];
        }
        ByteBuffer order = ByteBuffer.allocate(i11).order(order());
        for (ByteBuffer put : nioBuffers) {
            order.put(put);
        }
        order.flip();
        return order;
    }

    public int nioBufferCount() {
        int i10 = this.componentCount;
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return this.components[0].buf.nioBufferCount();
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += this.components[i12].buf.nioBufferCount();
        }
        return i11;
    }

    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        checkIndex(i10, i11);
        if (i11 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        RecyclableArrayList newInstance = RecyclableArrayList.newInstance(this.componentCount);
        try {
            int componentIndex0 = toComponentIndex0(i10);
            while (i11 > 0) {
                Component component = this.components[componentIndex0];
                ByteBuf byteBuf = component.buf;
                int min = Math.min(i11, component.endOffset - i10);
                int nioBufferCount = byteBuf.nioBufferCount();
                if (nioBufferCount != 0) {
                    if (nioBufferCount != 1) {
                        Collections.addAll(newInstance, byteBuf.nioBuffers(component.idx(i10), min));
                    } else {
                        newInstance.add(byteBuf.nioBuffer(component.idx(i10), min));
                    }
                    i10 += min;
                    i11 -= min;
                    componentIndex0++;
                } else {
                    throw new UnsupportedOperationException();
                }
            }
            return (ByteBuffer[]) newInstance.toArray(EmptyArrays.EMPTY_BYTE_BUFFERS);
        } finally {
            newInstance.recycle();
        }
    }

    public int numComponents() {
        return this.componentCount;
    }

    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        super.readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i10) {
        super.readBytes(byteBuf, i10);
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i10, int i11) {
        super.readBytes(byteBuf, i10, i11);
        return this;
    }

    public CompositeByteBuf readBytes(OutputStream outputStream, int i10) throws IOException {
        super.readBytes(outputStream, i10);
        return this;
    }

    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        super.readBytes(byteBuffer);
        return this;
    }

    public CompositeByteBuf readBytes(byte[] bArr) {
        super.readBytes(bArr, 0, bArr.length);
        return this;
    }

    public CompositeByteBuf readBytes(byte[] bArr, int i10, int i11) {
        super.readBytes(bArr, i10, i11);
        return this;
    }

    public CompositeByteBuf readerIndex(int i10) {
        super.readerIndex(i10);
        return this;
    }

    public CompositeByteBuf removeComponent(int i10) {
        checkComponentIndex(i10);
        Component component = this.components[i10];
        if (this.lastAccessed == component) {
            this.lastAccessed = null;
        }
        component.free();
        removeComp(i10);
        if (component.length() > 0) {
            updateComponentOffsets(i10);
        }
        return this;
    }

    public CompositeByteBuf removeComponents(int i10, int i11) {
        checkComponentIndex(i10, i11);
        if (i11 == 0) {
            return this;
        }
        int i12 = i11 + i10;
        boolean z10 = false;
        for (int i13 = i10; i13 < i12; i13++) {
            Component component = this.components[i13];
            if (component.length() > 0) {
                z10 = true;
            }
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
            component.free();
        }
        removeCompRange(i10, i12);
        if (z10) {
            updateComponentOffsets(i10);
        }
        return this;
    }

    public CompositeByteBuf resetReaderIndex() {
        super.resetReaderIndex();
        return this;
    }

    public CompositeByteBuf resetWriterIndex() {
        super.resetWriterIndex();
        return this;
    }

    public CompositeByteBuf retain() {
        super.retain();
        return this;
    }

    public CompositeByteBuf retain(int i10) {
        super.retain(i10);
        return this;
    }

    public CompositeByteBuf setBoolean(int i10, boolean z10) {
        return setByte(i10, z10 ? 1 : 0);
    }

    public CompositeByteBuf setByte(int i10, int i11) {
        Component findComponent = findComponent(i10);
        findComponent.buf.setByte(findComponent.idx(i10), i11);
        return this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0039 A[EDGE_INSN: B:16:0x0039->B:15:0x0039 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int setBytes(int r6, java.io.InputStream r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto L_0x000c
            byte[] r6 = io.netty.util.internal.EmptyArrays.EMPTY_BYTES
            int r6 = r7.read(r6)
            return r6
        L_0x000c:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L_0x0011:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L_0x0021
        L_0x001e:
            int r0 = r0 + 1
            goto L_0x0037
        L_0x0021:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes((int) r2, (java.io.InputStream) r7, (int) r3)
            if (r2 >= 0) goto L_0x0031
            if (r1 != 0) goto L_0x0039
            r6 = -1
            return r6
        L_0x0031:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L_0x0037
            goto L_0x001e
        L_0x0037:
            if (r8 > 0) goto L_0x0011
        L_0x0039:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.io.InputStream, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0041 A[EDGE_INSN: B:19:0x0041->B:16:0x0041 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int setBytes(int r11, java.nio.channels.FileChannel r12, long r13, int r15) throws java.io.IOException {
        /*
            r10 = this;
            r10.checkIndex(r11, r15)
            if (r15 != 0) goto L_0x000c
            java.nio.ByteBuffer r11 = EMPTY_NIO_BUFFER
            int r11 = r12.read(r11, r13)
            return r11
        L_0x000c:
            int r0 = r10.toComponentIndex0(r11)
            r1 = 0
        L_0x0011:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r10.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r11
            int r3 = java.lang.Math.min(r15, r3)
            if (r3 != 0) goto L_0x0021
        L_0x001e:
            int r0 = r0 + 1
            goto L_0x003f
        L_0x0021:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r5 = r2.idx(r11)
            long r6 = (long) r1
            long r7 = r13 + r6
            r6 = r12
            r9 = r3
            int r2 = r4.setBytes((int) r5, (java.nio.channels.FileChannel) r6, (long) r7, (int) r9)
            if (r2 != 0) goto L_0x0033
            goto L_0x0041
        L_0x0033:
            if (r2 >= 0) goto L_0x0039
            if (r1 != 0) goto L_0x0041
            r11 = -1
            return r11
        L_0x0039:
            int r11 = r11 + r2
            int r15 = r15 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L_0x003f
            goto L_0x001e
        L_0x003f:
            if (r15 > 0) goto L_0x0011
        L_0x0041:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.FileChannel, long, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c A[EDGE_INSN: B:17:0x003c->B:16:0x003c ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int setBytes(int r6, java.nio.channels.ScatteringByteChannel r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto L_0x000c
            java.nio.ByteBuffer r6 = EMPTY_NIO_BUFFER
            int r6 = r7.read(r6)
            return r6
        L_0x000c:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L_0x0011:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L_0x0021
        L_0x001e:
            int r0 = r0 + 1
            goto L_0x003a
        L_0x0021:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes((int) r2, (java.nio.channels.ScatteringByteChannel) r7, (int) r3)
            if (r2 != 0) goto L_0x002e
            goto L_0x003c
        L_0x002e:
            if (r2 >= 0) goto L_0x0034
            if (r1 != 0) goto L_0x003c
            r6 = -1
            return r6
        L_0x0034:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
            if (r2 != r3) goto L_0x003a
            goto L_0x001e
        L_0x003a:
            if (r8 > 0) goto L_0x0011
        L_0x003c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.ScatteringByteChannel, int):int");
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf) {
        super.setBytes(i10, byteBuf, byteBuf.readableBytes());
        return this;
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf, int i11) {
        super.setBytes(i10, byteBuf, i11);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, byteBuf.capacity());
        if (i12 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i12, component.endOffset - i10);
            component.buf.setBytes(component.idx(i10), byteBuf, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            componentIndex0++;
        }
        return this;
    }

    /* JADX INFO: finally extract failed */
    public CompositeByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        if (remaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (remaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int min = Math.min(remaining, component.endOffset - i10);
                byteBuffer.limit(byteBuffer.position() + min);
                component.buf.setBytes(component.idx(i10), byteBuffer);
                i10 += min;
                remaining -= min;
                componentIndex0++;
            } catch (Throwable th2) {
                byteBuffer.limit(limit);
                throw th2;
            }
        }
        byteBuffer.limit(limit);
        return this;
    }

    public CompositeByteBuf setBytes(int i10, byte[] bArr) {
        return setBytes(i10, bArr, 0, bArr.length);
    }

    public CompositeByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        checkSrcIndex(i10, i12, i11, bArr.length);
        if (i12 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i10);
        while (i12 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i12, component.endOffset - i10);
            component.buf.setBytes(component.idx(i10), bArr, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            componentIndex0++;
        }
        return this;
    }

    public CompositeByteBuf setChar(int i10, int i11) {
        return setShort(i10, i11);
    }

    public CompositeByteBuf setDouble(int i10, double d10) {
        return setLong(i10, Double.doubleToRawLongBits(d10));
    }

    public CompositeByteBuf setFloat(int i10, float f10) {
        return setInt(i10, Float.floatToRawIntBits(f10));
    }

    public CompositeByteBuf setIndex(int i10, int i11) {
        super.setIndex(i10, i11);
        return this;
    }

    public CompositeByteBuf setInt(int i10, int i11) {
        checkIndex(i10, 4);
        _setInt(i10, i11);
        return this;
    }

    public CompositeByteBuf setLong(int i10, long j10) {
        checkIndex(i10, 8);
        _setLong(i10, j10);
        return this;
    }

    public CompositeByteBuf setMedium(int i10, int i11) {
        checkIndex(i10, 3);
        _setMedium(i10, i11);
        return this;
    }

    public CompositeByteBuf setShort(int i10, int i11) {
        checkIndex(i10, 2);
        _setShort(i10, i11);
        return this;
    }

    public CompositeByteBuf setZero(int i10, int i11) {
        super.setZero(i10, i11);
        return this;
    }

    public CompositeByteBuf skipBytes(int i10) {
        super.skipBytes(i10);
        return this;
    }

    public int toByteIndex(int i10) {
        checkComponentIndex(i10);
        return this.components[i10].offset;
    }

    public int toComponentIndex(int i10) {
        checkIndex(i10);
        return toComponentIndex0(i10);
    }

    public String toString() {
        String abstractByteBuf = super.toString();
        String substring = abstractByteBuf.substring(0, abstractByteBuf.length() - 1);
        return substring + ", components=" + this.componentCount + ')';
    }

    public CompositeByteBuf touch() {
        return this;
    }

    public CompositeByteBuf touch(Object obj) {
        return this;
    }

    public ByteBuf unwrap() {
        return null;
    }

    public CompositeByteBuf writeBoolean(boolean z10) {
        writeByte(z10 ? 1 : 0);
        return this;
    }

    public CompositeByteBuf writeByte(int i10) {
        ensureWritable0(1);
        int i11 = this.writerIndex;
        this.writerIndex = i11 + 1;
        _setByte(i11, i10);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        super.writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i10) {
        super.writeBytes(byteBuf, i10);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i10, int i11) {
        super.writeBytes(byteBuf, i10, i11);
        return this;
    }

    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        super.writeBytes(byteBuffer);
        return this;
    }

    public CompositeByteBuf writeBytes(byte[] bArr) {
        super.writeBytes(bArr, 0, bArr.length);
        return this;
    }

    public CompositeByteBuf writeBytes(byte[] bArr, int i10, int i11) {
        super.writeBytes(bArr, i10, i11);
        return this;
    }

    public CompositeByteBuf writeChar(int i10) {
        super.writeShort(i10);
        return this;
    }

    public CompositeByteBuf writeDouble(double d10) {
        super.writeLong(Double.doubleToRawLongBits(d10));
        return this;
    }

    public CompositeByteBuf writeFloat(float f10) {
        super.writeInt(Float.floatToRawIntBits(f10));
        return this;
    }

    public CompositeByteBuf writeInt(int i10) {
        super.writeInt(i10);
        return this;
    }

    public CompositeByteBuf writeLong(long j10) {
        super.writeLong(j10);
        return this;
    }

    public CompositeByteBuf writeMedium(int i10) {
        super.writeMedium(i10);
        return this;
    }

    public CompositeByteBuf writeShort(int i10) {
        super.writeShort(i10);
        return this;
    }

    public CompositeByteBuf writeZero(int i10) {
        super.writeZero(i10);
        return this;
    }

    public CompositeByteBuf writerIndex(int i10) {
        super.writerIndex(i10);
        return this;
    }
}
