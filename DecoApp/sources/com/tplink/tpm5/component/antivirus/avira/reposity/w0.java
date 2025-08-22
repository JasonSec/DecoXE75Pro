package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.b;
import com.tplink.apps.data.security.homeshield.model.c;
import com.tplink.apps.data.security.homeshield.model.g;
import com.tplink.apps.data.security.homeshield.model.h;
import com.tplink.apps.data.security.homeshield.model.i;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.data.security.homeshield.model.p;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanClientBean;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import com.tplink.tpm5.component.network.scan.repository.bo.ClientSecurityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean;
import com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\f\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\f\u001a\f\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000f\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012¨\u0006\u0015"}, d2 = {"Lcom/tplink/tpm5/component/network/scan/repository/bo/AviraScanResult;", "Lcom/tplink/apps/data/security/homeshield/model/o;", "f", "Lcom/tplink/tpm5/component/network/scan/repository/bo/NetworkSecurityBean;", "Lcom/tplink/apps/data/security/homeshield/model/g;", "c", "Lcom/tplink/tpm5/component/network/scan/repository/bo/NetworkSecurityDetailBean;", "Lcom/tplink/apps/data/security/homeshield/model/h;", "d", "Lcom/tplink/tpm5/component/network/scan/repository/bo/WifiPwdStrengthBean;", "Lcom/tplink/apps/data/security/homeshield/model/p;", "g", "Lcom/tplink/tpm5/component/network/scan/repository/bo/ClientSecurityBean;", "Lcom/tplink/apps/data/security/homeshield/model/c;", "b", "Lcom/tplink/tpm5/component/network/scan/repository/bo/AviraScanClientBean;", "Lcom/tplink/apps/data/security/homeshield/model/i;", "e", "Lcom/tplink/tpm5/component/network/scan/repository/bo/AviraScanClientBean$ClientRiskInfo;", "Lcom/tplink/apps/data/security/homeshield/model/b;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class w0 {
    @NotNull
    public static final b a(@NotNull AviraScanClientBean.ClientRiskInfo clientRiskInfo) {
        f0.p(clientRiskInfo, "<this>");
        String riskLevel = clientRiskInfo.getRiskLevel();
        f0.o(riskLevel, "riskLevel");
        return new b(riskLevel, clientRiskInfo.getServicePorts(), clientRiskInfo.getRiskPorts());
    }

    @NotNull
    public static final c b(@Nullable ClientSecurityBean clientSecurityBean) {
        List<AviraScanClientBean> clientList;
        ArrayList arrayList = null;
        String scanState = clientSecurityBean != null ? clientSecurityBean.getScanState() : null;
        if (!(clientSecurityBean == null || (clientList = clientSecurityBean.getClientList()) == null)) {
            Iterable<AviraScanClientBean> iterable = clientList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (AviraScanClientBean e10 : iterable) {
                arrayList.add(e(e10));
            }
        }
        return new c(scanState, arrayList);
    }

    @NotNull
    public static final g c(@Nullable NetworkSecurityBean networkSecurityBean) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List<WifiPwdStrengthBean> guestNetworkStrengthList;
        List<WifiPwdStrengthBean> iotWifiPwdStrengthList;
        List<WifiPwdStrengthBean> mloWifiPwdStrengthList;
        List<WifiPwdStrengthBean> wifiPwdStrengthList;
        List<NetworkSecurityDetailBean> networkSecurityDetails;
        ArrayList arrayList5 = null;
        String scanState = networkSecurityBean != null ? networkSecurityBean.getScanState() : null;
        if (networkSecurityBean == null || (networkSecurityDetails = networkSecurityBean.getNetworkSecurityDetails()) == null) {
            arrayList = null;
        } else {
            Iterable<NetworkSecurityDetailBean> iterable = networkSecurityDetails;
            ArrayList arrayList6 = new ArrayList(v.Z(iterable, 10));
            for (NetworkSecurityDetailBean networkSecurityDetailBean : iterable) {
                f0.o(networkSecurityDetailBean, "it");
                arrayList6.add(d(networkSecurityDetailBean));
            }
            arrayList = arrayList6;
        }
        if (networkSecurityBean == null || (wifiPwdStrengthList = networkSecurityBean.getWifiPwdStrengthList()) == null) {
            arrayList2 = null;
        } else {
            Iterable<WifiPwdStrengthBean> iterable2 = wifiPwdStrengthList;
            ArrayList arrayList7 = new ArrayList(v.Z(iterable2, 10));
            for (WifiPwdStrengthBean wifiPwdStrengthBean : iterable2) {
                f0.o(wifiPwdStrengthBean, "it");
                arrayList7.add(g(wifiPwdStrengthBean));
            }
            arrayList2 = arrayList7;
        }
        if (networkSecurityBean == null || (mloWifiPwdStrengthList = networkSecurityBean.getMloWifiPwdStrengthList()) == null) {
            arrayList3 = null;
        } else {
            Iterable<WifiPwdStrengthBean> iterable3 = mloWifiPwdStrengthList;
            ArrayList arrayList8 = new ArrayList(v.Z(iterable3, 10));
            for (WifiPwdStrengthBean wifiPwdStrengthBean2 : iterable3) {
                f0.o(wifiPwdStrengthBean2, "it");
                arrayList8.add(g(wifiPwdStrengthBean2));
            }
            arrayList3 = arrayList8;
        }
        if (networkSecurityBean == null || (iotWifiPwdStrengthList = networkSecurityBean.getIotWifiPwdStrengthList()) == null) {
            arrayList4 = null;
        } else {
            Iterable<WifiPwdStrengthBean> iterable4 = iotWifiPwdStrengthList;
            ArrayList arrayList9 = new ArrayList(v.Z(iterable4, 10));
            for (WifiPwdStrengthBean wifiPwdStrengthBean3 : iterable4) {
                f0.o(wifiPwdStrengthBean3, "it");
                arrayList9.add(g(wifiPwdStrengthBean3));
            }
            arrayList4 = arrayList9;
        }
        if (!(networkSecurityBean == null || (guestNetworkStrengthList = networkSecurityBean.getGuestNetworkStrengthList()) == null)) {
            Iterable<WifiPwdStrengthBean> iterable5 = guestNetworkStrengthList;
            arrayList5 = new ArrayList(v.Z(iterable5, 10));
            for (WifiPwdStrengthBean wifiPwdStrengthBean4 : iterable5) {
                f0.o(wifiPwdStrengthBean4, "it");
                arrayList5.add(g(wifiPwdStrengthBean4));
            }
        }
        return new g(scanState, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    @NotNull
    public static final h d(@NotNull NetworkSecurityDetailBean networkSecurityDetailBean) {
        f0.p(networkSecurityDetailBean, "<this>");
        return new h(networkSecurityDetailBean.getSecurityType(), networkSecurityDetailBean.getSecurityState());
    }

    @NotNull
    public static final i e(@Nullable AviraScanClientBean aviraScanClientBean) {
        AviraScanClientBean.ClientRiskInfo riskInfo;
        b bVar = null;
        String mac = aviraScanClientBean != null ? aviraScanClientBean.getMac() : null;
        String clientId = aviraScanClientBean != null ? aviraScanClientBean.getClientId() : null;
        String ip2 = aviraScanClientBean != null ? aviraScanClientBean.getIp() : null;
        if (!(aviraScanClientBean == null || (riskInfo = aviraScanClientBean.getRiskInfo()) == null)) {
            bVar = a(riskInfo);
        }
        return new i(mac, clientId, ip2, bVar);
    }

    @NotNull
    public static final o f(@NotNull AviraScanResult aviraScanResult) {
        f0.p(aviraScanResult, "<this>");
        return new o(c(aviraScanResult.getNetworkSecurityInfo().copy()), b(aviraScanResult.getClientSecurityInfo()));
    }

    @NotNull
    public static final p g(@NotNull WifiPwdStrengthBean wifiPwdStrengthBean) {
        f0.p(wifiPwdStrengthBean, "<this>");
        return new p(wifiPwdStrengthBean.getBand(), wifiPwdStrengthBean.getStrength(), wifiPwdStrengthBean.getEncryption(), wifiPwdStrengthBean.isEnable(), false, 16, (u) null);
    }
}
