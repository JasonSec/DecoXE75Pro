package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.iot.client.model.network.WirelessEncryption;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import i5.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import ld.b;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000\u001a\n\u0010\u0004\u001a\u00020\u0002*\u00020\u0001\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0000\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010\u000b\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b\u001a\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0000*\b\u0012\u0004\u0012\u00020\f0\u0000\u001a\n\u0010\u000f\u001a\u00020\r*\u00020\f\u001a\f\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0007\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\u0010\u001a\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0000*\b\u0012\u0004\u0012\u00020\u00130\u0000\u001a\n\u0010\u0016\u001a\u00020\u0014*\u00020\u0013¨\u0006\u0017"}, d2 = {"", "Lcom/tplink/apps/data/iot/client/model/network/SimpleClientBean;", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBlockBean;", "b", "a", "h", "g", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "", "isBlocked", "isCameraBlocked", "f", "Lcom/tplink/tpm5/component/smart/iotonboarding/bean/a;", "Li5/b;", "j", "i", "", "k", "e", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "Li5/a;", "d", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class f0 {
    @NotNull
    public static final ClientBlockBean a(@NotNull SimpleClientBean simpleClientBean) {
        kotlin.jvm.internal.f0.p(simpleClientBean, "<this>");
        return new ClientBlockBean(simpleClientBean.getMac(), simpleClientBean.getName(), simpleClientBean.getClientType());
    }

    @NotNull
    public static final List<ClientBlockBean> b(@NotNull List<? extends SimpleClientBean> list) {
        kotlin.jvm.internal.f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (SimpleClientBean a10 : list) {
            arrayList.add(a(a10));
        }
        return arrayList;
    }

    @NotNull
    public static final a c(@NotNull GenericDevice genericDevice) {
        kotlin.jvm.internal.f0.p(genericDevice, "<this>");
        String deviceId = genericDevice.getDeviceId();
        String deviceNickname = genericDevice.getDeviceNickname();
        String str = deviceNickname == null ? "" : deviceNickname;
        boolean x02 = b.x0(genericDevice);
        String deviceMac = genericDevice.getDeviceMac();
        String str2 = deviceMac == null ? "" : deviceMac;
        boolean isMasterDevice = genericDevice.isMasterDevice();
        String deviceModel = genericDevice.getDeviceModel();
        String hardwareVersion = genericDevice.getHardwareVersion();
        String str3 = hardwareVersion == null ? "" : hardwareVersion;
        String firmwareVersion = genericDevice.getFirmwareVersion();
        if (firmwareVersion == null) {
            firmwareVersion = "";
        }
        return new a(deviceId, str, -1, x02, str2, isMasterDevice, deviceModel, str3, firmwareVersion);
    }

    @NotNull
    public static final List<a> d(@NotNull List<GenericDevice> list) {
        kotlin.jvm.internal.f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (GenericDevice c10 : list) {
            arrayList.add(c(c10));
        }
        return arrayList;
    }

    @NotNull
    public static final String e(@NotNull String str) {
        String str2;
        kotlin.jvm.internal.f0.p(str, "<this>");
        switch (str.hashCode()) {
            case -1967822518:
                boolean equals = str.equals("NETWORK_MAIN");
                return "NETWORK_MAIN";
            case -877904825:
                str2 = "NETWORK_GUEST";
                if (!str.equals(str2)) {
                    return "NETWORK_MAIN";
                }
                break;
            case 213613117:
                str2 = "NETWORK_IOT";
                if (!str.equals(str2)) {
                    return "NETWORK_MAIN";
                }
                break;
            case 213616863:
                str2 = "NETWORK_MLO";
                if (!str.equals(str2)) {
                    return "NETWORK_MAIN";
                }
                break;
            default:
                return "NETWORK_MAIN";
        }
        return str2;
    }

    @NotNull
    public static final SimpleClientBean f(@NotNull ClientBean clientBean, boolean z10, boolean z11) {
        List<EnumIoTClientConnectionType> list;
        List<EnumConnectionType> connectionType;
        kotlin.jvm.internal.f0.p(clientBean, "<this>");
        SimpleClientBean simpleClientBean = new SimpleClientBean();
        simpleClientBean.setIp(clientBean.getIp());
        simpleClientBean.setMac(clientBean.getMac());
        simpleClientBean.setName(clientBean.getName());
        simpleClientBean.setClientType(clientBean.getClientType());
        simpleClientBean.setOnline(Boolean.valueOf(clientBean.isOnline()));
        simpleClientBean.setBlock(z10);
        simpleClientBean.setCameraBlock(z11);
        simpleClientBean.setPriority(clientBean.isEnablePriority());
        SpeedLimitInfoBean speedLimit = clientBean.getSpeedLimit();
        simpleClientBean.setSpeedLimit(speedLimit != null ? speedLimit.isEnable() : false);
        LinkedDeviceBean linkedDeviceInfo = clientBean.getLinkedDeviceInfo();
        simpleClientBean.setPrioritySignal(linkedDeviceInfo != null ? linkedDeviceInfo.getSignalValue() : -1);
        LinkedDeviceBean linkedDeviceInfo2 = clientBean.getLinkedDeviceInfo();
        if (linkedDeviceInfo2 == null || (connectionType = linkedDeviceInfo2.getConnectionType()) == null || (list = x.u(connectionType)) == null) {
            list = new ArrayList<>();
        }
        simpleClientBean.setConnectionType(list);
        return simpleClientBean;
    }

    @NotNull
    public static final SimpleClientBean g(@NotNull ClientBlockBean clientBlockBean) {
        kotlin.jvm.internal.f0.p(clientBlockBean, "<this>");
        return new SimpleClientBean(clientBlockBean.getMac(), clientBlockBean.getName(), clientBlockBean.getClientType());
    }

    @NotNull
    public static final List<SimpleClientBean> h(@NotNull List<? extends ClientBlockBean> list) {
        kotlin.jvm.internal.f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ClientBlockBean g10 : list) {
            arrayList.add(g(g10));
        }
        return arrayList;
    }

    @NotNull
    public static final i5.b i(@NotNull com.tplink.tpm5.component.smart.iotonboarding.bean.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "<this>");
        String d10 = aVar.d();
        String c10 = aVar.c();
        String a10 = aVar.a();
        kotlin.jvm.internal.f0.o(a10, "this.encryptionMode");
        String k10 = k(a10);
        String b10 = aVar.b();
        kotlin.jvm.internal.f0.o(b10, "this.networkType");
        return new i5.b(d10, c10, k10, e(b10), true, true);
    }

    @NotNull
    public static final List<i5.b> j(@NotNull List<? extends com.tplink.tpm5.component.smart.iotonboarding.bean.a> list) {
        kotlin.jvm.internal.f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.smart.iotonboarding.bean.a i10 : list) {
            arrayList.add(i(i10));
        }
        return arrayList;
    }

    @NotNull
    @WirelessEncryption
    public static final String k(@NotNull String str) {
        String str2;
        kotlin.jvm.internal.f0.p(str, "<this>");
        switch (str.hashCode()) {
            case -1020489334:
                str2 = "wpa3+wpa2";
                if (!str.equals(str2)) {
                    return "none";
                }
                break;
            case 110461:
                str2 = "owe";
                if (!str.equals(str2)) {
                    return "none";
                }
                break;
            case 3387192:
                boolean equals = str.equals("none");
                return "none";
            case 3655818:
                str2 = "wpa2";
                if (!str.equals(str2)) {
                    return "none";
                }
                break;
            case 3655819:
                str2 = "wpa3";
                if (!str.equals(str2)) {
                    return "none";
                }
                break;
            case 381799463:
                str2 = "wpa2+wpa";
                if (!str.equals(str2)) {
                    return "none";
                }
                break;
            default:
                return "none";
        }
        return str2;
    }
}
