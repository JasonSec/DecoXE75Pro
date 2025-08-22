package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class r extends f {
    public r(Context context) {
        super(context);
    }

    @NonNull
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVar = (i) a(i10, i11, i12, charSequence);
        t tVar = new t(x(), this, iVar);
        iVar.A(tVar);
        return tVar;
    }
}
