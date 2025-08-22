package da;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.a;
import com.tplink.apps.network.cloud.basic.repo.device.bo.Component;
import com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureDataBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureReInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J,\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\u0010\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u0016\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001dH\u0016J\u0016\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001dH\u0016R$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R0\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lda/b;", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "ownerDevice", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "ownerDeviceFeature", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureReInfo;", "reList", "n", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "componentMap", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/Component;", "componentList", "Lkotlin/d1;", "m", "", "isFeatureInfoEmpty", "", "getVersion", "getGroupId", "getGroupName", "getGroupKey", "getDeviceNickname", "getMasterDeviceId", "isMasterDevice", "getSlaveDeviceList", "", "getOwnerComponents", "getUserComponents", "a", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "o", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "r", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;)V", "deviceFeature", "b", "Ljava/util/Map;", "p", "()Ljava/util/Map;", "s", "(Ljava/util/Map;)V", "ownerComponentMap", "c", "q", "t", "userComponentMap", "d", "Ljava/util/List;", "slaveDeviceList", "<init>", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class b implements a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private IspDeviceFeatureBean f47056a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Map<String, NegotiationComponent> f47057b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Map<String, NegotiationComponent> f47058c;
    @Nullable
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public List<TCGenericDevice> f47059d;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = r3.getIspDeviceFeatureDataBean();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.Nullable com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureBean r3, @org.jetbrains.annotations.NotNull com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r4) {
        /*
            r2 = this;
            java.lang.String r0 = "ownerDevice"
            kotlin.jvm.internal.f0.p(r4, r0)
            r2.<init>()
            r2.f47056a = r3
            r0 = 0
            if (r3 == 0) goto L_0x0018
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureDataBean r1 = r3.getIspDeviceFeatureDataBean()
            if (r1 == 0) goto L_0x0018
            java.util.ArrayList r1 = r1.getReList()
            goto L_0x0019
        L_0x0018:
            r1 = r0
        L_0x0019:
            java.util.List r3 = r2.n(r4, r3, r1)
            r2.f47059d = r3
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureBean r3 = r2.f47056a
            if (r3 == 0) goto L_0x002d
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureTmpDataBean r3 = r3.getIspDeviceFeatureTmpDataBean()
            if (r3 == 0) goto L_0x002d
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspFeatureComponentNego r0 = r3.getComponentNego()
        L_0x002d:
            if (r0 == 0) goto L_0x0055
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f47057b = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f47058c = r3
            java.util.Map<java.lang.String, com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent> r3 = r2.f47057b
            kotlin.jvm.internal.f0.m(r3)
            java.util.ArrayList r4 = r0.getOwner()
            r2.m(r3, r4)
            java.util.Map<java.lang.String, com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent> r3 = r2.f47058c
            kotlin.jvm.internal.f0.m(r3)
            java.util.ArrayList r4 = r0.getUser()
            r2.m(r3, r4)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: da.b.<init>(com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureBean, com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice):void");
    }

    private final void m(Map<String, NegotiationComponent> map, List<Component> list) {
        if (list != null) {
            for (Component next : list) {
                String valueOf = String.valueOf(next.getType());
                NegotiationComponent negotiationComponent = map.get(valueOf);
                if (negotiationComponent == null) {
                    negotiationComponent = new NegotiationComponent(valueOf, new HashMap());
                    map.put(valueOf, negotiationComponent);
                }
                Map<Integer, Integer> versionDetails = negotiationComponent.getVersionDetails();
                Integer valueOf2 = Integer.valueOf(next.getVersion());
                Short lock = next.getLock();
                versionDetails.put(valueOf2, Integer.valueOf(lock != null ? lock.shortValue() : 0));
            }
        }
    }

    private final List<TCGenericDevice> n(TCGenericDevice tCGenericDevice, IspDeviceFeatureBean ispDeviceFeatureBean, List<IspDeviceFeatureReInfo> list) {
        if (list == null) {
            return new ArrayList();
        }
        Iterable<IspDeviceFeatureReInfo> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (IspDeviceFeatureReInfo ispDeviceFeatureReInfo : iterable) {
            TCGenericDevice tCGenericDevice2 = new TCGenericDevice(ispDeviceFeatureReInfo.toDeviceInfo(tCGenericDevice.toDeviceInfo()), (a) null, (com.tplink.apps.network.cloud.basic.model.device.b) null, 4, (u) null);
            tCGenericDevice2.setFeatureInfo(new b(ispDeviceFeatureReInfo.toDeviceFeature(ispDeviceFeatureBean), tCGenericDevice2));
            arrayList.add(tCGenericDevice2);
        }
        return arrayList;
    }

    @Nullable
    public String getDeviceNickname() {
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
        IspDeviceFeatureBean ispDeviceFeatureBean = this.f47056a;
        if (ispDeviceFeatureBean == null || (ispDeviceFeatureDataBean = ispDeviceFeatureBean.getIspDeviceFeatureDataBean()) == null) {
            return null;
        }
        return ispDeviceFeatureDataBean.getLocation();
    }

    @Nullable
    public String getGroupId() {
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
        IspDeviceFeatureBean ispDeviceFeatureBean = this.f47056a;
        if (ispDeviceFeatureBean == null || (ispDeviceFeatureDataBean = ispDeviceFeatureBean.getIspDeviceFeatureDataBean()) == null) {
            return null;
        }
        return ispDeviceFeatureDataBean.getGroupId();
    }

    @Nullable
    public String getGroupKey() {
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
        IspDeviceFeatureBean ispDeviceFeatureBean = this.f47056a;
        if (ispDeviceFeatureBean == null || (ispDeviceFeatureDataBean = ispDeviceFeatureBean.getIspDeviceFeatureDataBean()) == null) {
            return null;
        }
        return ispDeviceFeatureDataBean.getGroupId();
    }

    @Nullable
    public String getGroupName() {
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
        IspDeviceFeatureBean ispDeviceFeatureBean = this.f47056a;
        if (ispDeviceFeatureBean == null || (ispDeviceFeatureDataBean = ispDeviceFeatureBean.getIspDeviceFeatureDataBean()) == null) {
            return null;
        }
        return ispDeviceFeatureDataBean.getGroupName();
    }

    @Nullable
    public String getMasterDeviceId() {
        return null;
    }

    @Nullable
    public Map<String, NegotiationComponent> getOwnerComponents() {
        return this.f47057b;
    }

    @Nullable
    public List<TCGenericDevice> getSlaveDeviceList() {
        return this.f47059d;
    }

    @Nullable
    public Map<String, NegotiationComponent> getUserComponents() {
        return this.f47058c;
    }

    public int getVersion() {
        Integer version;
        IspDeviceFeatureBean ispDeviceFeatureBean = this.f47056a;
        if (ispDeviceFeatureBean == null || (version = ispDeviceFeatureBean.getVersion()) == null) {
            return 0;
        }
        return version.intValue();
    }

    public boolean isFeatureInfoEmpty() {
        return this.f47056a == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIspDeviceFeatureDataBean();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isMasterDevice() {
        /*
            r2 = this;
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureBean r0 = r2.f47056a
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureDataBean r0 = r0.getIspDeviceFeatureDataBean()
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getRole()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.lang.String r1 = "controller"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: da.b.isMasterDevice():boolean");
    }

    @Nullable
    public final IspDeviceFeatureBean o() {
        return this.f47056a;
    }

    @Nullable
    public final Map<String, NegotiationComponent> p() {
        return this.f47057b;
    }

    @Nullable
    public final Map<String, NegotiationComponent> q() {
        return this.f47058c;
    }

    public final void r(@Nullable IspDeviceFeatureBean ispDeviceFeatureBean) {
        this.f47056a = ispDeviceFeatureBean;
    }

    public final void s(@Nullable Map<String, NegotiationComponent> map) {
        this.f47057b = map;
    }

    public final void t(@Nullable Map<String, NegotiationComponent> map) {
        this.f47058c = map;
    }
}
