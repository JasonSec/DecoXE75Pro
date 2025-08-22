package com.tplink.apps.network.tdp.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.k;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/c;", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "T", "", "Lpe/i;", "tdpDevices", "", "", "a", "Lpe/k;", "Lpe/k;", "b", "()Lpe/k;", "tdpParams", "Ljava/util/List;", "targetDeviceTypes", "<init>", "(Lpe/k;Ljava/util/List;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f44921a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f44922b;

    public c(@NotNull k kVar, @Nullable List<String> list) {
        f0.p(kVar, "tdpParams");
        this.f44921a = kVar;
        this.f44922b = list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0044, code lost:
        if ((r2 == null || r2.length() == 0) == false) goto L_0x0046;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T extends com.tplink.apps.network.tdp.bean.TDPGenericDevice> java.util.Map<java.lang.String, T> a(@org.jetbrains.annotations.NotNull java.util.List<? extends pe.i> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "tdpDevices"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x000e:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x00c4
            java.lang.Object r1 = r8.next()
            pe.i r1 = (pe.i) r1
            boolean r2 = r1 instanceof com.tplink.apps.network.tdp.bean.TDPGenericDevice
            if (r2 == 0) goto L_0x000e
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r1 = (com.tplink.apps.network.tdp.bean.TDPGenericDevice) r1
            java.lang.String r2 = r1.getDeviceType()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0031
            int r2 = r2.length()
            if (r2 != 0) goto L_0x002f
            goto L_0x0031
        L_0x002f:
            r2 = r3
            goto L_0x0032
        L_0x0031:
            r2 = r4
        L_0x0032:
            if (r2 == 0) goto L_0x0046
            java.lang.String r2 = r1.getDeviceModel()
            if (r2 == 0) goto L_0x0043
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r2 = r3
            goto L_0x0044
        L_0x0043:
            r2 = r4
        L_0x0044:
            if (r2 != 0) goto L_0x0079
        L_0x0046:
            java.util.List<java.lang.String> r2 = r7.f44922b
            if (r2 == 0) goto L_0x0079
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r5 = r2 instanceof java.util.Collection
            if (r5 == 0) goto L_0x005b
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x005b
        L_0x0059:
            r2 = r4
            goto L_0x0076
        L_0x005b:
            java.util.Iterator r2 = r2.iterator()
        L_0x005f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0059
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = r1.getDeviceType()
            boolean r5 = kotlin.text.u.K1(r5, r6, r4)
            if (r5 == 0) goto L_0x005f
            r2 = r3
        L_0x0076:
            if (r2 == 0) goto L_0x0079
            goto L_0x000e
        L_0x0079:
            java.lang.String r2 = r1.getDeviceId()
            int r5 = r2.length()
            if (r5 != 0) goto L_0x0085
            r5 = r4
            goto L_0x0086
        L_0x0085:
            r5 = r3
        L_0x0086:
            if (r5 == 0) goto L_0x00b4
            java.lang.String r2 = r1.getMac()
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x0094
            r2 = r4
            goto L_0x0095
        L_0x0094:
            r2 = r3
        L_0x0095:
            if (r2 == 0) goto L_0x00b2
            java.lang.String r2 = r1.getIp()
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x00a3
            r2 = r4
            goto L_0x00a4
        L_0x00a3:
            r2 = r3
        L_0x00a4:
            if (r2 == 0) goto L_0x00b2
            java.lang.String r2 = r1.getMac()
            r1.setDeviceId(r2)
            java.lang.String r2 = r1.getMac()
            goto L_0x00b4
        L_0x00b2:
            java.lang.String r2 = ""
        L_0x00b4:
            int r5 = r2.length()
            if (r5 != 0) goto L_0x00bb
            r3 = r4
        L_0x00bb:
            if (r3 == 0) goto L_0x00bf
            goto L_0x000e
        L_0x00bf:
            r0.put(r2, r1)
            goto L_0x000e
        L_0x00c4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.c.a(java.util.List):java.util.Map");
    }

    @NotNull
    public final k b() {
        return this.f44921a;
    }
}
