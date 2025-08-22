package io.netty.buffer;

import io.netty.util.Recycler;
import io.netty.util.internal.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

abstract class AbstractPooledDerivedByteBuf extends AbstractReferenceCountedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBuf parent;
    private final Recycler.EnhancedHandle<AbstractPooledDerivedByteBuf> recyclerHandle;
    private AbstractByteBuf rootParent;

    private static final class PooledNonRetainedDuplicateByteBuf extends UnpooledDuplicatedByteBuf {
        private final ByteBuf referenceCountDelegate;

        PooledNonRetainedDuplicateByteBuf(ByteBuf byteBuf, AbstractByteBuf abstractByteBuf) {
            super(abstractByteBuf);
            this.referenceCountDelegate = byteBuf;
        }

        public ByteBuf duplicate() {
            ensureAccessible();
            return new PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, this);
        }

        /* access modifiers changed from: package-private */
        public boolean isAccessible0() {
            return this.referenceCountDelegate.isAccessible();
        }

        /* access modifiers changed from: package-private */
        public int refCnt0() {
            return this.referenceCountDelegate.refCnt();
        }

        /* access modifiers changed from: package-private */
        public boolean release0() {
            return this.referenceCountDelegate.release();
        }

        /* access modifiers changed from: package-private */
        public boolean release0(int i10) {
            return this.referenceCountDelegate.release(i10);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0() {
            this.referenceCountDelegate.retain();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0(int i10) {
            this.referenceCountDelegate.retain(i10);
            return this;
        }

        public ByteBuf retainedDuplicate() {
            return PooledDuplicatedByteBuf.newInstance(unwrap(), this, readerIndex(), writerIndex());
        }

        public ByteBuf retainedSlice() {
            return retainedSlice(readerIndex(), capacity());
        }

        public ByteBuf retainedSlice(int i10, int i11) {
            return PooledSlicedByteBuf.newInstance(unwrap(), this, i10, i11);
        }

        public ByteBuf slice(int i10, int i11) {
            checkIndex(i10, i11);
            return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), i10, i11);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0() {
            this.referenceCountDelegate.touch();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0(Object obj) {
            this.referenceCountDelegate.touch(obj);
            return this;
        }
    }

    private static final class PooledNonRetainedSlicedByteBuf extends UnpooledSlicedByteBuf {
        private final ByteBuf referenceCountDelegate;

        PooledNonRetainedSlicedByteBuf(ByteBuf byteBuf, AbstractByteBuf abstractByteBuf, int i10, int i11) {
            super(abstractByteBuf, i10, i11);
            this.referenceCountDelegate = byteBuf;
        }

        public ByteBuf duplicate() {
            ensureAccessible();
            return new PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, unwrap()).setIndex(idx(readerIndex()), idx(writerIndex()));
        }

        /* access modifiers changed from: package-private */
        public boolean isAccessible0() {
            return this.referenceCountDelegate.isAccessible();
        }

        /* access modifiers changed from: package-private */
        public int refCnt0() {
            return this.referenceCountDelegate.refCnt();
        }

        /* access modifiers changed from: package-private */
        public boolean release0() {
            return this.referenceCountDelegate.release();
        }

        /* access modifiers changed from: package-private */
        public boolean release0(int i10) {
            return this.referenceCountDelegate.release(i10);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0() {
            this.referenceCountDelegate.retain();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0(int i10) {
            this.referenceCountDelegate.retain(i10);
            return this;
        }

        public ByteBuf retainedDuplicate() {
            return PooledDuplicatedByteBuf.newInstance(unwrap(), this, idx(readerIndex()), idx(writerIndex()));
        }

        public ByteBuf retainedSlice() {
            return retainedSlice(0, capacity());
        }

        public ByteBuf retainedSlice(int i10, int i11) {
            return PooledSlicedByteBuf.newInstance(unwrap(), this, idx(i10), i11);
        }

        public ByteBuf slice(int i10, int i11) {
            checkIndex(i10, i11);
            return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), idx(i10), i11);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0() {
            this.referenceCountDelegate.touch();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0(Object obj) {
            this.referenceCountDelegate.touch(obj);
            return this;
        }
    }

    AbstractPooledDerivedByteBuf(ObjectPool.Handle<? extends AbstractPooledDerivedByteBuf> handle) {
        super(0);
        this.recyclerHandle = (Recycler.EnhancedHandle) handle;
    }

    public final ByteBufAllocator alloc() {
        return unwrap().alloc();
    }

    public byte[] array() {
        return unwrap().array();
    }

    /* access modifiers changed from: protected */
    public final void deallocate() {
        ByteBuf byteBuf = this.parent;
        this.recyclerHandle.unguardedRecycle(this);
        byteBuf.release();
    }

    /* access modifiers changed from: package-private */
    public final ByteBuf duplicate0() {
        ensureAccessible();
        return new PooledNonRetainedDuplicateByteBuf(this, unwrap());
    }

    public boolean hasArray() {
        return unwrap().hasArray();
    }

    public boolean hasMemoryAddress() {
        return unwrap().hasMemoryAddress();
    }

    /* access modifiers changed from: package-private */
    public final <U extends AbstractPooledDerivedByteBuf> U init(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i10, int i11, int i12) {
        byteBuf.retain();
        this.parent = byteBuf;
        this.rootParent = abstractByteBuf;
        try {
            maxCapacity(i12);
            setIndex0(i10, i11);
            resetRefCnt();
            return this;
        } catch (Throwable th2) {
            this.rootParent = null;
            this.parent = null;
            byteBuf.release();
            throw th2;
        }
    }

    public final ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    public final boolean isDirect() {
        return unwrap().isDirect();
    }

    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    public final int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Deprecated
    public final ByteOrder order() {
        return unwrap().order();
    }

    /* access modifiers changed from: package-private */
    public final void parent(ByteBuf byteBuf) {
        this.parent = byteBuf;
    }

    public final ByteBuf retainedSlice() {
        int readerIndex = readerIndex();
        return retainedSlice(readerIndex, writerIndex() - readerIndex);
    }

    public ByteBuf slice(int i10, int i11) {
        ensureAccessible();
        return new PooledNonRetainedSlicedByteBuf(this, unwrap(), i10, i11);
    }

    public final AbstractByteBuf unwrap() {
        return this.rootParent;
    }
}
