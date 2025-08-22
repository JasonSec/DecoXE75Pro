package ea;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lea/a;", "", "", "a", "", "b", "appPostPushInfoMd5", "timestamp", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "J", "f", "()J", "<init>", "(Ljava/lang/String;J)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f47075a;

    /* renamed from: b  reason: collision with root package name */
    private final long f47076b;

    public a(@Nullable String str, long j10) {
        this.f47075a = str;
        this.f47076b = j10;
    }

    public static /* synthetic */ a d(a aVar, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f47075a;
        }
        if ((i10 & 2) != 0) {
            j10 = aVar.f47076b;
        }
        return aVar.c(str, j10);
    }

    @Nullable
    public final String a() {
        return this.f47075a;
    }

    public final long b() {
        return this.f47076b;
    }

    @NotNull
    public final a c(@Nullable String str, long j10) {
        return new a(str, j10);
    }

    @Nullable
    public final String e() {
        return this.f47075a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f47075a, aVar.f47075a) && this.f47076b == aVar.f47076b;
    }

    public final long f() {
        return this.f47076b;
    }

    public int hashCode() {
        String str = this.f47075a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f47076b);
    }

    @NotNull
    public String toString() {
        return "AppPostPushInfoBean(appPostPushInfoMd5=" + this.f47075a + ", timestamp=" + this.f47076b + ')';
    }
}
