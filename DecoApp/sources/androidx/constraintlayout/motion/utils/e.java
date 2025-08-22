package androidx.constraintlayout.motion.utils;

import android.view.View;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public float f6870a;

    /* renamed from: b  reason: collision with root package name */
    public int f6871b;

    /* renamed from: c  reason: collision with root package name */
    public int f6872c;

    /* renamed from: d  reason: collision with root package name */
    public int f6873d;

    /* renamed from: e  reason: collision with root package name */
    public int f6874e;

    public void a(View view) {
        this.f6871b = view.getLeft();
        this.f6872c = view.getTop();
        this.f6873d = view.getRight();
        this.f6874e = view.getBottom();
        this.f6870a = view.getRotation();
    }

    public int b() {
        return this.f6874e - this.f6872c;
    }

    public int c() {
        return this.f6873d - this.f6871b;
    }
}
