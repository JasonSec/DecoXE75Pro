package com.google.mlkit.vision.text.pipeline;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
public abstract class b {

    @KeepForSdk
    public static abstract class a {
        @NonNull
        @KeepForSdk
        public abstract b a();

        /* access modifiers changed from: package-private */
        @KeepForSdk
        public abstract a b(String str);

        @NonNull
        @KeepForSdk
        public abstract a c(@NonNull String str);

        @NonNull
        @KeepForSdk
        public abstract a d(@NonNull String str);
    }

    @NonNull
    @KeepForSdk
    public static a a(@NonNull String str, @Nullable String str2, @NonNull String str3) {
        e eVar = new e();
        eVar.b(str);
        if (str2 == null) {
            str2 = "mlkit-google-ocr-models";
        }
        eVar.d(str2);
        eVar.c(str3);
        return eVar;
    }

    /* access modifiers changed from: package-private */
    public abstract String b();

    /* access modifiers changed from: package-private */
    public abstract String c();

    /* access modifiers changed from: package-private */
    public abstract String d();
}
