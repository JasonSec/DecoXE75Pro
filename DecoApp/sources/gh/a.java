package gh;

import android.text.TextUtils;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.feature.parentalcontrols.onthego.view.m0;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.libtpnetwork.mesh.common.MeshTmpDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private final LatestFirmwareBean f66161a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f66162b;

    /* renamed from: c  reason: collision with root package name */
    private final String f66163c;

    /* renamed from: d  reason: collision with root package name */
    private final int f66164d;

    /* renamed from: e  reason: collision with root package name */
    private final String f66165e;

    public a(LatestFirmwareBean latestFirmwareBean, List<TmpGenericDevice> list) {
        this.f66161a = latestFirmwareBean;
        this.f66162b = q(list);
        this.f66163c = k(list);
        this.f66164d = list == null ? 0 : list.size();
        this.f66165e = a(list);
    }

    private String a(List<TmpGenericDevice> list) {
        for (TmpGenericDevice next : list) {
            if (next instanceof MeshTmpDevice) {
                MeshTmpDevice meshTmpDevice = (MeshTmpDevice) next;
                if (meshTmpDevice.getIspExtra() == null) {
                    continue;
                } else if ("delta".equals(meshTmpDevice.getIspExtra().getProvider())) {
                    return "(DFN)";
                } else {
                    if ("ziggo".equals(meshTmpDevice.getIspExtra().getProvider())) {
                        return "(Ziggo)";
                    }
                }
            }
        }
        return "";
    }

    private static String k(List<TmpGenericDevice> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (TmpGenericDevice l10 : list) {
            String l11 = l(l10);
            if (!TextUtils.isEmpty(l11)) {
                arrayList.add(l11);
            }
        }
        Collections.sort(arrayList, new m0());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append((String) arrayList.get(i10));
            if (i10 < size - 1) {
                sb2.append(AppInfo.f17638o);
            }
        }
        return sb2.toString();
    }

    private static String l(TmpGenericDevice tmpGenericDevice) {
        boolean z10 = tmpGenericDevice instanceof MeshTmpDevice;
        EnumDeviceNicknameType fromString = z10 ? EnumDeviceNicknameType.fromString(tmpGenericDevice.nickName) : EnumDeviceNicknameType.CUSTOM;
        return ((fromString == null || fromString == EnumDeviceNicknameType.CUSTOM) && z10) ? ((MeshTmpDevice) tmpGenericDevice).getCustomNickname() : EnumDeviceNicknameType.fromType(fromString);
    }

    private static boolean q(List<TmpGenericDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (TmpGenericDevice next : list) {
                if (next.isMaster() && !next.isEasyMeshAgent()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public int compareTo(a aVar) {
        boolean z10 = this.f66162b;
        if (z10 && !aVar.f66162b) {
            return -1;
        }
        if (!z10 && aVar.f66162b) {
            return 1;
        }
        int deviceModelPriority = OnboardingDeviceModel.getDeviceModelPriority(g());
        int deviceModelPriority2 = OnboardingDeviceModel.getDeviceModelPriority(aVar.g());
        if (deviceModelPriority2 == deviceModelPriority) {
            String str = this.f66163c;
            String str2 = aVar.f66163c;
            if (!(str2 == null || str == null)) {
                return str2.compareToIgnoreCase(str);
            }
        }
        return deviceModelPriority2 - deviceModelPriority;
    }

    public int e() {
        return this.f66164d;
    }

    public String g() {
        LatestFirmwareBean latestFirmwareBean = this.f66161a;
        return latestFirmwareBean != null ? latestFirmwareBean.getDeviceModel() : "";
    }

    public String h() {
        return this.f66165e;
    }

    public String j() {
        return this.f66163c;
    }

    public String m() {
        LatestFirmwareBean latestFirmwareBean = this.f66161a;
        return latestFirmwareBean != null ? latestFirmwareBean.getReleaseNote() : "";
    }

    public String p() {
        LatestFirmwareBean latestFirmwareBean = this.f66161a;
        return latestFirmwareBean != null ? latestFirmwareBean.getVersion() : "";
    }

    public boolean r() {
        return this.f66162b;
    }

    public boolean s() {
        LatestFirmwareBean latestFirmwareBean = this.f66161a;
        return latestFirmwareBean != null && (latestFirmwareBean.getDecoDevice() == null || this.f66161a.getDecoDevice().booleanValue());
    }

    public boolean t() {
        LatestFirmwareBean latestFirmwareBean = this.f66161a;
        return latestFirmwareBean != null && latestFirmwareBean.isNeedToUpgrade();
    }
}
