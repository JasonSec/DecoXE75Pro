package com.tplink.apps.data.security.homeshield.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J7\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/b;", "", "", "a", "", "", "b", "c", "riskLevel", "servicePorts", "riskPorts", "d", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Ljava/util/List;", "h", "()Ljava/util/List;", "g", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29053a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f29054b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f29055c;

    public b() {
        this((String) null, (List) null, (List) null, 7, (u) null);
    }

    public b(@NotNull String str, @Nullable List<Integer> list, @Nullable List<Integer> list2) {
        f0.p(str, "riskLevel");
        this.f29053a = str;
        this.f29054b = list;
        this.f29055c = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? "normal" : str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2);
    }

    public static /* synthetic */ b e(b bVar, String str, List<Integer> list, List<Integer> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f29053a;
        }
        if ((i10 & 2) != 0) {
            list = bVar.f29054b;
        }
        if ((i10 & 4) != 0) {
            list2 = bVar.f29055c;
        }
        return bVar.d(str, list, list2);
    }

    @NotNull
    public final String a() {
        return this.f29053a;
    }

    @Nullable
    public final List<Integer> b() {
        return this.f29054b;
    }

    @Nullable
    public final List<Integer> c() {
        return this.f29055c;
    }

    @NotNull
    public final b d(@NotNull String str, @Nullable List<Integer> list, @Nullable List<Integer> list2) {
        f0.p(str, "riskLevel");
        return new b(str, list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f29053a, bVar.f29053a) && f0.g(this.f29054b, bVar.f29054b) && f0.g(this.f29055c, bVar.f29055c);
    }

    @NotNull
    public final String f() {
        return this.f29053a;
    }

    @Nullable
    public final List<Integer> g() {
        return this.f29055c;
    }

    @Nullable
    public final List<Integer> h() {
        return this.f29054b;
    }

    public int hashCode() {
        int hashCode = this.f29053a.hashCode() * 31;
        List<Integer> list = this.f29054b;
        int i10 = 0;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.f29055c;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "ClientRiskInfo(riskLevel=" + this.f29053a + ", servicePorts=" + this.f29054b + ", riskPorts=" + this.f29055c + ')';
    }
}
