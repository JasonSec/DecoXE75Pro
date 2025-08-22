package com.tplink.tpm5.component.more.vpn.viewmodel;

import androidx.camera.mlkit.vision.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/mlkit/vision/c;", "a", "()Landroidx/camera/mlkit/vision/c;"}, k = 3, mv = {1, 7, 1})
final class WireGuardVPNClientViewModel$mlKitAnalyzer$2 extends Lambda implements a<c> {
    final /* synthetic */ WireGuardVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WireGuardVPNClientViewModel$mlKitAnalyzer$2(WireGuardVPNClientViewModel wireGuardVPNClientViewModel) {
        super(0);
        this.this$0 = wireGuardVPNClientViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final c invoke() {
        return new c(u.l(this.this$0.I1()), 1, androidx.camera.core.impl.utils.executor.a.c(), this.this$0);
    }
}
