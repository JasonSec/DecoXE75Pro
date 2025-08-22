package ld;

import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.a;
import com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.manager.model.g;
import com.tplink.apps.network.tdp.bean.TDPExtraIsp;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.libtpnetwork.mesh.common.AgentTmpDevice;
import com.tplink.libtpnetwork.mesh.common.MeshTmpDevice;
import com.tplink.libtpnetwork.mesh.common.UniformTmpDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPAgentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.EcoModeStatusBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationGroupBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0005\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\n\u0010\r\u001a\u00020\f*\u00020\u000b\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000e\u001a\f\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u000e\u001a\f\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u000e\u001a\f\u0010\u0016\u001a\u00020\u0015*\u0004\u0018\u00010\u000e\u001a\f\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u000e\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u000f*\u00020\u000e\u001a\f\u0010\u001a\u001a\u00020\u0015*\u0004\u0018\u00010\u000e\u001a\n\u0010\u001b\u001a\u00020\u000f*\u00020\u000e\u001a\n\u0010\u001c\u001a\u00020\u000f*\u00020\u000e\u001a\n\u0010\u001d\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010\u001e\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010\u001f\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010 \u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010!\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010\"\u001a\u00020\u0015*\u00020\u000e\u001a\f\u0010$\u001a\u0004\u0018\u00010#*\u00020\u000e\u001a\n\u0010%\u001a\u00020\u0015*\u00020\u000e\u001a\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u0000*\u00020\u000e\u001a\u0010\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u0000*\u00020\u000e\u001a\u0010\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u0000*\u00020\u000e\u001a\n\u0010)\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010*\u001a\u00020\u0015*\u00020\u000e\u001a\n\u0010+\u001a\u00020\u0015*\u00020\u000e\u001a\f\u0010-\u001a\u0004\u0018\u00010,*\u00020\u000e\u001a\n\u0010.\u001a\u00020\u000f*\u00020#\u001a\n\u0010/\u001a\u00020\u000f*\u00020#\u001a\u000e\u00100\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010#\u001a\u000e\u00101\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010#\u001a\u000e\u00102\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010#\u001a\u000e\u00104\u001a\u0004\u0018\u000103*\u0004\u0018\u00010#\u001a\u000e\u00105\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010#\u001a\u000e\u00106\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010#\u001a\u0012\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0000*\u0004\u0018\u00010#\u001a\u000e\u0010:\u001a\u0004\u0018\u000109*\u0004\u0018\u00010#\u001a\u000e\u0010;\u001a\u0004\u0018\u000109*\u0004\u0018\u00010#\u001a\f\u0010=\u001a\u00020<*\u0004\u0018\u00010#\u001a\f\u0010>\u001a\u00020<*\u0004\u0018\u00010#\u001a\u000e\u0010@\u001a\u0004\u0018\u00010?*\u0004\u0018\u00010#\u001a\u000e\u0010A\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010#\u001a\f\u0010B\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010C\u001a\u00020<*\u0004\u0018\u00010#\u001a\f\u0010D\u001a\u00020<*\u0004\u0018\u00010#\u001a\u0012\u0010E\u001a\b\u0012\u0004\u0012\u00020<0\u0000*\u0004\u0018\u00010#\u001a\f\u0010F\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\u000e\u0010G\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010#\u001a\f\u0010H\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010I\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010J\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010K\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010L\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010M\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010N\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010O\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010P\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010Q\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010R\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010S\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010T\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010U\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010V\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010W\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010Y\u001a\u00020X*\u0004\u0018\u00010#\u001a\f\u0010Z\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010[\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010\\\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010]\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010^\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010_\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010`\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010a\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010b\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010c\u001a\u00020\u0015*\u0004\u0018\u00010#\u001a\f\u0010d\u001a\u00020\u000f*\u0004\u0018\u00010#\u001a\f\u0010e\u001a\u00020\u000f*\u0004\u0018\u00010#\u001a\f\u0010f\u001a\u00020<*\u0004\u0018\u00010#\u001a\u0015\u0010g\u001a\u0004\u0018\u00010<*\u0004\u0018\u00010#¢\u0006\u0004\bg\u0010h\u001a\u0015\u0010i\u001a\u0004\u0018\u00010<*\u0004\u0018\u00010#¢\u0006\u0004\bi\u0010h\u001a\u0015\u0010k\u001a\u0004\u0018\u00010j*\u0004\u0018\u00010#¢\u0006\u0004\bk\u0010l\u001a\f\u0010n\u001a\u00020m*\u0004\u0018\u00010#\u001a\u000e\u0010o\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010#\u001a\u000e\u0010q\u001a\u0004\u0018\u00010p*\u0004\u0018\u00010#\u001a\f\u0010r\u001a\u00020<*\u0004\u0018\u00010#¨\u0006s"}, d2 = {"", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/TMPDeviceBaseBean;", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "R", "Q", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/TMPDeviceBean;", "Lcom/tplink/libtpnetwork/mesh/common/MeshTmpDevice;", "x", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/TMPAgentBean;", "Lcom/tplink/libtpnetwork/mesh/common/AgentTmpDevice;", "b", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/result/NegotiationResult;", "Lld/a;", "w", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "", "v", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;", "D", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "k", "", "e0", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "p", "S", "G0", "m", "l", "h0", "g0", "E0", "a0", "j0", "k0", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "U", "V", "z", "A", "y", "m0", "n0", "X", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;", "a", "E", "H", "C", "d", "o", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceTopologyBean;", "h", "F", "K", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "c", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;", "L", "M", "", "N", "O", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceComboBean;", "e", "i", "W", "G", "q", "n", "i0", "r", "C0", "B0", "o0", "p0", "A0", "q0", "c0", "H0", "z0", "b0", "D0", "Z", "Y", "f0", "d0", "l0", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;", "t", "s0", "x0", "v0", "w0", "u0", "t0", "r0", "y0", "F0", "I0", "g", "f", "I", "J", "(Lcom/tplink/apps/network/manager/model/GenericDevice;)Ljava/lang/Integer;", "B", "", "u", "(Lcom/tplink/apps/network/manager/model/GenericDevice;)Ljava/lang/Long;", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumInetConnectionType;", "s", "j", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;", "T", "P", "libtpnetwork_distRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    @NotNull
    public static final List<GenericDevice> A(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : genericNetwork.j()) {
            if (!next.isMasterDevice() && (!q0(next) || w0(next))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final boolean A0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getOwnerTransferSupport()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static final Integer B(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return null;
        }
        return tmpDevice.onlineTime;
    }

    public static final boolean B0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (f0.g(((MeshTmpDevice) tmpDevice).getSpeedDiagnose(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r2.getCloudDevice();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode C(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r2) {
        /*
            r0 = 0
            if (r2 == 0) goto L_0x000e
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r1 = r2.getCloudDevice()
            if (r1 == 0) goto L_0x000e
            com.tplink.apps.network.cloud.basic.model.device.a r1 = r1.getFeatureInfo()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            boolean r1 = r1 instanceof com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean
            if (r1 == 0) goto L_0x002d
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r2 = r2.getCloudDevice()
            if (r2 == 0) goto L_0x001d
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r2.getFeatureInfo()
        L_0x001d:
            java.lang.String r2 = "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean"
            kotlin.jvm.internal.f0.n(r0, r2)
            com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean r0 = (com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean) r0
            java.lang.String r2 = r0.getOperationMode()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.fromString(r2)
            return r2
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.C(com.tplink.apps.network.manager.model.GenericDevice):com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode");
    }

    public static final boolean C0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getSpeedSupport()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static final EnumOperationMode D(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return C(genericNetwork.p());
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).t();
    }

    public static final boolean D0(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return false;
        }
        return tmpDevice.isThirdParty();
    }

    @NotNull
    public static final String E(@NotNull GenericDevice genericDevice) {
        String str;
        f0.p(genericDevice, "<this>");
        if (genericDevice.getTmpDevice() instanceof UniformTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
            return ((UniformTmpDevice) tmpDevice).getOriginalNickname();
        }
        TCGenericDevice cloudDevice = genericDevice.getCloudDevice();
        if (cloudDevice == null || (str = cloudDevice.getDisplayName()) == null) {
            str = EnumDeviceNicknameType.fromType(EnumDeviceNicknameType.CUSTOM);
        }
        f0.o(str, "{\n        cloudDevice?.g…icknameType.CUSTOM)\n    }");
        return str;
    }

    public static final boolean E0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (genericNetwork.S() && (genericNetwork.Q() instanceof a)) {
            f Q = genericNetwork.Q();
            f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
            return ((a) Q).v();
        } else if (!(genericNetwork.r() instanceof TCMeshDeviceFeatureInfoBean)) {
            return false;
        } else {
            Boolean bool = Boolean.TRUE;
            a r10 = genericNetwork.r();
            f0.n(r10, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
            return f0.g(bool, ((TCMeshDeviceFeatureInfoBean) r10).getTopologyLimit());
        }
    }

    @Nullable
    public static final String F(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return null;
        }
        return tmpDevice.parentDeviceId;
    }

    public static final boolean F0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof MeshTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).isWanIPErrorWithISP();
    }

    public static final int G(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return 2;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        Integer portCount = ((MeshTmpDevice) tmpDevice).getPortCount();
        if (portCount != null) {
            return portCount.intValue();
        }
        return 2;
    }

    public static final boolean G0(@Nullable GenericNetwork genericNetwork) {
        String S = genericNetwork != null ? S(genericNetwork) : null;
        return f0.g("band24_on", S) || f0.g("band24_off", S);
    }

    @NotNull
    public static final String H(@NotNull GenericDevice genericDevice) {
        String str;
        f0.p(genericDevice, "<this>");
        if (genericDevice.getTmpDevice() instanceof UniformTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
            return ((UniformTmpDevice) tmpDevice).getRawNickname();
        }
        TCGenericDevice cloudDevice = genericDevice.getCloudDevice();
        if (cloudDevice == null || (str = cloudDevice.getDeviceNickname()) == null) {
            str = EnumDeviceNicknameType.CUSTOM.getName();
        }
        f0.o(str, "{\n        cloudDevice?.g…pe.CUSTOM.getName()\n    }");
        return str;
    }

    public static final boolean H0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getWired()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r3.getTmpDevice();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int I(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L_0x0012
            com.tplink.apps.network.manager.model.TmpGenericDevice r1 = r3.getTmpDevice()
            if (r1 == 0) goto L_0x0012
            java.lang.Boolean r1 = r1.resourceSupport
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            goto L_0x0013
        L_0x0012:
            r1 = r0
        L_0x0013:
            if (r1 == 0) goto L_0x0023
            com.tplink.apps.network.manager.model.TmpGenericDevice r3 = r3.getTmpDevice()
            if (r3 == 0) goto L_0x0023
            java.lang.Integer r3 = r3.resourceInterval
            if (r3 == 0) goto L_0x0023
            int r0 = r3.intValue()
        L_0x0023:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.I(com.tplink.apps.network.manager.model.GenericDevice):int");
    }

    public static final boolean I0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).isZigbeeMaster()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static final Integer J(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return null;
        }
        return tmpDevice.runtime;
    }

    @Nullable
    public static final String K(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getSecondParentDeviceId();
    }

    @Nullable
    public static final DeviceSignalBean L(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof UniformTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getSignalLevel();
    }

    @Nullable
    public static final DeviceSignalBean M(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof UniformTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getSignalStrength();
    }

    public static final int N(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof UniformTmpDevice)) {
            return 0;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getSignalWirelessLevel();
    }

    public static final int O(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof UniformTmpDevice)) {
            return -100;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getSignalWirelessValue();
    }

    public static final int P(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTdpDevice() instanceof TDPMeshDevice)) {
            return 0;
        }
        TDPGenericDevice tdpDevice = genericDevice.getTdpDevice();
        f0.n(tdpDevice, "null cannot be cast to non-null type com.tplink.apps.network.tdp.bean.TDPMeshDevice");
        Integer ver = ((TDPMeshDevice) tdpDevice).getVer();
        if (ver != null) {
            return ver.intValue();
        }
        return 0;
    }

    @Nullable
    public static final TmpGenericDevice Q(@NotNull TMPDeviceBaseBean tMPDeviceBaseBean) {
        f0.p(tMPDeviceBaseBean, "<this>");
        if (tMPDeviceBaseBean instanceof TMPDeviceBean) {
            return x((TMPDeviceBean) tMPDeviceBaseBean);
        }
        if (tMPDeviceBaseBean instanceof TMPAgentBean) {
            return b((TMPAgentBean) tMPDeviceBaseBean);
        }
        return null;
    }

    @NotNull
    public static final List<TmpGenericDevice> R(@NotNull List<? extends TMPDeviceBaseBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList(list.size());
        for (TMPDeviceBaseBean Q : list) {
            TmpGenericDevice Q2 = Q(Q);
            if (Q2 != null) {
                arrayList.add(Q2);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final String S(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return null;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).w();
    }

    @Nullable
    public static final WlanCertInfoBean T(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getWlanCertInfo();
    }

    @Nullable
    public static final GenericDevice U(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        for (GenericDevice next : genericNetwork.j()) {
            if (I0(next)) {
                return next;
            }
        }
        return null;
    }

    public static final boolean V(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        boolean z10 = false;
        for (GenericDevice next : genericNetwork.j()) {
            if (!next.isMasterDevice() && next.isAgentDevice()) {
                if (!q0(next) || (!s0(next) && !t0(next) && !r0(next))) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    public static final boolean W(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getPortCount() != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean X(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        GenericDevice p10 = genericNetwork.p();
        TDPGenericDevice tDPGenericDevice = null;
        if ((p10 != null ? p10.getTdpDevice() : null) instanceof TDPMeshDevice) {
            GenericDevice p11 = genericNetwork.p();
            if (p11 != null) {
                tDPGenericDevice = p11.getTdpDevice();
            }
            f0.n(tDPGenericDevice, "null cannot be cast to non-null type com.tplink.apps.network.tdp.bean.TDPMeshDevice");
            if (((TDPMeshDevice) tDPGenericDevice).isNeedAccountDigest()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r3.getTmpDevice();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean Y(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r3) {
        /*
            r0 = 1
            r1 = 0
            if (r3 == 0) goto L_0x0012
            com.tplink.apps.network.manager.model.TmpGenericDevice r2 = r3.getTmpDevice()
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.isAgent()
            if (r2 != r0) goto L_0x0012
            r2 = r0
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            if (r2 == 0) goto L_0x0024
            com.tplink.apps.network.manager.model.TmpGenericDevice r3 = r3.getTmpDevice()
            if (r3 == 0) goto L_0x0020
            boolean r3 = r3.isRebootSupport()
            goto L_0x0021
        L_0x0020:
            r3 = r1
        L_0x0021:
            if (r3 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.Y(com.tplink.apps.network.manager.model.GenericDevice):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r3.getTmpDevice();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean Z(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r3) {
        /*
            r0 = 1
            r1 = 0
            if (r3 == 0) goto L_0x0012
            com.tplink.apps.network.manager.model.TmpGenericDevice r2 = r3.getTmpDevice()
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.isAgent()
            if (r2 != r0) goto L_0x0012
            r2 = r0
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            if (r2 == 0) goto L_0x0024
            com.tplink.apps.network.manager.model.TmpGenericDevice r3 = r3.getTmpDevice()
            if (r3 == 0) goto L_0x0020
            boolean r3 = r3.isResetSupport()
            goto L_0x0021
        L_0x0020:
            r3 = r1
        L_0x0021:
            if (r3 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.Z(com.tplink.apps.network.manager.model.GenericDevice):boolean");
    }

    @Nullable
    public static final AccountRegionBean a(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return null;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).u();
    }

    public static final boolean a0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return false;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).l();
    }

    @NotNull
    public static final AgentTmpDevice b(@NotNull TMPAgentBean tMPAgentBean) {
        f0.p(tMPAgentBean, "<this>");
        String deviceId = tMPAgentBean.getDeviceId();
        f0.o(deviceId, "deviceId");
        String deviceType = tMPAgentBean.getDeviceType();
        f0.o(deviceType, "deviceType");
        String deviceModel = tMPAgentBean.getDeviceModel();
        if (deviceModel == null) {
            deviceModel = "";
        }
        String str = deviceModel;
        String mac = tMPAgentBean.getMac();
        String ip2 = tMPAgentBean.getIp();
        String name = tMPAgentBean.getNickname().getName();
        String hwId = tMPAgentBean.getHwId();
        String oemId = tMPAgentBean.getOemId();
        String hardwareVer = tMPAgentBean.getHardwareVer();
        String softwareVer = tMPAgentBean.getSoftwareVer();
        String parentDeviceId = tMPAgentBean.getParentDeviceId();
        boolean isSupportEasyMesh = tMPAgentBean.isSupportEasyMesh();
        boolean isEnableGatewayFeature = tMPAgentBean.isEnableGatewayFeature();
        boolean isGatewaySupport = tMPAgentBean.isGatewaySupport();
        String defaultSsid = tMPAgentBean.getDefaultSsid();
        String defaultPassword = tMPAgentBean.getDefaultPassword();
        Boolean resourceSupport = tMPAgentBean.getResourceSupport();
        f0.o(resourceSupport, "resourceSupport");
        boolean booleanValue = resourceSupport.booleanValue();
        Integer resourceInterval = tMPAgentBean.getResourceInterval();
        Integer runtime = tMPAgentBean.getRuntime();
        Integer onlineTime = tMPAgentBean.getOnlineTime();
        Long lastOnlineTimestamp = tMPAgentBean.getLastOnlineTimestamp();
        String customNickname = tMPAgentBean.getCustomNickname();
        EnumEasyMeshRole easymeshRole = tMPAgentBean.getEasymeshRole();
        EnumDeviceInetStatus inetStatus = tMPAgentBean.getInetStatus();
        f0.o(inetStatus, "inetStatus");
        return new AgentTmpDevice(deviceId, deviceType, str, mac, ip2, name, hwId, oemId, hardwareVer, softwareVer, parentDeviceId, isSupportEasyMesh, isEnableGatewayFeature, isGatewaySupport, defaultSsid, defaultPassword, booleanValue, resourceInterval, runtime, onlineTime, lastOnlineTimestamp, customNickname, easymeshRole, inetStatus, tMPAgentBean.isInetAvailable() ? EnumDeviceInternetErrorType.INTERNET_WELL : EnumDeviceInternetErrorType.INTERNET_DISCONNECTED, tMPAgentBean.getSignalLevel(), tMPAgentBean.getSignalStrength(), tMPAgentBean.getConnectionTypes(), tMPAgentBean.isThirdPartDevice(), tMPAgentBean.isRebootSupport(), tMPAgentBean.isRebootSupport());
    }

    public static final boolean b0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getBackup()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final List<EnumConnectionType> c(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof UniformTmpDevice)) {
            return new ArrayList();
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        List<EnumConnectionType> connectionTypes = ((UniformTmpDevice) tmpDevice).getConnectionTypes();
        return connectionTypes == null ? new ArrayList() : connectionTypes;
    }

    public static final boolean c0(@Nullable GenericDevice genericDevice) {
        return (genericDevice != null ? genericDevice.getTmpDevice() : null) == null;
    }

    @Nullable
    public static final String d(@Nullable GenericDevice genericDevice) {
        TCGenericDevice cloudDevice;
        a aVar = null;
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getDeviceColor() != null) {
                TmpGenericDevice tmpDevice2 = genericDevice.getTmpDevice();
                f0.n(tmpDevice2, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
                return ((MeshTmpDevice) tmpDevice2).getDeviceColor();
            }
        }
        if ((genericDevice != null ? genericDevice.getTdpDevice() : null) instanceof TDPMeshDevice) {
            TDPGenericDevice tdpDevice = genericDevice.getTdpDevice();
            f0.n(tdpDevice, "null cannot be cast to non-null type com.tplink.apps.network.tdp.bean.TDPMeshDevice");
            if (((TDPMeshDevice) tdpDevice).getDeviceColor() != null) {
                TDPGenericDevice tdpDevice2 = genericDevice.getTdpDevice();
                f0.n(tdpDevice2, "null cannot be cast to non-null type com.tplink.apps.network.tdp.bean.TDPMeshDevice");
                return ((TDPMeshDevice) tdpDevice2).getDeviceColor();
            }
        }
        if (!(((genericDevice == null || (cloudDevice = genericDevice.getCloudDevice()) == null) ? null : cloudDevice.getFeatureInfo()) instanceof TCMeshDeviceFeatureInfoBean)) {
            return null;
        }
        TCGenericDevice cloudDevice2 = genericDevice.getCloudDevice();
        a featureInfo = cloudDevice2 != null ? cloudDevice2.getFeatureInfo() : null;
        f0.n(featureInfo, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
        if (((TCMeshDeviceFeatureInfoBean) featureInfo).getDeviceColor() == null) {
            return null;
        }
        TCGenericDevice cloudDevice3 = genericDevice.getCloudDevice();
        if (cloudDevice3 != null) {
            aVar = cloudDevice3.getFeatureInfo();
        }
        f0.n(aVar, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
        return ((TCMeshDeviceFeatureInfoBean) aVar).getDeviceColor();
    }

    public static final boolean d0(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return false;
        }
        return tmpDevice.isEasyMeshAgent();
    }

    @Nullable
    public static final DeviceComboBean e(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getComboPort();
    }

    public static final boolean e0(@Nullable GenericNetwork genericNetwork) {
        return (genericNetwork != null ? k(genericNetwork) : null) == EnumEasyMeshRole.ROLE_AGENT;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = (r0 = r0.getTmpDevice()).defaultPassword;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String f(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r0) {
        /*
            if (r0 == 0) goto L_0x000c
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r0.getTmpDevice()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.defaultPassword
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.f(com.tplink.apps.network.manager.model.GenericDevice):java.lang.String");
    }

    public static final boolean f0(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return false;
        }
        return tmpDevice.easyMeshSupport;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = (r0 = r0.getTmpDevice()).defaultSsid;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String g(@org.jetbrains.annotations.Nullable com.tplink.apps.network.manager.model.GenericDevice r0) {
        /*
            if (r0 == 0) goto L_0x000c
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r0.getTmpDevice()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.defaultSsid
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.b.g(com.tplink.apps.network.manager.model.GenericDevice):java.lang.String");
    }

    public static final boolean g0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        return f0.g("on", l(genericNetwork));
    }

    @Nullable
    public static final DeviceTopologyBean h(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getTopology();
    }

    public static final boolean h0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        return f0.g("on", m(genericNetwork));
    }

    @Nullable
    public static final String i(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getDnsModeState();
    }

    public static final boolean i0(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getEthernetPortInfoSupport();
    }

    @Nullable
    public static final EnumEasyMeshRole j(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).getEasyMeshRole();
    }

    public static final boolean j0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return false;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return f0.g("bridge", ((a) Q).r());
    }

    @Nullable
    public static final EnumEasyMeshRole k(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return j(genericNetwork.p());
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).n();
    }

    public static final boolean k0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return false;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return f0.g("router", ((a) Q).r());
    }

    @NotNull
    public static final String l(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return "";
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).o();
    }

    public static final boolean l0(@Nullable GenericDevice genericDevice) {
        return (genericDevice != null && genericDevice.isMasterDevice()) && !genericDevice.isAgentDevice() && !d0(genericDevice);
    }

    @NotNull
    public static final String m(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return "";
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).q();
    }

    public static final boolean m0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return false;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).x() == EnumWorkingStatus.DISCONNECTED_MASTER;
    }

    @NotNull
    public static final List<Integer> n(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return new ArrayList();
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        List<Integer> ethernetBackhaulPorts = ((MeshTmpDevice) tmpDevice).getEthernetBackhaulPorts();
        return ethernetBackhaulPorts == null ? new ArrayList() : ethernetBackhaulPorts;
    }

    public static final boolean n0(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return false;
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).x() == EnumWorkingStatus.NON_QUALIFIED_MASTER;
    }

    @Nullable
    public static final ProviderExtraBean o(@Nullable GenericDevice genericDevice) {
        TDPGenericDevice tdpDevice;
        TDPExtraIsp extraIsp;
        TCGenericDevice cloudDevice;
        String str = null;
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getIspExtra() != null) {
                TmpGenericDevice tmpDevice2 = genericDevice.getTmpDevice();
                f0.n(tmpDevice2, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
                return ((MeshTmpDevice) tmpDevice2).getIspExtra();
            }
        }
        if (((genericDevice == null || (cloudDevice = genericDevice.getCloudDevice()) == null) ? null : cloudDevice.getFeatureInfo()) instanceof TCMeshDeviceFeatureInfoBean) {
            TCGenericDevice cloudDevice2 = genericDevice.getCloudDevice();
            a featureInfo = cloudDevice2 != null ? cloudDevice2.getFeatureInfo() : null;
            f0.n(featureInfo, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
            if (((TCMeshDeviceFeatureInfoBean) featureInfo).getExtraISP() != null) {
                ProviderExtraBean providerExtraBean = new ProviderExtraBean();
                TCGenericDevice cloudDevice3 = genericDevice.getCloudDevice();
                a featureInfo2 = cloudDevice3 != null ? cloudDevice3.getFeatureInfo() : null;
                f0.n(featureInfo2, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
                com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean extraISP = ((TCMeshDeviceFeatureInfoBean) featureInfo2).getExtraISP();
                if (extraISP != null) {
                    str = extraISP.getProvider();
                }
                providerExtraBean.setProvider(str);
                return providerExtraBean;
            }
        }
        if (genericDevice == null || (tdpDevice = genericDevice.getTdpDevice()) == null || (extraIsp = tdpDevice.getExtraIsp()) == null) {
            return null;
        }
        ProviderExtraBean providerExtraBean2 = new ProviderExtraBean();
        providerExtraBean2.setProvider(extraIsp.getProvider());
        return providerExtraBean2;
    }

    public static final boolean o0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) == null) {
            return true;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.m(tmpDevice);
        return tmpDevice.gatewayFeature && q0(genericDevice);
    }

    @Nullable
    public static final ProviderExtraBean p(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return o(genericNetwork.p());
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).s();
    }

    public static final boolean p0(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return false;
        }
        return tmpDevice.gatewaySupport;
    }

    public static final int q(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return -1;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        Integer fixedWanPort = ((MeshTmpDevice) tmpDevice).getFixedWanPort();
        if (fixedWanPort != null) {
            return fixedWanPort.intValue();
        }
        return -1;
    }

    public static final boolean q0(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return true;
        }
        return tmpDevice.isGroupConnected();
    }

    @Nullable
    public static final String r(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return null;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getImei();
    }

    public static final boolean r0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetReBackupOnline();
    }

    @NotNull
    public static final EnumInetConnectionType s(@Nullable GenericDevice genericDevice) {
        if (!((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice)) {
            return EnumInetConnectionType.EWAN;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
        return ((MeshTmpDevice) tmpDevice).getInetConnectionType();
    }

    public static final boolean s0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return true;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetAvailable();
    }

    @NotNull
    public static final EnumDeviceInternetErrorType t(@Nullable GenericDevice genericDevice) {
        if (genericDevice != null && (genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
            EnumDeviceInternetErrorType inetErrorMsg = ((UniformTmpDevice) tmpDevice).getInetErrorMsg();
            if (inetErrorMsg != null) {
                return inetErrorMsg;
            }
        }
        return EnumDeviceInternetErrorType.INTERNET_UNKNOWN;
    }

    public static final boolean t0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetBackupOnline();
    }

    @Nullable
    public static final Long u(@Nullable GenericDevice genericDevice) {
        TmpGenericDevice tmpDevice;
        if (genericDevice == null || (tmpDevice = genericDevice.getTmpDevice()) == null) {
            return null;
        }
        return tmpDevice.lastOnlineTimestamp;
    }

    public static final boolean u0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetLoop();
    }

    @Nullable
    public static final String v(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        if (!genericNetwork.S() || !(genericNetwork.Q() instanceof a)) {
            return d(genericNetwork.p());
        }
        f Q = genericNetwork.Q();
        f0.n(Q, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpComponent");
        return ((a) Q).m();
    }

    public static final boolean v0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return true;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetOffline();
    }

    @NotNull
    public static final a w(@NotNull NegotiationResult negotiationResult) {
        int i10;
        int i11;
        f0.p(negotiationResult, "<this>");
        HashMap hashMap = new HashMap();
        List<NegotiationComponentBean> componentList = negotiationResult.getComponentList();
        f0.o(componentList, "componentList");
        ArrayList<NegotiationComponentBean> arrayList = new ArrayList<>();
        Iterator it2 = componentList.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            NegotiationComponentBean negotiationComponentBean = (NegotiationComponentBean) next;
            if (negotiationComponentBean.getComponentId() == null || negotiationComponentBean.getComponentId() == EnumComponent.UNKNOWN) {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        for (NegotiationComponentBean negotiationComponentBean2 : arrayList) {
            NegotiationComponent negotiationComponent = (NegotiationComponent) hashMap.get(negotiationComponentBean2.getComponentId().getName());
            if (negotiationComponent == null) {
                String name = negotiationComponentBean2.getComponentId().getName();
                f0.o(name, "it.componentId.getName()");
                Pair[] pairArr = new Pair[1];
                Integer valueOf = Integer.valueOf(negotiationComponentBean2.getVerCode());
                Integer lock = negotiationComponentBean2.getLock();
                if (lock == null) {
                    i11 = 0;
                } else {
                    f0.o(lock, "it.lock ?: 0");
                    i11 = lock.intValue();
                }
                pairArr[0] = new Pair(valueOf, Integer.valueOf(i11));
                negotiationComponent = new NegotiationComponent(name, u0.M(pairArr));
                String name2 = negotiationComponentBean2.getComponentId().getName();
                f0.o(name2, "it.componentId.getName()");
                hashMap.put(name2, negotiationComponent);
            }
            Map<Integer, Integer> versionDetails = negotiationComponent.getVersionDetails();
            Integer valueOf2 = Integer.valueOf(negotiationComponentBean2.getVerCode());
            Integer lock2 = negotiationComponentBean2.getLock();
            if (lock2 == null) {
                i10 = 0;
            } else {
                f0.o(lock2, "it.lock ?: 0");
                i10 = lock2.intValue();
            }
            versionDetails.put(valueOf2, Integer.valueOf(i10));
        }
        NegotiationGroupBean groupData = negotiationResult.getGroupData();
        String str = null;
        String groupId = groupData != null ? groupData.getGroupId() : null;
        NegotiationGroupBean groupData2 = negotiationResult.getGroupData();
        String groupKey = groupData2 != null ? groupData2.getGroupKey() : null;
        NegotiationGroupBean groupData3 = negotiationResult.getGroupData();
        String groupName = groupData3 != null ? groupData3.getGroupName() : null;
        NegotiationGroupBean groupData4 = negotiationResult.getGroupData();
        if (groupData4 != null) {
            str = groupData4.getGroupInfo();
        }
        g gVar = new g(groupId, groupKey, groupName, str);
        EnumWorkingStatus workingStatus = negotiationResult.getWorkingStatus();
        if (workingStatus == null) {
            workingStatus = EnumWorkingStatus.WELL;
        }
        EnumWorkingStatus enumWorkingStatus = workingStatus;
        EnumOperationMode operationMode = negotiationResult.getOperationMode();
        if (operationMode == null) {
            operationMode = EnumOperationMode.MODE_ROUTER;
        }
        EnumOperationMode enumOperationMode = operationMode;
        Boolean topologyLimit = negotiationResult.getTopologyLimit();
        boolean booleanValue = topologyLimit == null ? false : topologyLimit.booleanValue();
        boolean isAlertOperationModeSwitch = negotiationResult.isAlertOperationModeSwitch();
        String deviceColor = negotiationResult.getDeviceColor();
        String frontModem = negotiationResult.getFrontModem();
        EnumEasyMeshRole easyMeshRole = negotiationResult.getEasyMeshRole();
        EcoModeStatusBean ecoModeStatus = negotiationResult.getEcoModeStatus();
        String ecoModeAdvancedStatus = negotiationResult.getEcoModeAdvancedStatus();
        if (ecoModeAdvancedStatus == null) {
            ecoModeAdvancedStatus = "";
        }
        return new a(gVar, hashMap, enumWorkingStatus, enumOperationMode, booleanValue, isAlertOperationModeSwitch, deviceColor, frontModem, easyMeshRole, ecoModeStatus, ecoModeAdvancedStatus, negotiationResult.getExtraISP(), negotiationResult.getRegion());
    }

    public static final boolean w0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetWeak();
    }

    @NotNull
    public static final MeshTmpDevice x(@NotNull TMPDeviceBean tMPDeviceBean) {
        f0.p(tMPDeviceBean, "<this>");
        String deviceId = tMPDeviceBean.getDeviceId();
        String str = deviceId;
        f0.o(deviceId, "deviceId");
        String deviceModel = tMPDeviceBean.getDeviceModel();
        String str2 = deviceModel;
        f0.o(deviceModel, "deviceModel");
        String mac = tMPDeviceBean.getMac();
        String ip2 = tMPDeviceBean.getIp();
        String name = tMPDeviceBean.getNickname().getName();
        String hwId = tMPDeviceBean.getHwId();
        String oemId = tMPDeviceBean.getOemId();
        String hardwareVer = tMPDeviceBean.getHardwareVer();
        String softwareVer = tMPDeviceBean.getSoftwareVer();
        String masterDeviceId = tMPDeviceBean.getMasterDeviceId();
        String parentDeviceId = tMPDeviceBean.getParentDeviceId();
        boolean isSupportEasyMesh = tMPDeviceBean.isSupportEasyMesh();
        boolean isEnableGatewayFeature = tMPDeviceBean.isEnableGatewayFeature();
        boolean isGatewaySupport = tMPDeviceBean.isGatewaySupport();
        String defaultSsid = tMPDeviceBean.getDefaultSsid();
        String defaultPassword = tMPDeviceBean.getDefaultPassword();
        boolean isResourceSupport = tMPDeviceBean.isResourceSupport();
        Integer resourceInterval = tMPDeviceBean.getResourceInterval();
        Integer runtime = tMPDeviceBean.getRuntime();
        Integer onlineTime = tMPDeviceBean.getOnlineTime();
        Long lastOnlineTimestamp = tMPDeviceBean.getLastOnlineTimestamp();
        EnumEasyMeshRole easymeshRole = tMPDeviceBean.getEasymeshRole();
        String customNickname = tMPDeviceBean.getCustomNickname();
        EnumDeviceInetStatus inetStatus = tMPDeviceBean.getInetStatus();
        MeshTmpDevice meshTmpDevice = r2;
        f0.o(inetStatus, "inetStatus");
        EnumDeviceInternetErrorType inetErrorMsg = tMPDeviceBean.getInetErrorMsg();
        DeviceSignalBean signalLevel = tMPDeviceBean.getSignalLevel();
        DeviceSignalBean signalStrength = tMPDeviceBean.getSignalStrength();
        List<EnumConnectionType> connectionTypes = tMPDeviceBean.getConnectionTypes();
        WlanCertInfoBean wlanCertInfo = tMPDeviceBean.getWlanCertInfo();
        String secondParentDeviceId = tMPDeviceBean.getSecondParentDeviceId();
        boolean isSupportPlc = tMPDeviceBean.isSupportPlc();
        boolean isSpeedSupport = tMPDeviceBean.isSpeedSupport();
        boolean isOwnerTransfer = tMPDeviceBean.isOwnerTransfer();
        boolean isOversizedFirmware = tMPDeviceBean.isOversizedFirmware();
        String deviceColor = tMPDeviceBean.getDeviceColor();
        boolean isWired = tMPDeviceBean.isWired();
        String imei = tMPDeviceBean.getImei();
        EnumDeviceRole role = tMPDeviceBean.getRole();
        EnumDeviceRole enumDeviceRole = role;
        f0.o(role, "role");
        EnumZigbeeRole zigbeeRole = tMPDeviceBean.getZigbeeRole();
        EnumZigbeeRole enumZigbeeRole = zigbeeRole;
        f0.o(zigbeeRole, "zigbeeRole");
        EnumGroupStatus groupStatus = tMPDeviceBean.getGroupStatus();
        EnumGroupStatus enumGroupStatus = groupStatus;
        f0.o(groupStatus, "groupStatus");
        EnumInetConnectionType inetConnectionType = tMPDeviceBean.getInetConnectionType();
        EnumInetConnectionType enumInetConnectionType = inetConnectionType;
        f0.o(inetConnectionType, "inetConnectionType");
        boolean isBackupDevice = tMPDeviceBean.isBackupDevice();
        String dnsModeState = tMPDeviceBean.getDnsModeState();
        Boolean speedDiagnose = tMPDeviceBean.getSpeedDiagnose();
        Integer portCount = tMPDeviceBean.getPortCount();
        Integer fixedWanPort = tMPDeviceBean.getFixedWanPort();
        DeviceComboBean deviceComboBean = tMPDeviceBean.getDeviceComboBean();
        List<Integer> ethernetBackhaulPorts = tMPDeviceBean.getEthernetBackhaulPorts();
        boolean isEthernetPortInfoSupport = tMPDeviceBean.isEthernetPortInfoSupport();
        DeviceDetailBean detail = tMPDeviceBean.getDetail();
        f0.o(detail, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
        MeshTmpDevice meshTmpDevice2 = new MeshTmpDevice(str, str2, mac, ip2, name, hwId, oemId, hardwareVer, softwareVer, masterDeviceId, parentDeviceId, isSupportEasyMesh, isEnableGatewayFeature, isGatewaySupport, defaultSsid, defaultPassword, isResourceSupport, resourceInterval, runtime, onlineTime, lastOnlineTimestamp, easymeshRole, customNickname, inetStatus, inetErrorMsg, signalLevel, signalStrength, connectionTypes, wlanCertInfo, secondParentDeviceId, isSupportPlc, isSpeedSupport, isOwnerTransfer, isOversizedFirmware, deviceColor, isWired, imei, enumDeviceRole, enumZigbeeRole, enumGroupStatus, enumInetConnectionType, isBackupDevice, dnsModeState, speedDiagnose, portCount, fixedWanPort, deviceComboBean, ethernetBackhaulPorts, isEthernetPortInfoSupport, detail, tMPDeviceBean.getTopology(), tMPDeviceBean.getTxRate(), tMPDeviceBean.getRxRate(), tMPDeviceBean.getExtraISP(), tMPDeviceBean.getWarningMsgList());
        return meshTmpDevice;
    }

    public static final boolean x0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return true;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isInetWell();
    }

    @NotNull
    public static final List<GenericDevice> y(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : genericNetwork.j()) {
            if (!next.isMasterDevice() && u0(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final boolean y0(@Nullable GenericDevice genericDevice) {
        if (genericDevice == null || !(genericDevice.getTmpDevice() instanceof UniformTmpDevice)) {
            return false;
        }
        TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
        f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.UniformTmpDevice");
        return ((UniformTmpDevice) tmpDevice).isNetworkStateCpeError();
    }

    @NotNull
    public static final List<GenericDevice> z(@NotNull GenericNetwork genericNetwork) {
        f0.p(genericNetwork, "<this>");
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : genericNetwork.j()) {
            if (!next.isMasterDevice() && (!q0(next) || (!s0(next) && !t0(next) && !r0(next)))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final boolean z0(@Nullable GenericDevice genericDevice) {
        if ((genericDevice != null ? genericDevice.getTmpDevice() : null) instanceof MeshTmpDevice) {
            TmpGenericDevice tmpDevice = genericDevice.getTmpDevice();
            f0.n(tmpDevice, "null cannot be cast to non-null type com.tplink.libtpnetwork.mesh.common.MeshTmpDevice");
            if (((MeshTmpDevice) tmpDevice).getOversizeFirmware()) {
                return true;
            }
        }
        return false;
    }
}
