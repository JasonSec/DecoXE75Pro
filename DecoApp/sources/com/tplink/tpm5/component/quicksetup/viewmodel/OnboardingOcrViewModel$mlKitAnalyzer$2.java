package com.tplink.tpm5.component.quicksetup.viewmodel;

import androidx.camera.mlkit.vision.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/mlkit/vision/c;", "a", "()Landroidx/camera/mlkit/vision/c;"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrViewModel$mlKitAnalyzer$2 extends Lambda implements a<c> {
    final /* synthetic */ OnboardingOcrViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnboardingOcrViewModel$mlKitAnalyzer$2(OnboardingOcrViewModel onboardingOcrViewModel) {
        super(0);
        this.this$0 = onboardingOcrViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final c invoke() {
        return new c(CollectionsKt__CollectionsKt.M(this.this$0.x(), this.this$0.q(), this.this$0.y()), 1, androidx.camera.core.impl.utils.executor.a.c(), this.this$0);
    }
}
