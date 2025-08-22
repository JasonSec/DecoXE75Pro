package com.tplink.apps.data.lan.ip.lanip.model;

import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bD\u0010EJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0004J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0003J|\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\rHÖ\u0001J\u0013\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0004\"\u0004\b$\u0010%R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b7\u0010(\"\u0004\b8\u0010*R$\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010<R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\b=\u0010\u0004\"\u0004\b>\u0010%R$\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/c;", "", "", "a", "()Ljava/lang/Boolean;", "", "b", "Lcom/tplink/apps/data/lan/ip/lanip/model/h;", "c", "Lcom/tplink/apps/data/lan/ip/lanip/model/a;", "d", "e", "f", "", "g", "()Ljava/lang/Integer;", "h", "Lcom/tplink/apps/data/lan/ip/lanip/model/j;", "i", "ipv6Enable", "addressType", "radvdInfo", "dhcpv6Info", "sitePrefixType", "sitePrefix", "sitePrefixLength", "rdnssEnable", "sitePrefixInfo", "j", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/tplink/apps/data/lan/ip/lanip/model/h;Lcom/tplink/apps/data/lan/ip/lanip/model/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/tplink/apps/data/lan/ip/lanip/model/j;)Lcom/tplink/apps/data/lan/ip/lanip/model/c;", "toString", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "n", "w", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "Lcom/tplink/apps/data/lan/ip/lanip/model/h;", "o", "()Lcom/tplink/apps/data/lan/ip/lanip/model/h;", "x", "(Lcom/tplink/apps/data/lan/ip/lanip/model/h;)V", "Lcom/tplink/apps/data/lan/ip/lanip/model/a;", "m", "()Lcom/tplink/apps/data/lan/ip/lanip/model/a;", "v", "(Lcom/tplink/apps/data/lan/ip/lanip/model/a;)V", "t", "C", "q", "z", "Ljava/lang/Integer;", "s", "B", "(Ljava/lang/Integer;)V", "p", "y", "Lcom/tplink/apps/data/lan/ip/lanip/model/j;", "r", "()Lcom/tplink/apps/data/lan/ip/lanip/model/j;", "A", "(Lcom/tplink/apps/data/lan/ip/lanip/model/j;)V", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/tplink/apps/data/lan/ip/lanip/model/h;Lcom/tplink/apps/data/lan/ip/lanip/model/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/tplink/apps/data/lan/ip/lanip/model/j;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28579a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28580b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private h f28581c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a f28582d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f28583e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28584f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Integer f28585g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Boolean f28586h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private j f28587i;

    public c() {
        this((Boolean) null, (String) null, (h) null, (a) null, (String) null, (String) null, (Integer) null, (Boolean) null, (j) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    public c(@Nullable Boolean bool, @Nullable String str, @Nullable h hVar, @Nullable a aVar, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Boolean bool2, @Nullable j jVar) {
        this.f28579a = bool;
        this.f28580b = str;
        this.f28581c = hVar;
        this.f28582d = aVar;
        this.f28583e = str2;
        this.f28584f = str3;
        this.f28585g = num;
        this.f28586h = bool2;
        this.f28587i = jVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(java.lang.Boolean r11, java.lang.String r12, com.tplink.apps.data.lan.ip.lanip.model.h r13, com.tplink.apps.data.lan.ip.lanip.model.a r14, java.lang.String r15, java.lang.String r16, java.lang.Integer r17, java.lang.Boolean r18, com.tplink.apps.data.lan.ip.lanip.model.j r19, int r20, kotlin.jvm.internal.u r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.lanip.model.c.<init>(java.lang.Boolean, java.lang.String, com.tplink.apps.data.lan.ip.lanip.model.h, com.tplink.apps.data.lan.ip.lanip.model.a, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Boolean, com.tplink.apps.data.lan.ip.lanip.model.j, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ c k(c cVar, Boolean bool, String str, h hVar, a aVar, String str2, String str3, Integer num, Boolean bool2, j jVar, int i10, Object obj) {
        c cVar2 = cVar;
        int i11 = i10;
        return cVar.j((i11 & 1) != 0 ? cVar2.f28579a : bool, (i11 & 2) != 0 ? cVar2.f28580b : str, (i11 & 4) != 0 ? cVar2.f28581c : hVar, (i11 & 8) != 0 ? cVar2.f28582d : aVar, (i11 & 16) != 0 ? cVar2.f28583e : str2, (i11 & 32) != 0 ? cVar2.f28584f : str3, (i11 & 64) != 0 ? cVar2.f28585g : num, (i11 & 128) != 0 ? cVar2.f28586h : bool2, (i11 & 256) != 0 ? cVar2.f28587i : jVar);
    }

    public final void A(@Nullable j jVar) {
        this.f28587i = jVar;
    }

    public final void B(@Nullable Integer num) {
        this.f28585g = num;
    }

    public final void C(@Nullable String str) {
        this.f28583e = str;
    }

    @Nullable
    public final Boolean a() {
        return this.f28579a;
    }

    @Nullable
    public final String b() {
        return this.f28580b;
    }

    @Nullable
    public final h c() {
        return this.f28581c;
    }

    @Nullable
    public final a d() {
        return this.f28582d;
    }

    @Nullable
    public final String e() {
        return this.f28583e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28579a, cVar.f28579a) && f0.g(this.f28580b, cVar.f28580b) && f0.g(this.f28581c, cVar.f28581c) && f0.g(this.f28582d, cVar.f28582d) && f0.g(this.f28583e, cVar.f28583e) && f0.g(this.f28584f, cVar.f28584f) && f0.g(this.f28585g, cVar.f28585g) && f0.g(this.f28586h, cVar.f28586h) && f0.g(this.f28587i, cVar.f28587i);
    }

    @Nullable
    public final String f() {
        return this.f28584f;
    }

    @Nullable
    public final Integer g() {
        return this.f28585g;
    }

    @Nullable
    public final Boolean h() {
        return this.f28586h;
    }

    public int hashCode() {
        Boolean bool = this.f28579a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f28580b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.f28581c;
        int hashCode3 = (hashCode2 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        a aVar = this.f28582d;
        int hashCode4 = (hashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str2 = this.f28583e;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28584f;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f28585g;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.f28586h;
        int hashCode8 = (hashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        j jVar = this.f28587i;
        if (jVar != null) {
            i10 = jVar.hashCode();
        }
        return hashCode8 + i10;
    }

    @Nullable
    public final j i() {
        return this.f28587i;
    }

    @NotNull
    public final c j(@Nullable Boolean bool, @Nullable String str, @Nullable h hVar, @Nullable a aVar, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Boolean bool2, @Nullable j jVar) {
        return new c(bool, str, hVar, aVar, str2, str3, num, bool2, jVar);
    }

    @Nullable
    public final String l() {
        return this.f28580b;
    }

    @Nullable
    public final a m() {
        return this.f28582d;
    }

    @Nullable
    public final Boolean n() {
        return this.f28579a;
    }

    @Nullable
    public final h o() {
        return this.f28581c;
    }

    @Nullable
    public final Boolean p() {
        return this.f28586h;
    }

    @Nullable
    public final String q() {
        return this.f28584f;
    }

    @Nullable
    public final j r() {
        return this.f28587i;
    }

    @Nullable
    public final Integer s() {
        return this.f28585g;
    }

    @Nullable
    public final String t() {
        return this.f28583e;
    }

    @NotNull
    public String toString() {
        return "Ipv6(ipv6Enable=" + this.f28579a + ", addressType=" + this.f28580b + ", radvdInfo=" + this.f28581c + ", dhcpv6Info=" + this.f28582d + ", sitePrefixType=" + this.f28583e + ", sitePrefix=" + this.f28584f + ", sitePrefixLength=" + this.f28585g + ", rdnssEnable=" + this.f28586h + ", sitePrefixInfo=" + this.f28587i + ')';
    }

    public final void u(@Nullable String str) {
        this.f28580b = str;
    }

    public final void v(@Nullable a aVar) {
        this.f28582d = aVar;
    }

    public final void w(@Nullable Boolean bool) {
        this.f28579a = bool;
    }

    public final void x(@Nullable h hVar) {
        this.f28581c = hVar;
    }

    public final void y(@Nullable Boolean bool) {
        this.f28586h = bool;
    }

    public final void z(@Nullable String str) {
        this.f28584f = str;
    }
}
