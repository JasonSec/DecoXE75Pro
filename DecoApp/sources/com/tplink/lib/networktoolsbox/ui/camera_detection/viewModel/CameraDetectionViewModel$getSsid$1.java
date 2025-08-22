package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import gm.p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getSsid$1", f = "CameraDetectionViewModel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
final class CameraDetectionViewModel$getSsid$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CameraDetectionViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionViewModel$getSsid$1(CameraDetectionViewModel cameraDetectionViewModel, c<? super CameraDetectionViewModel$getSsid$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraDetectionViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        CameraDetectionViewModel$getSsid$1 cameraDetectionViewModel$getSsid$1 = new CameraDetectionViewModel$getSsid$1(this.this$0, cVar);
        cameraDetectionViewModel$getSsid$1.L$0 = obj;
        return cameraDetectionViewModel$getSsid$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((CameraDetectionViewModel$getSsid$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        WiFiData wiFiData;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Deferred async$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new CameraDetectionViewModel$getSsid$1$wifiInfoRequest$1(this.this$0, (c<? super CameraDetectionViewModel$getSsid$1$wifiInfoRequest$1>) null), 3, (Object) null);
            this.label = 1;
            obj = async$default.await(this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GeneralResponse generalResponse = (GeneralResponse) obj;
        if (generalResponse.isSuccess() && (wiFiData = (WiFiData) generalResponse.getResult()) != null) {
            this.this$0.getWifiConnectStatus().q(new Pair(a.a(true), wiFiData.getSsid()));
        }
        return d1.f92397a;
    }
}
