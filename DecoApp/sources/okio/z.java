package okio;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

public class z {

    /* renamed from: d  reason: collision with root package name */
    public static final z f94368d = new a();

    /* renamed from: a  reason: collision with root package name */
    private boolean f94369a;

    /* renamed from: b  reason: collision with root package name */
    private long f94370b;

    /* renamed from: c  reason: collision with root package name */
    private long f94371c;

    class a extends z {
        a() {
        }

        public z e(long j10) {
            return this;
        }

        public void h() throws IOException {
        }

        public z i(long j10, TimeUnit timeUnit) {
            return this;
        }
    }

    static long g(long j10, long j11) {
        return j10 == 0 ? j11 : (j11 != 0 && j10 >= j11) ? j11 : j10;
    }

    public z a() {
        this.f94369a = false;
        return this;
    }

    public z b() {
        this.f94371c = 0;
        return this;
    }

    public final z c(long j10, TimeUnit timeUnit) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j10);
        } else if (timeUnit != null) {
            return e(System.nanoTime() + timeUnit.toNanos(j10));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long d() {
        if (this.f94369a) {
            return this.f94370b;
        }
        throw new IllegalStateException("No deadline");
    }

    public z e(long j10) {
        this.f94369a = true;
        this.f94370b = j10;
        return this;
    }

    public boolean f() {
        return this.f94369a;
    }

    public void h() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f94369a && this.f94370b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public z i(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j10);
        } else if (timeUnit != null) {
            this.f94371c = timeUnit.toNanos(j10);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long j() {
        return this.f94371c;
    }

    public final void k(Object obj) throws InterruptedIOException {
        try {
            boolean f10 = f();
            long j10 = j();
            long j11 = 0;
            if (f10 || j10 != 0) {
                long nanoTime = System.nanoTime();
                if (f10 && j10 != 0) {
                    j10 = Math.min(j10, d() - nanoTime);
                } else if (f10) {
                    j10 = d() - nanoTime;
                }
                if (j10 > 0) {
                    long j12 = j10 / 1000000;
                    obj.wait(j12, (int) (j10 - (1000000 * j12)));
                    j11 = System.nanoTime() - nanoTime;
                }
                if (j11 >= j10) {
                    throw new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
                }
                return;
            }
            obj.wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
