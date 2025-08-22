package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.resources.d;
import com.google.android.material.resources.f;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class y {

    /* renamed from: a  reason: collision with root package name */
    private final TextPaint f24190a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    private final f f24191b = new a();

    /* renamed from: c  reason: collision with root package name */
    private float f24192c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f24193d = true;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public WeakReference<b> f24194e = new WeakReference<>((Object) null);
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private d f24195f;

    class a extends f {
        a() {
        }

        public void a(int i10) {
            boolean unused = y.this.f24193d = true;
            b bVar = (b) y.this.f24194e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        public void b(@NonNull Typeface typeface, boolean z10) {
            if (!z10) {
                boolean unused = y.this.f24193d = true;
                b bVar = (b) y.this.f24194e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    public interface b {
        void a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public y(@Nullable b bVar) {
        h(bVar);
    }

    private float c(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f24190a.measureText(charSequence, 0, charSequence.length());
    }

    @Nullable
    public d d() {
        return this.f24195f;
    }

    @NonNull
    public TextPaint e() {
        return this.f24190a;
    }

    public float f(String str) {
        if (!this.f24193d) {
            return this.f24192c;
        }
        float c10 = c(str);
        this.f24192c = c10;
        this.f24193d = false;
        return c10;
    }

    public boolean g() {
        return this.f24193d;
    }

    public void h(@Nullable b bVar) {
        this.f24194e = new WeakReference<>(bVar);
    }

    public void i(@Nullable d dVar, Context context) {
        if (this.f24195f != dVar) {
            this.f24195f = dVar;
            if (dVar != null) {
                dVar.o(context, this.f24190a, this.f24191b);
                b bVar = this.f24194e.get();
                if (bVar != null) {
                    this.f24190a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f24190a, this.f24191b);
                this.f24193d = true;
            }
            b bVar2 = this.f24194e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void j(boolean z10) {
        this.f24193d = z10;
    }

    public void k(Context context) {
        this.f24195f.n(context, this.f24190a, this.f24191b);
    }
}
