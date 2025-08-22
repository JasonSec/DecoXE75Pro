package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.d;
import com.airbnb.lottie.model.content.j;
import java.util.Collections;
import java.util.List;

public class e extends a {
    private final d B;

    e(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        d dVar = new d(lottieDrawable, this, new j("__container", layer.l(), false));
        this.B = dVar;
        dVar.b(Collections.emptyList(), Collections.emptyList());
    }

    /* access modifiers changed from: protected */
    public void D(com.airbnb.lottie.model.d dVar, int i10, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        this.B.d(dVar, i10, list, dVar2);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        this.B.e(rectF, this.f17053m, z10);
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        this.B.g(canvas, matrix, i10);
    }
}
