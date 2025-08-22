package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

public class CustomView extends RelativeLayout {

    /* renamed from: e  reason: collision with root package name */
    static final String f20278e = "http://schemas.android.com/apk/res-auto";

    /* renamed from: f  reason: collision with root package name */
    static final String f20279f = "http://schemas.android.com/apk/res/android";

    /* renamed from: a  reason: collision with root package name */
    final int f20280a = Color.parseColor("#E2E2E2");

    /* renamed from: b  reason: collision with root package name */
    int f20281b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f20282c = false;

    /* renamed from: d  reason: collision with root package name */
    boolean f20283d = false;

    public CustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onAnimationEnd() {
        super.onAnimationEnd();
        this.f20283d = false;
    }

    /* access modifiers changed from: protected */
    public void onAnimationStart() {
        super.onAnimationStart();
        this.f20283d = true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20283d) {
            invalidate();
        }
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setBackgroundColor(z10 ? this.f20281b : this.f20280a);
        invalidate();
    }
}
