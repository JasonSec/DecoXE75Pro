package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.i;
import com.tplink.apps.network.tapo.bean.quicksetup.result.WirelessScanInfoBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u0006 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00052(\u0010\u0004\u001a$\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/WirelessScanInfoBean;", "kotlin.jvm.PlatformType", "", "wirelessScanInfoBeans", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$1 extends Lambda implements l<List<WirelessScanInfoBean>, e0<? extends i>> {
    final /* synthetic */ String $apEncryptionMode;
    final /* synthetic */ String $apSSID;
    final /* synthetic */ Ref.ObjectRef<String> $tapoWirelessKeyType;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$1(String str, Ref.ObjectRef<String> objectRef, TopoIotClientConnectRepository topoIotClientConnectRepository, String str2) {
        super(1);
        this.$apSSID = str;
        this.$tapoWirelessKeyType = objectRef;
        this.this$0 = topoIotClientConnectRepository;
        this.$apEncryptionMode = str2;
    }

    /* renamed from: a */
    public final e0<? extends i> invoke(@NotNull List<WirelessScanInfoBean> list) {
        i iVar;
        f0.p(list, "wirelessScanInfoBeans");
        Iterator<WirelessScanInfoBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                this.$tapoWirelessKeyType.element = this.this$0.m0(this.$apEncryptionMode);
                iVar = new i((String) this.$tapoWirelessKeyType.element);
                break;
            }
            WirelessScanInfoBean next = it2.next();
            if (f0.g(next.getSsid(), this.$apSSID)) {
                Ref.ObjectRef<String> objectRef = this.$tapoWirelessKeyType;
                T keyType = next.getKeyType();
                f0.o(keyType, "bean.keyType");
                objectRef.element = keyType;
                iVar = new i((String) this.$tapoWirelessKeyType.element);
                break;
            }
        }
        return z.just(iVar);
    }
}
