package io.reactivex.internal.util;

import io.reactivex.disposables.b;
import io.reactivex.internal.schedulers.h;
import io.reactivex.plugins.a;
import java.util.concurrent.CountDownLatch;

public final class c {
    private c() {
        throw new IllegalStateException("No instances!");
    }

    public static void a(CountDownLatch countDownLatch, b bVar) {
        if (countDownLatch.getCount() != 0) {
            try {
                b();
                countDownLatch.await();
            } catch (InterruptedException e10) {
                bVar.dispose();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e10);
            }
        }
    }

    public static void b() {
        if (!a.L()) {
            return;
        }
        if ((Thread.currentThread() instanceof h) || a.W()) {
            throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
        }
    }
}
