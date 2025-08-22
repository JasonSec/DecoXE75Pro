package com.tplink.apps.data.security.norton.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003J'\u0010\u0007\u001a\u00020\u00002\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R+\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/b;", "", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/c;", "Lkotlin/collections/ArrayList;", "a", "macAddressLookupHistory", "b", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/ArrayList;", "d", "()Ljava/util/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<c> f29184a;

    public b(@Nullable ArrayList<c> arrayList) {
        this.f29184a = arrayList;
    }

    public static /* synthetic */ b c(b bVar, ArrayList<c> arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = bVar.f29184a;
        }
        return bVar.b(arrayList);
    }

    @Nullable
    public final ArrayList<c> a() {
        return this.f29184a;
    }

    @NotNull
    public final b b(@Nullable ArrayList<c> arrayList) {
        return new b(arrayList);
    }

    @Nullable
    public final ArrayList<c> d() {
        return this.f29184a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && f0.g(this.f29184a, ((b) obj).f29184a);
    }

    public int hashCode() {
        ArrayList<c> arrayList = this.f29184a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    @NotNull
    public String toString() {
        return "MacAddressLookupHistory(macAddressLookupHistory=" + this.f29184a + ')';
    }
}
