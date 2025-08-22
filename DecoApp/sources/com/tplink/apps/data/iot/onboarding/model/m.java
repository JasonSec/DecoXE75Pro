package com.tplink.apps.data.iot.onboarding.model;

import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b*\u0010+J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J|\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b!\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b#\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b$\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\nR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b'\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b(\u0010 R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b)\u0010 ¨\u0006,"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/m;", "", "", "a", "b", "c", "d", "e", "", "f", "()Ljava/lang/Boolean;", "g", "h", "i", "deviceId", "owner", "systemMode", "functionType", "ssid", "sync", "syncDeviceMac", "attributes", "provisionerDeviceId", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/iot/onboarding/model/m;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "o", "t", "n", "q", "Ljava/lang/Boolean;", "r", "s", "l", "p", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class m {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28452a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f28453b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f28454c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f28455d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f28456e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final Boolean f28457f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final String f28458g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final String f28459h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final String f28460i;

    public m() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    public m(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.f28452a = str;
        this.f28453b = str2;
        this.f28454c = str3;
        this.f28455d = str4;
        this.f28456e = str5;
        this.f28457f = bool;
        this.f28458g = str6;
        this.f28459h = str7;
        this.f28460i = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ m(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Boolean r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.u r21) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iot.onboarding.model.m.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ m k(m mVar, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, int i10, Object obj) {
        m mVar2 = mVar;
        int i11 = i10;
        return mVar.j((i11 & 1) != 0 ? mVar2.f28452a : str, (i11 & 2) != 0 ? mVar2.f28453b : str2, (i11 & 4) != 0 ? mVar2.f28454c : str3, (i11 & 8) != 0 ? mVar2.f28455d : str4, (i11 & 16) != 0 ? mVar2.f28456e : str5, (i11 & 32) != 0 ? mVar2.f28457f : bool, (i11 & 64) != 0 ? mVar2.f28458g : str6, (i11 & 128) != 0 ? mVar2.f28459h : str7, (i11 & 256) != 0 ? mVar2.f28460i : str8);
    }

    @Nullable
    public final String a() {
        return this.f28452a;
    }

    @Nullable
    public final String b() {
        return this.f28453b;
    }

    @Nullable
    public final String c() {
        return this.f28454c;
    }

    @Nullable
    public final String d() {
        return this.f28455d;
    }

    @Nullable
    public final String e() {
        return this.f28456e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return f0.g(this.f28452a, mVar.f28452a) && f0.g(this.f28453b, mVar.f28453b) && f0.g(this.f28454c, mVar.f28454c) && f0.g(this.f28455d, mVar.f28455d) && f0.g(this.f28456e, mVar.f28456e) && f0.g(this.f28457f, mVar.f28457f) && f0.g(this.f28458g, mVar.f28458g) && f0.g(this.f28459h, mVar.f28459h) && f0.g(this.f28460i, mVar.f28460i);
    }

    @Nullable
    public final Boolean f() {
        return this.f28457f;
    }

    @Nullable
    public final String g() {
        return this.f28458g;
    }

    @Nullable
    public final String h() {
        return this.f28459h;
    }

    public int hashCode() {
        String str = this.f28452a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28453b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28454c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28455d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f28456e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f28457f;
        int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.f28458g;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28459h;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f28460i;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return hashCode8 + i10;
    }

    @Nullable
    public final String i() {
        return this.f28460i;
    }

    @NotNull
    public final m j(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return new m(str, str2, str3, str4, str5, bool, str6, str7, str8);
    }

    @Nullable
    public final String l() {
        return this.f28459h;
    }

    @Nullable
    public final String m() {
        return this.f28452a;
    }

    @Nullable
    public final String n() {
        return this.f28455d;
    }

    @Nullable
    public final String o() {
        return this.f28453b;
    }

    @Nullable
    public final String p() {
        return this.f28460i;
    }

    @Nullable
    public final String q() {
        return this.f28456e;
    }

    @Nullable
    public final Boolean r() {
        return this.f28457f;
    }

    @Nullable
    public final String s() {
        return this.f28458g;
    }

    @Nullable
    public final String t() {
        return this.f28454c;
    }

    @NotNull
    public String toString() {
        return "TssNotifyParams(deviceId=" + this.f28452a + ", owner=" + this.f28453b + ", systemMode=" + this.f28454c + ", functionType=" + this.f28455d + ", ssid=" + this.f28456e + ", sync=" + this.f28457f + ", syncDeviceMac=" + this.f28458g + ", attributes=" + this.f28459h + ", provisionerDeviceId=" + this.f28460i + ')';
    }
}
