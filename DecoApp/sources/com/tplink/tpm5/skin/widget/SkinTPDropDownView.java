package com.tplink.tpm5.skin.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tplink.tpm5.d;
import com.tplink.tpm5.widget.dropdown.TPDropDownView;
import skin.support.content.res.e;
import skin.support.widget.h;

public class SkinTPDropDownView extends TPDropDownView implements h {

    /* renamed from: t  reason: collision with root package name */
    private int f79429t;

    public SkinTPDropDownView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinTPDropDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinTPDropDownView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79429t = 0;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.t.DropDownView, 0, 0);
        this.f79429t = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    @TargetApi(21)
    public SkinTPDropDownView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f79429t = 0;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.t.DropDownView, 0, 0);
        this.f79429t = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    public void applySkin() {
        int b10 = skin.support.widget.d.b(this.f79429t);
        this.f79429t = b10;
        if (b10 != 0) {
            int e10 = e.e(getContext(), this.f79429t);
            this.f79886d.setBackgroundColor(e10);
            this.f79885c.setBackgroundColor(e10);
        }
    }
}
