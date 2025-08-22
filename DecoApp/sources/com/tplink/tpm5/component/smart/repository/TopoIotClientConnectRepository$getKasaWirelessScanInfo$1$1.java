package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.c;
import com.tplink.apps.network.kasa.base.devices.common.AccessPoint;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u0006 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00052(\u0010\u0004\u001a$\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Lcom/tplink/apps/network/kasa/base/devices/common/AccessPoint;", "kotlin.jvm.PlatformType", "", "accessPoints", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/c;", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getKasaWirelessScanInfo$1$1 extends Lambda implements l<List<AccessPoint>, e0<? extends c>> {
    final /* synthetic */ String $apEncryptionMode;
    final /* synthetic */ String $apSSID;
    final /* synthetic */ String $boundEmail;
    final /* synthetic */ boolean $isBoundToCloud;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getKasaWirelessScanInfo$1$1(String str, boolean z10, String str2, TopoIotClientConnectRepository topoIotClientConnectRepository, String str3) {
        super(1);
        this.$apSSID = str;
        this.$isBoundToCloud = z10;
        this.$boundEmail = str2;
        this.this$0 = topoIotClientConnectRepository;
        this.$apEncryptionMode = str3;
    }

    /* renamed from: a */
    public final e0<? extends c> invoke(@NotNull List<AccessPoint> list) {
        c cVar;
        f0.p(list, "accessPoints");
        Iterator<AccessPoint> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                cVar = new c(this.$isBoundToCloud, this.$boundEmail, this.this$0.m0(this.$apEncryptionMode));
                break;
            }
            AccessPoint next = it2.next();
            if (f0.g(next.getSsid(), this.$apSSID)) {
                boolean z10 = this.$isBoundToCloud;
                String str = this.$boundEmail;
                String value = next.getKeyType().getValue();
                f0.o(value, "accessPoint.keyType.value");
                cVar = new c(z10, str, value);
                break;
            }
        }
        return z.just(cVar);
    }
}
