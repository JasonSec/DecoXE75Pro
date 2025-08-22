package hb;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\r\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0016"}, d2 = {"Lhb/c;", "", "", "b", "J", "()J", "MEASUREMENT_INTERVAL", "c", "a", "MAX_RUN_TIME", "", "d", "I", "MAX_MESSAGE_SIZE", "e", "MIN_MESSAGE_SIZE", "f", "TEST_MAX_WAIT_TIME", "g", "MAX_QUEUE_SIZE", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f47962a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static final long f47963b;

    /* renamed from: c  reason: collision with root package name */
    private static final long f47964c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f47965d = 16777216;

    /* renamed from: e  reason: collision with root package name */
    public static final int f47966e = 8192;

    /* renamed from: f  reason: collision with root package name */
    public static final long f47967f = 20;

    /* renamed from: g  reason: collision with root package name */
    public static final int f47968g = 16777216;

    static {
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        f47963b = timeUnit.convert(500, TimeUnit.MILLISECONDS);
        f47964c = timeUnit.convert(10, TimeUnit.SECONDS);
    }

    private c() {
    }

    public final long a() {
        return f47964c;
    }

    public final long b() {
        return f47963b;
    }
}
