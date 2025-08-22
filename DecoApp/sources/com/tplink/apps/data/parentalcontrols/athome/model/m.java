package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u001b\u0010\u0006\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0003HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/m;", "", "", "", "a", "categoryList", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "d", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "<init>", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class m {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<String> f28776a;

    @JvmOverloads
    public m() {
        this((List) null, 1, (u) null);
    }

    @JvmOverloads
    public m(@Nullable List<String> list) {
        this.f28776a = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    public static /* synthetic */ m c(m mVar, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = mVar.f28776a;
        }
        return mVar.b(list);
    }

    @Nullable
    public final List<String> a() {
        return this.f28776a;
    }

    @NotNull
    public final m b(@Nullable List<String> list) {
        return new m(list);
    }

    @Nullable
    public final List<String> d() {
        return this.f28776a;
    }

    public final void e(@Nullable List<String> list) {
        this.f28776a = list;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && f0.g(this.f28776a, ((m) obj).f28776a);
    }

    public int hashCode() {
        List<String> list = this.f28776a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileTpFilterCategory(categoryList=" + this.f28776a + ')';
    }
}
