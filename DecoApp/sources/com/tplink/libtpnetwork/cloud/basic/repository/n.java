package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureComponentBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReExtraInfoBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureTMPDataBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureDataBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureReDataBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceOwnerInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.component.analysis.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002\u001a\f\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002\u001a\f\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002\u001a\f\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002\u001a\f\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002\u001a\f\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002\u001a\f\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002\u001a\f\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002\u001a\u0010\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002\u001a\f\u0010'\u001a\u00020&*\u00020%H\u0002\u001a\f\u0010)\u001a\u00020&*\u00020(H\u0002\u001a\f\u0010+\u001a\u00020&*\u00020*H\u0002¨\u0006,"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCMeshDeviceBean;", "q", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureBean;", "e", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureDataBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;", "g", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureReDataBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReDataBean;", "h", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureReDataBean$ExtraInfoBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReExtraInfoBean;", "k", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "n", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureTMPDataBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureTMPDataBean;", "i", "Lcom/tplink/libtpnetwork/cloud/basic/bean/DeviceFeatureComponentBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureComponentBean;", "f", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/NegotiationComponentBean;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/NegotiationComponentBean;", "l", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCDeviceOwnerInfoBean;", "o", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCDeviceUserInfoBean;", "p", "", "role", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumUserRole;", "s", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceRole;", "", "j", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumZigbeeRole;", "r", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;", "m", "libtpnetwork_distRelease"}, k = 2, mv = {1, 7, 1})
public final class n {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f56042a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f56043b;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|31) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|31) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0055 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0067 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole.ZIGBEE_MASTER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole.ZIGBEE_SLAVE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r4 = com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole.ZIGBEE_NONE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f56042a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r4 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_REPEATER     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM     // Catch:{ NoSuchFieldError -> 0x004c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004c }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004c }
            L_0x004c:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_3G4G_ROUTER     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_AP     // Catch:{ NoSuchFieldError -> 0x005e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_BRIDGE     // Catch:{ NoSuchFieldError -> 0x0071 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0071 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0071 }
            L_0x0071:
                f56043b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.repository.n.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static final DeviceFeatureBean e(com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureBean deviceFeatureBean) {
        int version = deviceFeatureBean.getVersion();
        DeviceFeatureDataBean data = deviceFeatureBean.getData();
        DeviceFeatureTMPDataBean deviceFeatureTMPDataBean = null;
        com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean g10 = data != null ? g(data) : null;
        com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureTMPDataBean tmpData = deviceFeatureBean.getTmpData();
        if (tmpData != null) {
            deviceFeatureTMPDataBean = i(tmpData);
        }
        return new DeviceFeatureBean(version, g10, deviceFeatureTMPDataBean);
    }

    private static final DeviceFeatureComponentBean f(com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureComponentBean deviceFeatureComponentBean) {
        List<NegotiationComponentBean> ownerComponentList = deviceFeatureComponentBean.getOwnerComponentList();
        f0.o(ownerComponentList, "ownerComponentList");
        Iterable<NegotiationComponentBean> iterable = ownerComponentList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (NegotiationComponentBean negotiationComponentBean : iterable) {
            f0.o(negotiationComponentBean, "item");
            arrayList.add(l(negotiationComponentBean));
        }
        List<NegotiationComponentBean> userComponentList = deviceFeatureComponentBean.getUserComponentList();
        f0.o(userComponentList, "userComponentList");
        Iterable<NegotiationComponentBean> iterable2 = userComponentList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (NegotiationComponentBean negotiationComponentBean2 : iterable2) {
            f0.o(negotiationComponentBean2, "item");
            arrayList2.add(l(negotiationComponentBean2));
        }
        return new DeviceFeatureComponentBean(arrayList, arrayList2);
    }

    private static final com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean g(DeviceFeatureDataBean deviceFeatureDataBean) {
        ArrayList arrayList;
        String groupId = deviceFeatureDataBean.getGroupId();
        String groupKey = deviceFeatureDataBean.getGroupKey();
        String groupName = deviceFeatureDataBean.getGroupName();
        String groupInfo = deviceFeatureDataBean.getGroupInfo();
        String location = deviceFeatureDataBean.getLocation();
        String masterDeviceId = deviceFeatureDataBean.getMasterDeviceId();
        EnumDeviceRole role = deviceFeatureDataBean.getRole();
        f0.o(role, "role");
        String j10 = j(role);
        EnumZigbeeRole zigBeeRole = deviceFeatureDataBean.getZigBeeRole();
        f0.o(zigBeeRole, "zigBeeRole");
        String r10 = r(zigBeeRole);
        List<DeviceFeatureReDataBean> reList = deviceFeatureDataBean.getReList();
        if (reList != null) {
            Iterable<DeviceFeatureReDataBean> iterable = reList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (DeviceFeatureReDataBean deviceFeatureReDataBean : iterable) {
                f0.o(deviceFeatureReDataBean, "item");
                arrayList.add(h(deviceFeatureReDataBean));
            }
        } else {
            arrayList = new ArrayList();
        }
        ProviderExtraBean extraISP = deviceFeatureDataBean.getExtraISP();
        return new com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean(groupId, groupKey, groupName, groupInfo, location, masterDeviceId, j10, r10, arrayList, extraISP != null ? n(extraISP) : null, deviceFeatureDataBean.getDeviceColor(), (Boolean) null, 2048, (u) null);
    }

    private static final com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean h(DeviceFeatureReDataBean deviceFeatureReDataBean) {
        String str;
        String deviceId = deviceFeatureReDataBean.getDeviceId();
        String mac = deviceFeatureReDataBean.getMac();
        EnumDeviceNicknameType nickname = deviceFeatureReDataBean.getNickname();
        if (nickname == null || (str = nickname.getName()) == null) {
            str = EnumDeviceNicknameType.CUSTOM.getName();
        }
        String str2 = str;
        String customNickname = deviceFeatureReDataBean.getCustomNickname();
        String deviceModel = deviceFeatureReDataBean.getDeviceModel();
        boolean isGatewaySupport = deviceFeatureReDataBean.isGatewaySupport();
        DeviceFeatureReDataBean.ExtraInfoBean extraInfo = deviceFeatureReDataBean.getExtraInfo();
        return new com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean(deviceId, mac, str2, customNickname, deviceModel, isGatewaySupport, extraInfo != null ? k(extraInfo) : null);
    }

    private static final DeviceFeatureTMPDataBean i(com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureTMPDataBean deviceFeatureTMPDataBean) {
        EnumOperationMode operationMode = deviceFeatureTMPDataBean.getOperationMode();
        f0.o(operationMode, a.c.f59355e0);
        String m10 = m(operationMode);
        com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureComponentBean componentNegotiation = deviceFeatureTMPDataBean.getComponentNegotiation();
        return new DeviceFeatureTMPDataBean(m10, componentNegotiation != null ? f(componentNegotiation) : null);
    }

    private static final String j(EnumDeviceRole enumDeviceRole) {
        return enumDeviceRole == EnumDeviceRole.ROLE_MASTER ? "master" : "slave";
    }

    private static final DeviceFeatureReExtraInfoBean k(DeviceFeatureReDataBean.ExtraInfoBean extraInfoBean) {
        return new DeviceFeatureReExtraInfoBean(extraInfoBean.getDeviceColor());
    }

    private static final com.tplink.apps.network.cloud.basic.repo.device.bo.NegotiationComponentBean l(NegotiationComponentBean negotiationComponentBean) {
        EnumComponent componentId = negotiationComponentBean.getComponentId();
        return new com.tplink.apps.network.cloud.basic.repo.device.bo.NegotiationComponentBean(componentId != null ? componentId.getName() : null, negotiationComponentBean.getVerCode(), negotiationComponentBean.getLock());
    }

    private static final String m(EnumOperationMode enumOperationMode) {
        switch (a.f56043b[enumOperationMode.ordinal()]) {
            case 1:
                return "Router";
            case 2:
                return "LTE";
            case 3:
                return "Repeater";
            case 4:
                return "DSL_Modem";
            case 5:
                return "3G4G_Router";
            case 6:
                return "AP";
            case 7:
                return "Mobile_5G";
            case 8:
                return "Mobile_Bridge";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean n(ProviderExtraBean providerExtraBean) {
        String provider = providerExtraBean.getProvider();
        if (provider == null) {
            provider = null;
        }
        return new com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean(provider);
    }

    /* access modifiers changed from: private */
    public static final TCDeviceOwnerInfoBean o(com.tplink.apps.network.cloud.basic.model.device.TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        return new TCDeviceOwnerInfoBean(tCDeviceOwnerInfoBean.getCloudUserName(), tCDeviceOwnerInfoBean.getNickname(), tCDeviceOwnerInfoBean.getBindingTime(), tCDeviceOwnerInfoBean.getAvatarUrl());
    }

    /* access modifiers changed from: private */
    public static final TCDeviceUserInfoBean p(com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        return new TCDeviceUserInfoBean(tCDeviceUserInfoBean.getCloudUserName(), tCDeviceUserInfoBean.getNickname(), tCDeviceUserInfoBean.getBindingTime(), s(tCDeviceUserInfoBean.getRole()), tCDeviceUserInfoBean.getAvatarUrl());
    }

    /* access modifiers changed from: private */
    public static final TCMeshDeviceBean q(TCGenericDevice tCGenericDevice) {
        TCMeshDeviceBean tCMeshDeviceBean = new TCMeshDeviceBean(tCGenericDevice.toDeviceInfo());
        com.tplink.apps.network.cloud.basic.model.device.a featureInfo = tCGenericDevice.getFeatureInfo();
        if (featureInfo != null) {
            tCMeshDeviceBean.setGatewaySupport(featureInfo.isGatewaySupport());
        }
        return tCMeshDeviceBean;
    }

    private static final String r(EnumZigbeeRole enumZigbeeRole) {
        int i10 = a.f56042a[enumZigbeeRole.ordinal()];
        if (i10 == 1) {
            return "master";
        }
        if (i10 == 2) {
            return "slave";
        }
        if (i10 == 3) {
            return "none";
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final EnumUserRole s(int i10) {
        return i10 == 0 ? EnumUserRole.ROLE_OWNER : EnumUserRole.ROLE_USER;
    }
}
