package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J1\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/e;", "", "", "a", "", "b", "c", "d", "originalDeviceType", "isClassADevice", "deviceSSIDPrefix", "deviceType", "e", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Z", "j", "()Z", "g", "h", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28426a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28427b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f28428c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f28429d;

    public e(@NotNull String str, boolean z10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "originalDeviceType");
        f0.p(str2, "deviceSSIDPrefix");
        f0.p(str3, "deviceType");
        this.f28426a = str;
        this.f28427b = z10;
        this.f28428c = str2;
        this.f28429d = str3;
    }

    public static /* synthetic */ e f(e eVar, String str, boolean z10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eVar.f28426a;
        }
        if ((i10 & 2) != 0) {
            z10 = eVar.f28427b;
        }
        if ((i10 & 4) != 0) {
            str2 = eVar.f28428c;
        }
        if ((i10 & 8) != 0) {
            str3 = eVar.f28429d;
        }
        return eVar.e(str, z10, str2, str3);
    }

    @NotNull
    public final String a() {
        return this.f28426a;
    }

    public final boolean b() {
        return this.f28427b;
    }

    @NotNull
    public final String c() {
        return this.f28428c;
    }

    @NotNull
    public final String d() {
        return this.f28429d;
    }

    @NotNull
    public final e e(@NotNull String str, boolean z10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "originalDeviceType");
        f0.p(str2, "deviceSSIDPrefix");
        f0.p(str3, "deviceType");
        return new e(str, z10, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return f0.g(this.f28426a, eVar.f28426a) && this.f28427b == eVar.f28427b && f0.g(this.f28428c, eVar.f28428c) && f0.g(this.f28429d, eVar.f28429d);
    }

    @NotNull
    public final String g() {
        return this.f28428c;
    }

    @NotNull
    public final String h() {
        return this.f28429d;
    }

    public int hashCode() {
        int hashCode = this.f28426a.hashCode() * 31;
        boolean z10 = this.f28427b;
        if (z10) {
            z10 = true;
        }
        return ((((hashCode + (z10 ? 1 : 0)) * 31) + this.f28428c.hashCode()) * 31) + this.f28429d.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f28426a;
    }

    public final boolean j() {
        return this.f28427b;
    }

    @NotNull
    public String toString() {
        return "KasaWifiFindRequestBean(originalDeviceType=" + this.f28426a + ", isClassADevice=" + this.f28427b + ", deviceSSIDPrefix=" + this.f28428c + ", deviceType=" + this.f28429d + ')';
    }
}
