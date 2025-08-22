package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "it", "Lkotlin/d1;", "invoke", "(Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CameraDetectionViewModel$updateDeviceVendor$2 extends Lambda implements l<LookupMacVendorResult, d1> {
    final /* synthetic */ CameraDetectionViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionViewModel$updateDeviceVendor$2(CameraDetectionViewModel cameraDetectionViewModel) {
        super(1);
        this.this$0 = cameraDetectionViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LookupMacVendorResult) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull LookupMacVendorResult lookupMacVendorResult) {
        f0.p(lookupMacVendorResult, "it");
        this.this$0.getCameraDeviceList().q(this.this$0.handleLookUpResult(lookupMacVendorResult));
    }
}
