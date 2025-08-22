package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiresApi(21)
class b<I, O> extends d<O> implements Runnable {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a<? super I, ? extends O> f4432c;

    /* renamed from: d  reason: collision with root package name */
    private final BlockingQueue<Boolean> f4433d = new LinkedBlockingQueue(1);

    /* renamed from: e  reason: collision with root package name */
    private final CountDownLatch f4434e = new CountDownLatch(1);
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private e3.a<? extends I> f4435f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    volatile e3.a<? extends O> f4436g;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e3.a f4437a;

        a(e3.a aVar) {
            this.f4437a = aVar;
        }

        public void run() {
            try {
                b.this.c(f.e(this.f4437a));
            } catch (CancellationException unused) {
                b.this.cancel(false);
                b.this.f4436g = null;
                return;
            } catch (ExecutionException e10) {
                b.this.d(e10.getCause());
            } catch (Throwable th2) {
                b.this.f4436g = null;
                throw th2;
            }
            b.this.f4436g = null;
        }
    }

    b(@NonNull a<? super I, ? extends O> aVar, @NonNull e3.a<? extends I> aVar2) {
        this.f4432c = (a) r.l(aVar);
        this.f4435f = (e3.a) r.l(aVar2);
    }

    private void g(@Nullable Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void h(@NonNull BlockingQueue<E> blockingQueue, @NonNull E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E i(@NonNull BlockingQueue<E> blockingQueue) {
        E take;
        boolean z10 = false;
        while (true) {
            try {
                take = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        h(this.f4433d, Boolean.valueOf(z10));
        g(this.f4435f, z10);
        g(this.f4436g, z10);
        return true;
    }

    @Nullable
    public O get() throws InterruptedException, ExecutionException {
        if (!isDone()) {
            e3.a<? extends I> aVar = this.f4435f;
            if (aVar != null) {
                aVar.get();
            }
            this.f4434e.await();
            e3.a<? extends O> aVar2 = this.f4436g;
            if (aVar2 != null) {
                aVar2.get();
            }
        }
        return super.get();
    }

    @Nullable
    public O get(long j10, @NonNull TimeUnit timeUnit) throws TimeoutException, ExecutionException, InterruptedException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            e3.a<? extends I> aVar = this.f4435f;
            if (aVar != null) {
                long nanoTime = System.nanoTime();
                aVar.get(j10, timeUnit);
                j10 -= Math.max(0, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.f4434e.await(j10, timeUnit)) {
                j10 -= Math.max(0, System.nanoTime() - nanoTime2);
                e3.a<? extends O> aVar2 = this.f4436g;
                if (aVar2 != null) {
                    aVar2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j10, timeUnit);
    }

    public void run() {
        Throwable e10;
        try {
            try {
                e3.a<? extends O> apply = this.f4432c.apply(f.e(this.f4435f));
                this.f4436g = apply;
                if (isCancelled()) {
                    apply.cancel(((Boolean) i(this.f4433d)).booleanValue());
                    this.f4436g = null;
                    this.f4432c = null;
                    this.f4435f = null;
                    this.f4434e.countDown();
                    return;
                }
                apply.addListener(new a(apply), androidx.camera.core.impl.utils.executor.a.a());
                this.f4432c = null;
                this.f4435f = null;
                this.f4434e.countDown();
            } catch (UndeclaredThrowableException e11) {
                e10 = e11.getCause();
            } catch (Exception e12) {
                e10 = e12;
            } catch (Error e13) {
                e10 = e13;
            } catch (Throwable th2) {
                this.f4432c = null;
                this.f4435f = null;
                this.f4434e.countDown();
                throw th2;
            }
            d(e10);
            this.f4432c = null;
            this.f4435f = null;
            this.f4434e.countDown();
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e14) {
            d(e14.getCause());
        }
    }
}
