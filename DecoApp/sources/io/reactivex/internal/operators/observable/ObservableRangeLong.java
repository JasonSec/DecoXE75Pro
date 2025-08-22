package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.z;

public final class ObservableRangeLong extends z<Long> {

    /* renamed from: a  reason: collision with root package name */
    private final long f89343a;

    /* renamed from: b  reason: collision with root package name */
    private final long f89344b;

    static final class RangeDisposable extends BasicIntQueueDisposable<Long> {
        private static final long serialVersionUID = 396518478098735504L;
        final g0<? super Long> downstream;
        final long end;
        boolean fused;
        long index;

        RangeDisposable(g0<? super Long> g0Var, long j10, long j11) {
            this.downstream = g0Var;
            this.index = j10;
            this.end = j11;
        }

        @Nullable
        /* renamed from: a */
        public Long poll() throws Exception {
            long j10 = this.index;
            if (j10 != this.end) {
                this.index = 1 + j10;
                return Long.valueOf(j10);
            }
            lazySet(1);
            return null;
        }

        public void clear() {
            this.index = this.end;
            lazySet(1);
        }

        public void dispose() {
            set(1);
        }

        public boolean isDisposed() {
            return get() != 0;
        }

        public boolean isEmpty() {
            return this.index == this.end;
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.fused = true;
            return 1;
        }

        /* access modifiers changed from: package-private */
        public void run() {
            if (!this.fused) {
                g0<? super Long> g0Var = this.downstream;
                long j10 = this.end;
                for (long j11 = this.index; j11 != j10 && get() == 0; j11++) {
                    g0Var.onNext(Long.valueOf(j11));
                }
                if (get() == 0) {
                    lazySet(1);
                    g0Var.onComplete();
                }
            }
        }
    }

    public ObservableRangeLong(long j10, long j11) {
        this.f89343a = j10;
        this.f89344b = j11;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super Long> g0Var) {
        long j10 = this.f89343a;
        RangeDisposable rangeDisposable = new RangeDisposable(g0Var, j10, j10 + this.f89344b);
        g0Var.onSubscribe(rangeDisposable);
        rangeDisposable.run();
    }
}
