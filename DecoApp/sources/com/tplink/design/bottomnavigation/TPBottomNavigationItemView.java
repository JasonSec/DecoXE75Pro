package com.tplink.design.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.j1;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.tplink.design.tooltip.c;

@SuppressLint({"RestrictedApi"})
public class TPBottomNavigationItemView extends BottomNavigationItemView {
    private int I = 2;

    public TPBottomNavigationItemView(@NonNull Context context) {
        super(context);
    }

    private boolean C() {
        int i10 = this.I;
        return i10 == 0 || i10 == 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r3 = r3.obtainStyledAttributes(r4, pb.b.q.TextAppearance);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int B(android.content.Context r3, int r4) {
        /*
            r2 = this;
            r0 = 2
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int[] r1 = pb.b.q.TextAppearance
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1)
            int r4 = pb.b.q.TextAppearance_android_textSize
            android.util.TypedValue r4 = r3.peekValue(r4)
            if (r4 != 0) goto L_0x0013
            return r0
        L_0x0013:
            r3.recycle()
            int r3 = r4.getComplexUnit()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.bottomnavigation.TPBottomNavigationItemView.B(android.content.Context, int):int");
    }

    public void d(@NonNull i iVar, int i10) {
        super.d(iVar, i10);
        j1.a(this, (CharSequence) null);
        if (!C() || getContext().getResources().getConfiguration().fontScale <= 1.0f) {
            c.h(this, (CharSequence) null);
        } else {
            c.h(this, TextUtils.isEmpty(iVar.getTooltipText()) ? iVar.getTitle() : iVar.getTooltipText());
        }
    }

    public void setTextAppearanceInactive(int i10) {
        super.setTextAppearanceInactive(i10);
        this.I = B(getContext(), i10);
    }
}
