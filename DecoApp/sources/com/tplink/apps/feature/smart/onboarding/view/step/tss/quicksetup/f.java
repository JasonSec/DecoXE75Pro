package com.tplink.apps.feature.smart.onboarding.view.step.tss.quicksetup;

import android.graphics.Bitmap;
import androidx.core.util.d;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

public final /* synthetic */ class f implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PAGFile f41677a;

    public /* synthetic */ f(PAGFile pAGFile) {
        this.f41677a = pAGFile;
    }

    public final void accept(Object obj) {
        this.f41677a.replaceImage(0, PAGImage.FromBitmap((Bitmap) obj));
    }
}
