package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyListParams;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2AvailableNetwork;
import com.tplink.cloud.bean.device.result.DeviceTSSV2DiscoveredNetwork;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeInfoResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import lb.f;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 /2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010%\u001a\u00020#¢\u0006\u0004\b-\u0010.J0\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u0005H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002J\f\u0010\u0012\u001a\u00020\u0007*\u00020\u0003H\u0002J\f\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\"\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002H\u0016J \u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00050\u001eH\u0016R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010$R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R&\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010'R&\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010'¨\u00060"}, d2 = {"Lcom/tplink/apps/data/tss/repository/TssCloudIntegratedRepository;", "Lcom/tplink/apps/data/tss/repository/c;", "", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2ProvisioneeInfoResult;", "tssDeviceList", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "categoryMap", "Lkotlin/d1;", "I", "tssDevice", "K", "eeDevice", "L", "deviceType", "", "M", "G", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2AvailableNetwork;", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "H", "mac", "systemMode", "gateway", "C", "meshType", "p", "Lcom/tplink/cloud/bean/device/params/DeviceTSSV2ProvisioneeNotifyParams;", "params", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2NotifyListResult;", "a", "n", "Llb/f;", "Llb/f;", "deviceApi", "b", "Ljava/util/Map;", "tssDeviceMap", "c", "tssNetworkMap", "d", "tssGatewayMap", "<init>", "(Llb/f;)V", "e", "tss_release"}, k = 1, mv = {1, 7, 1})
public abstract class TssCloudIntegratedRepository implements c {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f29420e = new a((u) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f29421f = "IOT";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f29422g = "SMART";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f29423a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, TssDeviceBean> f29424b = new HashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<TssNetworkBean>> f29425c = new HashMap();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, List<TssNetworkBean>> f29426d = new HashMap();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/tss/repository/TssCloudIntegratedRepository$a;", "", "", "TSS_IOT_DEVICE_TYPE", "Ljava/lang/String;", "TSS_SMART_DEVICE_TYPE", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public TssCloudIntegratedRepository(@NotNull f fVar) {
        f0.p(fVar, "deviceApi");
        this.f29423a = fVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        r1 = com.tplink.apps.data.tss.repository.b.f(r1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.tss.model.TssDeviceBean G(com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeInfoResult r28) {
        /*
            r27 = this;
            java.lang.String r0 = r28.getAppType()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = com.tplink.apps.data.tss.repository.b.d(r0)
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = "TP-Link"
        L_0x000e:
            java.lang.String r1 = r28.getDeviceModel()
            java.lang.String r7 = ""
            if (r1 == 0) goto L_0x001f
            java.lang.String r1 = com.tplink.apps.data.tss.repository.b.f(r1)
            if (r1 != 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r8 = r1
            goto L_0x0020
        L_0x001f:
            r8 = r7
        L_0x0020:
            java.lang.String r1 = r28.getDeviceCountryCode()
            if (r1 == 0) goto L_0x002f
            int r1 = r1.length()
            if (r1 != 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r1 = 0
            goto L_0x0030
        L_0x002f:
            r1 = 1
        L_0x0030:
            if (r1 == 0) goto L_0x0040
            java.lang.String r1 = r28.getDeviceModel()
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = com.tplink.apps.data.tss.repository.b.e(r1)
            if (r1 != 0) goto L_0x0044
        L_0x003e:
            r12 = r7
            goto L_0x0045
        L_0x0040:
            java.lang.String r1 = r28.getDeviceCountryCode()
        L_0x0044:
            r12 = r1
        L_0x0045:
            java.lang.String r1 = r28.getDeviceId()
            if (r1 != 0) goto L_0x004d
            r9 = r7
            goto L_0x004e
        L_0x004d:
            r9 = r1
        L_0x004e:
            java.lang.String r1 = r28.getDeviceMac()
            if (r1 != 0) goto L_0x0056
            r10 = r7
            goto L_0x0057
        L_0x0056:
            r10 = r1
        L_0x0057:
            java.lang.String r1 = r28.getDeviceType()
            if (r1 != 0) goto L_0x005f
            r11 = r7
            goto L_0x0060
        L_0x005f:
            r11 = r1
        L_0x0060:
            java.lang.String r1 = r28.getDeviceHwVer()
            if (r1 != 0) goto L_0x0068
            r13 = r7
            goto L_0x0069
        L_0x0068:
            r13 = r1
        L_0x0069:
            java.lang.String r1 = r28.getShellColor()
            if (r1 != 0) goto L_0x0072
            r21 = r7
            goto L_0x0074
        L_0x0072:
            r21 = r1
        L_0x0074:
            com.tplink.apps.data.tss.model.a r14 = new com.tplink.apps.data.tss.model.a
            java.lang.String r3 = r28.getDeviceType()
            java.lang.String r1 = "deviceType"
            kotlin.jvm.internal.f0.o(r3, r1)
            java.lang.String r1 = "countryCode"
            kotlin.jvm.internal.f0.o(r12, r1)
            java.lang.String r1 = r28.getDeviceHwVer()
            if (r1 != 0) goto L_0x008c
            r6 = r7
            goto L_0x008d
        L_0x008c:
            r6 = r1
        L_0x008d:
            r1 = r14
            r2 = r0
            r4 = r8
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r6 = r27
            int r22 = r6.k(r14)
            java.lang.String r1 = r28.getGroupId()
            if (r1 != 0) goto L_0x00a3
            r23 = r7
            goto L_0x00a5
        L_0x00a3:
            r23 = r1
        L_0x00a5:
            com.tplink.cloud.bean.device.result.TSSDeviceCryptoResult r1 = r28.getDeviceCrypto()
            r2 = 0
            if (r1 == 0) goto L_0x00b1
            java.lang.String r1 = r1.getSsid()
            goto L_0x00b2
        L_0x00b1:
            r1 = r2
        L_0x00b2:
            if (r1 != 0) goto L_0x00b7
            r24 = r7
            goto L_0x00b9
        L_0x00b7:
            r24 = r1
        L_0x00b9:
            com.tplink.cloud.bean.device.result.TSSDeviceCryptoResult r1 = r28.getDeviceCrypto()
            if (r1 == 0) goto L_0x00c3
            java.lang.String r2 = r1.getKey()
        L_0x00c3:
            if (r2 != 0) goto L_0x00c8
            r25 = r7
            goto L_0x00ca
        L_0x00c8:
            r25 = r2
        L_0x00ca:
            int r18 = r28.getReplacementVersion()
            com.tplink.apps.data.tss.model.TssDeviceBean r26 = new com.tplink.apps.data.tss.model.TssDeviceBean
            r1 = r26
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 61440(0xf000, float:8.6096E-41)
            r20 = 0
            r2 = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r7 = r8
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r13 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.repository.TssCloudIntegratedRepository.G(com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeInfoResult):com.tplink.apps.data.tss.model.TssDeviceBean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = com.tplink.apps.data.tss.repository.b.f((r1 = r1.getDeviceModel()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.tss.model.TssNetworkBean H(com.tplink.cloud.bean.device.result.DeviceTSSV2AvailableNetwork r22) {
        /*
            r21 = this;
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r0 = r22.getProvisioner()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = r0.getAppType()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = com.tplink.apps.data.tss.repository.b.d(r0)
            if (r0 != 0) goto L_0x0014
        L_0x0012:
            java.lang.String r0 = "TP-Link"
        L_0x0014:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            java.lang.String r7 = ""
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = r1.getDeviceModel()
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = com.tplink.apps.data.tss.repository.b.f(r1)
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r8 = r1
            goto L_0x002c
        L_0x002b:
            r8 = r7
        L_0x002c:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x0037
            java.lang.String r1 = r1.getDeviceId()
            goto L_0x0038
        L_0x0037:
            r1 = 0
        L_0x0038:
            if (r1 != 0) goto L_0x003c
            r10 = r7
            goto L_0x003d
        L_0x003c:
            r10 = r1
        L_0x003d:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x0048
            java.lang.String r1 = r1.getDeviceMac()
            goto L_0x0049
        L_0x0048:
            r1 = 0
        L_0x0049:
            if (r1 != 0) goto L_0x004d
            r11 = r7
            goto L_0x004e
        L_0x004d:
            r11 = r1
        L_0x004e:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x0059
            java.lang.String r1 = r1.getDeviceType()
            goto L_0x005a
        L_0x0059:
            r1 = 0
        L_0x005a:
            if (r1 != 0) goto L_0x005e
            r12 = r7
            goto L_0x005f
        L_0x005e:
            r12 = r1
        L_0x005f:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x006a
            java.lang.String r1 = r1.getSystemMode()
            goto L_0x006b
        L_0x006a:
            r1 = 0
        L_0x006b:
            if (r1 != 0) goto L_0x006f
            r13 = r7
            goto L_0x0070
        L_0x006f:
            r13 = r1
        L_0x0070:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x007b
            java.lang.String r1 = r1.getDeviceHwVer()
            goto L_0x007c
        L_0x007b:
            r1 = 0
        L_0x007c:
            if (r1 != 0) goto L_0x0080
            r14 = r7
            goto L_0x0081
        L_0x0080:
            r14 = r1
        L_0x0081:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x008c
            java.lang.String r1 = r1.getDeviceCountryCode()
            goto L_0x008d
        L_0x008c:
            r1 = 0
        L_0x008d:
            if (r1 != 0) goto L_0x0091
            r15 = r7
            goto L_0x0092
        L_0x0091:
            r15 = r1
        L_0x0092:
            com.tplink.apps.data.tss.model.a r6 = new com.tplink.apps.data.tss.model.a
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x009f
            java.lang.String r1 = r1.getDeviceType()
            goto L_0x00a0
        L_0x009f:
            r1 = 0
        L_0x00a0:
            if (r1 != 0) goto L_0x00a4
            r3 = r7
            goto L_0x00a5
        L_0x00a4:
            r3 = r1
        L_0x00a5:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x00b0
            java.lang.String r1 = r1.getDeviceCountryCode()
            goto L_0x00b1
        L_0x00b0:
            r1 = 0
        L_0x00b1:
            if (r1 != 0) goto L_0x00b5
            r5 = r7
            goto L_0x00b6
        L_0x00b5:
            r5 = r1
        L_0x00b6:
            com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisionerResult r1 = r22.getProvisioner()
            if (r1 == 0) goto L_0x00c1
            java.lang.String r1 = r1.getDeviceHwVer()
            goto L_0x00c2
        L_0x00c1:
            r1 = 0
        L_0x00c2:
            if (r1 != 0) goto L_0x00c7
            r16 = r7
            goto L_0x00c9
        L_0x00c7:
            r16 = r1
        L_0x00c9:
            r1 = r6
            r2 = r0
            r4 = r8
            r9 = r6
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6)
            r6 = r21
            int r9 = r6.k(r9)
            java.lang.String r1 = r22.getSsid()
            if (r1 != 0) goto L_0x00e1
            r16 = r7
            goto L_0x00e3
        L_0x00e1:
            r16 = r1
        L_0x00e3:
            java.lang.String r1 = r22.getFunctionType()
            if (r1 != 0) goto L_0x00ec
            r18 = r7
            goto L_0x00ee
        L_0x00ec:
            r18 = r1
        L_0x00ee:
            com.tplink.cloud.bean.device.result.DeviceTSSV2NetworkCapability r1 = r22.getCapability()
            if (r1 == 0) goto L_0x00f9
            java.util.List r1 = r1.getMeshType()
            goto L_0x00fa
        L_0x00f9:
            r1 = 0
        L_0x00fa:
            if (r1 != 0) goto L_0x0101
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0101:
            r19 = r1
            com.tplink.cloud.bean.device.result.DeviceTSSV2NetworkCapability r1 = r22.getCapability()
            if (r1 == 0) goto L_0x0110
            java.util.List r1 = r1.getModemType()
            r17 = r1
            goto L_0x0112
        L_0x0110:
            r17 = 0
        L_0x0112:
            if (r17 != 0) goto L_0x011b
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r17 = r1
        L_0x011b:
            com.tplink.apps.data.tss.model.TssNetworkBean r20 = new com.tplink.apps.data.tss.model.TssNetworkBean
            r1 = r20
            r2 = r0
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r8
            r8 = r9
            r9 = r16
            r10 = r18
            r11 = r19
            r12 = r17
            r13 = r14
            r14 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.repository.TssCloudIntegratedRepository.H(com.tplink.cloud.bean.device.result.DeviceTSSV2AvailableNetwork):com.tplink.apps.data.tss.model.TssNetworkBean");
    }

    /* access modifiers changed from: private */
    public final void I(List<DeviceTSSV2ProvisioneeInfoResult> list, Map<String, List<TssDeviceBean>> map) {
        this.f29424b.clear();
        this.f29425c.clear();
        this.f29426d.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (DeviceTSSV2ProvisioneeInfoResult next : list) {
            List<String> K = K(next);
            if (!K.isEmpty()) {
                TssDeviceBean G = G(next);
                G.setSupportSystemModeList(K);
                G.setFoundByTssV1(K.contains("tssV1"));
                L(G);
                Map<String, TssDeviceBean> map2 = this.f29424b;
                String deviceMac = next.getDeviceMac();
                f0.o(deviceMac, "tssDevice.deviceMac");
                map2.put(deviceMac, G);
                String appType = next.getAppType();
                if (appType != null) {
                    switch (appType.hashCode()) {
                        case -1419579974:
                            if (appType.equals("aginet")) {
                                arrayList4.add(G);
                                break;
                            } else {
                                break;
                            }
                        case -877151214:
                            if (appType.equals("tether")) {
                                arrayList3.add(G);
                                break;
                            } else {
                                break;
                            }
                        case 3079341:
                            if (appType.equals("deco")) {
                                arrayList2.add(G);
                                break;
                            } else {
                                break;
                            }
                        case 3552556:
                            if (!appType.equals("tapo")) {
                                break;
                            } else {
                                arrayList.add(G);
                                break;
                            }
                    }
                }
            }
        }
        map.put("Tapo", arrayList);
        map.put("Deco", arrayList2);
        map.put("Archer", arrayList3);
        map.put("Aginet", arrayList4);
    }

    /* access modifiers changed from: private */
    public static final Map J(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final List<String> K(DeviceTSSV2ProvisioneeInfoResult deviceTSSV2ProvisioneeInfoResult) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        Set<String> j10 = j();
        if ((!j10.isEmpty()) && j10.contains(deviceTSSV2ProvisioneeInfoResult.getDeviceMac())) {
            return arrayList;
        }
        for (DeviceTSSV2DiscoveredNetwork next : deviceTSSV2ProvisioneeInfoResult.getNetworks()) {
            String str = deviceTSSV2ProvisioneeInfoResult.getDeviceMac() + next.getSystemMode();
            Iterator<DeviceTSSV2AvailableNetwork> it2 = next.getNetwork().iterator();
            while (true) {
                z10 = false;
                if (!it2.hasNext()) {
                    break;
                }
                DeviceTSSV2AvailableNetwork next2 = it2.next();
                DeviceTSSV2ProvisionerResult provisioner = next2.getProvisioner();
                String deviceMac = provisioner != null ? provisioner.getDeviceMac() : null;
                if (deviceMac == null || deviceMac.length() == 0) {
                    z10 = true;
                }
                if (!z10 && (j10.isEmpty() || j10.contains(deviceMac))) {
                    List list = this.f29425c.get(str);
                    if (list == null) {
                        list = new ArrayList();
                    }
                    f0.o(next2, "availableNetwork");
                    list.add(H(next2));
                    this.f29425c.put(str, list);
                }
            }
            Collection collection = this.f29425c.get(str);
            if (collection == null || collection.isEmpty()) {
                z10 = true;
            }
            if (!z10) {
                String systemMode = next.getSystemMode();
                f0.o(systemMode, "systemNetwork.systemMode");
                arrayList.add(systemMode);
            }
        }
        return arrayList;
    }

    private final void L(TssDeviceBean tssDeviceBean) {
        ArrayList arrayList = new ArrayList(tssDeviceBean.getSupportSystemModeList());
        arrayList.removeAll(f1.u("tssV1", "IoT"));
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = tssDeviceBean.getDeviceMac() + ((String) it2.next());
                Collection collection = this.f29425c.get(str);
                if (!(collection == null || collection.isEmpty())) {
                    ArrayList arrayList2 = new ArrayList(collection);
                    Iterator it3 = arrayList2.iterator();
                    f0.o(it3, "foundDevices.iterator()");
                    while (it3.hasNext()) {
                        if (M(((TssNetworkBean) it3.next()).getDeviceType())) {
                            it3.remove();
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        this.f29426d.put(str, arrayList2);
                        tssDeviceBean.setFoundByGatewayDevice(true);
                    }
                }
            }
        }
    }

    private final boolean M(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return u.s2(str, f29421f, true) || u.s2(str, f29422g, true);
    }

    @NotNull
    public List<TssNetworkBean> C(@NotNull String str, @NotNull String str2, boolean z10) {
        Map<String, List<TssNetworkBean>> map;
        StringBuilder sb2;
        f0.p(str, "mac");
        f0.p(str2, "systemMode");
        boolean z11 = true;
        if (str.length() == 0) {
            return new ArrayList();
        }
        if (z10) {
            map = this.f29426d;
            sb2 = new StringBuilder();
        } else {
            map = this.f29425c;
            sb2 = new StringBuilder();
        }
        sb2.append(str);
        sb2.append(str2);
        Collection collection = map.get(sb2.toString());
        if (collection != null && !collection.isEmpty()) {
            z11 = false;
        }
        return z11 ? new ArrayList() : new ArrayList(collection);
    }

    @NotNull
    public z<CloudResult<DeviceTSSV2NotifyListResult>> a(@NotNull List<DeviceTSSV2ProvisioneeNotifyParams> list) {
        f0.p(list, "params");
        z<CloudResult<DeviceTSSV2NotifyListResult>> m10 = this.f29423a.m(g(), new DeviceTSSV2ProvisioneeNotifyListParams(list));
        f0.o(m10, "deviceApi.notifyDeviceFo…NotifyListParams(params))");
        return m10;
    }

    @NotNull
    public z<Map<String, List<TssDeviceBean>>> n() {
        z<R> map = this.f29423a.u(g()).map(new a(new TssCloudIntegratedRepository$getCloudTssDevices$1(this)));
        f0.o(map, "override fun getCloudTss…ryMap\n            }\n    }");
        return map;
    }

    public boolean p(@NotNull String str, @NotNull String str2) {
        f0.p(str, "mac");
        f0.p(str2, "meshType");
        List<TssNetworkBean> C = C(str, "RE", false);
        if (C.isEmpty()) {
            return false;
        }
        for (TssNetworkBean isSupportSpecificMesh : C) {
            if (isSupportSpecificMesh.isSupportSpecificMesh(str2)) {
                return true;
            }
        }
        return false;
    }
}
