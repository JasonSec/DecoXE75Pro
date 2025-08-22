package mf;

import android.graphics.Matrix;
import android.net.Uri;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f67329a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Matrix f67330b;

    public /* synthetic */ k(s sVar, Matrix matrix) {
        this.f67329a = sVar;
        this.f67330b = matrix;
    }

    public final Object apply(Object obj) {
        return this.f67329a.C(this.f67330b, (Uri) obj);
    }
}
