package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.b;
import com.tplink.tpm5.component.quicksetup.viewmodel.OnboardingOcrViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;", "a", "()Lcom/tplink/tpm5/component/quicksetup/viewmodel/OnboardingOcrViewModel;"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrActivity$viewModel$2 extends Lambda implements a<OnboardingOcrViewModel> {
    final /* synthetic */ OnboardingOcrActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnboardingOcrActivity$viewModel$2(OnboardingOcrActivity onboardingOcrActivity) {
        super(0);
        this.this$0 = onboardingOcrActivity;
    }

    @NotNull
    /* renamed from: a */
    public final OnboardingOcrViewModel invoke() {
        return (OnboardingOcrViewModel) new w0((a1) this.this$0, (w0.b) new b((FragmentActivity) this.this$0)).a(OnboardingOcrViewModel.class);
    }
}
