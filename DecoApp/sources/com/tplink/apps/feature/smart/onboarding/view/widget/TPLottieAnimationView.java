package com.tplink.apps.feature.smart.onboarding.view.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;

public class TPLottieAnimationView extends LottieAnimationView {
    public TPLottieAnimationView(Context context) {
        super(context);
        L();
    }

    public TPLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        L();
    }

    public TPLottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        L();
    }

    private void L() {
        setRenderMode((!"HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) || Build.VERSION.SDK_INT < 28) ? RenderMode.SOFTWARE : RenderMode.HARDWARE);
    }
}
