package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.animation.b;
import java.util.Iterator;
import java.util.List;

class c extends WindowInsetsAnimationCompat.Callback {

    /* renamed from: e  reason: collision with root package name */
    private final View f22971e;

    /* renamed from: f  reason: collision with root package name */
    private int f22972f;

    /* renamed from: g  reason: collision with root package name */
    private int f22973g;

    /* renamed from: h  reason: collision with root package name */
    private final int[] f22974h = new int[2];

    public c(View view) {
        super(0);
        this.f22971e = view;
    }

    public void b(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f22971e.setTranslationY(0.0f);
    }

    public void c(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f22971e.getLocationOnScreen(this.f22974h);
        this.f22972f = this.f22974h[1];
    }

    @NonNull
    public WindowInsetsCompat d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
        Iterator<WindowInsetsAnimationCompat> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            WindowInsetsAnimationCompat next = it2.next();
            if ((next.f() & WindowInsetsCompat.Type.d()) != 0) {
                this.f22971e.setTranslationY((float) b.c(this.f22973g, 0, next.d()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @NonNull
    public WindowInsetsAnimationCompat.a e(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull WindowInsetsAnimationCompat.a aVar) {
        this.f22971e.getLocationOnScreen(this.f22974h);
        int i10 = this.f22972f - this.f22974h[1];
        this.f22973g = i10;
        this.f22971e.setTranslationY((float) i10);
        return aVar;
    }
}
