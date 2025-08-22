package ud;

import java.util.concurrent.TimeUnit;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f68116a;

    /* renamed from: b  reason: collision with root package name */
    private long f68117b;

    /* renamed from: c  reason: collision with root package name */
    private TimeUnit f68118c;

    public c() {
    }

    public c(String str, long j10, TimeUnit timeUnit) {
        this.f68116a = str;
        this.f68117b = j10;
        this.f68118c = timeUnit;
    }

    public String a() {
        return this.f68116a;
    }

    public long b() {
        return this.f68117b;
    }

    public long c() {
        return this.f68118c.toMillis(this.f68117b);
    }

    public TimeUnit d() {
        return this.f68118c;
    }

    public boolean e() {
        String str = this.f68116a;
        return str != null && !str.isEmpty() && this.f68117b > 0;
    }

    public void f(String str) {
        this.f68116a = str;
    }

    public void g(long j10) {
        this.f68117b = j10;
    }

    public void h(long j10, TimeUnit timeUnit) {
        this.f68117b = j10;
        this.f68118c = timeUnit;
    }

    public void i(TimeUnit timeUnit) {
        this.f68118c = timeUnit;
    }
}
