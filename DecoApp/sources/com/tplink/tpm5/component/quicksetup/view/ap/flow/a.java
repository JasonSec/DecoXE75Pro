package com.tplink.tpm5.component.quicksetup.view.ap.flow;

import android.app.Activity;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.alexasetup.MeshAlexaSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.comboguide.MeshComboGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup.MeshConfigBackupGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup.MeshConfigBackupSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide.MeshOcrGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.dectsetup.MeshDectSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound.MeshDeviceFoundFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshDeviceSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.MeshInstallGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectCPEFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectDSLFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectDeltaAPFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectPoEAPFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectRouterV1Fragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.internetdetect.MeshInternetDetectRouterV2Fragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.pluginsuit.MeshPlugInSuitFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.poeguide.MeshPoeGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.MeshBLEConnectFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.MeshISPBindFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.softap.MeshWiFiConnectFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup.MeshSuccessAllSetFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup.MeshSuccessfulSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.telephonysetup.MeshTelephonySetupFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.MeshWanSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshSaveWiFiInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshShowWiFiInfoFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiCreateFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentbind.EasyMeshAgentBindFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentconfig.EasyMeshAgentAutoUpdateFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentsetup.EasyMeshAgentSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.installguide.EasyMeshAgentGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.prepare.EasyMeshPreparingSetupFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.EasyMeshSuccessfulFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.step.wps.EasyMeshWpsPrepareFragment;

public abstract class a extends com.tplink.tpm5.component.onboarding.flow.a<MeshOnboardingCriteria> {

    /* renamed from: com.tplink.tpm5.component.quicksetup.view.ap.flow.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0512a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76624a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f76625b;

        /* JADX WARNING: Can't wrap try/catch for region: R(68:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Can't wrap try/catch for region: R(69:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Can't wrap try/catch for region: R(70:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Can't wrap try/catch for region: R(71:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Can't wrap try/catch for region: R(72:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Can't wrap try/catch for region: R(73:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|78) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0063 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x008d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0099 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00b1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00bd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00c9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00d5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00e1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00ed */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00f9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0105 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0111 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x011d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0129 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0135 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0141 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x014d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0159 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x0165 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0171 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x017d */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f76625b = r0
                r1 = 1
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f76625b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f76625b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r4 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f76625b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_AP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f76625b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep[] r5 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f76624a = r5
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r6 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.CONNECT_GUIDE     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r1 = f76624a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r5 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.SOFT_AP_CONNECT     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.DEVICE_FOUND     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x006d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.BACKUP_SETTING     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0077 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.INSTALL_GUIDE     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0082 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.BACKUP_SETTING_GUIDE     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x008d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.DEVICE_SETTING     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0099 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.INTERNET_DETECT     // Catch:{ NoSuchFieldError -> 0x0099 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0099 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0099 }
            L_0x0099:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00a5 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.WAN_DIAL_STATUS_DETECT     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00b1 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.WAN_SETTING     // Catch:{ NoSuchFieldError -> 0x00b1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b1 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b1 }
            L_0x00b1:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00bd }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.WIFI_SETTING     // Catch:{ NoSuchFieldError -> 0x00bd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00bd }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00bd }
            L_0x00bd:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00c9 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.WIFI_CONNECT     // Catch:{ NoSuchFieldError -> 0x00c9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c9 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c9 }
            L_0x00c9:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00d5 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.SUCCESSFUL_SETUP     // Catch:{ NoSuchFieldError -> 0x00d5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d5 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d5 }
            L_0x00d5:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00e1 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.DECT_SETUP     // Catch:{ NoSuchFieldError -> 0x00e1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e1 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e1 }
            L_0x00e1:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00ed }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.ALEXA_SETUP     // Catch:{ NoSuchFieldError -> 0x00ed }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ed }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00ed }
            L_0x00ed:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x00f9 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.COMBO_CONNECT     // Catch:{ NoSuchFieldError -> 0x00f9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f9 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f9 }
            L_0x00f9:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0105 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.TELEPHONY_SETUP     // Catch:{ NoSuchFieldError -> 0x0105 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0105 }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0105 }
            L_0x0105:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0111 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.POE_MOUNT_GUIDE     // Catch:{ NoSuchFieldError -> 0x0111 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0111 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0111 }
            L_0x0111:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x011d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.OUTDOOR_MOUNT_GUIDE     // Catch:{ NoSuchFieldError -> 0x011d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x011d }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x011d }
            L_0x011d:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0129 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.PLUG_IN_SUIT     // Catch:{ NoSuchFieldError -> 0x0129 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0129 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0129 }
            L_0x0129:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0135 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.SUCCESSFUL_SUIT_SETUP     // Catch:{ NoSuchFieldError -> 0x0135 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0135 }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0135 }
            L_0x0135:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0141 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_PREPARING     // Catch:{ NoSuchFieldError -> 0x0141 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0141 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0141 }
            L_0x0141:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x014d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_GUIDE     // Catch:{ NoSuchFieldError -> 0x014d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x014d }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x014d }
            L_0x014d:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0159 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_CONFIG     // Catch:{ NoSuchFieldError -> 0x0159 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0159 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0159 }
            L_0x0159:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0165 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_CONTROLLER_PREPARE_WPS     // Catch:{ NoSuchFieldError -> 0x0165 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0165 }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0165 }
            L_0x0165:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0171 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_SETUP     // Catch:{ NoSuchFieldError -> 0x0171 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0171 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0171 }
            L_0x0171:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x017d }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_BIND_DEVICE     // Catch:{ NoSuchFieldError -> 0x017d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x017d }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x017d }
            L_0x017d:
                int[] r0 = f76624a     // Catch:{ NoSuchFieldError -> 0x0189 }
                com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.EASY_MESH_AGENT_SETUP_SUCCESSFUL     // Catch:{ NoSuchFieldError -> 0x0189 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0189 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0189 }
            L_0x0189:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.flow.a.C0512a.<clinit>():void");
        }
    }

    private void k(Activity activity, b<MeshOnboardingCriteria> bVar) {
        if (bVar.b().getDeviceModel() != null) {
            if (bVar.b().isIspOnboarding()) {
                m(activity, MeshISPBindFragment.t3(bVar), R.anim.slide_in, 0);
            } else if (bVar.b().isSwitchBle()) {
                m(activity, MeshBLEConnectFragment.A3(bVar), R.anim.slide_in, 0);
            } else {
                MeshWiFiConnectFragment L3 = MeshWiFiConnectFragment.L3(bVar);
                if (bVar.b().isSwitchWiFiWithNoAnimate()) {
                    m(activity, L3, 0, R.anim.fade_out_quick);
                } else {
                    m(activity, L3, R.anim.slide_in, 0);
                }
            }
        }
    }

    private void l(Activity activity, b<MeshOnboardingCriteria> bVar) {
        Fragment fragment;
        if (bVar.b().getMeshInfoBean() != null) {
            if (bVar.b().getMeshInfoBean().getOnBoardingVersion() <= 1) {
                fragment = MeshInternetDetectRouterV1Fragment.W9(bVar);
            } else {
                int i10 = C0512a.f76625b[bVar.b().getAppOnboardingMode().ordinal()];
                fragment = i10 != 1 ? (i10 == 2 || i10 == 3) ? MeshInternetDetectCPEFragment.oa(bVar) : i10 != 4 ? MeshInternetDetectRouterV2Fragment.x9(bVar) : bVar.b().getDeviceModel().isPoE() ? MeshInternetDetectPoEAPFragment.g9(bVar) : MeshInternetDetectDeltaAPFragment.g9(bVar) : MeshInternetDetectDSLFragment.ab(bVar);
            }
            m(activity, fragment, R.anim.slide_in, 0);
        }
    }

    private void m(Activity activity, Fragment fragment, int i10, int i11) {
        f0 u10 = ((FragmentActivity) activity).B0().u();
        u10.M(i10, i11);
        u10.D(R.id.fragment_content_view, fragment, fragment.getClass().getSimpleName());
        u10.r();
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<MeshOnboardingCriteria> bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        switch (C0512a.f76624a[onboardingStep.ordinal()]) {
            case 1:
                m(activity, MeshOcrGuideFragment.U1(bVar), R.anim.slide_in, 0);
                return true;
            case 2:
                k(activity, bVar);
                return true;
            case 3:
                m(activity, MeshDeviceFoundFragment.T1(bVar), R.anim.slide_in, 0);
                return true;
            case 4:
                m(activity, MeshConfigBackupGuideFragment.I1(bVar), R.anim.slide_in, 0);
                return true;
            case 5:
                m(activity, MeshInstallGuideFragment.D1(bVar), R.anim.slide_in, 0);
                return true;
            case 6:
                m(activity, MeshConfigBackupSetupFragment.N1(bVar), R.anim.slide_in, 0);
                return true;
            case 7:
                m(activity, MeshDeviceSettingFragment.O1(bVar), R.anim.slide_in, 0);
                return true;
            case 8:
            case 9:
                l(activity, bVar);
                return true;
            case 10:
                m(activity, MeshWanSettingFragment.F1(bVar), R.anim.slide_in, 0);
                return true;
            case 11:
                m(activity, ((bVar.b().getMeshInfoBean().isIspOnBoarding() && bVar.b().getAppOnboardingMode() == EnumOperationMode.MODE_ROUTER && bVar.b().getMeshInfoBean().getWirelessVersion() < 1) || bVar.b().isConfigImport()) ? MeshWifiCreateFragment.K3(bVar) : MeshWifiSettingFragment.r3(bVar), R.anim.slide_in, 0);
                return true;
            case 12:
                m(activity, Build.VERSION.SDK_INT >= 33 ? MeshSaveWiFiInfoFragment.K1(bVar) : MeshShowWiFiInfoFragment.k3(bVar), R.anim.slide_in, 0);
                return true;
            case 13:
                m(activity, MeshSuccessfulSetupFragment.U1(bVar), R.anim.slide_in, 0);
                return true;
            case 14:
                m(activity, MeshDectSetupFragment.X1(bVar), R.anim.slide_in, 0);
                return true;
            case 15:
                m(activity, MeshAlexaSetupFragment.U1(bVar), R.anim.slide_in, 0);
                return true;
            case 16:
                m(activity, MeshComboGuideFragment.G1(bVar), R.anim.slide_in, 0);
                return true;
            case 17:
                m(activity, MeshTelephonySetupFragment.S1(bVar), R.anim.slide_in, 0);
                return true;
            case 18:
                m(activity, MeshPoeGuideFragment.T1(bVar, EnumMountingTag.TAG_POE_MOUNTING), R.anim.slide_in, 0);
                return true;
            case 19:
                m(activity, MeshPoeGuideFragment.T1(bVar, EnumMountingTag.TAG_OUTDOOR_MOUNTING), R.anim.slide_in, 0);
                return true;
            case 20:
                m(activity, MeshPlugInSuitFragment.I1(bVar, true), R.anim.slide_in, 0);
                return true;
            case 21:
                m(activity, MeshSuccessAllSetFragment.F1(bVar), R.anim.slide_in, 0);
                return true;
            case 22:
                m(activity, EasyMeshPreparingSetupFragment.M1(bVar), 0, 0);
                return true;
            case 23:
                m(activity, EasyMeshAgentGuideFragment.I1(bVar), R.anim.slide_in, 0);
                return true;
            case 24:
                m(activity, EasyMeshAgentAutoUpdateFragment.O1(bVar), R.anim.slide_in, 0);
                return true;
            case 25:
                m(activity, EasyMeshWpsPrepareFragment.Q1(bVar), R.anim.slide_in, 0);
                return true;
            case 26:
                m(activity, EasyMeshAgentSetupFragment.b3(bVar), R.anim.slide_in, 0);
                return true;
            case 27:
                m(activity, EasyMeshAgentBindFragment.O1(bVar), R.anim.slide_in, 0);
                return true;
            case 28:
                m(activity, EasyMeshSuccessfulFragment.M1(bVar), R.anim.slide_in, 0);
                return true;
            default:
                return super.i(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
    }
}
