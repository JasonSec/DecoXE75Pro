package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/j;", "", "", "a", "b", "apSSID", "apEncryptionMode", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28446a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28447b;

    public j(@NotNull String str, @NotNull String str2) {
        f0.p(str, "apSSID");
        f0.p(str2, "apEncryptionMode");
        this.f28446a = str;
        this.f28447b = str2;
    }

    public static /* synthetic */ j d(j jVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jVar.f28446a;
        }
        if ((i10 & 2) != 0) {
            str2 = jVar.f28447b;
        }
        return jVar.c(str, str2);
    }

    @NotNull
    public final String a() {
        return this.f28446a;
    }

    @NotNull
    public final String b() {
        return this.f28447b;
    }

    @NotNull
    public final j c(@NotNull String str, @NotNull String str2) {
        f0.p(str, "apSSID");
        f0.p(str2, "apEncryptionMode");
        return new j(str, str2);
    }

    @NotNull
    public final String e() {
        return this.f28447b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return f0.g(this.f28446a, jVar.f28446a) && f0.g(this.f28447b, jVar.f28447b);
    }

    @NotNull
    public final String f() {
        return this.f28446a;
    }

    public int hashCode() {
        return (this.f28446a.hashCode() * 31) + this.f28447b.hashCode();
    }

    @NotNull
    public String toString() {
        return "TapoDeviceInfoRequest(apSSID=" + this.f28446a + ", apEncryptionMode=" + this.f28447b + ')';
    }
}
