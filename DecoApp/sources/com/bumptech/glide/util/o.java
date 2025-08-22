package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.g;
import com.bumptech.glide.request.target.f;
import java.util.Arrays;

public class o<T> implements g.b<T>, com.bumptech.glide.request.target.o {

    /* renamed from: a  reason: collision with root package name */
    private int[] f19853a;

    /* renamed from: b  reason: collision with root package name */
    private a f19854b;

    static final class a extends f<View, Object> {
        a(@NonNull View view) {
            super(view);
        }

        /* access modifiers changed from: protected */
        public void g(@Nullable Drawable drawable) {
        }

        public void k(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.f<? super Object> fVar) {
        }

        public void n(@Nullable Drawable drawable) {
        }
    }

    public o() {
    }

    public o(@NonNull View view) {
        a aVar = new a(view);
        this.f19854b = aVar;
        aVar.q(this);
    }

    @Nullable
    public int[] a(@NonNull T t10, int i10, int i11) {
        int[] iArr = this.f19853a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public void b(@NonNull View view) {
        if (this.f19853a == null && this.f19854b == null) {
            a aVar = new a(view);
            this.f19854b = aVar;
            aVar.q(this);
        }
    }

    public void e(int i10, int i11) {
        this.f19853a = new int[]{i10, i11};
        this.f19854b = null;
    }
}
