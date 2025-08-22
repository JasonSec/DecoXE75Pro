package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.c;

final class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19546a;

    /* renamed from: b  reason: collision with root package name */
    final c.a f19547b;

    e(@NonNull Context context, @NonNull c.a aVar) {
        this.f19546a = context.getApplicationContext();
        this.f19547b = aVar;
    }

    private void b() {
        u.a(this.f19546a).d(this.f19547b);
    }

    private void c() {
        u.a(this.f19546a).f(this.f19547b);
    }

    public void onDestroy() {
    }

    public void onStart() {
        b();
    }

    public void onStop() {
        c();
    }
}
