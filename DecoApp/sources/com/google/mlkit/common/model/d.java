package com.google.mlkit.common.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

public abstract class d {

    /* renamed from: e  reason: collision with root package name */
    private static final Map f26335e;
    @VisibleForTesting
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public static final Map f26336f;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f26337a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final BaseModel f26338b;

    /* renamed from: c  reason: collision with root package name */
    private final ModelType f26339c;

    /* renamed from: d  reason: collision with root package name */
    private String f26340d;

    static {
        Class<BaseModel> cls = BaseModel.class;
        f26335e = new EnumMap(cls);
        f26336f = new EnumMap(cls);
    }

    @KeepForSdk
    protected d(@Nullable String str, @Nullable BaseModel baseModel, @NonNull ModelType modelType) {
        Preconditions.checkArgument(TextUtils.isEmpty(str) == (baseModel != null), "One of cloud model name and base model cannot be empty");
        this.f26337a = str;
        this.f26338b = baseModel;
        this.f26339c = modelType;
    }

    @KeepForSdk
    public boolean a(@NonNull String str) {
        BaseModel baseModel = this.f26338b;
        if (baseModel == null) {
            return false;
        }
        return str.equals(f26335e.get(baseModel));
    }

    @NonNull
    @KeepForSdk
    public String b() {
        return this.f26340d;
    }

    @KeepForSdk
    @Nullable
    public String c() {
        return this.f26337a;
    }

    @NonNull
    @KeepForSdk
    public String d() {
        String str = this.f26337a;
        return str != null ? str : (String) f26336f.get(this.f26338b);
    }

    @NonNull
    @KeepForSdk
    public ModelType e() {
        return this.f26339c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Objects.equal(this.f26337a, dVar.f26337a) && Objects.equal(this.f26338b, dVar.f26338b) && Objects.equal(this.f26339c, dVar.f26339c);
    }

    @NonNull
    @KeepForSdk
    public String f() {
        String str = this.f26337a;
        return str != null ? str : "COM.GOOGLE.BASE_".concat(String.valueOf((String) f26336f.get(this.f26338b)));
    }

    @KeepForSdk
    public boolean g() {
        return this.f26338b != null;
    }

    @KeepForSdk
    public void h(@NonNull String str) {
        this.f26340d = str;
    }

    public int hashCode() {
        return Objects.hashCode(this.f26337a, this.f26338b, this.f26339c);
    }

    @NonNull
    public String toString() {
        zzz zzb = zzaa.zzb("RemoteModel");
        zzb.zza("modelName", this.f26337a);
        zzb.zza("baseModel", this.f26338b);
        zzb.zza("modelType", this.f26339c);
        return zzb.toString();
    }
}
