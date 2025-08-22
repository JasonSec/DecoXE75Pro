package com.github.mikephil.charting.jobs;

import android.view.View;
import com.github.mikephil.charting.utils.h;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

public abstract class e extends h.a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    protected float[] f20670c = new float[2];

    /* renamed from: d  reason: collision with root package name */
    protected l f20671d;

    /* renamed from: e  reason: collision with root package name */
    protected float f20672e;

    /* renamed from: f  reason: collision with root package name */
    protected float f20673f;

    /* renamed from: g  reason: collision with root package name */
    protected i f20674g;

    /* renamed from: h  reason: collision with root package name */
    protected View f20675h;

    public e(l lVar, float f10, float f11, i iVar, View view) {
        this.f20671d = lVar;
        this.f20672e = f10;
        this.f20673f = f11;
        this.f20674g = iVar;
        this.f20675h = view;
    }

    public float b() {
        return this.f20672e;
    }

    public float c() {
        return this.f20673f;
    }
}
