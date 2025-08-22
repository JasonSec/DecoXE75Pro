package com.tplink.tpresourceupdate;

import android.content.Context;
import com.android.billingclient.api.BillingFlowParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b&\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\b\u0012\u0006\u0010#\u001a\u00020\u0005¢\u0006\u0004\bJ\u0010KJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\n\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J¥\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\u0005HÆ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020&HÖ\u0001J\u0013\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00107\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\"\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\b@\u00104\"\u0004\bA\u00106R\u0017\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\bB\u00104R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\bC\u00104R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\bD\u00104R\u0017\u0010\u001f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\bE\u00104R\u0017\u0010 \u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\bF\u00104R\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\bG\u00104R\u0017\u0010\"\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\bH\u00109R\u0017\u0010#\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\bI\u00104¨\u0006L"}, d2 = {"Lcom/tplink/tpresourceupdate/e;", "", "Landroid/content/Context;", "a", "", "", "h", "i", "", "j", "k", "l", "m", "n", "o", "b", "c", "d", "e", "f", "g", "context", "localeList", "countryCode", "isNightMode", "isRTL", "terminalId", "accountId", "appName", "appPackageName", "model", "cloudAccessKey", "cloudSecretKey", "cloudBaseUrl", "logOn", "netType", "p", "toString", "", "hashCode", "other", "equals", "Landroid/content/Context;", "x", "()Landroid/content/Context;", "Ljava/util/List;", "z", "()Ljava/util/List;", "I", "(Ljava/util/List;)V", "Ljava/lang/String;", "y", "()Ljava/lang/String;", "H", "(Ljava/lang/String;)V", "Z", "E", "()Z", "J", "(Z)V", "F", "K", "D", "L", "r", "G", "s", "t", "B", "u", "w", "v", "A", "C", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f79996a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private List<String> f79997b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f79998c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f79999d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f80000e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f80001f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private String f80002g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f80003h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f80004i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f80005j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f80006k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String f80007l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final String f80008m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f80009n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final String f80010o;

    public e(@NotNull Context context, @NotNull List<String> list, @NotNull String str, boolean z10, boolean z11, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z12, @NotNull String str10) {
        List<String> list2 = list;
        String str11 = str;
        String str12 = str2;
        String str13 = str3;
        String str14 = str4;
        String str15 = str5;
        String str16 = str6;
        String str17 = str7;
        String str18 = str8;
        String str19 = str9;
        String str20 = str10;
        f0.p(context, "context");
        f0.p(list2, "localeList");
        f0.p(str11, "countryCode");
        f0.p(str12, "terminalId");
        f0.p(str13, BillingFlowParams.f18123h);
        f0.p(str14, a.e.f49627a);
        f0.p(str15, "appPackageName");
        f0.p(str16, a.e.f49635i);
        f0.p(str17, "cloudAccessKey");
        f0.p(str18, "cloudSecretKey");
        f0.p(str19, "cloudBaseUrl");
        f0.p(str20, a.e.f49631e);
        this.f79996a = context;
        this.f79997b = list2;
        this.f79998c = str11;
        this.f79999d = z10;
        this.f80000e = z11;
        this.f80001f = str12;
        this.f80002g = str13;
        this.f80003h = str14;
        this.f80004i = str15;
        this.f80005j = str16;
        this.f80006k = str17;
        this.f80007l = str18;
        this.f80008m = str19;
        this.f80009n = z12;
        this.f80010o = str20;
    }

    public static /* synthetic */ e q(e eVar, Context context, List list, String str, boolean z10, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z12, String str10, int i10, Object obj) {
        e eVar2 = eVar;
        int i11 = i10;
        return eVar.p((i11 & 1) != 0 ? eVar2.f79996a : context, (i11 & 2) != 0 ? eVar2.f79997b : list, (i11 & 4) != 0 ? eVar2.f79998c : str, (i11 & 8) != 0 ? eVar2.f79999d : z10, (i11 & 16) != 0 ? eVar2.f80000e : z11, (i11 & 32) != 0 ? eVar2.f80001f : str2, (i11 & 64) != 0 ? eVar2.f80002g : str3, (i11 & 128) != 0 ? eVar2.f80003h : str4, (i11 & 256) != 0 ? eVar2.f80004i : str5, (i11 & 512) != 0 ? eVar2.f80005j : str6, (i11 & 1024) != 0 ? eVar2.f80006k : str7, (i11 & 2048) != 0 ? eVar2.f80007l : str8, (i11 & 4096) != 0 ? eVar2.f80008m : str9, (i11 & 8192) != 0 ? eVar2.f80009n : z12, (i11 & 16384) != 0 ? eVar2.f80010o : str10);
    }

    public final boolean A() {
        return this.f80009n;
    }

    @NotNull
    public final String B() {
        return this.f80005j;
    }

    @NotNull
    public final String C() {
        return this.f80010o;
    }

    @NotNull
    public final String D() {
        return this.f80001f;
    }

    public final boolean E() {
        return this.f79999d;
    }

    public final boolean F() {
        return this.f80000e;
    }

    public final void G(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f80002g = str;
    }

    public final void H(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f79998c = str;
    }

    public final void I(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.f79997b = list;
    }

    public final void J(boolean z10) {
        this.f79999d = z10;
    }

    public final void K(boolean z10) {
        this.f80000e = z10;
    }

    public final void L(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f80001f = str;
    }

    @NotNull
    public final Context a() {
        return this.f79996a;
    }

    @NotNull
    public final String b() {
        return this.f80005j;
    }

    @NotNull
    public final String c() {
        return this.f80006k;
    }

    @NotNull
    public final String d() {
        return this.f80007l;
    }

    @NotNull
    public final String e() {
        return this.f80008m;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return f0.g(this.f79996a, eVar.f79996a) && f0.g(this.f79997b, eVar.f79997b) && f0.g(this.f79998c, eVar.f79998c) && this.f79999d == eVar.f79999d && this.f80000e == eVar.f80000e && f0.g(this.f80001f, eVar.f80001f) && f0.g(this.f80002g, eVar.f80002g) && f0.g(this.f80003h, eVar.f80003h) && f0.g(this.f80004i, eVar.f80004i) && f0.g(this.f80005j, eVar.f80005j) && f0.g(this.f80006k, eVar.f80006k) && f0.g(this.f80007l, eVar.f80007l) && f0.g(this.f80008m, eVar.f80008m) && this.f80009n == eVar.f80009n && f0.g(this.f80010o, eVar.f80010o);
    }

    public final boolean f() {
        return this.f80009n;
    }

    @NotNull
    public final String g() {
        return this.f80010o;
    }

    @NotNull
    public final List<String> h() {
        return this.f79997b;
    }

    public int hashCode() {
        int hashCode = ((((this.f79996a.hashCode() * 31) + this.f79997b.hashCode()) * 31) + this.f79998c.hashCode()) * 31;
        boolean z10 = this.f79999d;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f80000e;
        if (z12) {
            z12 = true;
        }
        int hashCode2 = (((((((((((((((((i10 + (z12 ? 1 : 0)) * 31) + this.f80001f.hashCode()) * 31) + this.f80002g.hashCode()) * 31) + this.f80003h.hashCode()) * 31) + this.f80004i.hashCode()) * 31) + this.f80005j.hashCode()) * 31) + this.f80006k.hashCode()) * 31) + this.f80007l.hashCode()) * 31) + this.f80008m.hashCode()) * 31;
        boolean z13 = this.f80009n;
        if (!z13) {
            z11 = z13;
        }
        return ((hashCode2 + (z11 ? 1 : 0)) * 31) + this.f80010o.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f79998c;
    }

    public final boolean j() {
        return this.f79999d;
    }

    public final boolean k() {
        return this.f80000e;
    }

    @NotNull
    public final String l() {
        return this.f80001f;
    }

    @NotNull
    public final String m() {
        return this.f80002g;
    }

    @NotNull
    public final String n() {
        return this.f80003h;
    }

    @NotNull
    public final String o() {
        return this.f80004i;
    }

    @NotNull
    public final e p(@NotNull Context context, @NotNull List<String> list, @NotNull String str, boolean z10, boolean z11, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z12, @NotNull String str10) {
        Context context2 = context;
        f0.p(context2, "context");
        List<String> list2 = list;
        f0.p(list2, "localeList");
        String str11 = str;
        f0.p(str11, "countryCode");
        String str12 = str2;
        f0.p(str12, "terminalId");
        String str13 = str3;
        f0.p(str13, BillingFlowParams.f18123h);
        String str14 = str4;
        f0.p(str14, a.e.f49627a);
        String str15 = str5;
        f0.p(str15, "appPackageName");
        String str16 = str6;
        f0.p(str16, a.e.f49635i);
        String str17 = str7;
        f0.p(str17, "cloudAccessKey");
        String str18 = str8;
        f0.p(str18, "cloudSecretKey");
        String str19 = str9;
        f0.p(str19, "cloudBaseUrl");
        f0.p(str10, a.e.f49631e);
        return new e(context2, list2, str11, z10, z11, str12, str13, str14, str15, str16, str17, str18, str19, z12, str10);
    }

    @NotNull
    public final String r() {
        return this.f80002g;
    }

    @NotNull
    public final String s() {
        return this.f80003h;
    }

    @NotNull
    public final String t() {
        return this.f80004i;
    }

    @NotNull
    public String toString() {
        return "RuContext(context=" + this.f79996a + ", localeList=" + this.f79997b + ", countryCode=" + this.f79998c + ", isNightMode=" + this.f79999d + ", isRTL=" + this.f80000e + ", terminalId=" + this.f80001f + ", accountId=" + this.f80002g + ", appName=" + this.f80003h + ", appPackageName=" + this.f80004i + ", model=" + this.f80005j + ", cloudAccessKey=" + this.f80006k + ", cloudSecretKey=" + this.f80007l + ", cloudBaseUrl=" + this.f80008m + ", logOn=" + this.f80009n + ", netType=" + this.f80010o + ')';
    }

    @NotNull
    public final String u() {
        return this.f80006k;
    }

    @NotNull
    public final String v() {
        return this.f80008m;
    }

    @NotNull
    public final String w() {
        return this.f80007l;
    }

    @NotNull
    public final Context x() {
        return this.f79996a;
    }

    @NotNull
    public final String y() {
        return this.f79998c;
    }

    @NotNull
    public final List<String> z() {
        return this.f79997b;
    }
}
