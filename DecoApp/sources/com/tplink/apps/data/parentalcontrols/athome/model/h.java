package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J'\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "", "", "a", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/n;", "b", "ownerId", "history", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Ljava/util/List;", "e", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28753a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<n> f28754b;

    @JvmOverloads
    public h() {
        this((String) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public h(@Nullable String str) {
        this(str, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public h(@Nullable String str, @Nullable List<n> list) {
        this.f28753a = str;
        this.f28754b = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new ArrayList() : list);
    }

    public static /* synthetic */ h d(h hVar, String str, List<n> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f28753a;
        }
        if ((i10 & 2) != 0) {
            list = hVar.f28754b;
        }
        return hVar.c(str, list);
    }

    @Nullable
    public final String a() {
        return this.f28753a;
    }

    @Nullable
    public final List<n> b() {
        return this.f28754b;
    }

    @NotNull
    public final h c(@Nullable String str, @Nullable List<n> list) {
        return new h(str, list);
    }

    @Nullable
    public final List<n> e() {
        return this.f28754b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f28753a, hVar.f28753a) && f0.g(this.f28754b, hVar.f28754b);
    }

    @Nullable
    public final String f() {
        return this.f28753a;
    }

    public final void g(@Nullable List<n> list) {
        this.f28754b = list;
    }

    public final void h(@Nullable String str) {
        this.f28753a = str;
    }

    public int hashCode() {
        String str = this.f28753a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<n> list = this.f28754b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ProfileHistoryData(ownerId=" + this.f28753a + ", history=" + this.f28754b + ')';
    }
}
