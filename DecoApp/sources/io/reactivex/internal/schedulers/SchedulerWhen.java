package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public class SchedulerWhen extends h0 implements io.reactivex.disposables.b {

    /* renamed from: d  reason: collision with root package name */
    static final io.reactivex.disposables.b f90186d = new d();

    /* renamed from: e  reason: collision with root package name */
    static final io.reactivex.disposables.b f90187e = io.reactivex.disposables.c.a();

    /* renamed from: a  reason: collision with root package name */
    private final h0 f90188a;

    /* renamed from: b  reason: collision with root package name */
    private final io.reactivex.processors.a<j<io.reactivex.a>> f90189b;

    /* renamed from: c  reason: collision with root package name */
    private io.reactivex.disposables.b f90190c;

    static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        DelayedAction(Runnable runnable, long j10, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j10;
            this.unit = timeUnit;
        }

        /* access modifiers changed from: protected */
        public io.reactivex.disposables.b b(h0.c cVar, io.reactivex.d dVar) {
            return cVar.schedule(new b(this.action, dVar), this.delayTime, this.unit);
        }
    }

    static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }

        /* access modifiers changed from: protected */
        public io.reactivex.disposables.b b(h0.c cVar, io.reactivex.d dVar) {
            return cVar.schedule(new b(this.action, dVar));
        }
    }

    static abstract class ScheduledAction extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b {
        ScheduledAction() {
            super(SchedulerWhen.f90186d);
        }

        /* access modifiers changed from: package-private */
        public void a(h0.c cVar, io.reactivex.d dVar) {
            io.reactivex.disposables.b bVar;
            io.reactivex.disposables.b bVar2 = (io.reactivex.disposables.b) get();
            if (bVar2 != SchedulerWhen.f90187e && bVar2 == (bVar = SchedulerWhen.f90186d)) {
                io.reactivex.disposables.b b10 = b(cVar, dVar);
                if (!compareAndSet(bVar, b10)) {
                    b10.dispose();
                }
            }
        }

        /* access modifiers changed from: protected */
        public abstract io.reactivex.disposables.b b(h0.c cVar, io.reactivex.d dVar);

        public void dispose() {
            io.reactivex.disposables.b bVar;
            io.reactivex.disposables.b bVar2 = SchedulerWhen.f90187e;
            do {
                bVar = (io.reactivex.disposables.b) get();
                if (bVar == SchedulerWhen.f90187e) {
                    return;
                }
            } while (!compareAndSet(bVar, bVar2));
            if (bVar != SchedulerWhen.f90186d) {
                bVar.dispose();
            }
        }

        public boolean isDisposed() {
            return ((io.reactivex.disposables.b) get()).isDisposed();
        }
    }

    static final class a implements o<ScheduledAction, io.reactivex.a> {

        /* renamed from: a  reason: collision with root package name */
        final h0.c f90191a;

        /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$a$a  reason: collision with other inner class name */
        final class C0561a extends io.reactivex.a {

            /* renamed from: a  reason: collision with root package name */
            final ScheduledAction f90192a;

            C0561a(ScheduledAction scheduledAction) {
                this.f90192a = scheduledAction;
            }

            /* access modifiers changed from: protected */
            public void M0(io.reactivex.d dVar) {
                dVar.onSubscribe(this.f90192a);
                this.f90192a.a(a.this.f90191a, dVar);
            }
        }

        a(h0.c cVar) {
            this.f90191a = cVar;
        }

        /* renamed from: a */
        public io.reactivex.a apply(ScheduledAction scheduledAction) {
            return new C0561a(scheduledAction);
        }
    }

    static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final io.reactivex.d f90194a;

        /* renamed from: b  reason: collision with root package name */
        final Runnable f90195b;

        b(Runnable runnable, io.reactivex.d dVar) {
            this.f90195b = runnable;
            this.f90194a = dVar;
        }

        public void run() {
            try {
                this.f90195b.run();
            } finally {
                this.f90194a.onComplete();
            }
        }
    }

    static final class c extends h0.c {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicBoolean f90196a = new AtomicBoolean();

        /* renamed from: b  reason: collision with root package name */
        private final io.reactivex.processors.a<ScheduledAction> f90197b;

        /* renamed from: c  reason: collision with root package name */
        private final h0.c f90198c;

        c(io.reactivex.processors.a<ScheduledAction> aVar, h0.c cVar) {
            this.f90197b = aVar;
            this.f90198c = cVar;
        }

        public void dispose() {
            if (this.f90196a.compareAndSet(false, true)) {
                this.f90197b.onComplete();
                this.f90198c.dispose();
            }
        }

        public boolean isDisposed() {
            return this.f90196a.get();
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.f90197b.onNext(immediateAction);
            return immediateAction;
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j10, timeUnit);
            this.f90197b.onNext(delayedAction);
            return delayedAction;
        }
    }

    static final class d implements io.reactivex.disposables.b {
        d() {
        }

        public void dispose() {
        }

        public boolean isDisposed() {
            return false;
        }
    }

    public SchedulerWhen(o<j<j<io.reactivex.a>>, io.reactivex.a> oVar, h0 h0Var) {
        this.f90188a = h0Var;
        io.reactivex.processors.a<j<io.reactivex.a>> R8 = UnicastProcessor.T8().R8();
        this.f90189b = R8;
        try {
            this.f90190c = oVar.apply(R8).J0();
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    @NonNull
    public h0.c createWorker() {
        h0.c createWorker = this.f90188a.createWorker();
        io.reactivex.processors.a R8 = UnicastProcessor.T8().R8();
        j L3 = R8.L3(new a(createWorker));
        c cVar = new c(R8, createWorker);
        this.f90189b.onNext(L3);
        return cVar;
    }

    public void dispose() {
        this.f90190c.dispose();
    }

    public boolean isDisposed() {
        return this.f90190c.isDisposed();
    }
}
