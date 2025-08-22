package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.components.YAxis;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private float f20642a;

    /* renamed from: b  reason: collision with root package name */
    private float f20643b;

    /* renamed from: c  reason: collision with root package name */
    private float f20644c;

    /* renamed from: d  reason: collision with root package name */
    private float f20645d;

    /* renamed from: e  reason: collision with root package name */
    private int f20646e;

    /* renamed from: f  reason: collision with root package name */
    private int f20647f;

    /* renamed from: g  reason: collision with root package name */
    private int f20648g;

    /* renamed from: h  reason: collision with root package name */
    private YAxis.AxisDependency f20649h;

    /* renamed from: i  reason: collision with root package name */
    private float f20650i;

    /* renamed from: j  reason: collision with root package name */
    private float f20651j;

    public d(float f10, float f11, float f12, float f13, int i10, int i11, YAxis.AxisDependency axisDependency) {
        this(f10, f11, f12, f13, i10, axisDependency);
        this.f20648g = i11;
    }

    public d(float f10, float f11, float f12, float f13, int i10, YAxis.AxisDependency axisDependency) {
        this.f20646e = -1;
        this.f20648g = -1;
        this.f20642a = f10;
        this.f20643b = f11;
        this.f20644c = f12;
        this.f20645d = f13;
        this.f20647f = i10;
        this.f20649h = axisDependency;
    }

    public d(float f10, float f11, int i10) {
        this.f20646e = -1;
        this.f20648g = -1;
        this.f20642a = f10;
        this.f20643b = f11;
        this.f20647f = i10;
    }

    public d(float f10, int i10, int i11) {
        this(f10, Float.NaN, i10);
        this.f20648g = i11;
    }

    public boolean a(d dVar) {
        return dVar != null && this.f20647f == dVar.f20647f && this.f20642a == dVar.f20642a && this.f20648g == dVar.f20648g && this.f20646e == dVar.f20646e;
    }

    public YAxis.AxisDependency b() {
        return this.f20649h;
    }

    public int c() {
        return this.f20646e;
    }

    public int d() {
        return this.f20647f;
    }

    public float e() {
        return this.f20650i;
    }

    public float f() {
        return this.f20651j;
    }

    public int g() {
        return this.f20648g;
    }

    public float h() {
        return this.f20642a;
    }

    public float i() {
        return this.f20644c;
    }

    public float j() {
        return this.f20643b;
    }

    public float k() {
        return this.f20645d;
    }

    public boolean l() {
        return this.f20648g >= 0;
    }

    public void m(int i10) {
        this.f20646e = i10;
    }

    public void n(float f10, float f11) {
        this.f20650i = f10;
        this.f20651j = f11;
    }

    public String toString() {
        return "Highlight, x: " + this.f20642a + ", y: " + this.f20643b + ", dataSetIndex: " + this.f20647f + ", stackIndex (only stacked barentry): " + this.f20648g;
    }
}
