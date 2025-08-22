package com.tplink.apps.network.cloud.nbu.model.homecare;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconParams;", "", "android", "", "(Ljava/lang/String;)V", "getAndroid", "()Ljava/lang/String;", "setAndroid", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DpiAppIconParams {
    @Nullable

    /* renamed from: android  reason: collision with root package name */
    private String f43829android;

    public DpiAppIconParams() {
        this((String) null, 1, (u) null);
    }

    public DpiAppIconParams(@Nullable String str) {
        this.f43829android = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiAppIconParams(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ DpiAppIconParams copy$default(DpiAppIconParams dpiAppIconParams, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dpiAppIconParams.f43829android;
        }
        return dpiAppIconParams.copy(str);
    }

    @Nullable
    public final String component1() {
        return this.f43829android;
    }

    @NotNull
    public final DpiAppIconParams copy(@Nullable String str) {
        return new DpiAppIconParams(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DpiAppIconParams) && f0.g(this.f43829android, ((DpiAppIconParams) obj).f43829android);
    }

    @Nullable
    public final String getAndroid() {
        return this.f43829android;
    }

    public int hashCode() {
        String str = this.f43829android;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setAndroid(@Nullable String str) {
        this.f43829android = str;
    }

    @NotNull
    public String toString() {
        return "DpiAppIconParams(android=" + this.f43829android + ')';
    }
}
