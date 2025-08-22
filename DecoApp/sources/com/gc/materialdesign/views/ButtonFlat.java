package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import i2.a;
import org.bouncycastle.i18n.e;
import pb.b;

public class ButtonFlat extends Button {

    /* renamed from: u  reason: collision with root package name */
    TextView f20277u;

    public ButtonFlat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public int b() {
        return Color.parseColor("#88DDDDDD");
    }

    /* access modifiers changed from: protected */
    public void c() {
        this.f20265h = 36;
        this.f20264g = 88;
        this.f20268k = 3;
        setMinimumHeight(a.a((float) 36, getResources()));
        setMinimumWidth(a.a((float) this.f20264g, getResources()));
        setBackgroundResource(b.g.background_transparent);
    }

    public String getText() {
        return this.f20277u.getText().toString();
    }

    public TextView getTextView() {
        return this.f20277u;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20274q != -1.0f) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(b());
            canvas.drawCircle(this.f20274q, this.f20275r, this.f20276s, paint);
            if (this.f20276s > ((float) (getHeight() / this.f20268k))) {
                this.f20276s += this.f20267j;
            }
            if (this.f20276s >= ((float) getWidth())) {
                this.f20274q = -1.0f;
                this.f20275r = -1.0f;
                this.f20276s = (float) (getHeight() / this.f20268k);
                View.OnClickListener onClickListener = this.f20270m;
                if (onClickListener != null && this.f20271n) {
                    onClickListener.onClick(this);
                }
            }
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void setAttributes(AttributeSet attributeSet) {
        int attributeIntValue;
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", e.f16351i, -1);
        String string = attributeResourceValue != -1 ? getResources().getString(attributeResourceValue) : attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", e.f16351i);
        if (string != null) {
            TextView textView = new TextView(getContext());
            this.f20277u = textView;
            textView.setText(string.toUpperCase());
            this.f20277u.setTextColor(this.f20272o);
            this.f20277u.setTypeface((Typeface) null, 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.f20277u.setLayoutParams(layoutParams);
            addView(this.f20277u);
        }
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue2 != -1) {
            attributeIntValue = getResources().getColor(attributeResourceValue2);
        } else {
            attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            this.f20266i = attributeIntValue;
            if (attributeIntValue == -1) {
                return;
            }
        }
        setBackgroundColor(attributeIntValue);
    }

    public void setBackgroundColor(int i10) {
        this.f20272o = i10;
        if (isEnabled()) {
            this.f20281b = this.f20272o;
        }
        this.f20277u.setTextColor(i10);
    }

    public void setText(String str) {
        this.f20277u.setText(str.toUpperCase());
    }
}
