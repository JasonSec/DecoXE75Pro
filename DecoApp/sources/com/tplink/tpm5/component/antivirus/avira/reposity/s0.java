package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AllowedClientBean;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusWhiteListBean;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.result.AntivirusWhiteListResult;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/result/AntivirusWhiteListResult;", "", "", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "allClientWithMacMap", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;", "a", "Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AllowedClientBean;", "clientBean", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelistClient;", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class s0 {
    @NotNull
    public static final AntivirusWhitelist a(@NotNull AntivirusWhiteListResult antivirusWhiteListResult, @NotNull Map<String, ClientBean> map) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<AllowedClientBean> iotProtection;
        List<AllowedClientBean> intrusionPrevention;
        List<AllowedClientBean> webProtection;
        f0.p(antivirusWhiteListResult, "<this>");
        f0.p(map, "allClientWithMacMap");
        AntivirusWhiteListBean whiteList = antivirusWhiteListResult.getWhiteList();
        ArrayList arrayList3 = null;
        if (whiteList == null || (webProtection = whiteList.getWebProtection()) == null) {
            arrayList = null;
        } else {
            Iterable<AllowedClientBean> iterable = webProtection;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (AllowedClientBean allowedClientBean : iterable) {
                f0.o(allowedClientBean, "it");
                arrayList.add(b(allowedClientBean, map.get(allowedClientBean.getMac())));
            }
        }
        AntivirusWhiteListBean whiteList2 = antivirusWhiteListResult.getWhiteList();
        if (whiteList2 == null || (intrusionPrevention = whiteList2.getIntrusionPrevention()) == null) {
            arrayList2 = null;
        } else {
            Iterable<AllowedClientBean> iterable2 = intrusionPrevention;
            arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (AllowedClientBean allowedClientBean2 : iterable2) {
                f0.o(allowedClientBean2, "it");
                arrayList2.add(b(allowedClientBean2, map.get(allowedClientBean2.getMac())));
            }
        }
        AntivirusWhiteListBean whiteList3 = antivirusWhiteListResult.getWhiteList();
        if (!(whiteList3 == null || (iotProtection = whiteList3.getIotProtection()) == null)) {
            Iterable<AllowedClientBean> iterable3 = iotProtection;
            arrayList3 = new ArrayList(v.Z(iterable3, 10));
            for (AllowedClientBean allowedClientBean3 : iterable3) {
                f0.o(allowedClientBean3, "it");
                arrayList3.add(b(allowedClientBean3, map.get(allowedClientBean3.getMac())));
            }
        }
        return new AntivirusWhitelist(arrayList, arrayList2, arrayList3);
    }

    @NotNull
    public static final AntivirusWhitelistClient b(@NotNull AllowedClientBean allowedClientBean, @Nullable ClientBean clientBean) {
        f0.p(allowedClientBean, "<this>");
        return new AntivirusWhitelistClient(allowedClientBean.getMac(), allowedClientBean.getName(), allowedClientBean.getCategory() == null ? clientBean == null ? allowedClientBean.getClientType() : clientBean.getClientType() : allowedClientBean.getCategory().getName(), allowedClientBean.getCategory() != null);
    }
}
