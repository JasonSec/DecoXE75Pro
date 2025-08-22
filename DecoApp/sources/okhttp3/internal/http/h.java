package okhttp3.internal.http;

import javax.annotation.Nullable;
import okhttp3.e0;
import okhttp3.x;
import okio.e;

public final class h extends e0 {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f93667b;

    /* renamed from: c  reason: collision with root package name */
    private final long f93668c;

    /* renamed from: d  reason: collision with root package name */
    private final e f93669d;

    public h(@Nullable String str, long j10, e eVar) {
        this.f93667b = str;
        this.f93668c = j10;
        this.f93669d = eVar;
    }

    public long h() {
        return this.f93668c;
    }

    public x j() {
        String str = this.f93667b;
        if (str != null) {
            return x.d(str);
        }
        return null;
    }

    public e x() {
        return this.f93669d;
    }
}
