package com.tplink.apps.data.security.homeshield.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\b\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0016\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0014\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004HÆ\u0003Jo\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00042\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00042\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004HÆ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\u0013\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b*\u0010)R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b,\u0010)R\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\b-\u0010)¨\u00060"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/g;", "", "", "t", "", "", "wirelessSecurityTypes", "", "p", "o", "u", "w", "v", "s", "networkSecurityTypes", "m", "r", "a", "Lcom/tplink/apps/data/security/homeshield/model/h;", "b", "Lcom/tplink/apps/data/security/homeshield/model/p;", "c", "d", "e", "f", "scanState", "networkSecurityDetails", "wifiPwdStrengthList", "mloWifiPwdStrengthList", "iotWifiPwdStrengthList", "guestNetworkStrengthList", "g", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "Ljava/util/List;", "l", "()Ljava/util/List;", "q", "k", "j", "i", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29065a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<h> f29066b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final List<p> f29067c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final List<p> f29068d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final List<p> f29069e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final List<p> f29070f;

    @JvmOverloads
    public g() {
        this((String) null, (List) null, (List) null, (List) null, (List) null, (List) null, 63, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str) {
        this(str, (List) null, (List) null, (List) null, (List) null, (List) null, 62, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str, @Nullable List<h> list) {
        this(str, list, (List) null, (List) null, (List) null, (List) null, 60, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str, @Nullable List<h> list, @Nullable List<p> list2) {
        this(str, list, list2, (List) null, (List) null, (List) null, 56, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str, @Nullable List<h> list, @Nullable List<p> list2, @Nullable List<p> list3) {
        this(str, list, list2, list3, (List) null, (List) null, 48, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str, @Nullable List<h> list, @Nullable List<p> list2, @Nullable List<p> list3, @Nullable List<p> list4) {
        this(str, list, list2, list3, list4, (List) null, 32, (u) null);
    }

    @JvmOverloads
    public g(@Nullable String str, @Nullable List<h> list, @Nullable List<p> list2, @Nullable List<p> list3, @Nullable List<p> list4, @Nullable List<p> list5) {
        this.f29065a = str;
        this.f29066b = list;
        this.f29067c = list2;
        this.f29068d = list3;
        this.f29069e = list4;
        this.f29070f = list5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ g(java.lang.String r6, java.util.List r7, java.util.List r8, java.util.List r9, java.util.List r10, java.util.List r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.g.<init>(java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ g h(g gVar, String str, List<h> list, List<p> list2, List<p> list3, List<p> list4, List<p> list5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f29065a;
        }
        if ((i10 & 2) != 0) {
            list = gVar.f29066b;
        }
        List<h> list6 = list;
        if ((i10 & 4) != 0) {
            list2 = gVar.f29067c;
        }
        List<p> list7 = list2;
        if ((i10 & 8) != 0) {
            list3 = gVar.f29068d;
        }
        List<p> list8 = list3;
        if ((i10 & 16) != 0) {
            list4 = gVar.f29069e;
        }
        List<p> list9 = list4;
        if ((i10 & 32) != 0) {
            list5 = gVar.f29070f;
        }
        return gVar.g(str, list6, list7, list8, list9, list5);
    }

    private final int o(List<String> list) {
        int i10;
        Collection collection = this.f29067c;
        boolean z10 = false;
        if (!(collection == null || collection.isEmpty())) {
            boolean z11 = false;
            i10 = 0;
            for (p pVar : new ArrayList(this.f29067c)) {
                String h10 = pVar.h();
                if (!(h10 != null && StringsKt__StringsKt.V2(h10, "6G", false, 2, (Object) null)) && pVar.n(false) && pVar.i() && !z11) {
                    i10++;
                    z11 = true;
                }
                if (list.contains("wireless_encryption_6g") && f0.g("6G", pVar.h()) && pVar.n(false) && pVar.i()) {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        if (list.contains("wireless_encryption_mlo")) {
            Collection collection2 = this.f29068d;
            if (!(collection2 == null || collection2.isEmpty())) {
                Iterator it2 = new ArrayList(this.f29068d).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    p pVar2 = (p) it2.next();
                    if (pVar2.n(false) && pVar2.i()) {
                        i10++;
                        break;
                    }
                }
            }
        }
        if (!list.contains("wireless_encryption_iot")) {
            return i10;
        }
        Collection collection3 = this.f29069e;
        if (collection3 == null || collection3.isEmpty()) {
            z10 = true;
        }
        if (z10) {
            return i10;
        }
        for (p pVar3 : new ArrayList(this.f29069e)) {
            if (pVar3.n(true) && pVar3.i()) {
                return i10 + 1;
            }
        }
        return i10;
    }

    private final int p(List<String> list) {
        int i10;
        Collection collection = this.f29067c;
        boolean z10 = true;
        if (!(collection == null || collection.isEmpty())) {
            boolean z11 = false;
            i10 = 0;
            for (p pVar : new ArrayList(this.f29067c)) {
                String h10 = pVar.h();
                if (!(h10 != null && StringsKt__StringsKt.V2(h10, "6G", false, 2, (Object) null)) && pVar.m() && pVar.i() && !z11) {
                    i10++;
                    z11 = true;
                }
                if (list.contains("wireless_encryption_6g") && f0.g("6G", pVar.h()) && pVar.m() && pVar.i()) {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        if (list.contains("wireless_encryption_mlo")) {
            Collection collection2 = this.f29068d;
            if (!(collection2 == null || collection2.isEmpty())) {
                Iterator it2 = new ArrayList(this.f29068d).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    p pVar2 = (p) it2.next();
                    if (pVar2.m() && pVar2.i()) {
                        i10++;
                        break;
                    }
                }
            }
        }
        if (!list.contains("wireless_encryption_iot")) {
            return i10;
        }
        Collection collection3 = this.f29069e;
        if (collection3 != null && !collection3.isEmpty()) {
            z10 = false;
        }
        if (z10) {
            return i10;
        }
        for (p pVar3 : new ArrayList(this.f29069e)) {
            if (pVar3.m() && pVar3.i()) {
                return i10 + 1;
            }
        }
        return i10;
    }

    private final boolean t() {
        Collection collection = this.f29070f;
        return !(collection == null || collection.isEmpty());
    }

    @Nullable
    public final String a() {
        return this.f29065a;
    }

    @Nullable
    public final List<h> b() {
        return this.f29066b;
    }

    @Nullable
    public final List<p> c() {
        return this.f29067c;
    }

    @Nullable
    public final List<p> d() {
        return this.f29068d;
    }

    @Nullable
    public final List<p> e() {
        return this.f29069e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return f0.g(this.f29065a, gVar.f29065a) && f0.g(this.f29066b, gVar.f29066b) && f0.g(this.f29067c, gVar.f29067c) && f0.g(this.f29068d, gVar.f29068d) && f0.g(this.f29069e, gVar.f29069e) && f0.g(this.f29070f, gVar.f29070f);
    }

    @Nullable
    public final List<p> f() {
        return this.f29070f;
    }

    @NotNull
    public final g g(@Nullable String str, @Nullable List<h> list, @Nullable List<p> list2, @Nullable List<p> list3, @Nullable List<p> list4, @Nullable List<p> list5) {
        return new g(str, list, list2, list3, list4, list5);
    }

    public int hashCode() {
        String str = this.f29065a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<h> list = this.f29066b;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<p> list2 = this.f29067c;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<p> list3 = this.f29068d;
        int hashCode4 = (hashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<p> list4 = this.f29069e;
        int hashCode5 = (hashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<p> list5 = this.f29070f;
        if (list5 != null) {
            i10 = list5.hashCode();
        }
        return hashCode5 + i10;
    }

    @Nullable
    public final List<p> i() {
        return this.f29070f;
    }

    @Nullable
    public final List<p> j() {
        return this.f29069e;
    }

    @Nullable
    public final List<p> k() {
        return this.f29068d;
    }

    @Nullable
    public final List<h> l() {
        return this.f29066b;
    }

    public final int m(@Nullable List<String> list) {
        int i10 = 0;
        if (this.f29066b != null) {
            for (h hVar : new ArrayList(this.f29066b)) {
                if ((list == null || CollectionsKt___CollectionsKt.R1(list, hVar.f())) && f0.g("unsafe", hVar.e())) {
                    i10++;
                }
            }
        }
        return i10;
    }

    @Nullable
    public final String n() {
        return this.f29065a;
    }

    @Nullable
    public final List<p> q() {
        return this.f29067c;
    }

    public final int r(@NotNull List<String> list) {
        int i10;
        f0.p(list, "wirelessSecurityTypes");
        if (this.f29066b != null) {
            i10 = 0;
            for (h hVar : new ArrayList(this.f29066b)) {
                if (!t()) {
                    if (f0.g("guest_network", hVar.f()) && list.contains(hVar.f()) && f0.g("unsafe", hVar.e())) {
                        i10++;
                    }
                    if (f0.g("guest_network_6g", hVar.f()) && list.contains(hVar.f()) && f0.g("unsafe", hVar.e())) {
                        i10++;
                    }
                }
                if (f0.g("multi_ssid", hVar.f()) && list.contains(hVar.f()) && f0.g("unsafe", hVar.e())) {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        if (t()) {
            List<p> list2 = this.f29070f;
            f0.m(list2);
            boolean z10 = false;
            for (p pVar : new ArrayList(list2)) {
                String h10 = pVar.h();
                if (!(h10 != null && StringsKt__StringsKt.V2(h10, "6G", false, 2, (Object) null)) && pVar.n(true) && pVar.i() && !z10) {
                    i10++;
                    z10 = true;
                }
                if (list.contains("wireless_encryption_6g") && f0.g("6G", pVar.h()) && pVar.n(true) && pVar.i()) {
                    i10++;
                }
            }
        }
        int p10 = i10 + p(list);
        return list.contains("wireless_encryption") ? p10 + o(list) : p10;
    }

    public final boolean s() {
        return f0.g("abort", this.f29065a);
    }

    @NotNull
    public String toString() {
        return "NetworkSecurity(scanState=" + this.f29065a + ", networkSecurityDetails=" + this.f29066b + ", wifiPwdStrengthList=" + this.f29067c + ", mloWifiPwdStrengthList=" + this.f29068d + ", iotWifiPwdStrengthList=" + this.f29069e + ", guestNetworkStrengthList=" + this.f29070f + ')';
    }

    public final boolean u() {
        return f0.g("scanning", this.f29065a) || f0.g("waiting", this.f29065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean v() {
        /*
            r6 = this;
            java.lang.String r0 = "scanning"
            java.lang.String r1 = r6.f29065a
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r1 = 0
            if (r0 != 0) goto L_0x0051
            java.lang.String r0 = r6.f29065a
            java.lang.String r2 = "waiting"
            boolean r0 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r0 == 0) goto L_0x0016
            goto L_0x0051
        L_0x0016:
            java.util.List<com.tplink.apps.data.security.homeshield.model.p> r0 = r6.f29067c
            if (r0 == 0) goto L_0x0051
            java.util.List<com.tplink.apps.data.security.homeshield.model.h> r0 = r6.f29066b
            if (r0 != 0) goto L_0x001f
            goto L_0x0051
        L_0x001f:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.tplink.apps.data.security.homeshield.model.h> r3 = r6.f29066b
            java.util.Collection r3 = (java.util.Collection) r3
            r0.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x002c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004f
            java.lang.Object r3 = r0.next()
            com.tplink.apps.data.security.homeshield.model.h r3 = (com.tplink.apps.data.security.homeshield.model.h) r3
            java.lang.String r4 = r3.e()
            java.lang.String r5 = "checking"
            boolean r4 = kotlin.jvm.internal.f0.g(r5, r4)
            if (r4 != 0) goto L_0x004e
            java.lang.String r3 = r3.e()
            boolean r3 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r3 == 0) goto L_0x002c
        L_0x004e:
            return r1
        L_0x004f:
            r0 = 1
            return r0
        L_0x0051:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.g.v():boolean");
    }

    public final boolean w() {
        return f0.g("scanning", this.f29065a);
    }
}
