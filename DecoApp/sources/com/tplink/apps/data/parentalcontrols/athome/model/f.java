package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u001b\u0010\u0006\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/f;", "", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/k;", "a", "profileSpendTimeList", "b", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "d", "()Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final List<k> f28752a;

    @JvmOverloads
    public f() {
        this((List) null, 1, (u) null);
    }

    @JvmOverloads
    public f(@Nullable List<k> list) {
        this.f28752a = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    public static /* synthetic */ f c(f fVar, List<k> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = fVar.f28752a;
        }
        return fVar.b(list);
    }

    @Nullable
    public final List<k> a() {
        return this.f28752a;
    }

    @NotNull
    public final f b(@Nullable List<k> list) {
        return new f(list);
    }

    @Nullable
    public final List<k> d() {
        return this.f28752a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && f0.g(this.f28752a, ((f) obj).f28752a);
    }

    public int hashCode() {
        List<k> list = this.f28752a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileElapsedTimes(profileSpendTimeList=" + this.f28752a + ')';
    }
}
