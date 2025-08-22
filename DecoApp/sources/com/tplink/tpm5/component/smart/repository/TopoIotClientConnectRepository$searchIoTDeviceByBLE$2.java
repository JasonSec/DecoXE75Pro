package com.tplink.tpm5.component.smart.repository;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.data.iot.onboarding.model.a;
import com.tplink.apps.data.iot.onboarding.model.b;
import com.tplink.tpble.z;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "address", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/b;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$searchIoTDeviceByBLE$2 extends Lambda implements l<String, e0<? extends b>> {
    final /* synthetic */ a $iotFindRequestBean;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$searchIoTDeviceByBLE$2(TopoIotClientConnectRepository topoIotClientConnectRepository, a aVar) {
        super(1);
        this.this$0 = topoIotClientConnectRepository;
        this.$iotFindRequestBean = aVar;
    }

    /* renamed from: a */
    public final e0<? extends b> invoke(@NotNull String str) {
        f0.p(str, "address");
        z.d().k();
        if (TextUtils.isEmpty(str)) {
            return io.reactivex.z.error((Throwable) new IoTOnboardingException(1));
        }
        TopoIotClientConnectRepository topoIotClientConnectRepository = this.this$0;
        Context applicationContext = topoIotClientConnectRepository.f79208a.getApplicationContext();
        f0.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return topoIotClientConnectRepository.T(str, (Application) applicationContext, this.$iotFindRequestBean.k(), this.$iotFindRequestBean.j(), this.$iotFindRequestBean.m(), this.$iotFindRequestBean.i());
    }
}
