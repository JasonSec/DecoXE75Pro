package com.google.mlkit.common.sdkinternal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final String f26386a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f26387b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26388c;

    /* renamed from: d  reason: collision with root package name */
    private final ModelType f26389d;

    @KeepForSdk
    public l(@NonNull String str, @NonNull Uri uri, @NonNull String str2, @NonNull ModelType modelType) {
        this.f26386a = str;
        this.f26387b = uri;
        this.f26388c = str2;
        this.f26389d = modelType;
    }

    @NonNull
    @KeepForSdk
    public String a() {
        return this.f26388c;
    }

    @NonNull
    @KeepForSdk
    public String b() {
        return this.f26386a;
    }

    @NonNull
    @KeepForSdk
    public ModelType c() {
        return this.f26389d;
    }

    @NonNull
    @KeepForSdk
    public Uri d() {
        return this.f26387b;
    }
}
