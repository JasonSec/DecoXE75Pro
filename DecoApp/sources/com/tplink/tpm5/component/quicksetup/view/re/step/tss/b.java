package com.tplink.tpm5.component.quicksetup.view.re.step.tss;

import android.graphics.Bitmap;
import gm.l;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PAGFile f78382a;

    public /* synthetic */ b(PAGFile pAGFile) {
        this.f78382a = pAGFile;
    }

    public final Object invoke(Object obj) {
        return this.f78382a.replaceImage(0, PAGImage.FromBitmap((Bitmap) obj));
    }
}
