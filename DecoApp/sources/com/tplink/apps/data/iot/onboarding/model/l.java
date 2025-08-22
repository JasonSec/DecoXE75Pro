package com.tplink.apps.data.iot.onboarding.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u0019\u0010\u0006\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/l;", "", "", "Lcom/tplink/apps/data/iot/onboarding/model/n;", "a", "deviceList", "b", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "d", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "<init>", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<n> f28451a;

    public l(@NotNull List<n> list) {
        f0.p(list, "deviceList");
        this.f28451a = list;
    }

    public static /* synthetic */ l c(l lVar, List<n> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = lVar.f28451a;
        }
        return lVar.b(list);
    }

    @NotNull
    public final List<n> a() {
        return this.f28451a;
    }

    @NotNull
    public final l b(@NotNull List<n> list) {
        f0.p(list, "deviceList");
        return new l(list);
    }

    @NotNull
    public final List<n> d() {
        return this.f28451a;
    }

    public final void e(@NotNull List<n> list) {
        f0.p(list, "<set-?>");
        this.f28451a = list;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && f0.g(this.f28451a, ((l) obj).f28451a);
    }

    public int hashCode() {
        return this.f28451a.hashCode();
    }

    @NotNull
    public String toString() {
        return "TssNotifyListResponse(deviceList=" + this.f28451a + ')';
    }
}
