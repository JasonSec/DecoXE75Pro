package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J-\u0010\b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/b;", "", "", "", "a", "b", "categoryList", "appList", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "f", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "e", "g", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<String> f28738a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<String> f28739b;

    @JvmOverloads
    public b() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public b(@Nullable List<String> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public b(@Nullable List<String> list, @Nullable List<String> list2) {
        this.f28738a = list;
        this.f28739b = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ b d(b bVar, List<String> list, List<String> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bVar.f28738a;
        }
        if ((i10 & 2) != 0) {
            list2 = bVar.f28739b;
        }
        return bVar.c(list, list2);
    }

    @Nullable
    public final List<String> a() {
        return this.f28738a;
    }

    @Nullable
    public final List<String> b() {
        return this.f28739b;
    }

    @NotNull
    public final b c(@Nullable List<String> list, @Nullable List<String> list2) {
        return new b(list, list2);
    }

    @Nullable
    public final List<String> e() {
        return this.f28739b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28738a, bVar.f28738a) && f0.g(this.f28739b, bVar.f28739b);
    }

    @Nullable
    public final List<String> f() {
        return this.f28738a;
    }

    public final void g(@Nullable List<String> list) {
        this.f28739b = list;
    }

    public final void h(@Nullable List<String> list) {
        this.f28738a = list;
    }

    public int hashCode() {
        List<String> list = this.f28738a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.f28739b;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ProfileAppBlock(categoryList=" + this.f28738a + ", appList=" + this.f28739b + ')';
    }
}
