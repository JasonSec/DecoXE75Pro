package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.content.h;
import com.airbnb.lottie.model.content.k;
import java.util.List;

public class r implements n, a.b {

    /* renamed from: a  reason: collision with root package name */
    private final Path f16715a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final String f16716b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f16717c;

    /* renamed from: d  reason: collision with root package name */
    private final LottieDrawable f16718d;

    /* renamed from: e  reason: collision with root package name */
    private final a<?, Path> f16719e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f16720f;

    /* renamed from: g  reason: collision with root package name */
    private b f16721g = new b();

    public r(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, k kVar) {
        this.f16716b = kVar.b();
        this.f16717c = kVar.d();
        this.f16718d = lottieDrawable;
        a<h, Path> a10 = kVar.c().a();
        this.f16719e = a10;
        aVar.i(a10);
        a10.a(this);
    }

    private void c() {
        this.f16720f = false;
        this.f16718d.invalidateSelf();
    }

    public void a() {
        c();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof t) {
                t tVar = (t) cVar;
                if (tVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f16721g.a(tVar);
                    tVar.c(this);
                }
            }
        }
    }

    public String getName() {
        return this.f16716b;
    }

    public Path getPath() {
        if (this.f16720f) {
            return this.f16715a;
        }
        this.f16715a.reset();
        if (!this.f16717c) {
            this.f16715a.set(this.f16719e.h());
            this.f16715a.setFillType(Path.FillType.EVEN_ODD);
            this.f16721g.b(this.f16715a);
        }
        this.f16720f = true;
        return this.f16715a;
    }
}
