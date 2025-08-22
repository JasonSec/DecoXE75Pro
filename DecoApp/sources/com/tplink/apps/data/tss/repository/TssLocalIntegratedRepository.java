package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssReport;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u0005H\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002J\f\u0010\u0010\u001a\u00020\f*\u00020\u0003H\u0002J\f\u0010\u0011\u001a\u00020\u0007*\u00020\u0003H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J \u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00050\u0016H\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/tss/repository/TssLocalIntegratedRepository;", "Lcom/tplink/apps/data/tss/repository/f;", "", "Lcom/tplink/apps/data/tss/model/TssReport;", "tssReports", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "categoryMap", "Lkotlin/d1;", "I", "eeDevice", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "erDevice", "", "K", "H", "G", "mac", "s", "meshType", "p", "Lio/reactivex/z;", "c", "a", "Ljava/util/Map;", "tssNetworkMap", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
public abstract class TssLocalIntegratedRepository implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, TssNetworkBean> f29427a = new HashMap();

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = com.tplink.apps.data.tss.repository.e.d((r1 = r1.getDeviceModel()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.tss.model.TssDeviceBean G(com.tplink.apps.data.tss.model.TssReport r27) {
        /*
            r26 = this;
            com.tplink.apps.data.tss.model.TssProvisionee r0 = r27.getProvisionee()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = r0.getDeviceType()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = com.tplink.apps.data.tss.repository.e.c(r0)
            if (r0 != 0) goto L_0x0014
        L_0x0012:
            java.lang.String r0 = "TP-Link"
        L_0x0014:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            java.lang.String r7 = ""
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.getDeviceModel()
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = com.tplink.apps.data.tss.repository.e.d(r1)
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r8 = r1
            goto L_0x002c
        L_0x002b:
            r8 = r7
        L_0x002c:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x003b
            java.lang.String r1 = r1.getDeviceMac()
            if (r1 != 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r9 = r1
            goto L_0x003c
        L_0x003b:
            r9 = r7
        L_0x003c:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x004b
            java.lang.String r1 = r1.getDeviceType()
            if (r1 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r12 = r1
            goto L_0x004c
        L_0x004b:
            r12 = r7
        L_0x004c:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = r1.getCountryCode()
            if (r1 != 0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            r13 = r1
            goto L_0x005c
        L_0x005b:
            r13 = r7
        L_0x005c:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x006c
            java.lang.String r1 = r1.getHardwareVersion()
            if (r1 != 0) goto L_0x0069
            goto L_0x006c
        L_0x0069:
            r21 = r1
            goto L_0x006e
        L_0x006c:
            r21 = r7
        L_0x006e:
            java.lang.String r22 = r27.getShellColor()
            com.tplink.apps.data.tss.model.a r10 = new com.tplink.apps.data.tss.model.a
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x0083
            java.lang.String r1 = r1.getDeviceType()
            if (r1 != 0) goto L_0x0081
            goto L_0x0083
        L_0x0081:
            r3 = r1
            goto L_0x0084
        L_0x0083:
            r3 = r7
        L_0x0084:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x0093
            java.lang.String r1 = r1.getCountryCode()
            if (r1 != 0) goto L_0x0091
            goto L_0x0093
        L_0x0091:
            r5 = r1
            goto L_0x0094
        L_0x0093:
            r5 = r7
        L_0x0094:
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x00a3
            java.lang.String r1 = r1.getHardwareVersion()
            if (r1 != 0) goto L_0x00a1
            goto L_0x00a3
        L_0x00a1:
            r6 = r1
            goto L_0x00a4
        L_0x00a3:
            r6 = r7
        L_0x00a4:
            r1 = r10
            r2 = r0
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r6 = r26
            int r23 = r6.k(r10)
            com.tplink.apps.data.tss.model.TssProvisionee r1 = r27.getProvisionee()
            if (r1 == 0) goto L_0x00c0
            java.lang.String r1 = r1.getGroupId()
            if (r1 != 0) goto L_0x00bd
            goto L_0x00c0
        L_0x00bd:
            r24 = r1
            goto L_0x00c2
        L_0x00c0:
            r24 = r7
        L_0x00c2:
            int r18 = r27.getReplacementVersion()
            com.tplink.apps.data.tss.model.TssDeviceBean r25 = new com.tplink.apps.data.tss.model.TssDeviceBean
            r1 = r25
            java.lang.String r3 = ""
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r14 = 1
            r15 = 0
            r16 = 1
            r17 = 0
            r19 = 40960(0xa000, float:5.7397E-41)
            r20 = 0
            r2 = r0
            r4 = r9
            r5 = r12
            r6 = r21
            r7 = r8
            r8 = r23
            r9 = r24
            r12 = r13
            r13 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.repository.TssLocalIntegratedRepository.G(com.tplink.apps.data.tss.model.TssReport):com.tplink.apps.data.tss.model.TssDeviceBean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = com.tplink.apps.data.tss.repository.e.d((r1 = r1.getDeviceModel()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.tss.model.TssNetworkBean H(com.tplink.apps.data.tss.model.TssReport r22) {
        /*
            r21 = this;
            com.tplink.apps.data.tss.model.TssProvisioner r0 = r22.getProvisioner()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = r0.getDeviceType()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = com.tplink.apps.data.tss.repository.e.c(r0)
            if (r0 != 0) goto L_0x0014
        L_0x0012:
            java.lang.String r0 = "TP-Link"
        L_0x0014:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.getDeviceModel()
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = com.tplink.apps.data.tss.repository.e.d(r1)
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r7 = r1
            goto L_0x002c
        L_0x002b:
            r7 = r2
        L_0x002c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x003b
            java.lang.String r1 = r1.getDeviceId()
            if (r1 != 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r8 = r1
            goto L_0x003c
        L_0x003b:
            r8 = r2
        L_0x003c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x004b
            java.lang.String r1 = r1.getDeviceMac()
            if (r1 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r9 = r1
            goto L_0x004c
        L_0x004b:
            r9 = r2
        L_0x004c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = r1.getDeviceType()
            if (r1 != 0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            r10 = r1
            goto L_0x005c
        L_0x005b:
            r10 = r2
        L_0x005c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x006b
            java.lang.String r1 = r1.getSystemMode()
            if (r1 != 0) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r11 = r1
            goto L_0x006c
        L_0x006b:
            r11 = r2
        L_0x006c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x007b
            java.lang.String r1 = r1.getCountryCode()
            if (r1 != 0) goto L_0x0079
            goto L_0x007b
        L_0x0079:
            r14 = r1
            goto L_0x007c
        L_0x007b:
            r14 = r2
        L_0x007c:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x008b
            java.lang.String r1 = r1.getHardwareVersion()
            if (r1 != 0) goto L_0x0089
            goto L_0x008b
        L_0x0089:
            r13 = r1
            goto L_0x008c
        L_0x008b:
            r13 = r2
        L_0x008c:
            com.tplink.apps.data.tss.model.a r12 = new com.tplink.apps.data.tss.model.a
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x009d
            java.lang.String r1 = r1.getDeviceType()
            if (r1 != 0) goto L_0x009b
            goto L_0x009d
        L_0x009b:
            r3 = r1
            goto L_0x009e
        L_0x009d:
            r3 = r2
        L_0x009e:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x00ad
            java.lang.String r1 = r1.getCountryCode()
            if (r1 != 0) goto L_0x00ab
            goto L_0x00ad
        L_0x00ab:
            r5 = r1
            goto L_0x00ae
        L_0x00ad:
            r5 = r2
        L_0x00ae:
            com.tplink.apps.data.tss.model.TssProvisioner r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x00bd
            java.lang.String r1 = r1.getHardwareVersion()
            if (r1 != 0) goto L_0x00bb
            goto L_0x00bd
        L_0x00bb:
            r6 = r1
            goto L_0x00be
        L_0x00bd:
            r6 = r2
        L_0x00be:
            r1 = r12
            r2 = r0
            r4 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r15 = r21
            int r12 = r15.k(r12)
            com.tplink.apps.data.tss.model.TssCapability r1 = r22.getCapability()
            if (r1 == 0) goto L_0x00d6
            java.util.List r1 = r1.getMeshType()
            if (r1 != 0) goto L_0x00db
        L_0x00d6:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x00db:
            r16 = r1
            com.tplink.apps.data.tss.model.TssCapability r1 = r22.getCapability()
            if (r1 == 0) goto L_0x00e9
            java.util.List r1 = r1.getModemType()
            if (r1 != 0) goto L_0x00ee
        L_0x00e9:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x00ee:
            r17 = r1
            com.tplink.apps.data.tss.model.TssNetworkBean r18 = new com.tplink.apps.data.tss.model.TssNetworkBean
            java.lang.String r19 = ""
            java.lang.String r20 = ""
            r1 = r18
            r2 = r0
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r8 = r12
            r9 = r19
            r10 = r20
            r11 = r16
            r12 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.repository.TssLocalIntegratedRepository.H(com.tplink.apps.data.tss.model.TssReport):com.tplink.apps.data.tss.model.TssNetworkBean");
    }

    /* access modifiers changed from: private */
    public final void I(List<TssReport> list, Map<String, List<TssDeviceBean>> map) {
        this.f29427a.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (TssReport next : list) {
            TssDeviceBean G = G(next);
            TssNetworkBean H = H(next);
            if (!j().contains(G.getDeviceMac()) && K(G, H)) {
                this.f29427a.put(G.getDeviceMac(), H);
                String brandType = G.getBrandType();
                switch (brandType.hashCode()) {
                    case 2126029:
                        if (brandType.equals("Deco")) {
                            arrayList.add(G);
                            break;
                        } else {
                            break;
                        }
                    case 2599244:
                        if (brandType.equals("Tapo")) {
                            arrayList2.add(G);
                            break;
                        } else {
                            break;
                        }
                    case 1959254490:
                        if (brandType.equals("Aginet")) {
                            arrayList4.add(G);
                            break;
                        } else {
                            break;
                        }
                    case 1969228707:
                        if (brandType.equals("Archer")) {
                            arrayList3.add(G);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        map.put("Deco", arrayList);
        map.put("Tapo", arrayList2);
        map.put("Archer", arrayList3);
        map.put("Aginet", arrayList4);
    }

    /* access modifiers changed from: private */
    public static final Map J(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final boolean K(TssDeviceBean tssDeviceBean, TssNetworkBean tssNetworkBean) {
        if (l().contains(tssDeviceBean.getBrandType())) {
            return !tssNetworkBean.getMeshType().isEmpty();
        }
        return true;
    }

    @NotNull
    public z<Map<String, List<TssDeviceBean>>> c() {
        z<R> map = e().map(new d(new TssLocalIntegratedRepository$getLocalTssDevices$1(this)));
        f0.o(map, "override fun getLocalTss…tegoryMap\n        }\n    }");
        return map;
    }

    public boolean p(@NotNull String str, @NotNull String str2) {
        List<String> meshType;
        f0.p(str, "mac");
        f0.p(str2, "meshType");
        TssNetworkBean tssNetworkBean = this.f29427a.get(str);
        if (tssNetworkBean == null || (meshType = tssNetworkBean.getMeshType()) == null) {
            return false;
        }
        return meshType.contains(str2);
    }

    @Nullable
    public TssNetworkBean s(@NotNull String str) {
        f0.p(str, "mac");
        return this.f29427a.get(str);
    }
}
