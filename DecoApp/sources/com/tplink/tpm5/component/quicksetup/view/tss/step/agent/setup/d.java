package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.setup;

import android.graphics.Bitmap;
import gm.l;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

public final /* synthetic */ class d implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PAGFile f78419a;

    public /* synthetic */ d(PAGFile pAGFile) {
        this.f78419a = pAGFile;
    }

    public final Object invoke(Object obj) {
        return this.f78419a.replaceImage(0, PAGImage.FromBitmap((Bitmap) obj));
    }
}
