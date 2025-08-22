package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.concurrent.Executor;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f26512a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f26513b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Executor f26514c;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f26515a = 0;

        /* renamed from: b  reason: collision with root package name */
        private boolean f26516b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Executor f26517c;

        @NonNull
        public b a() {
            return new b(this.f26515a, this.f26516b, this.f26517c, (e) null);
        }

        @NonNull
        public a b() {
            this.f26516b = true;
            return this;
        }

        @NonNull
        public a c(@Barcode.BarcodeFormat int i10, @Barcode.BarcodeFormat @NonNull int... iArr) {
            this.f26515a = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.f26515a = i11 | this.f26515a;
                }
            }
            return this;
        }

        @NonNull
        public a d(@NonNull Executor executor) {
            this.f26517c = executor;
            return this;
        }
    }

    /* synthetic */ b(int i10, boolean z10, Executor executor, e eVar) {
        this.f26512a = i10;
        this.f26513b = z10;
        this.f26514c = executor;
    }

    public final int a() {
        return this.f26512a;
    }

    @Nullable
    public final Executor b() {
        return this.f26514c;
    }

    public final boolean c() {
        return this.f26513b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f26512a == bVar.f26512a && this.f26513b == bVar.f26513b && Objects.equal(this.f26514c, bVar.f26514c);
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f26512a), Boolean.valueOf(this.f26513b), this.f26514c);
    }
}
