package kotlinx.coroutines.sync;

import androidx.concurrent.futures.a;
import gm.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00118VX\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlin/d1;", "acquireSlowPath", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/CancellableContinuation;", "cont", "", "addAcquireToQueue", "(Lkotlinx/coroutines/CancellableContinuation;)Z", "tryResumeNextFromQueue", "()Z", "tryResumeAcquire", "tryAcquire", "acquire", "release", "()V", "", "permits", "I", "Lkotlin/Function1;", "", "onCancellationRelease", "Lgm/l;", "getAvailablePermits", "()I", "availablePermits", "acquiredPermits", "<init>", "(II)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class SemaphoreImpl implements Semaphore {
    static final /* synthetic */ AtomicIntegerFieldUpdater _availablePermits$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater deqIdx$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater enqIdx$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater head$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater tail$FU;
    @NotNull
    volatile /* synthetic */ int _availablePermits;
    @NotNull
    private volatile /* synthetic */ long deqIdx = 0;
    @NotNull
    private volatile /* synthetic */ long enqIdx = 0;
    @NotNull
    private volatile /* synthetic */ Object head;
    /* access modifiers changed from: private */
    @NotNull
    public final l<Throwable, d1> onCancellationRelease;
    private final int permits;
    @NotNull
    private volatile /* synthetic */ Object tail;

    static {
        Class<SemaphoreImpl> cls = SemaphoreImpl.class;
        Class<Object> cls2 = Object.class;
        head$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "head");
        deqIdx$FU = AtomicLongFieldUpdater.newUpdater(cls, "deqIdx");
        tail$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "tail");
        enqIdx$FU = AtomicLongFieldUpdater.newUpdater(cls, "enqIdx");
        _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_availablePermits");
    }

    public SemaphoreImpl(int i10, int i11) {
        this.permits = i10;
        boolean z10 = true;
        if (i10 > 0) {
            if ((i11 < 0 || i11 > i10) ? false : z10) {
                SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0, (SemaphoreSegment) null, 2);
                this.head = semaphoreSegment;
                this.tail = semaphoreSegment;
                this._availablePermits = i10 - i11;
                this.onCancellationRelease = new SemaphoreImpl$onCancellationRelease$1(this);
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
    }

    /* access modifiers changed from: private */
    public final Object acquireSlowPath(c<? super d1> cVar) {
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        while (true) {
            if (!addAcquireToQueue(orCreateCancellableContinuation)) {
                if (_availablePermits$FU.getAndDecrement(this) > 0) {
                    orCreateCancellableContinuation.resume(d1.f92397a, this.onCancellationRelease);
                    break;
                }
            } else {
                break;
            }
        }
        Object result = orCreateCancellableContinuation.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result == b.h() ? result : d1.f92397a;
    }

    /* access modifiers changed from: private */
    public final boolean addAcquireToQueue(CancellableContinuation<? super d1> cancellableContinuation) {
        Segment segment;
        Object r52;
        boolean z10;
        Segment segment2;
        Segment segment3 = (SemaphoreSegment) this.tail;
        long andIncrement = enqIdx$FU.getAndIncrement(this);
        long access$getSEGMENT_SIZE$p = andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE);
        do {
            Segment segment4 = segment3;
            while (true) {
                if (segment4.getId() >= access$getSEGMENT_SIZE$p && !segment4.getRemoved()) {
                    segment = segment4;
                    break;
                }
                Object access$getNextOrClosed = segment4.getNextOrClosed();
                if (access$getNextOrClosed == ConcurrentLinkedListKt.CLOSED) {
                    segment = ConcurrentLinkedListKt.CLOSED;
                    break;
                }
                Segment segment5 = (Segment) ((ConcurrentLinkedListNode) access$getNextOrClosed);
                if (segment5 == null) {
                    segment5 = SemaphoreKt.createSegment(segment4.getId() + 1, (SemaphoreSegment) segment4);
                    if (!segment4.trySetNext(segment5)) {
                        segment2 = segment4;
                        segment4 = segment2;
                    } else if (segment4.getRemoved()) {
                        segment4.remove();
                    }
                }
                segment2 = segment5;
                segment4 = segment2;
            }
            r52 = SegmentOrClosed.m81constructorimpl(segment);
            if (SegmentOrClosed.m86isClosedimpl(r52)) {
                break;
            }
            Segment r62 = SegmentOrClosed.m84getSegmentimpl(r52);
            while (true) {
                Segment segment6 = (Segment) this.tail;
                if (segment6.getId() >= r62.getId()) {
                    break;
                } else if (!r62.tryIncPointers$kotlinx_coroutines_core()) {
                    z10 = false;
                    continue;
                    break;
                } else if (a.a(tail$FU, this, segment6, r62)) {
                    if (segment6.decPointers$kotlinx_coroutines_core()) {
                        segment6.remove();
                    }
                } else if (r62.decPointers$kotlinx_coroutines_core()) {
                    r62.remove();
                }
            }
            z10 = true;
            continue;
        } while (!z10);
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) SegmentOrClosed.m84getSegmentimpl(r52);
        int access$getSEGMENT_SIZE$p2 = (int) (andIncrement % ((long) SemaphoreKt.SEGMENT_SIZE));
        if (kotlinx.coroutines.debug.internal.a.a(semaphoreSegment.acquirers, access$getSEGMENT_SIZE$p2, (Object) null, cancellableContinuation)) {
            cancellableContinuation.invokeOnCancellation(new CancelSemaphoreAcquisitionHandler(semaphoreSegment, access$getSEGMENT_SIZE$p2));
            return true;
        }
        if (!kotlinx.coroutines.debug.internal.a.a(semaphoreSegment.acquirers, access$getSEGMENT_SIZE$p2, SemaphoreKt.PERMIT, SemaphoreKt.TAKEN)) {
            return false;
        }
        cancellableContinuation.resume(d1.f92397a, this.onCancellationRelease);
        return true;
    }

    private final boolean tryResumeAcquire(CancellableContinuation<? super d1> cancellableContinuation) {
        Object tryResume = cancellableContinuation.tryResume(d1.f92397a, (Object) null, this.onCancellationRelease);
        if (tryResume == null) {
            return false;
        }
        cancellableContinuation.completeResume(tryResume);
        return true;
    }

    private final boolean tryResumeNextFromQueue() {
        Segment segment;
        Object r52;
        int i10;
        boolean z10;
        Segment segment2;
        Segment segment3 = (SemaphoreSegment) this.head;
        long andIncrement = deqIdx$FU.getAndIncrement(this);
        long access$getSEGMENT_SIZE$p = andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE);
        do {
            Segment segment4 = segment3;
            while (true) {
                if (segment4.getId() >= access$getSEGMENT_SIZE$p && !segment4.getRemoved()) {
                    segment = segment4;
                    break;
                }
                Object access$getNextOrClosed = segment4.getNextOrClosed();
                if (access$getNextOrClosed == ConcurrentLinkedListKt.CLOSED) {
                    segment = ConcurrentLinkedListKt.CLOSED;
                    break;
                }
                Segment segment5 = (Segment) ((ConcurrentLinkedListNode) access$getNextOrClosed);
                if (segment5 == null) {
                    segment5 = SemaphoreKt.createSegment(segment4.getId() + 1, (SemaphoreSegment) segment4);
                    if (!segment4.trySetNext(segment5)) {
                        segment2 = segment4;
                        segment4 = segment2;
                    } else if (segment4.getRemoved()) {
                        segment4.remove();
                    }
                }
                segment2 = segment5;
                segment4 = segment2;
            }
            r52 = SegmentOrClosed.m81constructorimpl(segment);
            if (SegmentOrClosed.m86isClosedimpl(r52)) {
                break;
            }
            Segment r62 = SegmentOrClosed.m84getSegmentimpl(r52);
            while (true) {
                Segment segment6 = (Segment) this.head;
                if (segment6.getId() >= r62.getId()) {
                    break;
                } else if (!r62.tryIncPointers$kotlinx_coroutines_core()) {
                    z10 = false;
                    continue;
                    break;
                } else if (a.a(head$FU, this, segment6, r62)) {
                    if (segment6.decPointers$kotlinx_coroutines_core()) {
                        segment6.remove();
                    }
                } else if (r62.decPointers$kotlinx_coroutines_core()) {
                    r62.remove();
                }
            }
            z10 = true;
            continue;
        } while (!z10);
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) SegmentOrClosed.m84getSegmentimpl(r52);
        semaphoreSegment.cleanPrev();
        if (semaphoreSegment.getId() > access$getSEGMENT_SIZE$p) {
            return false;
        }
        int access$getSEGMENT_SIZE$p2 = (int) (andIncrement % ((long) SemaphoreKt.SEGMENT_SIZE));
        Object andSet = semaphoreSegment.acquirers.getAndSet(access$getSEGMENT_SIZE$p2, SemaphoreKt.PERMIT);
        if (andSet == null) {
            int access$getMAX_SPIN_CYCLES$p = SemaphoreKt.MAX_SPIN_CYCLES;
            for (i10 = 0; i10 < access$getMAX_SPIN_CYCLES$p; i10++) {
                if (semaphoreSegment.acquirers.get(access$getSEGMENT_SIZE$p2) == SemaphoreKt.TAKEN) {
                    return true;
                }
            }
            return !kotlinx.coroutines.debug.internal.a.a(semaphoreSegment.acquirers, access$getSEGMENT_SIZE$p2, SemaphoreKt.PERMIT, SemaphoreKt.BROKEN);
        } else if (andSet == SemaphoreKt.CANCELLED) {
            return false;
        } else {
            return tryResumeAcquire((CancellableContinuation) andSet);
        }
    }

    @Nullable
    public Object acquire(@NotNull c<? super d1> cVar) {
        if (_availablePermits$FU.getAndDecrement(this) > 0) {
            return d1.f92397a;
        }
        Object acquireSlowPath = acquireSlowPath(cVar);
        return acquireSlowPath == b.h() ? acquireSlowPath : d1.f92397a;
    }

    public int getAvailablePermits() {
        return Math.max(this._availablePermits, 0);
    }

    public void release() {
        while (true) {
            int i10 = this._availablePermits;
            if (i10 < this.permits) {
                if (_availablePermits$FU.compareAndSet(this, i10, i10 + 1) && (i10 >= 0 || tryResumeNextFromQueue())) {
                    return;
                }
            } else {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
        }
    }

    public boolean tryAcquire() {
        int i10;
        do {
            i10 = this._availablePermits;
            if (i10 <= 0) {
                return false;
            }
        } while (!_availablePermits$FU.compareAndSet(this, i10, i10 - 1));
        return true;
    }
}
