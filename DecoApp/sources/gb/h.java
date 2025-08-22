package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lgb/h;", "", "Lgb/e;", "a", "Lgb/b;", "b", "Lgb/j;", "c", "connectionInfo", "bbrInfo", "tcpInfo", "d", "", "toString", "", "hashCode", "other", "", "equals", "Lgb/e;", "g", "()Lgb/e;", "Lgb/b;", "f", "()Lgb/b;", "Lgb/j;", "h", "()Lgb/j;", "<init>", "(Lgb/e;Lgb/b;Lgb/j;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @SerializedName("ConnectionInfo")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f47799a;
    @SerializedName("BBRInfo")
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final b f47800b;
    @SerializedName("TCPInfo")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final j f47801c;

    public h(@NotNull e eVar, @Nullable b bVar, @Nullable j jVar) {
        f0.p(eVar, "connectionInfo");
        this.f47799a = eVar;
        this.f47800b = bVar;
        this.f47801c = jVar;
    }

    public static /* synthetic */ h e(h hVar, e eVar, b bVar, j jVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = hVar.f47799a;
        }
        if ((i10 & 2) != 0) {
            bVar = hVar.f47800b;
        }
        if ((i10 & 4) != 0) {
            jVar = hVar.f47801c;
        }
        return hVar.d(eVar, bVar, jVar);
    }

    @NotNull
    public final e a() {
        return this.f47799a;
    }

    @Nullable
    public final b b() {
        return this.f47800b;
    }

    @Nullable
    public final j c() {
        return this.f47801c;
    }

    @NotNull
    public final h d(@NotNull e eVar, @Nullable b bVar, @Nullable j jVar) {
        f0.p(eVar, "connectionInfo");
        return new h(eVar, bVar, jVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f47799a, hVar.f47799a) && f0.g(this.f47800b, hVar.f47800b) && f0.g(this.f47801c, hVar.f47801c);
    }

    @Nullable
    public final b f() {
        return this.f47800b;
    }

    @NotNull
    public final e g() {
        return this.f47799a;
    }

    @Nullable
    public final j h() {
        return this.f47801c;
    }

    public int hashCode() {
        int hashCode = this.f47799a.hashCode() * 31;
        b bVar = this.f47800b;
        int i10 = 0;
        int hashCode2 = (hashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        j jVar = this.f47801c;
        if (jVar != null) {
            i10 = jVar.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "Measurement(connectionInfo=" + this.f47799a + ", bbrInfo=" + this.f47800b + ", tcpInfo=" + this.f47801c + ')';
    }
}
