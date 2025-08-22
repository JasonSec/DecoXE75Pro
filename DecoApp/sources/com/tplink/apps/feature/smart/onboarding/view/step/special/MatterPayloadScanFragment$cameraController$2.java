package com.tplink.apps.feature.smart.onboarding.view.step.special;

import androidx.camera.core.CameraSelector;
import androidx.camera.view.h;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/view/h;", "a", "()Landroidx/camera/view/h;"}, k = 3, mv = {1, 7, 1})
final class MatterPayloadScanFragment$cameraController$2 extends Lambda implements a<h> {
    final /* synthetic */ MatterPayloadScanFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterPayloadScanFragment$cameraController$2(MatterPayloadScanFragment matterPayloadScanFragment) {
        super(0);
        this.this$0 = matterPayloadScanFragment;
    }

    @NotNull
    /* renamed from: a */
    public final h invoke() {
        h hVar = new h(this.this$0.requireContext());
        hVar.W(2);
        hVar.U(new CameraSelector.a().d(1).b());
        return hVar;
    }
}
