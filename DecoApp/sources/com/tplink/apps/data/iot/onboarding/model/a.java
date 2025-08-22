package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\u0004HÆ\u0003JE\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0004HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b¨\u0006\""}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/a;", "", "", "a", "", "b", "c", "d", "e", "f", "isTapoDevice", "serviceUUID", "originalDeviceType", "deviceType", "isClassADevice", "deviceSSIDPrefix", "g", "toString", "", "hashCode", "other", "equals", "Z", "n", "()Z", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "k", "j", "m", "i", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f28413a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28414b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f28415c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f28416d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f28417e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f28418f;

    public a(boolean z10, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z11, @NotNull String str4) {
        f0.p(str, "serviceUUID");
        f0.p(str2, "originalDeviceType");
        f0.p(str3, "deviceType");
        f0.p(str4, "deviceSSIDPrefix");
        this.f28413a = z10;
        this.f28414b = str;
        this.f28415c = str2;
        this.f28416d = str3;
        this.f28417e = z11;
        this.f28418f = str4;
    }

    public static /* synthetic */ a h(a aVar, boolean z10, String str, String str2, String str3, boolean z11, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f28413a;
        }
        if ((i10 & 2) != 0) {
            str = aVar.f28414b;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = aVar.f28415c;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = aVar.f28416d;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            z11 = aVar.f28417e;
        }
        boolean z12 = z11;
        if ((i10 & 32) != 0) {
            str4 = aVar.f28418f;
        }
        return aVar.g(z10, str5, str6, str7, z12, str4);
    }

    public final boolean a() {
        return this.f28413a;
    }

    @NotNull
    public final String b() {
        return this.f28414b;
    }

    @NotNull
    public final String c() {
        return this.f28415c;
    }

    @NotNull
    public final String d() {
        return this.f28416d;
    }

    public final boolean e() {
        return this.f28417e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28413a == aVar.f28413a && f0.g(this.f28414b, aVar.f28414b) && f0.g(this.f28415c, aVar.f28415c) && f0.g(this.f28416d, aVar.f28416d) && this.f28417e == aVar.f28417e && f0.g(this.f28418f, aVar.f28418f);
    }

    @NotNull
    public final String f() {
        return this.f28418f;
    }

    @NotNull
    public final a g(boolean z10, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z11, @NotNull String str4) {
        f0.p(str, "serviceUUID");
        f0.p(str2, "originalDeviceType");
        f0.p(str3, "deviceType");
        f0.p(str4, "deviceSSIDPrefix");
        return new a(z10, str, str2, str3, z11, str4);
    }

    public int hashCode() {
        boolean z10 = this.f28413a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode = (((((((z10 ? 1 : 0) * true) + this.f28414b.hashCode()) * 31) + this.f28415c.hashCode()) * 31) + this.f28416d.hashCode()) * 31;
        boolean z12 = this.f28417e;
        if (!z12) {
            z11 = z12;
        }
        return ((hashCode + (z11 ? 1 : 0)) * 31) + this.f28418f.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f28418f;
    }

    @NotNull
    public final String j() {
        return this.f28416d;
    }

    @NotNull
    public final String k() {
        return this.f28415c;
    }

    @NotNull
    public final String l() {
        return this.f28414b;
    }

    public final boolean m() {
        return this.f28417e;
    }

    public final boolean n() {
        return this.f28413a;
    }

    @NotNull
    public String toString() {
        return "IoTBLEFindRequestBean(isTapoDevice=" + this.f28413a + ", serviceUUID=" + this.f28414b + ", originalDeviceType=" + this.f28415c + ", deviceType=" + this.f28416d + ", isClassADevice=" + this.f28417e + ", deviceSSIDPrefix=" + this.f28418f + ')';
    }
}
