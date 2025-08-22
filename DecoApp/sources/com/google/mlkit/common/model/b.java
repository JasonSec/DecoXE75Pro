package com.google.mlkit.common.model;

import android.annotation.TargetApi;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.common.internal.Objects;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f26323a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f26324b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f26325a = false;

        /* renamed from: b  reason: collision with root package name */
        private boolean f26326b = false;

        @NonNull
        public b a() {
            return new b(this.f26325a, this.f26326b, (h) null);
        }

        @RequiresApi(24)
        @TargetApi(24)
        @NonNull
        public a b() {
            this.f26325a = true;
            return this;
        }

        @NonNull
        public a c() {
            this.f26326b = true;
            return this;
        }
    }

    /* synthetic */ b(boolean z10, boolean z11, h hVar) {
        this.f26323a = z10;
        this.f26324b = z11;
    }

    public boolean a() {
        return this.f26323a;
    }

    public boolean b() {
        return this.f26324b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f26323a == bVar.f26323a && this.f26324b == bVar.f26324b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f26323a), Boolean.valueOf(this.f26324b));
    }
}
