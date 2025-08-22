package com.tplink.apps.data.security.norton.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0019\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/g;", "", "", "a", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/i;", "Lkotlin/collections/ArrayList;", "b", "c", "hostName", "openPortList", "testTime", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "h", "i", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29204a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<i> f29205b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f29206c;

    public g(@NotNull String str, @NotNull ArrayList<i> arrayList, @Nullable String str2) {
        f0.p(str, "hostName");
        f0.p(arrayList, "openPortList");
        this.f29204a = str;
        this.f29205b = arrayList;
        this.f29206c = str2;
    }

    public static /* synthetic */ g e(g gVar, String str, ArrayList<i> arrayList, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f29204a;
        }
        if ((i10 & 2) != 0) {
            arrayList = gVar.f29205b;
        }
        if ((i10 & 4) != 0) {
            str2 = gVar.f29206c;
        }
        return gVar.d(str, arrayList, str2);
    }

    @NotNull
    public final String a() {
        return this.f29204a;
    }

    @NotNull
    public final ArrayList<i> b() {
        return this.f29205b;
    }

    @Nullable
    public final String c() {
        return this.f29206c;
    }

    @NotNull
    public final g d(@NotNull String str, @NotNull ArrayList<i> arrayList, @Nullable String str2) {
        f0.p(str, "hostName");
        f0.p(arrayList, "openPortList");
        return new g(str, arrayList, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return f0.g(this.f29204a, gVar.f29204a) && f0.g(this.f29205b, gVar.f29205b) && f0.g(this.f29206c, gVar.f29206c);
    }

    @NotNull
    public final String f() {
        return this.f29204a;
    }

    @NotNull
    public final ArrayList<i> g() {
        return this.f29205b;
    }

    @Nullable
    public final String h() {
        return this.f29206c;
    }

    public int hashCode() {
        int hashCode = ((this.f29204a.hashCode() * 31) + this.f29205b.hashCode()) * 31;
        String str = this.f29206c;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final void i(@Nullable String str) {
        this.f29206c = str;
    }

    @NotNull
    public String toString() {
        return "PortCheckRecord(hostName=" + this.f29204a + ", openPortList=" + this.f29205b + ", testTime=" + this.f29206c + ')';
    }
}
