package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView;
import com.tplink.tpm5.d;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.h;

public class SkinCirqueTimePickerClockView extends CirqueTimePickerClockView implements h {
    private int E3;
    private int E4;
    private int M3;
    private int O2;
    private int V2;

    /* renamed from: w3  reason: collision with root package name */
    private int f79422w3;

    /* renamed from: y2  reason: collision with root package name */
    private final a f79423y2;

    public SkinCirqueTimePickerClockView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinCirqueTimePickerClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCirqueTimePickerClockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.O2 = 0;
        this.V2 = 0;
        this.f79422w3 = 0;
        this.E3 = 0;
        this.M3 = 0;
        this.E4 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.t.CirqueTimePickerClockView);
        this.O2 = obtainStyledAttributes.getResourceId(9, 0);
        this.V2 = obtainStyledAttributes.getResourceId(5, 0);
        this.f79422w3 = obtainStyledAttributes.getResourceId(0, 0);
        this.E3 = obtainStyledAttributes.getResourceId(2, 0);
        this.M3 = obtainStyledAttributes.getResourceId(1, 0);
        this.E4 = obtainStyledAttributes.getResourceId(3, 0);
        obtainStyledAttributes.recycle();
        applySkin();
        a aVar = new a(this);
        this.f79423y2 = aVar;
        aVar.d(attributeSet, i10);
    }

    public void applySkin() {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (!(this.O2 == 0 || (bitmapDrawable2 = (BitmapDrawable) e.g(getContext(), this.O2)) == null)) {
            Bitmap bitmap = bitmapDrawable2.getBitmap();
            int i10 = this.f37525z;
            this.A = l(bitmap, i10, i10);
        }
        if (!(this.V2 == 0 || (bitmapDrawable = (BitmapDrawable) e.g(getContext(), this.V2)) == null)) {
            Bitmap bitmap2 = bitmapDrawable.getBitmap();
            int i11 = this.f37525z;
            this.B = l(bitmap2, i11, i11);
        }
        if (this.f79422w3 != 0) {
            setTextColor(e.e(getContext(), this.f79422w3));
        }
        if (this.E3 != 0) {
            setArcStartColor(e.e(getContext(), this.E3));
        }
        if (this.M3 != 0) {
            setArcEndColor(e.e(getContext(), this.M3));
        }
        if (this.E4 != 0) {
            setDegreeTextColor(e.e(getContext(), this.E4));
        }
        a aVar = this.f79423y2;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setBackgroundResource(int i10) {
        a aVar = this.f79423y2;
        if (aVar != null) {
            aVar.f(i10);
        }
    }
}
