package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.google.mlkit.vision.barcode.common.Barcode;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/google/mlkit/vision/barcode/common/Barcode;", "kotlin.jvm.PlatformType", "", "qrCodeList", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class WireGuardVPNClientViewModel$analyzeLocalImage$1 extends Lambda implements l<List<Barcode>, d1> {
    final /* synthetic */ WireGuardVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WireGuardVPNClientViewModel$analyzeLocalImage$1(WireGuardVPNClientViewModel wireGuardVPNClientViewModel) {
        super(1);
        this.this$0 = wireGuardVPNClientViewModel;
    }

    public final void a(List<Barcode> list) {
        f0.o(list, "qrCodeList");
        WireGuardVPNClientViewModel wireGuardVPNClientViewModel = this.this$0;
        for (Barcode l10 : list) {
            String l11 = l10.l();
            if (l11 != null) {
                wireGuardVPNClientViewModel.F1().n(wireGuardVPNClientViewModel.H1(l11));
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
