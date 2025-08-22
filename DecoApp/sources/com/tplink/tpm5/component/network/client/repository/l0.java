package com.tplink.tpm5.component.network.client.repository;

import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.EnumClientConnectionType;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSignalLevelBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a=\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\n\u0010\u0012\u001a\u00020\u0011*\u00020\u0010\u001a\u0016\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014*\u00020\u0013\u001a\f\u0010\u0019\u001a\u00020\u0015*\u0004\u0018\u00010\u0018\u001a\"\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\f\u001aX\u0010%\u001a\u00020\u00032\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00102\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020\u0003\u001a\u000e\u0010&\u001a\u00020\u0003*\u0004\u0018\u00010\u0010H\u0002¨\u0006'"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "b", "", "block", "cameraClock", "isHost", "isAPMode", "isSpeedLimitSupport", "c", "(Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;ZLjava/lang/Boolean;ZZLjava/lang/Boolean;)Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "", "mac", "a", "(Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lcom/tplink/tpm5/component/network/client/repository/bo/LinkedDeviceBean;", "Lcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;", "f", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientSignalLevelBean;", "", "Lcom/tplink/apps/data/client/model/EnumClientConnectionType;", "", "d", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "e", "online", "ip", "h", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBlockBean;", "clientBlockMap", "isOnline", "isGuestNetworkAccess", "isWhiteListMode", "linkedDeviceBean", "interfaceType", "isIotClient", "g", "i", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class l0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f72518a;

        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(2:25|26)|27|29) */
        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|29) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6_2     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.WIRED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.ZIGBEE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BLUETOOTH     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.PLC     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND6     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                f72518a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.l0.a.<clinit>():void");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r0 = com.tplink.tpm5.component.smart.repository.x.n(r22.getLinked_device_info());
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.client.model.ClientSampleModel a(@org.jetbrains.annotations.NotNull com.tplink.apps.data.iot.client.model.base.IotClientBean r22, @org.jetbrains.annotations.Nullable java.lang.String r23, boolean r24, @org.jetbrains.annotations.Nullable java.lang.Boolean r25, @org.jetbrains.annotations.Nullable java.lang.Boolean r26) {
        /*
            java.lang.String r0 = "<this>"
            r1 = r22
            kotlin.jvm.internal.f0.p(r1, r0)
            boolean r0 = r22.isOnline()
            r2 = 0
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean r0 = r22.getLinked_device_info()
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r0 = com.tplink.tpm5.component.smart.repository.x.n(r0)
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.client.model.LinkedDeviceSampleModel r0 = f(r0)
            r9 = r0
            goto L_0x001f
        L_0x001e:
            r9 = r2
        L_0x001f:
            boolean r0 = r22.isOnline()
            if (r0 == 0) goto L_0x0034
            com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean r0 = r22.getLinked_device_info()
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r0 = com.tplink.tpm5.component.smart.repository.x.n(r0)
            if (r0 == 0) goto L_0x0034
            android.util.Pair r0 = com.tplink.tpm5.util.extensions.b.l(r0)
            goto L_0x0035
        L_0x0034:
            r0 = r2
        L_0x0035:
            r10 = 0
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = r26
            boolean r3 = kotlin.jvm.internal.f0.g(r4, r3)
            if (r3 == 0) goto L_0x0048
            boolean r3 = r22.isSpeedLimited()
            if (r3 == 0) goto L_0x0048
            r3 = 1
            goto L_0x0049
        L_0x0048:
            r3 = 0
        L_0x0049:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r24)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r5 = r25
            java.lang.Integer r15 = com.tplink.tpm5.util.extensions.b.o(r4, r5, r14, r3)
            com.tplink.apps.data.client.model.ClientSampleModel r21 = new com.tplink.apps.data.client.model.ClientSampleModel
            java.lang.String r5 = r22.getName()
            java.lang.String r6 = "iot_device"
            boolean r7 = r22.isOnline()
            r8 = 0
            r11 = 0
            r12 = -1
            r13 = 0
            if (r0 == 0) goto L_0x0072
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            r16 = r1
            goto L_0x0074
        L_0x0072:
            r16 = r2
        L_0x0074:
            if (r0 == 0) goto L_0x007b
            java.lang.Object r0 = r0.second
            r2 = r0
            java.lang.Integer r2 = (java.lang.Integer) r2
        L_0x007b:
            r17 = r2
            r18 = 0
            r19 = 16384(0x4000, float:2.2959E-41)
            r20 = 0
            r3 = r21
            r4 = r23
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.l0.a(com.tplink.apps.data.iot.client.model.base.IotClientBean, java.lang.String, boolean, java.lang.Boolean, java.lang.Boolean):com.tplink.apps.data.client.model.ClientSampleModel");
    }

    @NotNull
    public static final ClientSampleModel b(@NotNull ClientBean clientBean) {
        f0.p(clientBean, "<this>");
        String mac = clientBean.getMac();
        String name = clientBean.getName();
        String clientType = clientBean.getClientType();
        boolean isOnline = clientBean.isOnline();
        boolean isDefaultName = clientBean.isDefaultName();
        LinkedDeviceBean linkedDeviceInfo = clientBean.getLinkedDeviceInfo();
        return new ClientSampleModel(mac, name, clientType, isOnline, isDefaultName, linkedDeviceInfo != null ? f(linkedDeviceInfo) : null, clientBean.isEnablePriority(), (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32640, (u) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r0 = r22.getLinkedDeviceInfo();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.client.model.ClientSampleModel c(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.network.client.repository.bo.ClientBean r22, boolean r23, @org.jetbrains.annotations.Nullable java.lang.Boolean r24, boolean r25, boolean r26, @org.jetbrains.annotations.Nullable java.lang.Boolean r27) {
        /*
            java.lang.String r0 = "<this>"
            r1 = r22
            kotlin.jvm.internal.f0.p(r1, r0)
            boolean r0 = r22.isOnline()
            r2 = 0
            if (r0 == 0) goto L_0x001a
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r0 = r22.getLinkedDeviceInfo()
            if (r0 == 0) goto L_0x001a
            com.tplink.apps.data.client.model.LinkedDeviceSampleModel r0 = f(r0)
            r9 = r0
            goto L_0x001b
        L_0x001a:
            r9 = r2
        L_0x001b:
            boolean r0 = r22.isOnline()
            if (r0 == 0) goto L_0x002c
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r0 = r22.getLinkedDeviceInfo()
            if (r0 == 0) goto L_0x002c
            android.util.Pair r0 = com.tplink.tpm5.util.extensions.b.l(r0)
            goto L_0x002d
        L_0x002c:
            r0 = r2
        L_0x002d:
            r3 = 1
            r4 = 0
            if (r26 != 0) goto L_0x0039
            boolean r5 = r22.isEnablePriority()
            if (r5 == 0) goto L_0x0039
            r10 = r3
            goto L_0x003a
        L_0x0039:
            r10 = r4
        L_0x003a:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r6 = r27
            boolean r5 = kotlin.jvm.internal.f0.g(r6, r5)
            if (r5 == 0) goto L_0x004b
            boolean r5 = r22.isSpeedLimitEnabled()
            if (r5 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r3 = r4
        L_0x004c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r23)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r10)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r6 = r24
            java.lang.Integer r15 = com.tplink.tpm5.util.extensions.b.o(r4, r6, r5, r3)
            com.tplink.apps.data.client.model.ClientSampleModel r21 = new com.tplink.apps.data.client.model.ClientSampleModel
            java.lang.String r4 = r22.getMac()
            java.lang.String r5 = r22.getName()
            java.lang.String r6 = r22.getClientType()
            boolean r7 = r22.isOnline()
            boolean r8 = r22.isDefaultName()
            java.lang.Integer r11 = r22.getTimePeriod()
            int r12 = r22.getRemainTime()
            java.lang.String r13 = r22.getIp()
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r25)
            if (r0 == 0) goto L_0x008d
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            r16 = r1
            goto L_0x008f
        L_0x008d:
            r16 = r2
        L_0x008f:
            if (r0 == 0) goto L_0x0096
            java.lang.Object r0 = r0.second
            r2 = r0
            java.lang.Integer r2 = (java.lang.Integer) r2
        L_0x0096:
            r17 = r2
            r18 = 0
            r19 = 16384(0x4000, float:2.2959E-41)
            r20 = 0
            r3 = r21
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.l0.c(com.tplink.tpm5.component.network.client.repository.bo.ClientBean, boolean, java.lang.Boolean, boolean, boolean, java.lang.Boolean):com.tplink.apps.data.client.model.ClientSampleModel");
    }

    @NotNull
    public static final Map<EnumClientConnectionType, Integer> d(@NotNull ClientSignalLevelBean clientSignalLevelBean) {
        f0.p(clientSignalLevelBean, "<this>");
        EnumMap enumMap = new EnumMap(EnumClientConnectionType.class);
        enumMap.put(EnumClientConnectionType.BAND2_4, Integer.valueOf(clientSignalLevelBean.getBand2G4()));
        enumMap.put(EnumClientConnectionType.BAND5, Integer.valueOf(clientSignalLevelBean.getBand5G()));
        enumMap.put(EnumClientConnectionType.BAND5_1, Integer.valueOf(clientSignalLevelBean.getBand5G1()));
        enumMap.put(EnumClientConnectionType.BAND5_2, Integer.valueOf(clientSignalLevelBean.getBand5G2()));
        enumMap.put(EnumClientConnectionType.BAND6, Integer.valueOf(clientSignalLevelBean.getBand6G()));
        enumMap.put(EnumClientConnectionType.BAND6_2, Integer.valueOf(clientSignalLevelBean.getBand6G2()));
        enumMap.put(EnumClientConnectionType.BAND2_BAND5, Integer.valueOf(clientSignalLevelBean.getBand25G()));
        enumMap.put(EnumClientConnectionType.BAND2_BAND6, Integer.valueOf(clientSignalLevelBean.getBand26G()));
        enumMap.put(EnumClientConnectionType.BAND5_BAND6, Integer.valueOf(clientSignalLevelBean.getBand56G()));
        enumMap.put(EnumClientConnectionType.BAND2_BAND5_BAND6, Integer.valueOf(clientSignalLevelBean.getBand256G()));
        return enumMap;
    }

    @NotNull
    public static final EnumClientConnectionType e(@Nullable EnumConnectionType enumConnectionType) {
        if (enumConnectionType != null) {
            switch (a.f72518a[enumConnectionType.ordinal()]) {
                case 1:
                    return EnumClientConnectionType.BAND5;
                case 2:
                    return EnumClientConnectionType.BAND6;
                case 3:
                    return EnumClientConnectionType.BAND6_2;
                case 4:
                    return EnumClientConnectionType.WIRED;
                case 5:
                    return EnumClientConnectionType.ZIGBEE;
                case 6:
                    return EnumClientConnectionType.BLUETOOTH;
                case 7:
                    return EnumClientConnectionType.BAND5_1;
                case 8:
                    return EnumClientConnectionType.BAND5_2;
                case 9:
                    return EnumClientConnectionType.PLC;
                case 10:
                    return EnumClientConnectionType.BAND2_BAND5;
                case 11:
                    return EnumClientConnectionType.BAND2_BAND6;
                case 12:
                    return EnumClientConnectionType.BAND5_BAND6;
                case 13:
                    return EnumClientConnectionType.BAND2_BAND5_BAND6;
            }
        }
        return EnumClientConnectionType.BAND2_4;
    }

    @NotNull
    public static final LinkedDeviceSampleModel f(@NotNull LinkedDeviceBean linkedDeviceBean) {
        ArrayList arrayList;
        f0.p(linkedDeviceBean, "<this>");
        List<EnumConnectionType> connectionType = linkedDeviceBean.getConnectionType();
        Map<EnumClientConnectionType, Integer> map = null;
        if (connectionType != null) {
            Iterable<EnumConnectionType> iterable = connectionType;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (EnumConnectionType e10 : iterable) {
                arrayList.add(e(e10));
            }
        } else {
            arrayList = null;
        }
        ClientSignalLevelBean signalLevel = linkedDeviceBean.getSignalLevel();
        if (signalLevel != null) {
            map = d(signalLevel);
        }
        return new LinkedDeviceSampleModel(arrayList, map);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if ((r3 == null || r3.length() == 0) != false) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean g(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean> r2, @org.jetbrains.annotations.Nullable java.lang.String r3, boolean r4, boolean r5, boolean r6, @org.jetbrains.annotations.Nullable com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r7, @org.jetbrains.annotations.Nullable java.lang.String r8, boolean r9) {
        /*
            java.lang.String r0 = "clientBlockMap"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.Object r2 = r2.get(r3)
            com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean r2 = (com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean) r2
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L_0x001e
            if (r3 == 0) goto L_0x001a
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            r3 = r1
            goto L_0x001b
        L_0x001a:
            r3 = r0
        L_0x001b:
            if (r3 == 0) goto L_0x001e
            goto L_0x0039
        L_0x001e:
            if (r6 == 0) goto L_0x0036
            if (r4 == 0) goto L_0x0028
            boolean r3 = i(r7)
            if (r3 != 0) goto L_0x0039
        L_0x0028:
            java.lang.String r3 = "guest"
            boolean r3 = kotlin.jvm.internal.f0.g(r8, r3)
            if (r3 == 0) goto L_0x0033
            if (r5 == 0) goto L_0x0033
            goto L_0x0039
        L_0x0033:
            if (r2 != 0) goto L_0x0039
            goto L_0x003a
        L_0x0036:
            if (r2 == 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r0 = r1
        L_0x003a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.l0.g(java.util.Map, java.lang.String, boolean, boolean, boolean, com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean, java.lang.String, boolean):boolean");
    }

    public static final boolean h(boolean z10, @Nullable String str, @Nullable String str2) {
        if (!z10) {
            return false;
        }
        a.d d10 = com.tplink.apps.architecture.lifecycle.a.d();
        return d10 != null ? d10.i(str, str2) : false;
    }

    private static final boolean i(LinkedDeviceBean linkedDeviceBean) {
        if (linkedDeviceBean != null) {
            return linkedDeviceBean.isWiredConnected();
        }
        return false;
    }
}
