package com.tplink.tpm5.widget.seekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.d;
import sb.c;

public class TPRatingBar extends LinearLayout {

    /* renamed from: j  reason: collision with root package name */
    private static final int f79928j = 5;

    /* renamed from: a  reason: collision with root package name */
    private Context f79929a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f79930b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f79931c;

    /* renamed from: d  reason: collision with root package name */
    private int f79932d;

    /* renamed from: e  reason: collision with root package name */
    private int f79933e;

    /* renamed from: f  reason: collision with root package name */
    private float f79934f;

    /* renamed from: g  reason: collision with root package name */
    private int f79935g;

    /* renamed from: h  reason: collision with root package name */
    private a f79936h;

    /* renamed from: i  reason: collision with root package name */
    private c f79937i;

    public interface a {
        void a(TPRatingBar tPRatingBar, int i10, boolean z10);
    }

    public TPRatingBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPRatingBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79929a = context;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.t.TPRatingBar);
        this.f79930b = obtainStyledAttributes.getDrawable(3);
        this.f79931c = obtainStyledAttributes.getDrawable(4);
        int integer = obtainStyledAttributes.getInteger(1, 5);
        this.f79932d = integer;
        if (integer <= 0) {
            this.f79932d = 5;
        }
        int integer2 = obtainStyledAttributes.getInteger(0, 0);
        this.f79933e = integer2;
        if (integer2 > this.f79932d) {
            this.f79933e = 0;
        }
        float dimension = obtainStyledAttributes.getDimension(2, 0.0f);
        this.f79934f = dimension;
        this.f79935g = (int) (dimension / 2.0f);
        obtainStyledAttributes.recycle();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(int i10, View view) {
        if (this.f79937i == null) {
            this.f79937i = new c();
        }
        if (!this.f79937i.b(sb.d.b("com/tplink/tpm5/widget/seekbar/TPRatingBar", "lambda$setOnStarClickListener$0", new Object[]{view}))) {
            d(i10 + 1, true);
        }
    }

    private void c(ImageView imageView, int i10) {
        imageView.setOnClickListener(new a(this, i10));
    }

    private void d(int i10, boolean z10) {
        if (i10 != this.f79933e && i10 <= this.f79932d) {
            this.f79933e = i10;
            e();
            a aVar = this.f79936h;
            if (aVar != null) {
                aVar.a(this, this.f79933e, z10);
            }
        }
    }

    private void e() {
        int i10 = this.f79933e - 1;
        int childCount = getChildCount();
        if (i10 <= childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                ((ImageView) getChildAt(i11)).setImageDrawable(i11 <= i10 ? this.f79931c : this.f79930b);
                i11++;
            }
        }
    }

    private void setStarCount(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ImageView imageView = new ImageView(this.f79929a);
            imageView.setImportantForAccessibility(2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 != 0) {
                layoutParams.setMarginStart(this.f79935g);
            }
            if (i11 != i10 - 1) {
                layoutParams.setMarginEnd(this.f79935g);
            }
            c(imageView, i11);
            addView(imageView, layoutParams);
        }
        e();
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        setImportantForAccessibility(1);
        setDescendantFocusability(131072);
        setStarCount(this.f79932d);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (g.q(this.f79929a)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setOnRatingChangeListener(a aVar) {
        this.f79936h = aVar;
    }

    public void setRating(int i10) {
        d(i10, false);
    }
}
