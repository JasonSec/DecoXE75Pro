package com.google.mlkit.common.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;

public final class a extends d {

    /* renamed from: g  reason: collision with root package name */
    private final f f26321g;

    /* renamed from: com.google.mlkit.common.model.a$a  reason: collision with other inner class name */
    public static class C0275a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final f f26322a;

        public C0275a(@NonNull f fVar) {
            Preconditions.checkNotNull(fVar);
            this.f26322a = fVar;
        }

        @NonNull
        public a a() {
            return new a(this.f26322a, (g) null);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* synthetic */ a(f fVar, g gVar) {
        super(TextUtils.isEmpty(fVar.a()) ? "no_model_name" : fVar.a(), (BaseModel) null, ModelType.CUSTOM);
        this.f26321g = fVar;
    }

    @NonNull
    @KeepForSdk
    public f i() {
        return this.f26321g;
    }
}
