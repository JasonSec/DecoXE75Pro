package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.h;
import java.util.ArrayList;
import java.util.List;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<h, Path>> f16749a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a<Integer, Integer>> f16750b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Mask> f16751c;

    public g(List<Mask> list) {
        this.f16751c = list;
        this.f16749a = new ArrayList(list.size());
        this.f16750b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f16749a.add(list.get(i10).b().a());
            this.f16750b.add(list.get(i10).c().a());
        }
    }

    public List<a<h, Path>> a() {
        return this.f16749a;
    }

    public List<Mask> b() {
        return this.f16751c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f16750b;
    }
}
