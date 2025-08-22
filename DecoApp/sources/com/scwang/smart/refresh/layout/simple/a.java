package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import b4.j;

public class a implements j {

    /* renamed from: a  reason: collision with root package name */
    public PointF f28041a;

    /* renamed from: b  reason: collision with root package name */
    public j f28042b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f28043c = true;

    public boolean a(View view) {
        j jVar = this.f28042b;
        return jVar != null ? jVar.a(view) : com.scwang.smart.refresh.layout.util.a.b(view, this.f28041a);
    }

    public boolean b(View view) {
        j jVar = this.f28042b;
        return jVar != null ? jVar.b(view) : com.scwang.smart.refresh.layout.util.a.a(view, this.f28041a, this.f28043c);
    }
}
