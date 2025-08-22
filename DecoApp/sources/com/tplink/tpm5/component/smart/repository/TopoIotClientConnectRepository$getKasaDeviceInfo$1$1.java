package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.c;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoResponse;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/network/kasa/base/devices/common/GetCloudInfoResponse;", "response", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/c;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/kasa/base/devices/common/GetCloudInfoResponse;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getKasaDeviceInfo$1$1 extends Lambda implements l<GetCloudInfoResponse, e0<? extends c>> {
    final /* synthetic */ String $apEncryptionMode;
    final /* synthetic */ String $apSSID;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getKasaDeviceInfo$1$1(TopoIotClientConnectRepository topoIotClientConnectRepository, String str, String str2) {
        super(1);
        this.this$0 = topoIotClientConnectRepository;
        this.$apSSID = str;
        this.$apEncryptionMode = str2;
    }

    /* renamed from: a */
    public final e0<? extends c> invoke(@NotNull GetCloudInfoResponse getCloudInfoResponse) {
        f0.p(getCloudInfoResponse, "response");
        Boolean isBinded = getCloudInfoResponse.getIsBinded();
        String username = getCloudInfoResponse.getUsername() != null ? getCloudInfoResponse.getUsername() : "";
        TopoIotClientConnectRepository topoIotClientConnectRepository = this.this$0;
        f0.o(isBinded, "isBoundToCloud");
        boolean booleanValue = isBinded.booleanValue();
        f0.o(username, "boundEmail");
        return topoIotClientConnectRepository.a0(booleanValue, username, this.$apSSID, this.$apEncryptionMode);
    }
}
