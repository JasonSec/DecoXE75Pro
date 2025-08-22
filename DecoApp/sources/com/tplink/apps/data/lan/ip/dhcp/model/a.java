package com.tplink.apps.data.lan.ip.dhcp.model;

import fr.bmartel.protocol.http.utils.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b;\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bH\u0010IJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J¢\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\t\u0010!\u001a\u00020\u0004HÖ\u0001J\t\u0010\"\u001a\u00020\u000fHÖ\u0001J\u0013\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b4\u0010,\"\u0004\b5\u0010.R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010*\u001a\u0004\b8\u0010,\"\u0004\b9\u0010.R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010*\u001a\u0004\b:\u0010,\"\u0004\b;\u0010.R$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b<\u0010,\"\u0004\b=\u0010.R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b>\u0010,\"\u0004\b?\u0010.R$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010*\u001a\u0004\b@\u0010,\"\u0004\bA\u0010.R$\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010B\u001a\u0004\bC\u0010\u0011\"\u0004\bD\u0010ER$\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010B\u001a\u0004\bF\u0010\u0011\"\u0004\bG\u0010E¨\u0006J"}, d2 = {"Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "", "", "a", "", "e", "", "f", "g", "h", "i", "j", "k", "l", "b", "", "c", "()Ljava/lang/Integer;", "d", "enable", "enableInAPMode", "supportModeList", "dhcpMode", "remoteServerAddress", "startIp", "endIp", "gateway", "dns1", "dns2", "leaseTime", "ipAmountInUse", "m", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "toString", "hashCode", "other", "equals", "Z", "r", "()Z", "D", "(Z)V", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "E", "(Ljava/lang/String;)V", "Ljava/util/List;", "z", "()Ljava/util/List;", "L", "(Ljava/util/List;)V", "o", "A", "x", "J", "y", "K", "t", "F", "u", "G", "p", "B", "q", "C", "Ljava/lang/Integer;", "w", "I", "(Ljava/lang/Integer;)V", "v", "H", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f28539a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28540b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<String> f28541c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f28542d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f28543e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28544f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28545g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f28546h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f28547i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f28548j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Integer f28549k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Integer f28550l;

    public a() {
        this(false, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, c.f80366b, (u) null);
    }

    public a(boolean z10, @Nullable String str, @Nullable List<String> list, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(str2, "dhcpMode");
        this.f28539a = z10;
        this.f28540b = str;
        this.f28541c = list;
        this.f28542d = str2;
        this.f28543e = str3;
        this.f28544f = str4;
        this.f28545g = str5;
        this.f28546h = str6;
        this.f28547i = str7;
        this.f28548j = str8;
        this.f28549k = num;
        this.f28550l = num2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(boolean r14, java.lang.String r15, java.util.List r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.Integer r24, java.lang.Integer r25, int r26, kotlin.jvm.internal.u r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r14
        L_0x0009:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0010
            r2 = r3
            goto L_0x0011
        L_0x0010:
            r2 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0024
            java.lang.String r4 = "off"
            java.lang.String r5 = "auto"
            java.lang.String r6 = "on"
            java.lang.String[] r4 = new java.lang.String[]{r6, r4, r5}
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.M(r4)
            goto L_0x0026
        L_0x0024:
            r4 = r16
        L_0x0026:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x002d
            java.lang.String r5 = "dhcp_server"
            goto L_0x002f
        L_0x002d:
            r5 = r17
        L_0x002f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0035
            r6 = r3
            goto L_0x0037
        L_0x0035:
            r6 = r18
        L_0x0037:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x003d
            r7 = r3
            goto L_0x003f
        L_0x003d:
            r7 = r19
        L_0x003f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0045
            r8 = r3
            goto L_0x0047
        L_0x0045:
            r8 = r20
        L_0x0047:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x004d
            r9 = r3
            goto L_0x004f
        L_0x004d:
            r9 = r21
        L_0x004f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0055
            r10 = r3
            goto L_0x0057
        L_0x0055:
            r10 = r22
        L_0x0057:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x005d
            r11 = r3
            goto L_0x005f
        L_0x005d:
            r11 = r23
        L_0x005f:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0065
            r12 = r3
            goto L_0x0067
        L_0x0065:
            r12 = r24
        L_0x0067:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            r3 = r25
        L_0x006e:
            r14 = r13
            r15 = r1
            r16 = r2
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.dhcp.model.a.<init>(boolean, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a n(a aVar, boolean z10, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Integer num2, int i10, Object obj) {
        a aVar2 = aVar;
        int i11 = i10;
        return aVar.m((i11 & 1) != 0 ? aVar2.f28539a : z10, (i11 & 2) != 0 ? aVar2.f28540b : str, (i11 & 4) != 0 ? aVar2.f28541c : list, (i11 & 8) != 0 ? aVar2.f28542d : str2, (i11 & 16) != 0 ? aVar2.f28543e : str3, (i11 & 32) != 0 ? aVar2.f28544f : str4, (i11 & 64) != 0 ? aVar2.f28545g : str5, (i11 & 128) != 0 ? aVar2.f28546h : str6, (i11 & 256) != 0 ? aVar2.f28547i : str7, (i11 & 512) != 0 ? aVar2.f28548j : str8, (i11 & 1024) != 0 ? aVar2.f28549k : num, (i11 & 2048) != 0 ? aVar2.f28550l : num2);
    }

    public final void A(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28542d = str;
    }

    public final void B(@Nullable String str) {
        this.f28547i = str;
    }

    public final void C(@Nullable String str) {
        this.f28548j = str;
    }

    public final void D(boolean z10) {
        this.f28539a = z10;
    }

    public final void E(@Nullable String str) {
        this.f28540b = str;
    }

    public final void F(@Nullable String str) {
        this.f28545g = str;
    }

    public final void G(@Nullable String str) {
        this.f28546h = str;
    }

    public final void H(@Nullable Integer num) {
        this.f28550l = num;
    }

    public final void I(@Nullable Integer num) {
        this.f28549k = num;
    }

    public final void J(@Nullable String str) {
        this.f28543e = str;
    }

    public final void K(@Nullable String str) {
        this.f28544f = str;
    }

    public final void L(@Nullable List<String> list) {
        this.f28541c = list;
    }

    public final boolean a() {
        return this.f28539a;
    }

    @Nullable
    public final String b() {
        return this.f28548j;
    }

    @Nullable
    public final Integer c() {
        return this.f28549k;
    }

    @Nullable
    public final Integer d() {
        return this.f28550l;
    }

    @Nullable
    public final String e() {
        return this.f28540b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28539a == aVar.f28539a && f0.g(this.f28540b, aVar.f28540b) && f0.g(this.f28541c, aVar.f28541c) && f0.g(this.f28542d, aVar.f28542d) && f0.g(this.f28543e, aVar.f28543e) && f0.g(this.f28544f, aVar.f28544f) && f0.g(this.f28545g, aVar.f28545g) && f0.g(this.f28546h, aVar.f28546h) && f0.g(this.f28547i, aVar.f28547i) && f0.g(this.f28548j, aVar.f28548j) && f0.g(this.f28549k, aVar.f28549k) && f0.g(this.f28550l, aVar.f28550l);
    }

    @Nullable
    public final List<String> f() {
        return this.f28541c;
    }

    @NotNull
    public final String g() {
        return this.f28542d;
    }

    @Nullable
    public final String h() {
        return this.f28543e;
    }

    public int hashCode() {
        boolean z10 = this.f28539a;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.f28540b;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.f28541c;
        int hashCode2 = (((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f28542d.hashCode()) * 31;
        String str2 = this.f28543e;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28544f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28545g;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f28546h;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f28547i;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28548j;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.f28549k;
        int hashCode9 = (hashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f28550l;
        if (num2 != null) {
            i11 = num2.hashCode();
        }
        return hashCode9 + i11;
    }

    @Nullable
    public final String i() {
        return this.f28544f;
    }

    @Nullable
    public final String j() {
        return this.f28545g;
    }

    @Nullable
    public final String k() {
        return this.f28546h;
    }

    @Nullable
    public final String l() {
        return this.f28547i;
    }

    @NotNull
    public final a m(boolean z10, @Nullable String str, @Nullable List<String> list, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable Integer num2) {
        String str9 = str2;
        f0.p(str9, "dhcpMode");
        return new a(z10, str, list, str9, str3, str4, str5, str6, str7, str8, num, num2);
    }

    @NotNull
    public final String o() {
        return this.f28542d;
    }

    @Nullable
    public final String p() {
        return this.f28547i;
    }

    @Nullable
    public final String q() {
        return this.f28548j;
    }

    public final boolean r() {
        return this.f28539a;
    }

    @Nullable
    public final String s() {
        return this.f28540b;
    }

    @Nullable
    public final String t() {
        return this.f28545g;
    }

    @NotNull
    public String toString() {
        return "DHCPServerBean(enable=" + this.f28539a + ", enableInAPMode=" + this.f28540b + ", supportModeList=" + this.f28541c + ", dhcpMode=" + this.f28542d + ", remoteServerAddress=" + this.f28543e + ", startIp=" + this.f28544f + ", endIp=" + this.f28545g + ", gateway=" + this.f28546h + ", dns1=" + this.f28547i + ", dns2=" + this.f28548j + ", leaseTime=" + this.f28549k + ", ipAmountInUse=" + this.f28550l + ')';
    }

    @Nullable
    public final String u() {
        return this.f28546h;
    }

    @Nullable
    public final Integer v() {
        return this.f28550l;
    }

    @Nullable
    public final Integer w() {
        return this.f28549k;
    }

    @Nullable
    public final String x() {
        return this.f28543e;
    }

    @Nullable
    public final String y() {
        return this.f28544f;
    }

    @Nullable
    public final List<String> z() {
        return this.f28541c;
    }
}
