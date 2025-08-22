package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J'\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/k;", "", "", "a", "", "", "b", "profileId", "elapsedTimeList", "c", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Ljava/util/List;", "e", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class k {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28765a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f28766b;

    @JvmOverloads
    public k() {
        this((String) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public k(@Nullable String str) {
        this(str, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public k(@Nullable String str, @Nullable List<Integer> list) {
        this.f28765a = str;
        this.f28766b = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ k d(k kVar, String str, List<Integer> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = kVar.f28765a;
        }
        if ((i10 & 2) != 0) {
            list = kVar.f28766b;
        }
        return kVar.c(str, list);
    }

    @Nullable
    public final String a() {
        return this.f28765a;
    }

    @Nullable
    public final List<Integer> b() {
        return this.f28766b;
    }

    @NotNull
    public final k c(@Nullable String str, @Nullable List<Integer> list) {
        return new k(str, list);
    }

    @Nullable
    public final List<Integer> e() {
        return this.f28766b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return f0.g(this.f28765a, kVar.f28765a) && f0.g(this.f28766b, kVar.f28766b);
    }

    @Nullable
    public final String f() {
        return this.f28765a;
    }

    public int hashCode() {
        String str = this.f28765a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.f28766b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ProfileSpendTime(profileId=" + this.f28765a + ", elapsedTimeList=" + this.f28766b + ')';
    }
}
