package com.tplink.apps.feature.smart.onboarding.view.flow;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.design.view.flow.FlowControlState;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.IoTDeviceBleConnectFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.IoTDeviceWifiConnectFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.MatterBleConnectFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.devicesetting.IoTDeviceCommunicationFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.discovery.matter.MatterDeviceAddFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.discovery.newfirmware.IoTDeviceNewFirmwareAddFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware.IoTDeviceFoundListFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware.IoTDeviceHueBridgeFoundListFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.IoTInstallGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.matter.MatterInstallGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.placementguide.PlacementGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceAddedListFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware.IoTDeviceNewFirmwareSearchFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware.IoTDeviceSearchFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.special.IoTDeviceDoubleBranchGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.special.MatterPayloadContainerFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.successful.IoTDeviceOnboardingSuccessFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.tss.devicesetting.IoTDeviceTssSettingFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.tss.quicksetup.IoTDeviceTssAddFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.userguide.lightstrip.IoTSmartLightStripeTapoUserGuideFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.wifiscan.IoTDeviceNetworkListFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.wifiselect.IoTDecoNetworkListFragment;

public abstract class a extends com.tplink.apps.design.view.flow.a<IoTOnboardingCriteria, OnboardingStep> {

    /* renamed from: com.tplink.apps.feature.smart.onboarding.view.flow.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0351a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41043a;

        /* JADX WARNING: Can't wrap try/catch for region: R(48:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|48) */
        /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep[] r0 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41043a = r0
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_INSTALL_GUIDE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_WIFI_SCAN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_WIFI_CONNECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_BLE_CONNECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_SETTING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_SEARCH     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_BRIDGE_SEARCH     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_SEARCH     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_ADD     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_BRIDGE_ADD     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_ADD     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_QUICK_SETUP     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_SUCCESSFUL_SETUP     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_USER_GUIDE     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_PLACEMENT_GUIDE     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DOUBLE_SUPPORT_GUIDE     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.MATTER_PAYLOAD     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.MATTER_BLE_CONNECT     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.MATTER_DEVICE_ADD     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.MATTER_INSTALL_GUIDE     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_TSS_DEVICE_ADD     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f41043a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep r1 = com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep.IOT_TSS_QS_SETTING     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.flow.a.C0351a.<clinit>():void");
        }
    }

    private void l(Activity activity, Fragment fragment, int i10, int i11) {
        ((FragmentActivity) activity).B0().u().M(i10, i11).D(c.d.fragment_content_view, fragment, fragment.getClass().getSimpleName()).o(fragment.getClass().getSimpleName()).r();
    }

    /* access modifiers changed from: protected */
    /* renamed from: k */
    public boolean i(Activity activity, com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar, OnboardingStep onboardingStep, FlowControlState flowControlState) {
        Fragment Q1;
        switch (C0351a.f41043a[onboardingStep.ordinal()]) {
            case 1:
                Q1 = IoTInstallGuideFragment.Q1(cVar);
                break;
            case 2:
                Q1 = IoTDeviceNetworkListFragment.D1(cVar);
                break;
            case 3:
                Q1 = IoTDeviceWifiConnectFragment.Y1(cVar);
                break;
            case 4:
                Q1 = IoTDeviceBleConnectFragment.F1(cVar);
                break;
            case 5:
                Q1 = IoTDeviceCommunicationFragment.G1(cVar);
                break;
            case 6:
            case 7:
                Q1 = IoTDeviceSearchFragment.L1(cVar);
                break;
            case 8:
                Q1 = IoTDeviceNewFirmwareSearchFragment.G1(cVar);
                break;
            case 9:
                Q1 = IoTDeviceFoundListFragment.O1(cVar);
                break;
            case 10:
                Q1 = IoTDeviceHueBridgeFoundListFragment.B1(cVar);
                break;
            case 11:
                Q1 = IoTDeviceNewFirmwareAddFragment.D1(cVar);
                break;
            case 12:
                Q1 = IoTDeviceAddedListFragment.K1(cVar);
                break;
            case 13:
                Q1 = IoTDeviceOnboardingSuccessFragment.B1(cVar);
                break;
            case 14:
                Q1 = IoTSmartLightStripeTapoUserGuideFragment.z1(cVar);
                break;
            case 15:
                Q1 = PlacementGuideFragment.x1(cVar);
                break;
            case 16:
                Q1 = new IoTDeviceDoubleBranchGuideFragment();
                break;
            case 17:
                Q1 = IoTDecoNetworkListFragment.G1(cVar);
                break;
            case 18:
                Q1 = MatterPayloadContainerFragment.x1(cVar);
                break;
            case 19:
                Q1 = MatterBleConnectFragment.a2(cVar);
                break;
            case 20:
                Q1 = MatterDeviceAddFragment.D1(cVar);
                break;
            case 21:
                Q1 = MatterInstallGuideFragment.D1(cVar);
                break;
            case 22:
                Q1 = IoTDeviceTssAddFragment.G1(cVar);
                break;
            case 23:
                Q1 = IoTDeviceTssSettingFragment.g2(cVar);
                break;
            default:
                return super.i(activity, cVar, onboardingStep, flowControlState);
        }
        l(activity, Q1, 0, 0);
        return true;
    }
}
