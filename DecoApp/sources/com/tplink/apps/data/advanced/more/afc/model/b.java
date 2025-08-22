package com.tplink.apps.data.advanced.more.afc.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J/\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/advanced/more/afc/model/b;", "", "", "a", "b", "", "Lcom/tplink/apps/data/advanced/more/afc/model/a;", "c", "hasSetAfc", "enable", "afcDevices", "d", "", "toString", "", "hashCode", "other", "equals", "Z", "h", "()Z", "k", "(Z)V", "g", "j", "Ljava/util/List;", "f", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "<init>", "(ZZLjava/util/List;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f28138a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f28139b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<a> f28140c;

    public b() {
        this(false, false, (List) null, 7, (u) null);
    }

    public b(boolean z10, boolean z11, @Nullable List<a> list) {
        this.f28138a = z10;
        this.f28139b = z11;
        this.f28140c = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, boolean z11, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : list);
    }

    public static /* synthetic */ b e(b bVar, boolean z10, boolean z11, List<a> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = bVar.f28138a;
        }
        if ((i10 & 2) != 0) {
            z11 = bVar.f28139b;
        }
        if ((i10 & 4) != 0) {
            list = bVar.f28140c;
        }
        return bVar.d(z10, z11, list);
    }

    public final boolean a() {
        return this.f28138a;
    }

    public final boolean b() {
        return this.f28139b;
    }

    @Nullable
    public final List<a> c() {
        return this.f28140c;
    }

    @NotNull
    public final b d(boolean z10, boolean z11, @Nullable List<a> list) {
        return new b(z10, z11, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28138a == bVar.f28138a && this.f28139b == bVar.f28139b && f0.g(this.f28140c, bVar.f28140c);
    }

    @Nullable
    public final List<a> f() {
        return this.f28140c;
    }

    public final boolean g() {
        return this.f28139b;
    }

    public final boolean h() {
        return this.f28138a;
    }

    public int hashCode() {
        boolean z10 = this.f28138a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f28139b;
        if (!z12) {
            z11 = z12;
        }
        int i11 = (i10 + (z11 ? 1 : 0)) * 31;
        List<a> list = this.f28140c;
        return i11 + (list == null ? 0 : list.hashCode());
    }

    public final void i(@Nullable List<a> list) {
        this.f28140c = list;
    }

    public final void j(boolean z10) {
        this.f28139b = z10;
    }

    public final void k(boolean z10) {
        this.f28138a = z10;
    }

    @NotNull
    public String toString() {
        return "AfcInfoBean(hasSetAfc=" + this.f28138a + ", enable=" + this.f28139b + ", afcDevices=" + this.f28140c + ')';
    }
}
