package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.context.TCAccountBean;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0018\b\u0016\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0017\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0004X\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0004X\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010 \u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00058\u0004X\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001c\u0010$\u001a\u0004\u0018\u00010\u00058\u0004X\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001fR$\u0010*\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010,\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010%\u001a\u0004\b\u001c\u0010'\"\u0004\b+\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/apps/network/manager/repo/n1;", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "k", "i", "", "filterDeviceKey", "Lkotlin/d1;", "b", "a", "network", "", "m", "Lcom/tplink/cloud/context/TCAccountBean;", "Lcom/tplink/cloud/context/TCAccountBean;", "c", "()Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "g", "()Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "lastNetworkTrait", "", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "networkMap", "d", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "preferDeviceKey", "e", "lastGroupId", "f", "lastMasterDeviceId", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "l", "()Lcom/tplink/apps/network/manager/model/GenericNetwork;", "o", "(Lcom/tplink/apps/network/manager/model/GenericNetwork;)V", "resultNetwork", "n", "cloudResultNetwork", "<init>", "(Lcom/tplink/cloud/context/TCAccountBean;Lcom/tplink/apps/network/manager/repo/NetworkTrait;Ljava/util/Map;Ljava/lang/String;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public class n1 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final TCAccountBean f44489a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final NetworkTrait f44490b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, GenericNetwork> f44491c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f44492d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f44493e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final String f44494f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private GenericNetwork f44495g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private GenericNetwork f44496h;

    public n1(@Nullable TCAccountBean tCAccountBean, @Nullable NetworkTrait networkTrait, @NotNull Map<String, GenericNetwork> map, @Nullable String str) {
        f0.p(map, "networkMap");
        this.f44489a = tCAccountBean;
        this.f44490b = networkTrait;
        this.f44491c = map;
        this.f44492d = str;
        String str2 = null;
        this.f44493e = networkTrait != null ? networkTrait.getGroupId() : null;
        this.f44494f = networkTrait != null ? networkTrait.getMasterDeviceId() : str2;
    }

    public void a(@Nullable String str) {
        int i10;
        Map<String, GenericNetwork> map = this.f44491c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, GenericNetwork>> it2 = map.entrySet().iterator();
        while (true) {
            boolean z10 = false;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry next = it2.next();
            if (((GenericNetwork) next.getValue()).U(this.f44489a) && (str == null || !u.u2((String) next.getKey(), str, false, 2, (Object) null))) {
                z10 = true;
            }
            if (z10) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        GenericNetwork genericNetwork = null;
        GenericNetwork genericNetwork2 = null;
        GenericNetwork genericNetwork3 = null;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            GenericNetwork genericNetwork4 = (GenericNetwork) entry.getValue();
            String str3 = this.f44492d;
            if (str3 != null && u.u2(str2, str3, false, 2, (Object) null) && genericNetwork == null) {
                genericNetwork = genericNetwork4;
            }
            if (f0.g(str2, this.f44494f + this.f44493e)) {
                genericNetwork2 = genericNetwork4;
            }
            if (genericNetwork3 != null) {
                String w10 = genericNetwork3.w();
                if (w10 != null) {
                    String w11 = genericNetwork4.w();
                    if (w11 == null) {
                        w11 = "";
                    }
                    i10 = w10.compareTo(w11);
                } else {
                    i10 = 0;
                }
                if (i10 <= 0) {
                }
            }
            genericNetwork3 = genericNetwork4;
        }
        if (genericNetwork == null) {
            genericNetwork = genericNetwork2;
        }
        if (!(genericNetwork == null && this.f44492d == null)) {
            genericNetwork3 = genericNetwork;
        }
        this.f44495g = genericNetwork3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: com.tplink.apps.network.manager.model.GenericNetwork} */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x016a, code lost:
        if ((r1 != null && r1.hasCloudData()) != false) goto L_0x016e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0183, code lost:
        if ((r1 != null && r1.hasCloudData()) != false) goto L_0x0187;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b7, code lost:
        if (r7 > 0) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d9, code lost:
        if (r3 > 0) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0151, code lost:
        if ((r1 != null && r1.hasCloudData()) == false) goto L_0x0154;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0150  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.Nullable java.lang.String r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Map<java.lang.String, com.tplink.apps.network.manager.model.GenericNetwork> r3 = r0.f44491c
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x0018:
            boolean r5 = r3.hasNext()
            r6 = 1
            if (r5 == 0) goto L_0x0053
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r8 = r5.getValue()
            com.tplink.apps.network.manager.model.GenericNetwork r8 = (com.tplink.apps.network.manager.model.GenericNetwork) r8
            java.lang.String r8 = r8.w()
            if (r1 == 0) goto L_0x003a
            int r9 = r17.length()
            if (r9 != 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r9 = 0
            goto L_0x003b
        L_0x003a:
            r9 = r6
        L_0x003b:
            if (r9 != 0) goto L_0x0045
            boolean r8 = kotlin.jvm.internal.f0.g(r1, r8)
            if (r8 != 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r6 = 0
        L_0x0045:
            if (r6 == 0) goto L_0x0018
            java.lang.Object r6 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            r4.put(r6, r5)
            goto L_0x0018
        L_0x0053:
            java.util.Set r1 = r4.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r4 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x0061:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x010b
            java.lang.Object r12 = r1.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getValue()
            com.tplink.apps.network.manager.model.GenericNetwork r13 = (com.tplink.apps.network.manager.model.GenericNetwork) r13
            java.lang.String r14 = r13.w()
            boolean r15 = r0.m(r13)
            java.lang.Object r12 = r12.getKey()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = r0.f44494f
            r3.append(r7)
            java.lang.String r7 = r0.f44493e
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            boolean r3 = kotlin.jvm.internal.f0.g(r12, r3)
            if (r3 == 0) goto L_0x00a0
            if (r15 == 0) goto L_0x009f
            if (r5 != 0) goto L_0x009f
            r5 = r13
            r9 = r5
            goto L_0x00a0
        L_0x009f:
            r9 = r13
        L_0x00a0:
            java.lang.String r3 = ""
            if (r15 == 0) goto L_0x00ba
            if (r8 == 0) goto L_0x00b9
            java.lang.String r7 = r8.w()
            if (r7 == 0) goto L_0x00b6
            if (r14 != 0) goto L_0x00b0
            r12 = r3
            goto L_0x00b1
        L_0x00b0:
            r12 = r14
        L_0x00b1:
            int r7 = r7.compareTo(r12)
            goto L_0x00b7
        L_0x00b6:
            r7 = 0
        L_0x00b7:
            if (r7 <= 0) goto L_0x00ba
        L_0x00b9:
            r8 = r13
        L_0x00ba:
            java.lang.String r7 = r0.f44494f
            boolean r7 = kotlin.jvm.internal.f0.g(r14, r7)
            if (r7 == 0) goto L_0x00c3
            r10 = r13
        L_0x00c3:
            if (r11 == 0) goto L_0x00db
            java.lang.String r7 = r11.w()
            if (r7 == 0) goto L_0x00d8
            java.lang.String r12 = r13.w()
            if (r12 != 0) goto L_0x00d2
            goto L_0x00d3
        L_0x00d2:
            r3 = r12
        L_0x00d3:
            int r3 = r7.compareTo(r3)
            goto L_0x00d9
        L_0x00d8:
            r3 = 0
        L_0x00d9:
            if (r3 <= 0) goto L_0x00dc
        L_0x00db:
            r11 = r13
        L_0x00dc:
            java.lang.String r3 = r0.f44492d
            if (r3 == 0) goto L_0x00e9
            int r3 = r3.length()
            if (r3 != 0) goto L_0x00e7
            goto L_0x00e9
        L_0x00e7:
            r3 = 0
            goto L_0x00ea
        L_0x00e9:
            r3 = r6
        L_0x00ea:
            if (r3 != 0) goto L_0x00f5
            java.lang.String r3 = r0.f44492d
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r14)
            if (r3 == 0) goto L_0x00f5
            r4 = r13
        L_0x00f5:
            com.tplink.apps.network.manager.model.GenericDevice r3 = r13.p()
            if (r3 == 0) goto L_0x0103
            boolean r3 = r3.hasTdpData()
            if (r3 != r6) goto L_0x0103
            r3 = r6
            goto L_0x0104
        L_0x0103:
            r3 = 0
        L_0x0104:
            if (r3 == 0) goto L_0x0061
            r2.add(r13)
            goto L_0x0061
        L_0x010b:
            if (r4 == 0) goto L_0x010e
            goto L_0x010f
        L_0x010e:
            r4 = r5
        L_0x010f:
            if (r4 != 0) goto L_0x0112
            r4 = r8
        L_0x0112:
            if (r4 != 0) goto L_0x0115
            r4 = r9
        L_0x0115:
            if (r4 != 0) goto L_0x0118
            r4 = r10
        L_0x0118:
            if (r4 != 0) goto L_0x011b
            r4 = r11
        L_0x011b:
            if (r4 == 0) goto L_0x0124
            java.util.Collection r1 = kotlin.jvm.internal.t0.a(r2)
            r1.remove(r4)
        L_0x0124:
            if (r8 == 0) goto L_0x013b
            if (r8 == r4) goto L_0x013b
            com.tplink.apps.network.manager.model.GenericDevice r1 = r8.p()
            if (r1 == 0) goto L_0x0136
            boolean r1 = r1.hasCloudData()
            if (r1 != r6) goto L_0x0136
            r1 = r6
            goto L_0x0137
        L_0x0136:
            r1 = 0
        L_0x0137:
            if (r1 == 0) goto L_0x013b
            r3 = r8
            goto L_0x013c
        L_0x013b:
            r3 = 0
        L_0x013c:
            if (r3 != 0) goto L_0x0154
            if (r9 == 0) goto L_0x0154
            if (r9 == r4) goto L_0x0154
            com.tplink.apps.network.manager.model.GenericDevice r1 = r9.p()
            if (r1 == 0) goto L_0x0150
            boolean r1 = r1.hasCloudData()
            if (r1 != r6) goto L_0x0150
            r1 = r6
            goto L_0x0151
        L_0x0150:
            r1 = 0
        L_0x0151:
            if (r1 == 0) goto L_0x0154
            goto L_0x0155
        L_0x0154:
            r9 = r3
        L_0x0155:
            if (r9 != 0) goto L_0x016d
            if (r10 == 0) goto L_0x016d
            if (r10 == r4) goto L_0x016d
            com.tplink.apps.network.manager.model.GenericDevice r1 = r10.p()
            if (r1 == 0) goto L_0x0169
            boolean r1 = r1.hasCloudData()
            if (r1 != r6) goto L_0x0169
            r1 = r6
            goto L_0x016a
        L_0x0169:
            r1 = 0
        L_0x016a:
            if (r1 == 0) goto L_0x016d
            goto L_0x016e
        L_0x016d:
            r10 = r9
        L_0x016e:
            if (r10 != 0) goto L_0x0186
            if (r11 == 0) goto L_0x0186
            if (r11 == r4) goto L_0x0186
            com.tplink.apps.network.manager.model.GenericDevice r1 = r11.p()
            if (r1 == 0) goto L_0x0182
            boolean r1 = r1.hasCloudData()
            if (r1 != r6) goto L_0x0182
            r1 = r6
            goto L_0x0183
        L_0x0182:
            r1 = 0
        L_0x0183:
            if (r1 == 0) goto L_0x0186
            goto L_0x0187
        L_0x0186:
            r11 = r10
        L_0x0187:
            if (r11 != 0) goto L_0x0198
            boolean r1 = r2.isEmpty()
            r1 = r1 ^ r6
            if (r1 == 0) goto L_0x0198
            r1 = 0
            java.lang.Object r1 = r2.get(r1)
            r11 = r1
            com.tplink.apps.network.manager.model.GenericNetwork r11 = (com.tplink.apps.network.manager.model.GenericNetwork) r11
        L_0x0198:
            r0.f44495g = r4
            r0.f44496h = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.repo.n1.b(java.lang.String):void");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TCAccountBean c() {
        return this.f44489a;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final GenericNetwork d() {
        return this.f44496h;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String e() {
        return this.f44493e;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String f() {
        return this.f44494f;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final NetworkTrait g() {
        return this.f44490b;
    }

    @NotNull
    public final Map<String, GenericNetwork> h() {
        return this.f44491c;
    }

    @Nullable
    public final GenericNetwork i() {
        return this.f44496h;
    }

    @Nullable
    public final String j() {
        return this.f44492d;
    }

    @Nullable
    public final GenericNetwork k() {
        return this.f44495g;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final GenericNetwork l() {
        return this.f44495g;
    }

    public boolean m(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "network");
        return genericNetwork.U(this.f44489a);
    }

    /* access modifiers changed from: protected */
    public final void n(@Nullable GenericNetwork genericNetwork) {
        this.f44496h = genericNetwork;
    }

    /* access modifiers changed from: protected */
    public final void o(@Nullable GenericNetwork genericNetwork) {
        this.f44495g = genericNetwork;
    }
}
