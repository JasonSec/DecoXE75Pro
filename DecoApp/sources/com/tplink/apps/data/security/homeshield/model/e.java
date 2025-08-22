package com.tplink.apps.data.security.homeshield.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J%\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/e;", "", "", "Lcom/tplink/apps/data/security/homeshield/model/d;", "a", "", "b", "maliciousContentList", "loadMore", "c", "", "toString", "", "hashCode", "other", "equals", "Ljava/util/List;", "f", "()Ljava/util/List;", "Z", "e", "()Z", "<init>", "(Ljava/util/List;Z)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f29063a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f29064b;

    @JvmOverloads
    public e() {
        this((List) null, false, 3, (u) null);
    }

    @JvmOverloads
    public e(@Nullable List<d> list) {
        this(list, false, 2, (u) null);
    }

    @JvmOverloads
    public e(@Nullable List<d> list, boolean z10) {
        this.f29063a = list;
        this.f29064b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(List list, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? false : z10);
    }

    public static /* synthetic */ e d(e eVar, List<d> list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = eVar.f29063a;
        }
        if ((i10 & 2) != 0) {
            z10 = eVar.f29064b;
        }
        return eVar.c(list, z10);
    }

    @Nullable
    public final List<d> a() {
        return this.f29063a;
    }

    public final boolean b() {
        return this.f29064b;
    }

    @NotNull
    public final e c(@Nullable List<d> list, boolean z10) {
        return new e(list, z10);
    }

    public final boolean e() {
        return this.f29064b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return f0.g(this.f29063a, eVar.f29063a) && this.f29064b == eVar.f29064b;
    }

    @Nullable
    public final List<d> f() {
        return this.f29063a;
    }

    public int hashCode() {
        List<d> list = this.f29063a;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        boolean z10 = this.f29064b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "MaliciousContents(maliciousContentList=" + this.f29063a + ", loadMore=" + this.f29064b + ')';
    }
}
