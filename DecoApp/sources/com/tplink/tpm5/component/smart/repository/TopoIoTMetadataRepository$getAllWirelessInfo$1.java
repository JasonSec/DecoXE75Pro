package com.tplink.tpm5.component.smart.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessMloInfoBean;", "mloInfo", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;", "nonMloInfo", "", "a", "(Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessMloInfoBean;Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTMetadataRepository$getAllWirelessInfo$1 extends Lambda implements p<WirelessMloInfoBean, WirelessInfoBean, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIoTMetadataRepository$getAllWirelessInfo$1 f79193a = new TopoIoTMetadataRepository$getAllWirelessInfo$1();

    TopoIoTMetadataRepository$getAllWirelessInfo$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull WirelessMloInfoBean wirelessMloInfoBean, @NotNull WirelessInfoBean wirelessInfoBean) {
        f0.p(wirelessMloInfoBean, "mloInfo");
        f0.p(wirelessInfoBean, "nonMloInfo");
        return Boolean.TRUE;
    }
}
