package com.tplink.apps.feature.qos.dpi.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J)\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/bean/b;", "", "", "", "a", "b", "categoryList", "appList", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "f", "()Ljava/util/List;", "e", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f38408a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f38409b;

    public b(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "categoryList");
        f0.p(list2, "appList");
        this.f38408a = list;
        this.f38409b = list2;
    }

    public static /* synthetic */ b d(b bVar, List<String> list, List<String> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bVar.f38408a;
        }
        if ((i10 & 2) != 0) {
            list2 = bVar.f38409b;
        }
        return bVar.c(list, list2);
    }

    @NotNull
    public final List<String> a() {
        return this.f38408a;
    }

    @NotNull
    public final List<String> b() {
        return this.f38409b;
    }

    @NotNull
    public final b c(@NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(list, "categoryList");
        f0.p(list2, "appList");
        return new b(list, list2);
    }

    @NotNull
    public final List<String> e() {
        return this.f38409b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f38408a, bVar.f38408a) && f0.g(this.f38409b, bVar.f38409b);
    }

    @NotNull
    public final List<String> f() {
        return this.f38408a;
    }

    public int hashCode() {
        return (this.f38408a.hashCode() * 31) + this.f38409b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SceneAppInfo(categoryList=" + this.f38408a + ", appList=" + this.f38409b + ')';
    }
}
