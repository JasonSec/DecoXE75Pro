package com.tplink.apps.data.iot.onboarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J+\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/model/h;", "", "", "a", "b", "", "c", "vendorName", "productName", "nodeId", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "g", "J", "f", "()J", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28442a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f28443b;

    /* renamed from: c  reason: collision with root package name */
    private final long f28444c;

    public h(@Nullable String str, @Nullable String str2, long j10) {
        this.f28442a = str;
        this.f28443b = str2;
        this.f28444c = j10;
    }

    public static /* synthetic */ h e(h hVar, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f28442a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f28443b;
        }
        if ((i10 & 4) != 0) {
            j10 = hVar.f28444c;
        }
        return hVar.d(str, str2, j10);
    }

    @Nullable
    public final String a() {
        return this.f28442a;
    }

    @Nullable
    public final String b() {
        return this.f28443b;
    }

    public final long c() {
        return this.f28444c;
    }

    @NotNull
    public final h d(@Nullable String str, @Nullable String str2, long j10) {
        return new h(str, str2, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f28442a, hVar.f28442a) && f0.g(this.f28443b, hVar.f28443b) && this.f28444c == hVar.f28444c;
    }

    public final long f() {
        return this.f28444c;
    }

    @Nullable
    public final String g() {
        return this.f28443b;
    }

    @Nullable
    public final String h() {
        return this.f28442a;
    }

    public int hashCode() {
        String str = this.f28442a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28443b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode + i10) * 31) + Long.hashCode(this.f28444c);
    }

    @NotNull
    public String toString() {
        return "SimpleOnboardingMatterDeviceInfo(vendorName=" + this.f28442a + ", productName=" + this.f28443b + ", nodeId=" + this.f28444c + ')';
    }
}
