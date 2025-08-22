package com.caverock.androidsvg;

import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.SVG;

public class g {

    /* renamed from: a  reason: collision with root package name */
    CSSParser.n f20180a = null;

    /* renamed from: b  reason: collision with root package name */
    PreserveAspectRatio f20181b = null;

    /* renamed from: c  reason: collision with root package name */
    String f20182c = null;

    /* renamed from: d  reason: collision with root package name */
    SVG.b f20183d = null;

    /* renamed from: e  reason: collision with root package name */
    String f20184e = null;

    /* renamed from: f  reason: collision with root package name */
    SVG.b f20185f = null;

    public g() {
    }

    public g(g gVar) {
        if (gVar != null) {
            this.f20180a = gVar.f20180a;
            this.f20181b = gVar.f20181b;
            this.f20183d = gVar.f20183d;
            this.f20184e = gVar.f20184e;
            this.f20185f = gVar.f20185f;
        }
    }

    public static g a() {
        return new g();
    }

    public g b(String str) {
        this.f20180a = new CSSParser(CSSParser.Source.RenderOptions).d(str);
        return this;
    }

    public boolean c() {
        CSSParser.n nVar = this.f20180a;
        return nVar != null && nVar.f() > 0;
    }

    public boolean d() {
        return this.f20181b != null;
    }

    public boolean e() {
        return this.f20182c != null;
    }

    public boolean f() {
        return this.f20184e != null;
    }

    public boolean g() {
        return this.f20183d != null;
    }

    public boolean h() {
        return this.f20185f != null;
    }

    public g i(PreserveAspectRatio preserveAspectRatio) {
        this.f20181b = preserveAspectRatio;
        return this;
    }

    public g j(String str) {
        this.f20182c = str;
        return this;
    }

    public g k(String str) {
        this.f20184e = str;
        return this;
    }

    public g l(float f10, float f11, float f12, float f13) {
        this.f20183d = new SVG.b(f10, f11, f12, f13);
        return this;
    }

    public g m(float f10, float f11, float f12, float f13) {
        this.f20185f = new SVG.b(f10, f11, f12, f13);
        return this;
    }
}
