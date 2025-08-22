package ca;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.b;
import com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.ComponentBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData;
import com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureReInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J,\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u0016\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001dH\u0016J\u0016\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001dH\u0016R$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R0\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/¨\u00067"}, d2 = {"Lca/a;", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "ownerDevice", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "ownerDeviceFeature", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureReInfo;", "reList", "n", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "componentMap", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentBean;", "componentList", "Lkotlin/d1;", "m", "", "isFeatureInfoEmpty", "", "getVersion", "getGroupId", "getGroupName", "getGroupKey", "getMasterDeviceId", "isMasterDevice", "getDeviceNickname", "getSlaveDeviceList", "", "getOwnerComponents", "getUserComponents", "a", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "o", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "r", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;)V", "deviceFeature", "b", "Ljava/util/List;", "slaveDeviceList", "c", "Ljava/util/Map;", "p", "()Ljava/util/Map;", "s", "(Ljava/util/Map;)V", "ownerComponentMap", "d", "q", "t", "userComponentMap", "<init>", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a implements com.tplink.apps.network.cloud.basic.model.device.a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private ArcherDeviceFeatureBean f35589a;
    @Nullable
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public List<TCGenericDevice> f35590b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Map<String, NegotiationComponent> f35591c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Map<String, NegotiationComponent> f35592d;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = r3.getData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(@org.jetbrains.annotations.Nullable com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r3, @org.jetbrains.annotations.NotNull com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r4) {
        /*
            r2 = this;
            java.lang.String r0 = "ownerDevice"
            kotlin.jvm.internal.f0.p(r4, r0)
            r2.<init>()
            r2.f35589a = r3
            r0 = 0
            if (r3 == 0) goto L_0x0018
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData r1 = r3.getData()
            if (r1 == 0) goto L_0x0018
            java.util.List r1 = r1.getReList()
            goto L_0x0019
        L_0x0018:
            r1 = r0
        L_0x0019:
            java.util.List r3 = r2.n(r4, r3, r1)
            r2.f35590b = r3
            com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r3 = r2.f35589a
            if (r3 == 0) goto L_0x002d
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoTmpData r3 = r3.getTmpData()
            if (r3 == 0) goto L_0x002d
            com.tplink.apps.network.cloud.basic.repo.device.bo.ComponentNegoInfo r0 = r3.getComponentInfo()
        L_0x002d:
            if (r0 == 0) goto L_0x0055
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f35591c = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f35592d = r3
            java.util.Map<java.lang.String, com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent> r3 = r2.f35591c
            kotlin.jvm.internal.f0.m(r3)
            java.util.List r4 = r0.getOwnerList()
            r2.m(r3, r4)
            java.util.Map<java.lang.String, com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent> r3 = r2.f35592d
            kotlin.jvm.internal.f0.m(r3)
            java.util.List r4 = r0.getUserList()
            r2.m(r3, r4)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.a.<init>(com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean, com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice):void");
    }

    private final void m(Map<String, NegotiationComponent> map, List<ComponentBean> list) {
        if (list != null) {
            for (ComponentBean next : list) {
                String valueOf = String.valueOf(next.getType());
                NegotiationComponent negotiationComponent = map.get(valueOf);
                if (negotiationComponent == null) {
                    negotiationComponent = new NegotiationComponent(valueOf, new HashMap());
                    map.put(valueOf, negotiationComponent);
                }
                negotiationComponent.getVersionDetails().put(Integer.valueOf(next.getVersion()), Integer.valueOf(next.getLock()));
            }
        }
    }

    private final List<TCGenericDevice> n(TCGenericDevice tCGenericDevice, ArcherDeviceFeatureBean archerDeviceFeatureBean, List<FeatureReInfo> list) {
        if (list == null) {
            return new ArrayList();
        }
        Iterable<FeatureReInfo> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (FeatureReInfo featureReInfo : iterable) {
            TCGenericDevice tCGenericDevice2 = new TCGenericDevice(featureReInfo.toDeviceInfo(tCGenericDevice.toDeviceInfo()), (com.tplink.apps.network.cloud.basic.model.device.a) null, (b) null, 4, (u) null);
            tCGenericDevice2.setFeatureInfo(new a(featureReInfo.toDeviceFeature(archerDeviceFeatureBean), tCGenericDevice2));
            arrayList.add(tCGenericDevice2);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.getData();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getDeviceNickname() {
        /*
            r3 = this;
            com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r0 = r3.f35589a
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData r0 = r0.getData()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getLocation()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            java.lang.String r2 = "custom"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r0 = r3.f35589a
            if (r0 == 0) goto L_0x0036
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData r0 = r0.getData()
            if (r0 == 0) goto L_0x0036
            java.lang.String r1 = r0.getCustomLocation()
            goto L_0x0036
        L_0x0028:
            com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r0 = r3.f35589a
            if (r0 == 0) goto L_0x0036
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData r0 = r0.getData()
            if (r0 == 0) goto L_0x0036
            java.lang.String r1 = r0.getLocation()
        L_0x0036:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.a.getDeviceNickname():java.lang.String");
    }

    @Nullable
    public String getGroupId() {
        FeatureInfoData data;
        ArcherDeviceFeatureBean archerDeviceFeatureBean = this.f35589a;
        if (archerDeviceFeatureBean == null || (data = archerDeviceFeatureBean.getData()) == null) {
            return null;
        }
        return data.getDeviceMac();
    }

    @Nullable
    public String getGroupKey() {
        return null;
    }

    @Nullable
    public String getGroupName() {
        return null;
    }

    @Nullable
    public String getMasterDeviceId() {
        return null;
    }

    @Nullable
    public Map<String, NegotiationComponent> getOwnerComponents() {
        return this.f35591c;
    }

    @Nullable
    public List<TCGenericDevice> getSlaveDeviceList() {
        return this.f35590b;
    }

    @Nullable
    public Map<String, NegotiationComponent> getUserComponents() {
        return this.f35592d;
    }

    public int getVersion() {
        Integer version;
        ArcherDeviceFeatureBean archerDeviceFeatureBean = this.f35589a;
        if (archerDeviceFeatureBean == null || (version = archerDeviceFeatureBean.getVersion()) == null) {
            return 0;
        }
        return version.intValue();
    }

    public boolean isFeatureInfoEmpty() {
        return this.f35589a == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isMasterDevice() {
        /*
            r2 = this;
            com.tplink.apps.network.cloud.basic.repo.device.bo.ArcherDeviceFeatureBean r0 = r2.f35589a
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData r0 = r0.getData()
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getRole()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.lang.String r1 = "Main"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.a.isMasterDevice():boolean");
    }

    @Nullable
    public final ArcherDeviceFeatureBean o() {
        return this.f35589a;
    }

    @Nullable
    public final Map<String, NegotiationComponent> p() {
        return this.f35591c;
    }

    @Nullable
    public final Map<String, NegotiationComponent> q() {
        return this.f35592d;
    }

    public final void r(@Nullable ArcherDeviceFeatureBean archerDeviceFeatureBean) {
        this.f35589a = archerDeviceFeatureBean;
    }

    public final void s(@Nullable Map<String, NegotiationComponent> map) {
        this.f35591c = map;
    }

    public final void t(@Nullable Map<String, NegotiationComponent> map) {
        this.f35592d = map;
    }
}
