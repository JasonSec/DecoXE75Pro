package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Typeface f24451a;

    /* renamed from: b  reason: collision with root package name */
    private final C0265a f24452b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24453c;

    /* renamed from: com.google.android.material.resources.a$a  reason: collision with other inner class name */
    public interface C0265a {
        void a(Typeface typeface);
    }

    public a(C0265a aVar, Typeface typeface) {
        this.f24451a = typeface;
        this.f24452b = aVar;
    }

    private void d(Typeface typeface) {
        if (!this.f24453c) {
            this.f24452b.a(typeface);
        }
    }

    public void a(int i10) {
        d(this.f24451a);
    }

    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f24453c = true;
    }
}
