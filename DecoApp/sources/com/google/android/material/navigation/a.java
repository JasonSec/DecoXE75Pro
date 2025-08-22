package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends f {
    @NonNull
    private final Class<?> Q;
    private final int R;

    public a(@NonNull Context context, @NonNull Class<?> cls, int i10) {
        super(context);
        this.Q = cls;
        this.R = i10;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public MenuItem a(int i10, int i11, int i12, @NonNull CharSequence charSequence) {
        if (size() + 1 <= this.R) {
            m0();
            MenuItem a10 = super.a(i10, i11, i12, charSequence);
            if (a10 instanceof i) {
                ((i) a10).w(true);
            }
            l0();
            return a10;
        }
        String simpleName = this.Q.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.R + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @NonNull
    public SubMenu addSubMenu(int i10, int i11, int i12, @NonNull CharSequence charSequence) {
        throw new UnsupportedOperationException(this.Q.getSimpleName() + " does not support submenus");
    }

    public int n0() {
        return this.R;
    }
}
