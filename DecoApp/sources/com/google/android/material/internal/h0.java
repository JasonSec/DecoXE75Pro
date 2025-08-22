package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
class h0 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f24112a;

    h0(@NonNull View view) {
        this.f24112a = view.getOverlay();
    }

    public void a(@NonNull Drawable drawable) {
        this.f24112a.add(drawable);
    }

    public void b(@NonNull Drawable drawable) {
        this.f24112a.remove(drawable);
    }
}
