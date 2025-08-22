package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
class e0 implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f24088a;

    e0(@NonNull ViewGroup viewGroup) {
        this.f24088a = viewGroup.getOverlay();
    }

    public void a(@NonNull Drawable drawable) {
        this.f24088a.add(drawable);
    }

    public void b(@NonNull Drawable drawable) {
        this.f24088a.remove(drawable);
    }

    public void c(@NonNull View view) {
        this.f24088a.add(view);
    }

    public void d(@NonNull View view) {
        this.f24088a.remove(view);
    }
}
