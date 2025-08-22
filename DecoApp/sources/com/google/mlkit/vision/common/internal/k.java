package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;

public final /* synthetic */ class k implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MlImage f26712a;

    public /* synthetic */ k(MlImage mlImage) {
        this.f26712a = mlImage;
    }

    public final void onComplete(Task task) {
        MlImage mlImage = this.f26712a;
        int i10 = MobileVisionBase.f26684g;
        mlImage.close();
    }
}
