package com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tplink.base.util.g;
import com.tplink.lib.networktoolsbox.c;
import hc.a;

public class DashboardViewAttr {

    /* renamed from: a  reason: collision with root package name */
    private int f54203a;

    /* renamed from: b  reason: collision with root package name */
    private int f54204b;

    /* renamed from: c  reason: collision with root package name */
    private int f54205c;

    /* renamed from: d  reason: collision with root package name */
    private String f54206d = "";

    /* renamed from: e  reason: collision with root package name */
    private int f54207e;

    /* renamed from: f  reason: collision with root package name */
    private String f54208f;

    /* renamed from: g  reason: collision with root package name */
    private int f54209g;

    /* renamed from: h  reason: collision with root package name */
    private int f54210h;

    /* renamed from: i  reason: collision with root package name */
    private int f54211i;

    /* renamed from: j  reason: collision with root package name */
    private int f54212j;

    /* renamed from: k  reason: collision with root package name */
    private float f54213k;

    /* renamed from: l  reason: collision with root package name */
    private float f54214l;

    /* renamed from: m  reason: collision with root package name */
    private int f54215m;

    /* renamed from: n  reason: collision with root package name */
    private int f54216n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence[] f54217o;

    /* renamed from: p  reason: collision with root package name */
    private int f54218p;

    /* renamed from: q  reason: collision with root package name */
    private float f54219q;

    /* renamed from: r  reason: collision with root package name */
    private int f54220r;

    /* renamed from: s  reason: collision with root package name */
    private int f54221s;

    public DashboardViewAttr(Context context, AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.t.DashboardView, i10, 0);
        this.f54204b = obtainStyledAttributes.getDimensionPixelSize(c.t.DashboardView_unitSize, 24);
        this.f54205c = obtainStyledAttributes.getColor(c.t.DashboardView_unitTextColor, context.getResources().getColor(c.f.tools_speed_test_dashboard_percent_sub));
        this.f54203a = obtainStyledAttributes.getDimensionPixelSize(a.b(c.t.DashboardView_android_textSize, context), 24);
        this.f54206d = obtainStyledAttributes.getString(c.t.DashboardView_android_text);
        this.f54207e = (int) obtainStyledAttributes.getDimension(c.t.DashboardView_progressStrokeWidth, (float) g.a(7.0f));
        this.f54208f = obtainStyledAttributes.getString(c.t.DashboardView_unit);
        this.f54209g = obtainStyledAttributes.getColor(c.t.DashboardView_textColor, context.getResources().getColor(c.f.tools_common_tplink_dark_gray));
        this.f54210h = obtainStyledAttributes.getColor(c.t.DashboardView_backgroundColor, 0);
        this.f54211i = obtainStyledAttributes.getColor(c.t.DashboardView_startProgressColor, 0);
        this.f54212j = obtainStyledAttributes.getColor(c.t.DashboardView_endProgressColor, 0);
        this.f54213k = (float) obtainStyledAttributes.getInt(c.t.DashboardView_startNumber, 0);
        this.f54214l = (float) obtainStyledAttributes.getInt(c.t.DashboardView_maxNumber, 1000);
        this.f54215m = a.a((int) obtainStyledAttributes.getDimension(c.t.DashboardView_padding, 0.0f), context);
        this.f54216n = obtainStyledAttributes.getColor(c.t.DashboardView_progressColor, context.getResources().getColor(c.f.tools_speed_test_dashboard_start));
        this.f54217o = obtainStyledAttributes.getTextArray(c.t.DashboardView_tikeStrArray);
        this.f54221s = obtainStyledAttributes.getResourceId(c.t.DashboardView_textDrawable, c.h.tools_speed_pannel_download);
        this.f54218p = obtainStyledAttributes.getColor(c.t.DashboardView_tikeStrColor, context.getResources().getColor(c.f.tools_speed_test_dashboard_degree_text_color));
        this.f54219q = obtainStyledAttributes.getDimension(c.t.DashboardView_tikeStrSize, 10.0f);
        this.f54220r = obtainStyledAttributes.getColor(c.t.DashboardView_centerCircleColor, context.getResources().getColor(c.f.tools_blue_gradient_start));
        obtainStyledAttributes.recycle();
    }

    public int a() {
        return this.f54210h;
    }

    public int b() {
        return this.f54220r;
    }

    public int c() {
        return this.f54212j;
    }

    public float d() {
        return this.f54214l;
    }

    public int e() {
        return this.f54215m;
    }

    public int f() {
        return this.f54216n;
    }

    public int g() {
        return this.f54207e;
    }

    public int h() {
        return this.f54211i;
    }

    public float i() {
        return this.f54213k;
    }

    public int j() {
        return this.f54209g;
    }

    public int k() {
        return this.f54221s;
    }

    public CharSequence[] l() {
        return this.f54217o;
    }

    public int m() {
        return this.f54218p;
    }

    public float n() {
        return this.f54219q;
    }

    public String o() {
        return this.f54208f;
    }

    public String p() {
        return this.f54206d;
    }

    public int q() {
        return this.f54203a;
    }

    public int r() {
        return this.f54204b;
    }

    public int s() {
        return this.f54205c;
    }

    public void t(int i10) {
        this.f54205c = i10;
    }
}
