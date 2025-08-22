package hb;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002¨\u0006\n"}, d2 = {"Lhb/b;", "", "", "connectTimeout", "readTimeout", "writeTimeout", "Lokhttp3/z;", "a", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f47961a = new b();

    private b() {
    }

    public static /* synthetic */ z b(b bVar, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 10;
        }
        if ((i10 & 2) != 0) {
            j11 = 10;
        }
        if ((i10 & 4) != 0) {
            j12 = 10;
        }
        return bVar.a(j10, j11, j12);
    }

    @NotNull
    public final z a(long j10, long j11, long j12) {
        z.b bVar = new z.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z d10 = bVar.i(j10, timeUnit).C(j11, timeUnit).J(j12, timeUnit).d();
        f0.o(d10, "Builder()\n            .c…NDS)\n            .build()");
        return d10;
    }
}
