package io.netty.buffer;

import io.netty.util.internal.ReferenceCountUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class AbstractReferenceCountedByteBuf extends AbstractByteBuf {
    /* access modifiers changed from: private */
    public static final AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> AIF_UPDATER;
    /* access modifiers changed from: private */
    public static final long REFCNT_FIELD_OFFSET;
    private static final ReferenceCountUpdater<AbstractReferenceCountedByteBuf> updater = new ReferenceCountUpdater<AbstractReferenceCountedByteBuf>() {
        /* access modifiers changed from: protected */
        public long unsafeOffset() {
            return AbstractReferenceCountedByteBuf.REFCNT_FIELD_OFFSET;
        }

        /* access modifiers changed from: protected */
        public AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> updater() {
            return AbstractReferenceCountedByteBuf.AIF_UPDATER;
        }
    };
    private volatile int refCnt;

    static {
        Class<AbstractReferenceCountedByteBuf> cls = AbstractReferenceCountedByteBuf.class;
        REFCNT_FIELD_OFFSET = ReferenceCountUpdater.getUnsafeOffset(cls, "refCnt");
        AIF_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "refCnt");
    }

    protected AbstractReferenceCountedByteBuf(int i10) {
        super(i10);
        updater.setInitialValue(this);
    }

    private boolean handleRelease(boolean z10) {
        if (z10) {
            deallocate();
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    public abstract void deallocate();

    /* access modifiers changed from: package-private */
    public boolean isAccessible() {
        return updater.isLiveNonVolatile(this);
    }

    public int refCnt() {
        return updater.refCnt(this);
    }

    public boolean release() {
        return handleRelease(updater.release(this));
    }

    public boolean release(int i10) {
        return handleRelease(updater.release(this, i10));
    }

    /* access modifiers changed from: protected */
    public final void resetRefCnt() {
        updater.resetRefCnt(this);
    }

    public ByteBuf retain() {
        return updater.retain(this);
    }

    public ByteBuf retain(int i10) {
        return updater.retain(this, i10);
    }

    /* access modifiers changed from: protected */
    public final void setRefCnt(int i10) {
        updater.setRefCnt(this, i10);
    }

    public ByteBuf touch() {
        return this;
    }

    public ByteBuf touch(Object obj) {
        return this;
    }
}
