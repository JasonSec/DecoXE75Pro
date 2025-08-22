package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.schedulers.b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ExecutorScheduler extends h0 {

    /* renamed from: c  reason: collision with root package name */
    static final h0 f90167c = b.g();

    /* renamed from: a  reason: collision with root package name */
    final boolean f90168a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Executor f90169b;

    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, io.reactivex.disposables.b, io.reactivex.schedulers.a {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable direct = new SequentialDisposable();
        final SequentialDisposable timed = new SequentialDisposable();

        DelayedRunnable(Runnable runnable) {
            super(runnable);
        }

        public void dispose() {
            if (getAndSet((Object) null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public Runnable getWrappedRunnable() {
            Runnable runnable = (Runnable) get();
            return runnable != null ? runnable : Functions.f87960b;
        }

        public boolean isDisposed() {
            return get() == null;
        }

        public void run() {
            Runnable runnable = (Runnable) get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet((Object) null);
                    SequentialDisposable sequentialDisposable = this.timed;
                    DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                    sequentialDisposable.lazySet(disposableHelper);
                    this.direct.lazySet(disposableHelper);
                } catch (Throwable th2) {
                    lazySet((Object) null);
                    this.timed.lazySet(DisposableHelper.DISPOSED);
                    this.direct.lazySet(DisposableHelper.DISPOSED);
                    throw th2;
                }
            }
        }
    }

    public static final class ExecutorWorker extends h0.c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final boolean f90170a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f90171b;

        /* renamed from: c  reason: collision with root package name */
        final MpscLinkedQueue<Runnable> f90172c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f90173d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicInteger f90174e = new AtomicInteger();

        /* renamed from: f  reason: collision with root package name */
        final io.reactivex.disposables.a f90175f = new io.reactivex.disposables.a();

        static final class BooleanRunnable extends AtomicBoolean implements Runnable, io.reactivex.disposables.b {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            public void dispose() {
                lazySet(true);
            }

            public boolean isDisposed() {
                return get();
            }

            public void run() {
                if (!get()) {
                    try {
                        this.actual.run();
                    } finally {
                        lazySet(true);
                    }
                }
            }
        }

        static final class InterruptibleRunnable extends AtomicInteger implements Runnable, io.reactivex.disposables.b {

            /* renamed from: a  reason: collision with root package name */
            static final int f90176a = 0;

            /* renamed from: b  reason: collision with root package name */
            static final int f90177b = 1;

            /* renamed from: c  reason: collision with root package name */
            static final int f90178c = 2;

            /* renamed from: d  reason: collision with root package name */
            static final int f90179d = 3;

            /* renamed from: e  reason: collision with root package name */
            static final int f90180e = 4;
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final io.reactivex.internal.disposables.a tasks;
            volatile Thread thread;

            InterruptibleRunnable(Runnable runnable, io.reactivex.internal.disposables.a aVar) {
                this.run = runnable;
                this.tasks = aVar;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                io.reactivex.internal.disposables.a aVar = this.tasks;
                if (aVar != null) {
                    aVar.c(this);
                }
            }

            public void dispose() {
                while (true) {
                    int i10 = get();
                    if (i10 < 2) {
                        if (i10 == 0) {
                            if (compareAndSet(0, 4)) {
                                break;
                            }
                        } else if (compareAndSet(1, 3)) {
                            Thread thread2 = this.thread;
                            if (thread2 != null) {
                                thread2.interrupt();
                                this.thread = null;
                            }
                            set(4);
                        }
                    } else {
                        return;
                    }
                }
                a();
            }

            public boolean isDisposed() {
                return get() >= 2;
            }

            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (compareAndSet(0, 1)) {
                        try {
                            this.run.run();
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                a();
                                return;
                            }
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        } catch (Throwable th2) {
                            this.thread = null;
                            if (!compareAndSet(1, 2)) {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            } else {
                                a();
                            }
                            throw th2;
                        }
                    } else {
                        this.thread = null;
                    }
                }
            }
        }

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final SequentialDisposable f90181a;

            /* renamed from: b  reason: collision with root package name */
            private final Runnable f90182b;

            a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f90181a = sequentialDisposable;
                this.f90182b = runnable;
            }

            public void run() {
                this.f90181a.replace(ExecutorWorker.this.schedule(this.f90182b));
            }
        }

        public ExecutorWorker(Executor executor, boolean z10) {
            this.f90171b = executor;
            this.f90172c = new MpscLinkedQueue<>();
            this.f90170a = z10;
        }

        public void dispose() {
            if (!this.f90173d) {
                this.f90173d = true;
                this.f90175f.dispose();
                if (this.f90174e.getAndIncrement() == 0) {
                    this.f90172c.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.f90173d;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001b, code lost:
            r1 = r3.f90174e.addAndGet(-r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
            if (r1 != 0) goto L_0x0003;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
            if (r3.f90173d == false) goto L_0x001b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
            r0.clear();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r3 = this;
                io.reactivex.internal.queue.MpscLinkedQueue<java.lang.Runnable> r0 = r3.f90172c
                r1 = 1
            L_0x0003:
                boolean r2 = r3.f90173d
                if (r2 == 0) goto L_0x000b
                r0.clear()
                return
            L_0x000b:
                java.lang.Object r2 = r0.poll()
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                if (r2 != 0) goto L_0x0025
                boolean r2 = r3.f90173d
                if (r2 == 0) goto L_0x001b
                r0.clear()
                return
            L_0x001b:
                java.util.concurrent.atomic.AtomicInteger r2 = r3.f90174e
                int r1 = -r1
                int r1 = r2.addAndGet(r1)
                if (r1 != 0) goto L_0x0003
                return
            L_0x0025:
                r2.run()
                boolean r2 = r3.f90173d
                if (r2 == 0) goto L_0x000b
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ExecutorScheduler.ExecutorWorker.run():void");
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable) {
            io.reactivex.disposables.b bVar;
            if (this.f90173d) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable b02 = io.reactivex.plugins.a.b0(runnable);
            if (this.f90170a) {
                bVar = new InterruptibleRunnable(b02, this.f90175f);
                this.f90175f.b(bVar);
            } else {
                bVar = new BooleanRunnable(b02);
            }
            this.f90172c.offer(bVar);
            if (this.f90174e.getAndIncrement() == 0) {
                try {
                    this.f90171b.execute(this);
                } catch (RejectedExecutionException e10) {
                    this.f90173d = true;
                    this.f90172c.clear();
                    io.reactivex.plugins.a.Y(e10);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return bVar;
        }

        @NonNull
        public io.reactivex.disposables.b schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            if (j10 <= 0) {
                return schedule(runnable);
            }
            if (this.f90173d) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new a(sequentialDisposable2, io.reactivex.plugins.a.b0(runnable)), this.f90175f);
            this.f90175f.b(scheduledRunnable);
            Executor executor = this.f90171b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule(scheduledRunnable, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f90173d = true;
                    io.reactivex.plugins.a.Y(e10);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new b(ExecutorScheduler.f90167c.scheduleDirect(scheduledRunnable, j10, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }
    }

    final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final DelayedRunnable f90184a;

        a(DelayedRunnable delayedRunnable) {
            this.f90184a = delayedRunnable;
        }

        public void run() {
            DelayedRunnable delayedRunnable = this.f90184a;
            delayedRunnable.direct.replace(ExecutorScheduler.this.scheduleDirect(delayedRunnable));
        }
    }

    public ExecutorScheduler(@NonNull Executor executor, boolean z10) {
        this.f90169b = executor;
        this.f90168a = z10;
    }

    @NonNull
    public h0.c createWorker() {
        return new ExecutorWorker(this.f90169b, this.f90168a);
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable) {
        Runnable b02 = io.reactivex.plugins.a.b0(runnable);
        try {
            if (this.f90169b instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(b02);
                scheduledDirectTask.setFuture(((ExecutorService) this.f90169b).submit(scheduledDirectTask));
                return scheduledDirectTask;
            } else if (this.f90168a) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(b02, (io.reactivex.internal.disposables.a) null);
                this.f90169b.execute(interruptibleRunnable);
                return interruptibleRunnable;
            } else {
                ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(b02);
                this.f90169b.execute(booleanRunnable);
                return booleanRunnable;
            }
        } catch (RejectedExecutionException e10) {
            io.reactivex.plugins.a.Y(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @NonNull
    public io.reactivex.disposables.b scheduleDirect(@NonNull Runnable runnable, long j10, TimeUnit timeUnit) {
        Runnable b02 = io.reactivex.plugins.a.b0(runnable);
        if (this.f90169b instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(b02);
                scheduledDirectTask.setFuture(((ScheduledExecutorService) this.f90169b).schedule(scheduledDirectTask, j10, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e10) {
                io.reactivex.plugins.a.Y(e10);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            DelayedRunnable delayedRunnable = new DelayedRunnable(b02);
            delayedRunnable.timed.replace(f90167c.scheduleDirect(new a(delayedRunnable), j10, timeUnit));
            return delayedRunnable;
        }
    }

    @NonNull
    public io.reactivex.disposables.b schedulePeriodicallyDirect(@NonNull Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        if (!(this.f90169b instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(runnable, j10, j11, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(io.reactivex.plugins.a.b0(runnable));
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.f90169b).scheduleAtFixedRate(scheduledDirectPeriodicTask, j10, j11, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e10) {
            io.reactivex.plugins.a.Y(e10);
            return EmptyDisposable.INSTANCE;
        }
    }
}
