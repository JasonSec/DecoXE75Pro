package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.j;
import java.util.ArrayList;
import java.util.List;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private List<t> f16609a = new ArrayList();

    /* access modifiers changed from: package-private */
    public void a(t tVar) {
        this.f16609a.add(tVar);
    }

    public void b(Path path) {
        for (int size = this.f16609a.size() - 1; size >= 0; size--) {
            j.b(path, this.f16609a.get(size));
        }
    }
}
