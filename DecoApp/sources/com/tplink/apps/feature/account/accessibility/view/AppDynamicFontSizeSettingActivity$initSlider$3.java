package com.tplink.apps.feature.account.accessibility.view;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AppDynamicFontSizeSettingActivity$initSlider$3 extends Lambda implements a<d1> {
    final /* synthetic */ AppDynamicFontSizeSettingActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppDynamicFontSizeSettingActivity$initSlider$3(AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity) {
        super(0);
        this.this$0 = appDynamicFontSizeSettingActivity;
    }

    public final void invoke() {
        if (this.this$0.Y > 0.8f) {
            AppDynamicFontSizeSettingActivity appDynamicFontSizeSettingActivity = this.this$0;
            appDynamicFontSizeSettingActivity.Y = appDynamicFontSizeSettingActivity.Y - 0.2f;
            if (this.this$0.Y < 0.8f) {
                this.this$0.Y = 0.8f;
            }
            AppDynamicFontSizeSettingActivity.r2(this.this$0).f33168h.setValue(this.this$0.Y);
            this.this$0.G2();
        }
    }
}
