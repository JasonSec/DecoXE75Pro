package io.netty.util;

import io.netty.util.internal.ReferenceCountUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class AbstractReferenceCounted implements ReferenceCounted {
    /* access modifiers changed from: private */
    public static final AtomicIntegerFieldUpdater<AbstractReferenceCounted> AIF_UPDATER;
    /* access modifiers changed from: private */
    public static final long REFCNT_FIELD_OFFSET;
    private static final ReferenceCountUpdater<AbstractReferenceCounted> updater = new ReferenceCountUpdater<AbstractReferenceCounted>() {
        /* access modifiers changed from: protected */
        public long unsafeOffset() {
            return AbstractReferenceCounted.REFCNT_FIELD_OFFSET;
        }

        /* access modifiers changed from: protected */
        public AtomicIntegerFieldUpdater<AbstractReferenceCounted> updater() {
            return AbstractReferenceCounted.AIF_UPDATER;
        }
    };
    private volatile int refCnt = updater.initialValue();

    static {
        Class<AbstractReferenceCounted> cls = AbstractReferenceCounted.class;
        REFCNT_FIELD_OFFSET = ReferenceCountUpdater.getUnsafeOffset(cls, "refCnt");
        AIF_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "refCnt");
    }

    private boolean handleRelease(boolean z10) {
        if (z10) {
            deallocate();
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    public abstract void deallocate();

    public int refCnt() {
        return updater.refCnt(this);
    }

    public boolean release() {
        return handleRelease(updater.release(this));
    }

    public boolean release(int i10) {
        return handleRelease(updater.release(this, i10));
    }

    public ReferenceCounted retain() {
        return updater.retain(this);
    }

    public ReferenceCounted retain(int i10) {
        return updater.retain(this, i10);
    }

    /* access modifiers changed from: protected */
    public final void setRefCnt(int i10) {
        updater.setRefCnt(this, i10);
    }

    public ReferenceCounted touch() {
        return touch((Object) null);
    }
}
