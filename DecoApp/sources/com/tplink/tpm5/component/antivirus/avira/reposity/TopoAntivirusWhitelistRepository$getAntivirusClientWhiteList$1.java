package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.result.AntivirusWhiteListResult;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/result/AntivirusWhiteListResult;", "it", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/result/AntivirusWhiteListResult;)Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusWhitelistRepository$getAntivirusClientWhiteList$1 extends Lambda implements l<AntivirusWhiteListResult, AntivirusWhitelist> {
    final /* synthetic */ TopoAntivirusWhitelistRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusWhitelistRepository$getAntivirusClientWhiteList$1(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository) {
        super(1);
        this.this$0 = topoAntivirusWhitelistRepository;
    }

    /* renamed from: a */
    public final AntivirusWhitelist invoke(@NotNull AntivirusWhiteListResult antivirusWhiteListResult) {
        f0.p(antivirusWhiteListResult, "it");
        Map<String, ClientBean> c02 = this.this$0.x().c0();
        f0.o(c02, "meshClientRepository.allClientWithMacMap");
        return s0.a(antivirusWhiteListResult, c02);
    }
}
