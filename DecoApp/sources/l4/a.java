package l4;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015¨\u0006\u001f"}, d2 = {"Ll4/a;", "", "", "a", "", "b", "", "c", "d", "mode", "modeList", "isSupportMeshMode", "meshMode", "e", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Ljava/util/List;", "i", "()Ljava/util/List;", "Z", "j", "()Z", "g", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33795a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f33796b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f33797c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f33798d;

    public a(@NotNull String str, @NotNull List<String> list, boolean z10, @Nullable String str2) {
        f0.p(str, "mode");
        f0.p(list, "modeList");
        this.f33795a = str;
        this.f33796b = list;
        this.f33797c = z10;
        this.f33798d = str2;
    }

    public static /* synthetic */ a f(a aVar, String str, List<String> list, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f33795a;
        }
        if ((i10 & 2) != 0) {
            list = aVar.f33796b;
        }
        if ((i10 & 4) != 0) {
            z10 = aVar.f33797c;
        }
        if ((i10 & 8) != 0) {
            str2 = aVar.f33798d;
        }
        return aVar.e(str, list, z10, str2);
    }

    @NotNull
    public final String a() {
        return this.f33795a;
    }

    @NotNull
    public final List<String> b() {
        return this.f33796b;
    }

    public final boolean c() {
        return this.f33797c;
    }

    @Nullable
    public final String d() {
        return this.f33798d;
    }

    @NotNull
    public final a e(@NotNull String str, @NotNull List<String> list, boolean z10, @Nullable String str2) {
        f0.p(str, "mode");
        f0.p(list, "modeList");
        return new a(str, list, z10, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f33795a, aVar.f33795a) && f0.g(this.f33796b, aVar.f33796b) && this.f33797c == aVar.f33797c && f0.g(this.f33798d, aVar.f33798d);
    }

    @Nullable
    public final String g() {
        return this.f33798d;
    }

    @NotNull
    public final String h() {
        return this.f33795a;
    }

    public int hashCode() {
        int hashCode = ((this.f33795a.hashCode() * 31) + this.f33796b.hashCode()) * 31;
        boolean z10 = this.f33797c;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        String str = this.f33798d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final List<String> i() {
        return this.f33796b;
    }

    public final boolean j() {
        return this.f33797c;
    }

    @NotNull
    public String toString() {
        return "IspModeResult(mode=" + this.f33795a + ", modeList=" + this.f33796b + ", isSupportMeshMode=" + this.f33797c + ", meshMode=" + this.f33798d + ')';
    }
}
