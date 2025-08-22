package com.github.mikephil.charting.components;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.k;
import org.apache.commons.net.telnet.f;

public class LimitLine extends b {

    /* renamed from: g  reason: collision with root package name */
    private float f20501g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    private float f20502h = 2.0f;

    /* renamed from: i  reason: collision with root package name */
    private int f20503i = Color.rgb(f.f95303t, 91, 91);

    /* renamed from: j  reason: collision with root package name */
    private Paint.Style f20504j = Paint.Style.FILL_AND_STROKE;

    /* renamed from: k  reason: collision with root package name */
    private String f20505k = "";

    /* renamed from: l  reason: collision with root package name */
    private DashPathEffect f20506l = null;

    /* renamed from: m  reason: collision with root package name */
    private LimitLabelPosition f20507m = LimitLabelPosition.RIGHT_TOP;

    public enum LimitLabelPosition {
        LEFT_TOP,
        LEFT_BOTTOM,
        RIGHT_TOP,
        RIGHT_BOTTOM
    }

    public LimitLine(float f10) {
        this.f20501g = f10;
    }

    public LimitLine(float f10, String str) {
        this.f20501g = f10;
        this.f20505k = str;
    }

    public void A(Paint.Style style) {
        this.f20504j = style;
    }

    public void m() {
        this.f20506l = null;
    }

    public void n(float f10, float f11, float f12) {
        this.f20506l = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    public DashPathEffect o() {
        return this.f20506l;
    }

    public String p() {
        return this.f20505k;
    }

    public LimitLabelPosition q() {
        return this.f20507m;
    }

    public float r() {
        return this.f20501g;
    }

    public int s() {
        return this.f20503i;
    }

    public float t() {
        return this.f20502h;
    }

    public Paint.Style u() {
        return this.f20504j;
    }

    public boolean v() {
        return this.f20506l != null;
    }

    public void w(String str) {
        this.f20505k = str;
    }

    public void x(LimitLabelPosition limitLabelPosition) {
        this.f20507m = limitLabelPosition;
    }

    public void y(int i10) {
        this.f20503i = i10;
    }

    public void z(float f10) {
        if (f10 < 0.2f) {
            f10 = 0.2f;
        }
        if (f10 > 12.0f) {
            f10 = 12.0f;
        }
        this.f20502h = k.e(f10);
    }
}
