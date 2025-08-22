package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class f implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnboardingOcrActivity f76587a;

    public /* synthetic */ f(OnboardingOcrActivity onboardingOcrActivity) {
        this.f76587a = onboardingOcrActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return OnboardingOcrActivity.Y2(this.f76587a, view, motionEvent);
    }
}
