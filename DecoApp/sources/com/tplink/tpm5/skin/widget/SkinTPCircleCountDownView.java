package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tplink.tpm5.d;
import com.tplink.tpm5.widget.TPCircleCountDownView;
import skin.support.content.res.e;
import skin.support.widget.h;

public class SkinTPCircleCountDownView extends TPCircleCountDownView implements h {

    /* renamed from: t  reason: collision with root package name */
    private int f79426t = 0;

    /* renamed from: u  reason: collision with root package name */
    private int f79427u = 0;

    /* renamed from: v  reason: collision with root package name */
    private int f79428v = 0;

    public SkinTPCircleCountDownView(Context context) {
        super(context);
    }

    public SkinTPCircleCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.t.TPCircleCountDownView);
        this.f79426t = obtainStyledAttributes.getResourceId(1, 0);
        this.f79427u = obtainStyledAttributes.getResourceId(0, 0);
        this.f79428v = obtainStyledAttributes.getResourceId(2, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    public void applySkin() {
        if (this.f79426t != 0) {
            setInnerCircleColor(e.e(getContext(), this.f79426t));
        }
        if (this.f79427u != 0) {
            setOuterCircleColor(e.e(getContext(), this.f79427u));
        }
        if (this.f79428v != 0) {
            setCircleProgressColor(e.e(getContext(), this.f79428v));
        }
    }
}
