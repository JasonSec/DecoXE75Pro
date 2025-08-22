package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b)\u0010*J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003J]\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001c¨\u0006+"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/g;", "", "", "a", "b", "c", "d", "e", "f", "g", "macAddr", "maskType", "ipAddr", "lanGw", "lanType", "priDns", "sndDns", "h", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "t", "(Ljava/lang/String;)V", "n", "u", "j", "q", "k", "r", "l", "s", "o", "v", "p", "w", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28600a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28601b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28602c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f28603d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f28604e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28605f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28606g;

    public g() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
    }

    public g(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.f28600a = str;
        this.f28601b = str2;
        this.f28602c = str3;
        this.f28603d = str4;
        this.f28604e = str5;
        this.f28605f = str6;
        this.f28606g = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ g(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.lan.ip.lanip.model.g.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ g i(g gVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f28600a;
        }
        if ((i10 & 2) != 0) {
            str2 = gVar.f28601b;
        }
        String str8 = str2;
        if ((i10 & 4) != 0) {
            str3 = gVar.f28602c;
        }
        String str9 = str3;
        if ((i10 & 8) != 0) {
            str4 = gVar.f28603d;
        }
        String str10 = str4;
        if ((i10 & 16) != 0) {
            str5 = gVar.f28604e;
        }
        String str11 = str5;
        if ((i10 & 32) != 0) {
            str6 = gVar.f28605f;
        }
        String str12 = str6;
        if ((i10 & 64) != 0) {
            str7 = gVar.f28606g;
        }
        return gVar.h(str, str8, str9, str10, str11, str12, str7);
    }

    @Nullable
    public final String a() {
        return this.f28600a;
    }

    @Nullable
    public final String b() {
        return this.f28601b;
    }

    @Nullable
    public final String c() {
        return this.f28602c;
    }

    @Nullable
    public final String d() {
        return this.f28603d;
    }

    @Nullable
    public final String e() {
        return this.f28604e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return f0.g(this.f28600a, gVar.f28600a) && f0.g(this.f28601b, gVar.f28601b) && f0.g(this.f28602c, gVar.f28602c) && f0.g(this.f28603d, gVar.f28603d) && f0.g(this.f28604e, gVar.f28604e) && f0.g(this.f28605f, gVar.f28605f) && f0.g(this.f28606g, gVar.f28606g);
    }

    @Nullable
    public final String f() {
        return this.f28605f;
    }

    @Nullable
    public final String g() {
        return this.f28606g;
    }

    @NotNull
    public final g h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        return new g(str, str2, str3, str4, str5, str6, str7);
    }

    public int hashCode() {
        String str = this.f28600a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28601b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28602c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28603d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f28604e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f28605f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28606g;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return hashCode6 + i10;
    }

    @Nullable
    public final String j() {
        return this.f28602c;
    }

    @Nullable
    public final String k() {
        return this.f28603d;
    }

    @Nullable
    public final String l() {
        return this.f28604e;
    }

    @Nullable
    public final String m() {
        return this.f28600a;
    }

    @Nullable
    public final String n() {
        return this.f28601b;
    }

    @Nullable
    public final String o() {
        return this.f28605f;
    }

    @Nullable
    public final String p() {
        return this.f28606g;
    }

    public final void q(@Nullable String str) {
        this.f28602c = str;
    }

    public final void r(@Nullable String str) {
        this.f28603d = str;
    }

    public final void s(@Nullable String str) {
        this.f28604e = str;
    }

    public final void t(@Nullable String str) {
        this.f28600a = str;
    }

    @NotNull
    public String toString() {
        return "LanSettingParam(macAddr=" + this.f28600a + ", maskType=" + this.f28601b + ", ipAddr=" + this.f28602c + ", lanGw=" + this.f28603d + ", lanType=" + this.f28604e + ", priDns=" + this.f28605f + ", sndDns=" + this.f28606g + ')';
    }

    public final void u(@Nullable String str) {
        this.f28601b = str;
    }

    public final void v(@Nullable String str) {
        this.f28605f = str;
    }

    public final void w(@Nullable String str) {
        this.f28606g = str;
    }
}
