package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel", f = "CameraDetectionViewModel.kt", i = {0, 0, 1}, l = {226, 230}, m = "getVendorLookUpResponse", n = {"this", "macList", "localResult"}, s = {"L$0", "L$1", "L$0"})
final class CameraDetectionViewModel$getVendorLookUpResponse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CameraDetectionViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionViewModel$getVendorLookUpResponse$1(CameraDetectionViewModel cameraDetectionViewModel, c<? super CameraDetectionViewModel$getVendorLookUpResponse$1> cVar) {
        super(cVar);
        this.this$0 = cameraDetectionViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getVendorLookUpResponse((List<String>) null, this);
    }
}
