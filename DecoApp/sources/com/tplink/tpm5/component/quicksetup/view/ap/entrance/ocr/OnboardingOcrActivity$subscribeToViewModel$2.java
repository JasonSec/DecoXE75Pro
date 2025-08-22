package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "checkStr", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrActivity$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ OnboardingOcrActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnboardingOcrActivity$subscribeToViewModel$2(OnboardingOcrActivity onboardingOcrActivity) {
        super(1);
        this.this$0 = onboardingOcrActivity;
    }

    public final void a(Boolean bool) {
        OnboardingOcrActivity onboardingOcrActivity;
        int i10;
        f0.o(bool, "checkStr");
        if (bool.booleanValue()) {
            onboardingOcrActivity = this.this$0;
            i10 = R.string.ocr_no_ssid_tips;
        } else {
            onboardingOcrActivity = this.this$0;
            i10 = R.string.ocr_no_mac_tips;
        }
        String string = onboardingOcrActivity.getString(i10);
        f0.o(string, "if (checkStr) {\n        …o_mac_tips)\n            }");
        OnboardingOcrActivity.D2(this.this$0).f86348c.G(string);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
