package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lgb/a;", "", "", "a", "", "b", "elapsedTime", "numBytes", "c", "", "toString", "", "hashCode", "other", "", "equals", "J", "e", "()J", "D", "f", "()D", "<init>", "(JD)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @SerializedName("ElapsedTime")

    /* renamed from: a  reason: collision with root package name */
    private final long f47780a;
    @SerializedName("NumBytes")

    /* renamed from: b  reason: collision with root package name */
    private final double f47781b;

    public a(long j10, double d10) {
        this.f47780a = j10;
        this.f47781b = d10;
    }

    public static /* synthetic */ a d(a aVar, long j10, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f47780a;
        }
        if ((i10 & 2) != 0) {
            d10 = aVar.f47781b;
        }
        return aVar.c(j10, d10);
    }

    public final long a() {
        return this.f47780a;
    }

    public final double b() {
        return this.f47781b;
    }

    @NotNull
    public final a c(long j10, double d10) {
        return new a(j10, d10);
    }

    public final long e() {
        return this.f47780a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f47780a == aVar.f47780a && Double.compare(this.f47781b, aVar.f47781b) == 0;
    }

    public final double f() {
        return this.f47781b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f47780a) * 31) + Double.hashCode(this.f47781b);
    }

    @NotNull
    public String toString() {
        return "AppInfo(elapsedTime=" + this.f47780a + ", numBytes=" + this.f47781b + ')';
    }
}
