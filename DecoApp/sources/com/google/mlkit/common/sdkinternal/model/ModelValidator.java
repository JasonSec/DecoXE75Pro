package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.model.d;
import java.io.File;

@KeepForSdk
public interface ModelValidator {

    @KeepForSdk
    public static class ValidationResult {
        @NonNull
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final ValidationResult f26399c = new ValidationResult(ErrorCode.OK, (String) null);

        /* renamed from: a  reason: collision with root package name */
        private final ErrorCode f26400a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26401b;

        @KeepForSdk
        public enum ErrorCode {
            OK,
            TFLITE_VERSION_INCOMPATIBLE,
            MODEL_FORMAT_INVALID
        }

        @KeepForSdk
        public ValidationResult(@NonNull ErrorCode errorCode, @Nullable String str) {
            this.f26400a = errorCode;
            this.f26401b = str;
        }

        @NonNull
        @KeepForSdk
        public ErrorCode a() {
            return this.f26400a;
        }

        @KeepForSdk
        @Nullable
        public String b() {
            return this.f26401b;
        }

        @KeepForSdk
        public boolean c() {
            return this.f26400a == ErrorCode.OK;
        }
    }

    @NonNull
    @KeepForSdk
    ValidationResult a(@NonNull File file, @NonNull d dVar);
}
