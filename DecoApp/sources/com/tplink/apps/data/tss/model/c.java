package com.tplink.apps.data.tss.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J%\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/tss/model/c;", "", "", "", "a", "", "b", "deviceMacList", "forceDetect", "c", "toString", "", "hashCode", "other", "equals", "Ljava/util/List;", "e", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "Z", "f", "()Z", "h", "(Z)V", "<init>", "(Ljava/util/List;Z)V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<String> f29366a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29367b;

    public c() {
        this((List) null, false, 3, (u) null);
    }

    public c(@Nullable List<String> list, boolean z10) {
        this.f29366a = list;
        this.f29367b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(List list, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? false : z10);
    }

    public static /* synthetic */ c d(c cVar, List<String> list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cVar.f29366a;
        }
        if ((i10 & 2) != 0) {
            z10 = cVar.f29367b;
        }
        return cVar.c(list, z10);
    }

    @Nullable
    public final List<String> a() {
        return this.f29366a;
    }

    public final boolean b() {
        return this.f29367b;
    }

    @NotNull
    public final c c(@Nullable List<String> list, boolean z10) {
        return new c(list, z10);
    }

    @Nullable
    public final List<String> e() {
        return this.f29366a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f29366a, cVar.f29366a) && this.f29367b == cVar.f29367b;
    }

    public final boolean f() {
        return this.f29367b;
    }

    public final void g(@Nullable List<String> list) {
        this.f29366a = list;
    }

    public final void h(boolean z10) {
        this.f29367b = z10;
    }

    public int hashCode() {
        List<String> list = this.f29366a;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        boolean z10 = this.f29367b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "IotSdkTssParams(deviceMacList=" + this.f29366a + ", forceDetect=" + this.f29367b + ')';
    }
}
