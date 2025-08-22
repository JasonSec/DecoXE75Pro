package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;

public abstract class f {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f26344a;

    @KeepForSdk
    protected f(@Nullable String str) {
        this.f26344a = str;
    }

    @Nullable
    public final String a() {
        return this.f26344a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!obj.getClass().equals(getClass())) {
            return false;
        }
        return Objects.equal(this.f26344a, ((f) obj).f26344a);
    }

    public int hashCode() {
        return Objects.hashCode(this.f26344a);
    }

    @NonNull
    public String toString() {
        zzz zzb = zzaa.zzb("RemoteModelSource");
        zzb.zza("firebaseModelName", this.f26344a);
        return zzb.toString();
    }
}
