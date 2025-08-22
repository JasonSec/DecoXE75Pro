package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.annotation.NonNull;
import androidx.vectordrawable.graphics.drawable.b;

abstract class h<T extends Animator> {

    /* renamed from: a  reason: collision with root package name */
    protected i f24414a;

    /* renamed from: b  reason: collision with root package name */
    protected final float[] f24415b;

    /* renamed from: c  reason: collision with root package name */
    protected final int[] f24416c;

    protected h(int i10) {
        this.f24415b = new float[(i10 * 2)];
        this.f24416c = new int[i10];
    }

    /* access modifiers changed from: package-private */
    public abstract void a();

    /* access modifiers changed from: protected */
    public float b(int i10, int i11, int i12) {
        return ((float) (i10 - i11)) / ((float) i12);
    }

    public abstract void c();

    public abstract void d(@NonNull b.a aVar);

    /* access modifiers changed from: protected */
    public void e(@NonNull i iVar) {
        this.f24414a = iVar;
    }

    /* access modifiers changed from: package-private */
    public abstract void f();

    /* access modifiers changed from: package-private */
    public abstract void g();

    public abstract void h();
}
