package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;", "wirelessInfoBean", "", "mfaEnable", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "a", "(Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;Z)Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;"}, k = 3, mv = {1, 7, 1})
final class TopoNortonSecurityRepository$requestScanInfo$1 extends Lambda implements p<WirelessInfoBean, Boolean, NortonSecurityScanInfo> {
    final /* synthetic */ TopoNortonSecurityRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNortonSecurityRepository$requestScanInfo$1(TopoNortonSecurityRepository topoNortonSecurityRepository) {
        super(2);
        this.this$0 = topoNortonSecurityRepository;
    }

    @NotNull
    public final NortonSecurityScanInfo a(@NotNull WirelessInfoBean wirelessInfoBean, boolean z10) {
        f0.p(wirelessInfoBean, "wirelessInfoBean");
        NortonSecurityScanInfo B = this.this$0.M(wirelessInfoBean, z10);
        this.this$0.W().j(B);
        this.this$0.f59815i.n(B);
        return B;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((WirelessInfoBean) obj, ((Boolean) obj2).booleanValue());
    }
}
