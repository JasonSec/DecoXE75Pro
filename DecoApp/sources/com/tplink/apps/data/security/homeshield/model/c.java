package com.tplink.apps.data.security.homeshield.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J'\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u001e\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010!\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/c;", "", "", "a", "", "Lcom/tplink/apps/data/security/homeshield/model/i;", "b", "scanState", "clientList", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Ljava/util/List;", "e", "()Ljava/util/List;", "i", "()Z", "isClientScanning", "k", "isScanning", "j", "isScanned", "h", "isAbort", "f", "()I", "clientSecurityRisks", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29056a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<i> f29057b;

    @JvmOverloads
    public c() {
        this((String) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str) {
        this(str, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public c(@Nullable String str, @Nullable List<i> list) {
        this.f29056a = str;
        this.f29057b = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ c d(c cVar, String str, List<i> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f29056a;
        }
        if ((i10 & 2) != 0) {
            list = cVar.f29057b;
        }
        return cVar.c(str, list);
    }

    @Nullable
    public final String a() {
        return this.f29056a;
    }

    @Nullable
    public final List<i> b() {
        return this.f29057b;
    }

    @NotNull
    public final c c(@Nullable String str, @Nullable List<i> list) {
        return new c(str, list);
    }

    @Nullable
    public final List<i> e() {
        return this.f29057b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f29056a, cVar.f29056a) && f0.g(this.f29057b, cVar.f29057b);
    }

    public final int f() {
        List<i> list = this.f29057b;
        int i10 = 0;
        if (list != null) {
            for (i next : list) {
                if (next.j() != null && !f0.g(next.j().f(), "normal")) {
                    i10++;
                }
            }
        }
        return i10;
    }

    @Nullable
    public final String g() {
        return this.f29056a;
    }

    public final boolean h() {
        return f0.g("abort", this.f29056a);
    }

    public int hashCode() {
        String str = this.f29056a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<i> list = this.f29057b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    public final boolean i() {
        return f0.g("scanning", this.f29056a) || f0.g("waiting", this.f29056a);
    }

    public final boolean j() {
        return !f0.g("scanning", this.f29056a) && !f0.g("waiting", this.f29056a);
    }

    public final boolean k() {
        return f0.g("scanning", this.f29056a);
    }

    @NotNull
    public String toString() {
        return "ClientSecurity(scanState=" + this.f29056a + ", clientList=" + this.f29057b + ')';
    }
}
