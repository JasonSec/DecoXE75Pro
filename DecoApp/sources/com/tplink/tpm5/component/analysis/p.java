package com.tplink.tpm5.component.analysis;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.gson.Gson;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPAgentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.persistence.datastore.n;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.nbu.define.HomeShieldProviders;
import com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ABTestAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ActiveMoreSearchAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.AppLaunchLoadingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.AppLaunchTrace;
import com.tplink.tpm5.component.analysis.bean.AuthenticationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.AutoUpdateGuideAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.AutoUpdateInfoAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.AviraServiceUnavailableAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.BandwidthSetAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.BlockClientAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.CameraSecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ChannelWidthAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ClientAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ClientDetailEntryAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ClientListAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ClientRequestAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ConfigBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ConnectionAlertsAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ConnectionType;
import com.tplink.tpm5.component.analysis.bean.ContentAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.DHCPServerAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.DSLSettingResult;
import com.tplink.tpm5.component.analysis.bean.DataSettingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.DecoTssAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.DeviceAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.DeviceInfoBean;
import com.tplink.tpm5.component.analysis.bean.DslWanAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.EditClientAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.EnableAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.FastRoamingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.FastSwitchAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.FingAuthorizeAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.GuestNetworkStatusAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.HighPriorityAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.HomeShieldAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.IotOnBoardingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.IpInfoAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.IpInfoSetResultAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LanIPAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LastScreenNameAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LedAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LoopNetworkTopoAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ManagementModifyAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ManagerAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.MeshAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.MessageCenterAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.MonthlyReportAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.MoreSearchSuccessAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.NetworkOptimizeAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.NetworkStatusAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.NotificationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OcrAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OfflineDetectionModeAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OnboardingSearchAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OperateModeAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OperationModeType;
import com.tplink.tpm5.component.analysis.bean.ParentalControlTmProfileAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ParentalCtrlAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.PasswordAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.PortForwardingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.PrivacySettingsAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ProfileSelectAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.QosAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.QosModeAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.QosMultiAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.RatingPushAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SaveResultAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.analysis.bean.SecurityAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SmsSumAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SmsUnreadAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SpeedDiagnoseAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SpeedTestAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SpeedTestDeviceAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.SwitchBehaviorAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnEntryAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.TrafficUsageClientAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.UsbStorageAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.UserRateBean;
import com.tplink.tpm5.component.analysis.bean.VPNClientAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.VPNClientDetailBean;
import com.tplink.tpm5.component.analysis.bean.VPNServerAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.VPNServerDetailBean;
import com.tplink.tpm5.component.analysis.bean.VersionBean;
import com.tplink.tpm5.component.analysis.bean.WanConnectionAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.WanPortAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.WhiteListAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.functionusage.AntivirusUsageLabel;
import com.tplink.tpm5.component.analysis.bean.functionusage.AppearanceAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.functionusage.BaseUsageLabel;
import com.tplink.tpm5.component.analysis.bean.functionusage.ClientPriorityUsageLabel;
import com.tplink.tpm5.component.analysis.bean.functionusage.CpeInternetInfoAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.functionusage.NetworkingLabel;
import com.tplink.tpm5.component.analysis.bean.functionusage.SpeedTestUsageLabel;
import com.tplink.tpm5.component.analysis.bean.functionusage.UserRole;
import com.tplink.tpm5.component.analysis.repository.bo.DataAnalysisInfo;
import com.tplink.tpm5.component.analysis.repository.bo.result.DataAnalysisResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.HistoryListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.WhitelistResult;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import com.tplink.tpm5.component.more.optimization.base.bean.BandChannelBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestModeType;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import sk.c;
import yf.e;

public class p {

    /* renamed from: e  reason: collision with root package name */
    private static final String f59687e = "_v2";

    /* renamed from: f  reason: collision with root package name */
    private static final Set<String> f59688f = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    private final n f59689a;

    /* renamed from: b  reason: collision with root package name */
    private final c f59690b;

    /* renamed from: c  reason: collision with root package name */
    private final MeshAnalysisBean f59691c;

    /* renamed from: d  reason: collision with root package name */
    private final AppLaunchLoadingAnalysisBean.TimestampRecord f59692d;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f59693a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f59694b;

        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|(3:37|38|40)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0087 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0091 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x009b */
        static {
            /*
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f59694b = r0
                r1 = 1
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r2 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.DECO_NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f59694b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r3 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f59694b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r4 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f59694b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r5 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f59694b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r5 = f59694b     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.NEW_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r7 = 6
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r5 = f59694b     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7 = 7
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r5 = f59694b     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r7 = 8
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r5 = f59694b     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x006c }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r7 = 9
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode[] r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f59693a = r5
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM     // Catch:{ NoSuchFieldError -> 0x007d }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r1 = f59693a     // Catch:{ NoSuchFieldError -> 0x0087 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                int[] r0 = f59693a     // Catch:{ NoSuchFieldError -> 0x0091 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                int[] r0 = f59693a     // Catch:{ NoSuchFieldError -> 0x009b }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_AP     // Catch:{ NoSuchFieldError -> 0x009b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                int[] r0 = f59693a     // Catch:{ NoSuchFieldError -> 0x00a5 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.p.a.<clinit>():void");
        }
    }

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final p f59695a = new p((a) null);

        private b() {
        }
    }

    private p() {
        this.f59689a = new n((com.tplink.libtpnetwork.mesh.context.c) null);
        this.f59690b = c.k();
        this.f59691c = new MeshAnalysisBean();
        this.f59692d = new AppLaunchLoadingAnalysisBean.TimestampRecord();
    }

    /* synthetic */ p(a aVar) {
        this();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(String str, String str2, String str3, String str4, AutoUpdateBean autoUpdateBean, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.z0(str, currentTimeMillis);
            this.f59690b.v(a.b.G0, a.C0470a.J1, new AutoUpdateInfoAnalysisBean(str2, str3, str4, autoUpdateBean).toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A1(com.tplink.libtpnetwork.mesh.context.c r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r5.v1()
            java.lang.String r2 = "speedTest"
            java.lang.String r3 = "wifi"
            if (r1 == 0) goto L_0x002b
            java.lang.String r1 = "networkDiagnostics"
            r0.add(r1)
            boolean r1 = r5.X7()
            if (r1 == 0) goto L_0x0027
            boolean r1 = r5.s2()
            if (r1 != 0) goto L_0x0027
            r0.add(r2)
            goto L_0x0043
        L_0x0027:
            r0.add(r3)
            goto L_0x0043
        L_0x002b:
            boolean r1 = r5.X7()
            if (r1 == 0) goto L_0x003b
            boolean r1 = r5.s2()
            if (r1 != 0) goto L_0x003b
            r0.add(r2)
            goto L_0x0027
        L_0x003b:
            r0.add(r3)
            java.lang.String r1 = "guest"
            r0.add(r1)
        L_0x0043:
            java.lang.String r1 = "topology"
            r0.add(r1)
            java.lang.String r1 = "client"
            r0.add(r1)
            boolean r1 = r5.E7()
            if (r1 == 0) goto L_0x0058
            java.lang.String r1 = "security"
            r0.add(r1)
        L_0x0058:
            boolean r1 = r5.h1()
            if (r1 == 0) goto L_0x0063
            java.lang.String r1 = "antivirus"
            r0.add(r1)
        L_0x0063:
            boolean r1 = r5.d7()
            if (r1 == 0) goto L_0x006e
            java.lang.String r1 = "qos"
            r0.add(r1)
        L_0x006e:
            boolean r5 = r5.m5()
            if (r5 == 0) goto L_0x0079
            java.lang.String r5 = "smart"
            r0.add(r5)
        L_0x0079:
            com.tplink.tpm5.component.analysis.bean.MeshAnalysisBean r5 = r4.f59691c
            r5.setCardList(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.p.A1(com.tplink.libtpnetwork.mesh.context.c):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(CameraSecurityBean cameraSecurityBean, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59690b.v(a.b.f59315t0, a.C0470a.J1, new CameraSecurityAnalysisBean(cameraSecurityBean).toString());
            this.f59689a.A0(Long.valueOf(currentTimeMillis));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.F0(str, currentTimeMillis);
            this.f59690b.v(a.b.f59263a0, a.C0470a.J1, new EnableAnalysisBean(z10).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.G0(str, currentTimeMillis);
            this.f59690b.v(a.b.R, a.C0470a.J1, new EnableAnalysisBean(z10).toString());
        }
    }

    private void D1(com.tplink.libtpnetwork.mesh.context.c cVar) {
        MeshAnalysisBean meshAnalysisBean;
        String name;
        if (cVar != null) {
            String D = cVar.D();
            String z10 = cVar.z();
            if (!D.isEmpty() && !z10.isEmpty()) {
                if (!D.equals(this.f59691c.getUserId()) || !z10.equals(this.f59691c.getNetworkId())) {
                    UserRole userRole = cVar.P() ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER;
                    this.f59691c.clearAllData();
                    this.f59691c.setUserId(D);
                    this.f59691c.setRole(userRole);
                    this.f59691c.setNetworkId(z10);
                    if (cVar.t3()) {
                        meshAnalysisBean = this.f59691c;
                        name = "EasyMesh_Agent";
                    } else {
                        meshAnalysisBean = this.f59691c;
                        name = cVar.F0() == null ? null : cVar.F0().getName();
                    }
                    meshAnalysisBean.setMode(name);
                    this.f59691c.setType(cVar.G() ? ConnectionType.PASSTHROUGH : ConnectionType.SSH2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.R0(str, currentTimeMillis);
            this.f59690b.v(a.b.L, a.C0470a.f59153k2, new EnableAnalysisBean(z10).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.S0(str, currentTimeMillis);
            this.f59690b.v(a.b.L, a.C0470a.J1, new EnableAnalysisBean(z10).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.V0(str, currentTimeMillis);
            this.f59690b.v(a.b.P, a.C0470a.J1, new EnableAnalysisBean(z10).toString());
        }
    }

    private void G2(String str, BaseUsageLabel baseUsageLabel) {
        this.f59690b.v(a.b.f59314t, str, baseUsageLabel.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(String str, boolean z10, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.d1(str, currentTimeMillis);
            this.f59690b.v(a.b.Q, a.C0470a.J1, new EnableAnalysisBean(z10).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(String str, int i10, List list, SaveResultType saveResultType, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.e1(str, currentTimeMillis);
            this.f59690b.v(a.b.f59266b0, a.C0470a.J1, new ManagerAnalysisBean(i10, list, saveResultType).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(String str, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.f1(str, currentTimeMillis);
            this.f59690b.v("CategoryNetwork", a.C0470a.f59234w, rd.b.a().z(this.f59691c));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(String str, WanConnectionAnalysisBean wanConnectionAnalysisBean, Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(l10.longValue()), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.v1(str, currentTimeMillis);
            this.f59690b.v(a.b.f59289j, a.C0470a.f59234w, wanConnectionAnalysisBean.toString());
        }
    }

    private boolean L(UserRateBean userRateBean) {
        if (h.b0().w() || userRateBean.isHasRated()) {
            return false;
        }
        if (jk.a.j0(new Date(userRateBean.getTimeStamp()))) {
            return userRateBean.shouldShowUserRateDialog();
        }
        AppDataStoreDAO.A().O1(new UserRateBean().toString());
        return true;
    }

    private int q(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        int i10 = instance.get(6);
        int i11 = instance2.get(6);
        int i12 = instance.get(1);
        int i13 = instance2.get(1);
        if (i12 == i13) {
            return i11 - i10;
        }
        int i14 = 0;
        while (i12 < i13) {
            i14 = ((i12 % 4 != 0 || i12 % 100 == 0) && i12 % 400 != 0) ? i14 + 365 : i14 + 366;
            i12++;
        }
        return i14 + (i11 - i10);
    }

    private String r(EnumOperationMode enumOperationMode) {
        if (enumOperationMode == null) {
            return OperationModeType.MODE_ROUTER;
        }
        int i10 = a.f59693a[enumOperationMode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? OperationModeType.MODE_ROUTER : "AP" : OperationModeType.MOBILE_5G_ROUTER : OperationModeType.LTE_ROUTER : OperationModeType.MODE_DSL_MODEM;
    }

    private String s(String str) {
        return xd.a.r(str);
    }

    public static p t() {
        return b.f59695a;
    }

    private boolean w(TMPDeviceBaseBean tMPDeviceBaseBean) {
        return tMPDeviceBaseBean.getWarningMsgList() != null && tMPDeviceBaseBean.getWarningMsgList().contains(EnumNetworkWarningMsg.INDIAN_CPE_LOCKING);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x(String str, String str2) throws Exception {
        UserRateBean userRateBean = (UserRateBean) rd.b.a().n(str2, UserRateBean.class);
        if (userRateBean == null) {
            userRateBean = new UserRateBean();
        }
        if (L(userRateBean)) {
            yf.b.m().n(new yf.a(e.f68404t, new androidx.core.util.n(str, Boolean.TRUE)), 100);
        }
        return str2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(boolean z10, boolean z11, boolean z12, List list, Long l10) throws Exception {
        long longValue = l10.longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(longValue), new Date(currentTimeMillis)) >= 1) {
            this.f59689a.l1(currentTimeMillis);
            NotificationAnalysisBean notificationAnalysisBean = new NotificationAnalysisBean(Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AdvancedNotifyInfoBean advancedNotifyInfoBean = (AdvancedNotifyInfoBean) it2.next();
                boolean z13 = advancedNotifyInfoBean.isNotifySubscribe() && advancedNotifyInfoBean.getSelectDeviceId() != null && !advancedNotifyInfoBean.getSelectDeviceId().isEmpty();
                switch (a.f59694b[advancedNotifyInfoBean.getSubscribeMsgType().ordinal()]) {
                    case 1:
                        notificationAnalysisBean.setFirmwareUpdates(Boolean.valueOf(z13));
                        break;
                    case 2:
                        notificationAnalysisBean.setSecurityDatabaseUpdated(Boolean.valueOf(z13));
                        break;
                    case 3:
                        notificationAnalysisBean.setAntivirusAlerts(Boolean.valueOf(z13));
                        break;
                    case 4:
                        notificationAnalysisBean.setSecurityEvents(Boolean.valueOf(advancedNotifyInfoBean.isNotifySubscribe()));
                        break;
                    case 5:
                        notificationAnalysisBean.setParentalControls(Boolean.valueOf(z13));
                        break;
                    case 6:
                        notificationAnalysisBean.setNewDeviceDetected(Boolean.valueOf(z13));
                        break;
                    case 7:
                        notificationAnalysisBean.setMonthlyReports(Boolean.valueOf(z13));
                        break;
                    case 8:
                        notificationAnalysisBean.setUsageAlerts(Boolean.valueOf(z13));
                        break;
                    case 9:
                        notificationAnalysisBean.setWhiteAccessClient(Boolean.valueOf(z13));
                        break;
                }
            }
            this.f59690b.v(a.b.f59317u0, a.C0470a.J1, notificationAnalysisBean.toString());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String z(boolean z10, String str) throws Exception {
        UserRateBean userRateBean = (UserRateBean) rd.b.a().n(str, UserRateBean.class);
        if (userRateBean == null) {
            userRateBean = new UserRateBean();
        }
        if (z10) {
            userRateBean.setHasRated(true);
        } else {
            userRateBean.setHasRated(false);
            userRateBean.setCount(userRateBean.getCount() + 1);
            userRateBean.setTimeStamp(System.currentTimeMillis());
        }
        AppDataStoreDAO.A().O1(userRateBean.toString());
        return str;
    }

    public void A0(boolean z10) {
        this.f59690b.v(a.b.V0, a.C0470a.f59156k5, new FingAuthorizeAnalysisBean(z10 ? "on" : "off").toString());
    }

    public void A2(boolean z10) {
        VersionBean versionBean = new VersionBean("");
        versionBean.setVersion(z10 ? HomeShieldProviders.AVIRA : "tm");
        this.f59690b.v(a.b.O, "ActionEntry", versionBean.toString());
    }

    public void A3(boolean z10, boolean z11, EnumWanConnectType enumWanConnectType) {
        this.f59690b.v(a.b.N, a.C0470a.f59188p2, new IpInfoSetResultAnalysisBean((Boolean) null, z10 ? TerminalMeta.ANDROID : "2", z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL, enumWanConnectType).toString());
    }

    public void B0() {
        this.f59690b.u(a.b.V0, a.C0470a.f59142i5);
    }

    public void B1(com.tplink.libtpnetwork.mesh.context.c cVar, List<ClientBean> list) {
        D1(cVar);
        if (list != null && this.f59691c.getClientList() == null) {
            ArrayList arrayList = new ArrayList();
            for (ClientBean clientAnalysisBean : list) {
                arrayList.add(new ClientAnalysisBean(clientAnalysisBean));
            }
            this.f59691c.setClientList(arrayList);
            Y2(cVar);
        }
    }

    public void B2(boolean z10) {
        this.f59690b.v("CategoryReport", "ActionEntry", new VersionBean(z10 ? "homecare" : "tm").toString());
    }

    public void B3(boolean z10, boolean z11, IPv6InfoBean iPv6InfoBean) {
        this.f59690b.v(a.b.N, a.C0470a.f59195q2, new IpInfoSetResultAnalysisBean(Boolean.valueOf(iPv6InfoBean.isEnable()), z10 ? TerminalMeta.ANDROID : "2", z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL, iPv6InfoBean.getIPv6WanBean() == null ? null : iPv6InfoBean.getIPv6WanBean().getWanConnectType()).toString());
    }

    public void C0(String str, String str2, String str3, List<DeviceTssBean> list, List<DiscoveredDeviceAliasBean> list2) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DeviceTssBean deviceModel : list) {
            DeviceInfoBean deviceInfoBean2 = new DeviceInfoBean(deviceModel.getDeviceModel());
            deviceInfoBean2.setTssDevice(Boolean.TRUE);
            arrayList.add(deviceInfoBean2);
        }
        for (DiscoveredDeviceAliasBean deviceModel2 : list2) {
            DeviceInfoBean deviceInfoBean3 = new DeviceInfoBean(deviceModel2.getDeviceModel());
            deviceInfoBean3.setTssDevice(Boolean.FALSE);
            arrayList.add(deviceInfoBean3);
        }
        this.f59690b.v("CategoryTSS", a.C0470a.f59189p3, new DecoTssAnalysisBean(deviceInfoBean, arrayList).toString());
    }

    public void C1(com.tplink.libtpnetwork.mesh.context.c cVar, List<TMPDeviceBaseBean> list) {
        MeshAnalysisBean meshAnalysisBean;
        String str;
        D1(cVar);
        if (list == null) {
            return;
        }
        if (this.f59691c.getDeviceList() == null || this.f59691c.getDeviceList().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = new ArrayList(list).iterator();
            boolean z10 = false;
            boolean z11 = false;
            while (it2.hasNext()) {
                TMPDeviceBaseBean tMPDeviceBaseBean = (TMPDeviceBaseBean) it2.next();
                if (tMPDeviceBaseBean != null) {
                    if (tMPDeviceBaseBean instanceof TMPAgentBean) {
                        arrayList2.add(new DeviceAnalysisBean(tMPDeviceBaseBean));
                    } else {
                        arrayList.add(new DeviceAnalysisBean(tMPDeviceBaseBean));
                        if ((tMPDeviceBaseBean.isMaster() && (!tMPDeviceBaseBean.isInetAvailable() || w(tMPDeviceBaseBean))) || tMPDeviceBaseBean.isNetworkStateCpeError()) {
                            z10 = true;
                        } else if (!tMPDeviceBaseBean.isMaster() && (tMPDeviceBaseBean.getGroupStatus() == EnumGroupStatus.DISCONNECTED || (!tMPDeviceBaseBean.isInetAvailable() && !tMPDeviceBaseBean.isInetBackupOnline() && !tMPDeviceBaseBean.isInetReBackupOnline()))) {
                            z11 = true;
                        }
                        if (EnumDeviceInternetErrorType.isNetworkStatusWeak(tMPDeviceBaseBean.getInetErrorMsg())) {
                            arrayList3.add(tMPDeviceBaseBean.getDeviceModel());
                        } else if (EnumDeviceInternetErrorType.LOOP.equals(tMPDeviceBaseBean.getInetErrorMsg())) {
                            arrayList4.add(tMPDeviceBaseBean.getDeviceModel());
                        }
                    }
                }
            }
            this.f59691c.setDeviceList(arrayList);
            this.f59691c.setNonDecoDeviceList(arrayList2);
            if (!arrayList3.isEmpty()) {
                this.f59691c.setWeakDeviceList(arrayList3);
            }
            if (!arrayList4.isEmpty()) {
                w1(cVar.z(), cVar.r(), arrayList4);
            }
            if (z10) {
                meshAnalysisBean = this.f59691c;
                str = "internetOffline";
            } else if (z11) {
                meshAnalysisBean = this.f59691c;
                str = "decoOffline";
            } else if (!arrayList3.isEmpty()) {
                meshAnalysisBean = this.f59691c;
                str = "internetBad";
            } else {
                meshAnalysisBean = this.f59691c;
                str = EthPortStatus.WELL;
            }
            meshAnalysisBean.setInetStatus(str);
            A1(cVar);
            Y2(cVar);
        }
    }

    public void C2(Boolean bool, Boolean bool2, Boolean bool3) {
        this.f59690b.v(a.b.K, "ActionEntry", new NetworkStatusAnalysisBean(bool, bool2, bool3).toString());
    }

    public void C3(boolean z10, EnumMacCloneMode enumMacCloneMode) {
        this.f59690b.v(a.b.Q, enumMacCloneMode == EnumMacCloneMode.CUSTOM ? a.C0470a.f59258z2 : a.C0470a.f59251y2, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void D0(String str, String str2, String str3, List<DeviceTssBean> list) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DeviceTssBean deviceModel : list) {
            arrayList.add(new DeviceInfoBean(deviceModel.getDeviceModel()));
        }
        this.f59690b.v("CategoryTSS", a.C0470a.f59175n3, new DecoTssAnalysisBean(deviceInfoBean, arrayList).toString());
    }

    public void D2(boolean z10, boolean z11) {
        SwitchBehaviorAnalysisBean switchBehaviorAnalysisBean = new SwitchBehaviorAnalysisBean(z10);
        switchBehaviorAnalysisBean.setSaveResult(z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        this.f59690b.v(a.b.B, a.C0470a.f59187p1, switchBehaviorAnalysisBean.toString());
    }

    public void D3(String str, InternetBackupAnalysisBean internetBackupAnalysisBean) {
        if (f59688f.add(s(str + a.b.f59270c1 + a.C0470a.C5))) {
            this.f59690b.v(a.b.f59270c1, a.C0470a.C5, internetBackupAnalysisBean.toString());
        }
    }

    public void E0(String str, String str2, String str3, List<IotClientBean> list, String str4) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (IotClientBean type_name : list) {
            arrayList.add(new DeviceInfoBean(type_name.getType_name(), str4));
        }
        this.f59690b.v("CategoryIoTQuickSetup", "ActionComplete", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
    }

    public void E1(com.tplink.libtpnetwork.mesh.context.c cVar, BandWidthBean bandWidthBean, List<ClientBean> list, QosBean qosBean) {
        D1(cVar);
        if (cVar != null && bandWidthBean != null && this.f59691c.getQos() == null) {
            QosAnalysisBean qosAnalysisBean = new QosAnalysisBean();
            qosAnalysisBean.setVersion(u(cVar));
            if (cVar.j1()) {
                qosAnalysisBean.setEnable(bandWidthBean.isEnable());
            }
            int i10 = 0;
            for (ClientBean isEnablePriority : list) {
                if (isEnablePriority.isEnablePriority()) {
                    i10++;
                }
            }
            qosAnalysisBean.setClients(i10);
            qosAnalysisBean.setQosMode(qosBean.getQosMode());
            if (qosBean.getQosMode() == EnumQosMode.CUSTOM) {
                qosAnalysisBean.setCustomDetail(qosBean.getCustomDetail());
            }
            qosAnalysisBean.setUpstreamBandwidth(bandWidthBean.getUpstreamBandwidth());
            qosAnalysisBean.setDownstreamBandwidth(bandWidthBean.getDownstreamBandwidth());
            this.f59691c.setQos(qosAnalysisBean);
            Y2(cVar);
        }
    }

    public void E2(boolean z10, boolean z11) {
        this.f59690b.v(a.b.V, a.C0470a.A2, new FastRoamingAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void E3(String str, int i10) {
        this.f59690b.v(a.b.D, a.C0470a.f59194q1, new SmsSumAnalysisBean(str, i10).toString());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F0(java.util.List<com.tplink.tpm5.component.smart.iotonboarding.bean.a> r7, com.tplink.tpm5.component.smart.iotonboarding.bean.a r8) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x0009:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x007a
            java.lang.Object r1 = r7.next()
            com.tplink.tpm5.component.smart.iotonboarding.bean.a r1 = (com.tplink.tpm5.component.smart.iotonboarding.bean.a) r1
            java.lang.String r2 = r1.b()
            int r3 = r2.hashCode()
            r4 = 2
            r5 = 1
            switch(r3) {
                case -1967822518: goto L_0x0041;
                case -877904825: goto L_0x0037;
                case 213613117: goto L_0x002d;
                case 213616863: goto L_0x0023;
                default: goto L_0x0022;
            }
        L_0x0022:
            goto L_0x004b
        L_0x0023:
            java.lang.String r3 = "NETWORK_MLO"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x004b
            r2 = 0
            goto L_0x004c
        L_0x002d:
            java.lang.String r3 = "NETWORK_IOT"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x004b
            r2 = r5
            goto L_0x004c
        L_0x0037:
            java.lang.String r3 = "NETWORK_GUEST"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x004b
            r2 = r4
            goto L_0x004c
        L_0x0041:
            java.lang.String r3 = "NETWORK_MAIN"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x004b
            r2 = 3
            goto L_0x004c
        L_0x004b:
            r2 = -1
        L_0x004c:
            if (r2 == 0) goto L_0x005b
            if (r2 == r5) goto L_0x0058
            if (r2 == r4) goto L_0x0055
            java.lang.String r2 = "main"
            goto L_0x005d
        L_0x0055:
            java.lang.String r2 = "guest"
            goto L_0x005d
        L_0x0058:
            java.lang.String r2 = "iot"
            goto L_0x005d
        L_0x005b:
            java.lang.String r2 = "mlo"
        L_0x005d:
            com.tplink.tpm5.component.analysis.bean.NetworkAttributesBean r3 = new com.tplink.tpm5.component.analysis.bean.NetworkAttributesBean
            java.lang.String r4 = r1.a()
            java.lang.String r1 = r1.d()
            java.lang.String r5 = r8.d()
            boolean r1 = r1.equals(r5)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.<init>(r2, r4, r1)
            r0.add(r3)
            goto L_0x0009
        L_0x007a:
            sk.c r7 = r6.f59690b
            com.tplink.tpm5.component.analysis.bean.IotOnBoardingAnalysisBean r8 = new com.tplink.tpm5.component.analysis.bean.IotOnBoardingAnalysisBean
            r8.<init>((java.util.List<com.tplink.tpm5.component.analysis.bean.NetworkAttributesBean>) r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "CategoryIoTQuickSetup"
            java.lang.String r1 = "ActionSelectNetwork"
            r7.v(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.p.F0(java.util.List, com.tplink.tpm5.component.smart.iotonboarding.bean.a):void");
    }

    public void F1(com.tplink.libtpnetwork.mesh.context.c cVar, SettingInfoResult settingInfoResult, HistoryListResult historyListResult, WhitelistResult whitelistResult, List<ClientBean> list, Map<String, String> map, Map<String, String> map2, boolean z10) {
        D1(cVar);
        if (settingInfoResult != null && settingInfoResult.getModulesStatus() != null) {
            if (this.f59691c.getSecurity() == null || !this.f59691c.getSecurity().isUpdateDone(z10)) {
                if (this.f59691c.getSecurity() == null) {
                    this.f59691c.setSecurity(new SecurityAnalysisBean(settingInfoResult.getModulesStatus()));
                }
                if (historyListResult != null && this.f59691c.getSecurity().getSecurityList() == null) {
                    this.f59691c.getSecurity().updateSecurityList(historyListResult.getHistoryList(), new ArrayList(list), map, map2);
                }
                if (z10 && whitelistResult != null && this.f59691c.getSecurity().getWhitelist() == null) {
                    this.f59691c.getSecurity().updateWhiteList(whitelistResult.getWhitelist());
                }
                Y2(cVar);
            }
        }
    }

    public void F2(boolean z10) {
        c.k().v(a.b.f59270c1, a.C0470a.f59240w5, new InternetBackupAnalysisBean(z10).toString());
    }

    public void F3(int i10) {
        this.f59690b.v(a.b.D, a.C0470a.f59201r1, new SmsUnreadAnalysisBean(i10).toString());
    }

    public void G0(boolean z10, String str) {
        this.f59690b.v(a.b.f59300m1, a.C0470a.X5, new ConfigBackupAnalysisBean(z10, str).toString());
    }

    public void G1(com.tplink.libtpnetwork.mesh.context.c cVar, List<NewMonthlyReportBean> list) {
        D1(cVar);
        if (cVar != null && !list.isEmpty() && this.f59691c.getTmReport() == null) {
            ArrayList arrayList = new ArrayList();
            for (NewMonthlyReportBean monthlyReportAnalysisBean : list) {
                arrayList.add(new MonthlyReportAnalysisBean(monthlyReportAnalysisBean));
            }
            this.f59691c.setTmReport(arrayList);
            Y2(cVar);
        }
    }

    public void G3(com.tplink.libtpnetwork.mesh.context.c cVar, SpeedTestBean speedTestBean, SpeedTestServerResult speedTestServerResult, boolean z10) {
        if (speedTestBean != null && cVar != null) {
            String D = cVar.D();
            String z11 = cVar.z();
            if (!D.isEmpty() && !z11.isEmpty()) {
                UserRole userRole = cVar.P() ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER;
                String str = D + z11;
                String str2 = str + f59687e;
                if (this.f59689a.Y(str) > -1) {
                    this.f59689a.d(str);
                }
                if (!z10 || this.f59689a.Y(str2) < speedTestBean.getLastSpeedTestTime()) {
                    G2("SpeedTest", new SpeedTestUsageLabel(D, z11, userRole, cVar.r(), speedTestBean, speedTestServerResult));
                    this.f59689a.r1(str2, speedTestBean.getLastSpeedTestTime());
                }
            }
        }
    }

    public void H0(String str) {
        MessageCenterAnalysisBean messageCenterAnalysisBean = new MessageCenterAnalysisBean(str);
        if (!TextUtils.isEmpty(messageCenterAnalysisBean.getMessageTitle())) {
            this.f59690b.v(a.b.C0, a.C0470a.X3, messageCenterAnalysisBean.toString());
        }
    }

    public void H1(com.tplink.libtpnetwork.mesh.context.c cVar, WirelessInfoBean wirelessInfoBean) {
        D1(cVar);
        if (wirelessInfoBean != null && this.f59691c.getWireless() == null) {
            this.f59691c.setWireless(new WirelessInfoAnalysisBean(wirelessInfoBean));
            Y2(cVar);
        }
    }

    public void H2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        String z11 = cVar.z();
        this.f59689a.A(z11).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new k(this, z11, z10)).subscribe();
    }

    public void H3() {
        c.k().u(a.b.f59270c1, a.C0470a.f59254y5);
    }

    public void I0(String str) {
        MessageCenterAnalysisBean messageCenterAnalysisBean = new MessageCenterAnalysisBean(str);
        if (!TextUtils.isEmpty(messageCenterAnalysisBean.getMessageTitle())) {
            this.f59690b.v(a.b.C0, a.C0470a.Y3, messageCenterAnalysisBean.toString());
        }
    }

    public void I1(boolean z10) {
        AppDataStoreDAO.A().d().map(new l(z10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void I2(boolean z10) {
        c.k().v(a.b.L, a.C0470a.f59111e2, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void I3(com.tplink.libtpnetwork.mesh.context.c cVar, QosBean qosBean) {
        if (qosBean != null && cVar != null) {
            QosModeAnalysisBean qosModeAnalysisBean = new QosModeAnalysisBean(qosBean);
            qosModeAnalysisBean.setVersion(u(cVar));
            this.f59690b.v(a.b.f59322x, a.C0470a.f59124g1, rd.b.a().z(qosModeAnalysisBean));
        }
    }

    public void J0() {
        this.f59690b.u(a.b.C0, "ActionEnter");
    }

    public void J1(List<String> list) {
        this.f59690b.v(a.b.f59292k, a.C0470a.N1, new ActiveMoreSearchAnalysisBean(list, list.size()).toString());
    }

    public void J2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        String z11 = cVar.z();
        this.f59689a.B(z11).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new d(this, z11, z10)).subscribe();
    }

    public void J3(int i10) {
        c.k().v(a.b.f59270c1, a.C0470a.f59261z5, new InternetBackupAnalysisBean(i10).toString());
    }

    public void K0(boolean z10, boolean z11, boolean z12, List<AdvancedNotifyInfoBean> list) {
        this.f59689a.R().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new c(this, z10, z11, z12, list)).subscribe();
    }

    public void K1() {
        c.k().u(a.b.f59270c1, a.C0470a.f59247x5);
    }

    public void K2(String str) {
        PasswordAnalysisBean passwordAnalysisBean = new PasswordAnalysisBean(str);
        if (str != null) {
            passwordAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str).name().toLowerCase());
        }
        this.f59690b.v(a.b.L, a.C0470a.f59118f2, passwordAnalysisBean.toString());
    }

    public void K3(boolean z10) {
        this.f59690b.v(a.b.C, a.C0470a.f59180o1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void L0(String str, String str2, OcrAnalysisBean ocrAnalysisBean) {
        this.f59690b.v(str, str2, ocrAnalysisBean.toString());
    }

    public void L1(boolean z10) {
        this.f59690b.v(a.b.f59266b0, a.C0470a.K1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void L2(com.tplink.libtpnetwork.mesh.context.c cVar, ClientBean clientBean, String str, boolean z10, boolean z11) {
        HighPriorityAnalysisBean highPriorityAnalysisBean = new HighPriorityAnalysisBean(clientBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL, z11);
        highPriorityAnalysisBean.setNetworkType(str);
        highPriorityAnalysisBean.setVersion(cVar.k4() ? "homecare_advanced" : cVar.j1() ? "homeshield" : cVar.d7() ? "tm" : "homecare");
        this.f59690b.v("CategoryClientDetail", a.C0470a.f59186p0, highPriorityAnalysisBean.toString());
    }

    public void L3(ClientBean clientBean, String str, boolean z10) {
        BlockClientAnalysisBean blockClientAnalysisBean = new BlockClientAnalysisBean(clientBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        blockClientAnalysisBean.setNetworkType(str);
        this.f59690b.v("CategoryClientDetail", a.C0470a.f59193q0, blockClientAnalysisBean.toString());
    }

    public void M() {
        if (this.f59692d != null) {
            f59688f.add(AppLaunchTrace.EVENT_NETWORK_SWITCH);
        }
    }

    public void M0(boolean z10) {
        this.f59690b.v(a.b.f59268c, a.C0470a.f59136i, z10 ? "FAP" : "RE");
    }

    public void M1(boolean z10) {
        this.f59690b.v(a.b.E, a.C0470a.f59229v1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void M2(String str) {
        if (f59688f.add(s(str + a.b.f59270c1 + a.C0470a.B5))) {
            this.f59690b.u(a.b.f59270c1, a.C0470a.B5);
        }
    }

    public void M3(String str, boolean z10) {
        if (str != null) {
            PasswordAnalysisBean passwordAnalysisBean = new PasswordAnalysisBean();
            passwordAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str).name().toLowerCase());
            this.f59690b.v(z10 ? a.b.K0 : a.b.L0, a.C0470a.A2, passwordAnalysisBean.toString());
        }
    }

    public void N(SubscriptionABTestBean subscriptionABTestBean, String str, String str2) {
        this.f59690b.v("CategoryHomeShieldABTest", a.C0470a.f59100c6, new ABTestAnalysisBean(subscriptionABTestBean.isSupportFreeTrial(), subscriptionABTestBean.getVariableList(), subscriptionABTestBean.getTestId(), str, str2).toString());
    }

    public void N0(String str, List<String> list, List<String> list2) {
        this.f59690b.v(a.b.f59268c, a.C0470a.f59122g, new OnboardingSearchAnalysisBean(str, list, list2).toString());
    }

    public void N1(ClientBean clientBean, boolean z10) {
        this.f59690b.v("CategoryClientDetail", a.C0470a.J0, new BlockClientAnalysisBean(clientBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void N2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        String z11 = cVar.z();
        this.f59689a.D(z11).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new o(this, z11, z10)).subscribe();
    }

    public void N3(boolean z10, boolean z11) {
        this.f59690b.v(a.b.Z, a.C0470a.A2, new FastRoamingAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void O(SubscriptionABTestBean subscriptionABTestBean, String str, String str2) {
        this.f59690b.v("CategoryHomeShieldABTest", a.C0470a.f59092b6, new ABTestAnalysisBean(subscriptionABTestBean.isSupportFreeTrial(), subscriptionABTestBean.getVariableList(), subscriptionABTestBean.getTestId(), str, str2).toString());
    }

    public void O0(List<String> list) {
        this.f59690b.v(a.b.f59268c, a.C0470a.f59122g, new OnboardingSearchAnalysisBean(list).toString());
    }

    public void O1(boolean z10) {
        this.f59690b.v(a.b.U, a.C0470a.T, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void O2(boolean z10) {
        this.f59690b.v(a.b.N, a.C0470a.f59202r2, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void O3(String str, VPNClientInfoBean vPNClientInfoBean, List<ServerSettingBean> list, List<com.tplink.tpm5.component.more.vpn.bean.a> list2) {
        String s10 = s(str + a.b.O0 + a.C0470a.f59225u4);
        if (!f59688f.contains(s10) && vPNClientInfoBean.getClientAccess() != null && list != null && !list.isEmpty()) {
            VPNClientAnalysisBean vPNClientAnalysisBean = new VPNClientAnalysisBean();
            ArrayList arrayList = new ArrayList();
            for (ServerSettingBean type : list) {
                arrayList.add(new VPNServerDetailBean(type.getType()));
            }
            vPNClientAnalysisBean.setServerList(arrayList);
            if (vPNClientInfoBean.getClientAccess().getType().equals("list")) {
                vPNClientAnalysisBean.setAccessPermission("list");
                if (vPNClientInfoBean.getClientAccess().getClientList() != null && !vPNClientInfoBean.getClientAccess().getClientList().isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (com.tplink.tpm5.component.more.vpn.bean.a next : list2) {
                        if (vPNClientInfoBean.getClientAccess().getClientList().contains(next.h())) {
                            arrayList2.add(new VPNClientDetailBean(next.e()));
                        }
                    }
                    vPNClientAnalysisBean.setClientList(arrayList2);
                }
            } else {
                vPNClientAnalysisBean.setAccessPermission("all");
            }
            this.f59690b.v(a.b.O0, a.C0470a.f59225u4, vPNClientAnalysisBean.toString());
            f59688f.add(s10);
        }
    }

    public void P(String str, String str2, String str3, List<DeviceIotTssBean> list, List<DeviceIotTssBean> list2) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DeviceIotTssBean deviceMac : list2) {
            hashSet.add(deviceMac.getDeviceMac());
        }
        for (DeviceIotTssBean next : list) {
            arrayList.add(new DeviceInfoBean(next.getDeviceModel(), next.getDeviceHwVer(), hashSet.contains(next.getDeviceMac())));
        }
        this.f59690b.v("CategoryTSS", "ActionAddIoT", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
    }

    public void P0(String str, List<String> list, List<String> list2) {
        this.f59690b.v(a.b.f59268c, a.C0470a.f59129h, new OnboardingSearchAnalysisBean(str, list, list2).toString());
    }

    public void P1(com.tplink.libtpnetwork.mesh.context.c cVar, SettingModulesStatusBean settingModulesStatusBean, boolean z10) {
        if (cVar != null) {
            String D = cVar.D();
            String z11 = cVar.z();
            if (!D.isEmpty() && !z11.isEmpty()) {
                UserRole userRole = cVar.P() ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER;
                String str = D + z11;
                String str2 = str + f59687e;
                if (this.f59689a.c0(str)) {
                    this.f59689a.b(str);
                }
                if (!z10 || !this.f59689a.c0(str2)) {
                    G2(a.C0470a.Y0, new AntivirusUsageLabel(D, z11, userRole, settingModulesStatusBean));
                    this.f59689a.v0(str2);
                }
            }
        }
    }

    public void P2(InternetBackupBean internetBackupBean) {
        InternetBackupBean internetBackupBean2 = (InternetBackupBean) com.tplink.libtputility.serialize.a.a(internetBackupBean);
        if (internetBackupBean.getHotspotList() != null) {
            ArrayList arrayList = new ArrayList();
            for (HotspotBean id2 : internetBackupBean.getHotspotList()) {
                arrayList.add(new HotspotBean(id2.getId()));
            }
            internetBackupBean2.setHotspotList(arrayList);
        }
        c.k().v(a.b.f59270c1, "ActionEnter", rd.b.a().z(internetBackupBean2));
    }

    public void P3(String str, VPNServerInfoBean vPNServerInfoBean) {
        String s10 = s(str + a.b.O0 + a.C0470a.f59218t4);
        if (!f59688f.contains(s10) && vPNServerInfoBean.getServerList() != null && !vPNServerInfoBean.getServerList().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (VPNServerBean next : vPNServerInfoBean.getServerList()) {
                arrayList.add(new VPNServerDetailBean(next.getType(), Integer.valueOf(next.getClientList() == null ? 0 : next.getClientList().size()), next.getClientAccessType()));
            }
            this.f59690b.v(a.b.O0, a.C0470a.f59218t4, new VPNServerAnalysisBean(arrayList).toString());
            f59688f.add(s10);
        }
    }

    public void Q(String str, String str2, String str3, List<DiscoveredDeviceAliasBean> list, String str4) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean deviceModel : list) {
            arrayList.add(new DeviceInfoBean(deviceModel.getDeviceModel(), str4));
        }
        this.f59690b.v(a.b.f59313s0, "ActionComplete", new DecoTssAnalysisBean(deviceInfoBean, arrayList).toString());
    }

    public void Q0(List<String> list) {
        this.f59690b.v(a.b.f59268c, a.C0470a.f59129h, new OnboardingSearchAnalysisBean(list).toString());
    }

    public void Q1(boolean z10, boolean z11) {
        this.f59690b.v(a.b.F, a.C0470a.f59243x1, new SwitchBehaviorAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void Q2(boolean z10, boolean z11) {
        this.f59690b.v(a.b.E, a.C0470a.f59215t1, new SwitchBehaviorAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void Q3(com.tplink.libtpnetwork.mesh.context.c cVar, IPv4InfoBean iPv4InfoBean, IPv6InfoBean iPv6InfoBean, InternetStatusBean internetStatusBean, InternetStatusBean internetStatusBean2) {
        IpInfoAnalysisBean ipInfoAnalysisBean;
        String z10 = cVar.z();
        WanConnectionAnalysisBean wanConnectionAnalysisBean = new WanConnectionAnalysisBean();
        WanConnectionAnalysisBean.WanConnectionInfoAnalysisBean wanConnectionInfoAnalysisBean = new WanConnectionAnalysisBean.WanConnectionInfoAnalysisBean();
        if (iPv4InfoBean.getIPv4WanBean() != null) {
            wanConnectionInfoAnalysisBean.setIpv4InfoAnalysisBean(new IpInfoAnalysisBean(internetStatusBean.getDialStatus().toString().toLowerCase(), iPv4InfoBean.getIPv4WanBean().getWanConnectType().toString().toLowerCase()));
        }
        if (iPv6InfoBean.isEnable()) {
            if (iPv6InfoBean.getIPv6WanBean() != null) {
                ipInfoAnalysisBean = new IpInfoAnalysisBean(Boolean.TRUE, internetStatusBean2.getDialStatus().toString().toLowerCase(), iPv6InfoBean.getIPv6WanBean().getWanConnectType().toString().toLowerCase());
            }
            wanConnectionAnalysisBean.setWanConnectionInfoAnalysisBean(wanConnectionInfoAnalysisBean);
            this.f59689a.a0(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new n(this, z10, wanConnectionAnalysisBean)).subscribe();
        }
        ipInfoAnalysisBean = new IpInfoAnalysisBean(Boolean.FALSE, (String) null, (String) null);
        wanConnectionInfoAnalysisBean.setIpv6InfoAnalysisBean(ipInfoAnalysisBean);
        wanConnectionAnalysisBean.setWanConnectionInfoAnalysisBean(wanConnectionInfoAnalysisBean);
        this.f59689a.a0(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new n(this, z10, wanConnectionAnalysisBean)).subscribe();
    }

    public void R(String str, String str2, String str3, List<DeviceTssBean> list, List<DeviceTssBean> list2) {
        HashSet hashSet = new HashSet();
        for (DeviceTssBean deviceMac : list2) {
            hashSet.add(deviceMac.getDeviceMac());
        }
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DeviceTssBean next : list) {
            arrayList.add(new DeviceInfoBean(next.getDeviceModel(), Boolean.valueOf(hashSet.contains(next.getDeviceMac()))));
        }
        this.f59690b.v("CategoryTSS", a.C0470a.f59182o3, new DecoTssAnalysisBean(deviceInfoBean, arrayList).toString());
    }

    public void R0() {
        this.f59690b.u(a.b.f59268c, a.C0470a.f59108e);
    }

    public void R1(com.tplink.libtpnetwork.mesh.context.c cVar, String str, String str2, String str3, AutoUpdateBean autoUpdateBean) {
        String z10 = cVar.z();
        this.f59689a.m(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new g(this, z10, str, str2, str3, autoUpdateBean)).subscribe();
    }

    public void R2(boolean z10, boolean z11) {
        this.f59690b.v(a.b.E, a.C0470a.f59208s1, new SwitchBehaviorAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void S(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        c.k().v(a.b.f59279f1, a.C0470a.L5, rd.b.a().z(new WhiteListAnalysisBean(arrayList, str2)));
    }

    public void S0() {
        this.f59690b.u(a.b.f59268c, a.C0470a.f59115f);
    }

    public void S1(String str, boolean z10, boolean z11) {
        this.f59690b.v(a.b.f59298m, "lte".equals(str) ? a.C0470a.f59138i1 : a.C0470a.f59145j1, new SwitchBehaviorAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void S2(String str) {
        if (str != null) {
            PasswordAnalysisBean passwordAnalysisBean = new PasswordAnalysisBean();
            passwordAnalysisBean.setPasswordStrength(PwdLUDSScoreUtil.r(str).name().toLowerCase());
            this.f59690b.v(a.b.I, a.C0470a.A2, passwordAnalysisBean.toString());
        }
    }

    public void T(int i10) {
        this.f59690b.v(a.b.B0, a.C0470a.V3, new AppearanceAnalysisBean(i10).toString());
    }

    public void T0(String str, boolean z10, boolean z11) {
        if (f59688f.add(s(str + a.b.F0 + "ActionEnterPrivacySettings"))) {
            this.f59690b.v(a.b.F0, "ActionEnterPrivacySettings", new PrivacySettingsAnalysisBean(new PrivacySettingsAnalysisBean.PrivacySettingsInfoAnalysisBean(z10, z11)).toString());
        }
    }

    public void T1(int i10, boolean z10) {
        this.f59690b.v(a.b.K, a.C0470a.U1, new BandwidthSetAnalysisBean(i10, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void T2(LanIPBean lanIPBean, boolean z10) {
        this.f59690b.v(a.b.S, a.C0470a.A2, new LanIPAnalysisBean(lanIPBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void U(int i10) {
        this.f59690b.v(a.b.B0, a.C0470a.W3, new AppearanceAnalysisBean(i10).toString());
    }

    public void U0(boolean z10, boolean z11) {
        this.f59690b.v(a.b.F0, a.C0470a.f59082a4, new PrivacySettingsAnalysisBean(new PrivacySettingsAnalysisBean.PrivacySettingsInfoAnalysisBean(z10, z11)).toString());
    }

    public void U1(boolean z10, boolean z11) {
        this.f59690b.v(a.b.W, a.C0470a.A2, new FastRoamingAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void U2(boolean z10, boolean z11, LEDBean lEDBean) {
        if (lEDBean != null) {
            this.f59690b.v(a.b.f59269c0, a.C0470a.f59212s5, new LedAnalysisBean(z10, z11, lEDBean).toString());
        }
    }

    public void V() {
        this.f59690b.v(a.b.f59323x0, a.C0470a.J3, new AuthenticationAnalysisBean().toString());
    }

    public void V0(int i10, boolean z10) {
        FastSwitchAnalysisBean fastSwitchAnalysisBean = new FastSwitchAnalysisBean();
        fastSwitchAnalysisBean.setProgressTime(Integer.valueOf(i10));
        this.f59690b.v(z10 ? a.b.f59294k1 : a.b.f59305o0, a.C0470a.f59126g3, fastSwitchAnalysisBean.toString());
    }

    public void V1(List<CameraClientBean> list, boolean z10) {
        this.f59690b.v(a.b.f59315t0, a.C0470a.B3, new CameraSecurityAnalysisBean(list, z10).toString());
    }

    public void V2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        String z11 = cVar.z();
        this.f59689a.M(z11).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new b(this, z11, z10)).subscribe();
    }

    public void W() {
        this.f59690b.v(a.b.f59323x0, a.C0470a.I3, new AuthenticationAnalysisBean().toString());
    }

    public void W0(int i10, int i11, boolean z10) {
        this.f59690b.v(z10 ? a.b.f59294k1 : a.b.f59305o0, a.C0470a.f59119f3, new FastSwitchAnalysisBean(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
    }

    public void W1(boolean z10, boolean z11) {
        this.f59690b.v(a.b.f59315t0, "ActionBlock", new CameraSecurityAnalysisBean.ModeAnalysisBean(z10, z11).toString());
    }

    public void W2(List<ManagerRoleBean> list, boolean z10) {
        this.f59690b.v(a.b.f59266b0, a.C0470a.D2, new ManagementModifyAnalysisBean(list, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void X() {
        this.f59690b.v(a.b.f59323x0, a.C0470a.K3, new AuthenticationAnalysisBean().toString());
    }

    public void X0(String str, OcrAnalyzeResult ocrAnalyzeResult) {
        this.f59690b.v(str == null ? a.b.f59327z0 : a.b.f59290j0, a.C0470a.V2, OcrAnalysisBean.getScanFailInfo(str, ocrAnalyzeResult).toString());
    }

    public void X1(HomeModeBean homeModeBean, boolean z10) {
        this.f59690b.v(a.b.f59315t0, "ActionGuideDone", new CameraSecurityAnalysisBean.ModeAnalysisBean(homeModeBean, z10).toString());
    }

    public void X2(com.tplink.libtpnetwork.mesh.context.c cVar, int i10, List<ManagerRoleBean> list, SaveResultType saveResultType) {
        String z10 = cVar.z();
        this.f59689a.N(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new e(this, z10, i10, list, saveResultType)).subscribe();
    }

    public void Y() {
        this.f59690b.v(a.b.f59323x0, a.C0470a.L3, new AuthenticationAnalysisBean().toString());
    }

    public void Y0(String str) {
        this.f59690b.v(str == null ? a.b.f59327z0 : a.b.f59290j0, a.C0470a.S2, OcrAnalysisBean.getMobileInfo().toString());
    }

    public void Y1(boolean z10, boolean z11) {
        CameraSecurityAnalysisBean.ModeAnalysisBean modeAnalysisBean = new CameraSecurityAnalysisBean.ModeAnalysisBean();
        modeAnalysisBean.setEnable(z10);
        modeAnalysisBean.setSaveStatus(z11);
        this.f59690b.v(a.b.f59315t0, a.C0470a.f59231v3, modeAnalysisBean.toString());
    }

    public void Y2(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            String D = cVar.D();
            String z10 = cVar.z();
            if (!D.isEmpty() && !z10.isEmpty()) {
                D1(cVar);
                if (this.f59691c.isEnableAnalysis()) {
                    if (cVar.E7() && (this.f59691c.getSecurity() == null || !this.f59691c.getSecurity().isUpdateDone(cVar.G7()))) {
                        return;
                    }
                    if ((!cVar.N6() && !cVar.q1() && !cVar.p1() && !cVar.e4() && !cVar.d4()) || this.f59691c.getParentalCtrl() != null) {
                        if (cVar.u9() && this.f59691c.getWireless() == null) {
                            return;
                        }
                        if (!cVar.n6() || this.f59691c.getTmReport() != null) {
                            this.f59689a.O(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new f(this, z10)).subscribe();
                        }
                    }
                }
            }
        }
    }

    public void Z() {
        this.f59690b.v(a.b.f59323x0, "ActionTurnOff", new AuthenticationAnalysisBean().toString());
    }

    public void Z0(String str, String str2) {
        this.f59690b.v(a.b.f59293k0, str, OcrAnalysisBean.getMobileInfo(str2).toString());
    }

    public void Z1(boolean z10, boolean z11, List<CameraClientBean> list, boolean z12) {
        String str;
        c cVar;
        CameraSecurityAnalysisBean cameraSecurityAnalysisBean = new CameraSecurityAnalysisBean(z10, list, z12);
        if (z11) {
            cVar = this.f59690b;
            str = a.C0470a.f59245x3;
        } else {
            cVar = this.f59690b;
            str = a.C0470a.f59252y3;
        }
        cVar.v(a.b.f59315t0, str, cameraSecurityAnalysisBean.toString());
    }

    public void Z2(boolean z10) {
        this.f59690b.v("CategorySmart", "ActionTurnDevice", new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void a0() {
        this.f59690b.v(a.b.f59323x0, "ActionTurnOn", new AuthenticationAnalysisBean().toString());
    }

    public void a1(String str, String str2) {
        this.f59690b.v(str2 == null ? a.b.f59327z0 : a.b.f59275e0, str, OcrAnalysisBean.getMobileInfo(str2).toString());
    }

    public void a2(String str) {
        this.f59690b.v(a.b.f59315t0, a.C0470a.f59224u3, new CameraSecurityAnalysisBean.ModeAnalysisBean(str).toString());
    }

    public void a3() {
        this.f59690b.u(a.b.O, a.C0470a.f59237w2);
    }

    public void b0(boolean z10) {
        this.f59690b.v(a.b.f59300m1, a.C0470a.Y5, new ConfigBackupAnalysisBean(z10).toString());
    }

    public void b1(String str) {
        this.f59690b.u(a.b.f59275e0, str);
    }

    public void b2(CameraSecurityBean cameraSecurityBean) {
        this.f59689a.n().subscribe(new m(this, cameraSecurityBean));
    }

    public void b3() {
        this.f59690b.u(a.b.O, a.C0470a.f59230v2);
    }

    public void c0(boolean z10) {
        this.f59690b.v(a.b.G, a.C0470a.f59205r5, new AutoUpdateGuideAnalysisBean(z10).toString());
    }

    public void c1(String str, String str2, String str3, List<DeviceIotTssBean> list, boolean z10) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DeviceIotTssBean next : list) {
            arrayList.add(new DeviceInfoBean(next.getDeviceModel(), next.getDeviceHwVer(), (String) null));
        }
        this.f59690b.v("CategoryTSS", z10 ? "ActionFoundIoT" : "ActionScanIoT", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
    }

    public void c2(TimeBlockBean timeBlockBean, boolean z10) {
        this.f59690b.v(a.b.f59315t0, a.C0470a.A3, new CameraSecurityAnalysisBean.ModeAnalysisBean(timeBlockBean, z10).toString());
    }

    public void c3(boolean z10, List<BandChannelBean> list) {
        NetworkOptimizeAnalysisBean networkOptimizeAnalysisBean = new NetworkOptimizeAnalysisBean();
        networkOptimizeAnalysisBean.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        if (z10 && list != null) {
            HashMap hashMap = new HashMap();
            for (BandChannelBean next : list) {
                String[] split = next.getContent().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (split.length > 2) {
                    hashMap.put(split[1], String.valueOf(next.getChannel()));
                }
            }
            networkOptimizeAnalysisBean.setChannel(hashMap);
        }
        this.f59690b.v(a.b.O, a.C0470a.f59223u2, networkOptimizeAnalysisBean.toString());
    }

    public void d0(boolean z10, boolean z11, Boolean bool) {
        this.f59690b.v(a.b.G, "ActionEnter", new AutoUpdateGuideAnalysisBean(z10, z11, bool).toString());
    }

    public void d1(String str, String str2, OcrAnalyzeResult ocrAnalyzeResult, String str3, String str4) {
        this.f59690b.v(str2 == null ? a.b.f59327z0 : a.b.f59287i0, str, OcrAnalysisBean.getScanSuccessInfo(str2, ocrAnalyzeResult, str3, str4).toString());
    }

    public void d2(boolean z10) {
        this.f59690b.v(a.b.F, a.C0470a.f59250y1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void d3() {
        this.f59690b.u(a.b.O, a.C0470a.f59244x2);
    }

    public void e0(String str, String str2, String str3, String str4, String str5) {
        this.f59690b.v(a.b.f59320w, a.C0470a.D3, new AviraServiceUnavailableAnalysisBean(str, str2, str3, str4, str5).toString());
    }

    public void e1(String str, String str2, OcrAnalyzeResult ocrAnalyzeResult, boolean z10) {
        this.f59690b.v(z10 ? a.b.f59327z0 : a.b.f59287i0, str, OcrAnalysisBean.getScanSuccessInfo(z10, str2, ocrAnalyzeResult).toString());
    }

    public void e2(boolean z10) {
        this.f59690b.v(a.b.M, a.C0470a.f59181o2, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void e3(boolean z10, long j10, Boolean bool) {
        NetworkOptimizeAnalysisBean networkOptimizeAnalysisBean = new NetworkOptimizeAnalysisBean();
        networkOptimizeAnalysisBean.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        Boolean bool2 = Boolean.TRUE;
        networkOptimizeAnalysisBean.setComplete(bool2);
        if (bool != null) {
            networkOptimizeAnalysisBean.setNetworkQuality(bool2.equals(bool) ? "unsafe" : "safe");
        }
        networkOptimizeAnalysisBean.setTime(System.currentTimeMillis() - j10);
        this.f59690b.v(a.b.O, a.C0470a.f59209s2, networkOptimizeAnalysisBean.toString());
    }

    public void f0(boolean z10) {
        this.f59690b.v(a.b.f59300m1, a.C0470a.Z5, new ConfigBackupAnalysisBean(z10).toString());
    }

    public void f1(String str, OcrAnalyzeResult ocrAnalyzeResult) {
        this.f59690b.v(str == null ? a.b.f59327z0 : a.b.f59290j0, a.C0470a.T2, OcrAnalysisBean.getScanFailInfo(str, ocrAnalyzeResult).toString());
    }

    public void f2(boolean z10) {
        this.f59690b.v(a.b.f59280g, a.C0470a.P0, new ClientListAnalysisBean((Boolean) null, Boolean.valueOf(z10)).toString());
    }

    public void f3(boolean z10) {
        this.f59690b.v(a.b.f59298m, a.C0470a.f59159l1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void g0(String str) {
        this.f59690b.v(a.b.N0, a.C0470a.f59162l4, new WanPortAnalysisBean(str).toString());
    }

    public void g1(String str, OcrAnalyzeResult ocrAnalyzeResult) {
        this.f59690b.v(a.b.f59290j0, a.C0470a.U2, OcrAnalysisBean.getScanFailInfo(str, ocrAnalyzeResult).toString());
    }

    public void g2(ClientBean clientBean, boolean z10, boolean z11) {
        this.f59690b.v("CategoryClientDetail", z10 ? a.C0470a.f59165m0 : a.C0470a.f59172n0, new EditClientAnalysisBean(clientBean, z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void g3(String str, boolean z10) {
        this.f59690b.v(a.b.f59298m, a.C0470a.f59152k1, new OfflineDetectionModeAnalysisBean(str, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void h0(String str, boolean z10, String str2) {
        if (f59688f.add(s(str + a.b.M0 + "ActionEnter"))) {
            this.f59690b.v(a.b.N0, "ActionEnter", new WanPortAnalysisBean(Boolean.valueOf(z10), str2).toString());
        }
    }

    public void h1(List<GenericDevice> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (GenericDevice next : list) {
                arrayList.add(new DeviceInfoBean(next.getDeviceModel(), next.getHardwareVersion(), next.getFirmwareVersion(), Boolean.valueOf(next.isMasterDevice()), Boolean.valueOf(ld.b.B0(next))));
            }
            this.f59690b.v(a.b.f59309q0, a.C0470a.f59161l3, new SpeedDiagnoseAnalysisBean(arrayList).toString());
        }
    }

    public void h2(NetworkDeviceBean networkDeviceBean, boolean z10) {
        if (networkDeviceBean != null) {
            this.f59690b.v(a.b.f59280g, a.C0470a.J0, new ClientListAnalysisBean(networkDeviceBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
        }
    }

    public void h3(EnumOperationMode enumOperationMode, EnumOperationMode enumOperationMode2, boolean z10) {
        this.f59690b.v(a.b.f59298m, a.C0470a.T, new OperateModeAnalysisBean(enumOperationMode, enumOperationMode2, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void i0() {
        this.f59690b.u(a.b.f59299m0, a.C0470a.f59081a3);
    }

    public void i1(String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, boolean z10) {
        this.f59690b.v(z10 ? a.b.f59294k1 : a.b.f59305o0, "ActionEnter", new FastSwitchAnalysisBean(str, str2, str3, str4, str5, str6, Integer.valueOf(i10), Integer.valueOf(i11)).toString());
    }

    public void i2(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean != null) {
            this.f59690b.v(a.b.f59280g, a.C0470a.I0, new ClientListAnalysisBean(networkDeviceBean, (SaveResultType) null).toString());
        }
    }

    public void i3(boolean z10, String str) {
        SaveResultAnalysisBean saveResultAnalysisBean = new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        saveResultAnalysisBean.setVersion(str);
        this.f59690b.v("CategoryParentalControl", "ActionDeleteProfile", saveResultAnalysisBean.toString());
    }

    public void j0() {
        this.f59690b.u(a.b.f59302n0, a.C0470a.f59112e3);
    }

    public void j1(String str, String str2, String str3) {
        this.f59690b.v(a.b.f59319v0, "ActionStart", new SpeedTestDeviceAnalysisBean(new DeviceInfoBean(str, str2, str3)).toString());
    }

    public void j2(NetworkDeviceBean networkDeviceBean, boolean z10) {
        if (networkDeviceBean != null) {
            this.f59690b.v(a.b.f59280g, a.C0470a.K0, new ClientListAnalysisBean(networkDeviceBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
        }
    }

    public void j3(OwnerBean ownerBean, boolean z10, String str, Integer num, boolean z11) {
        if (ownerBean != null) {
            this.f59690b.v("CategoryParentalControl", "ActionCreateProfile", new ParentalControlTmProfileAnalysisBean(ownerBean, z10, str, num, z11).toString());
        }
    }

    public void k0() {
        this.f59690b.u(a.b.f59278f0, a.C0470a.L2);
    }

    public void k1(boolean z10, String str, String str2, String str3, Integer num, String str4, Set<String> set, String str5) {
        ArrayList arrayList = new ArrayList();
        if (set != null) {
            for (String e10 : set) {
                arrayList.add(xd.a.e(e10));
            }
        }
        this.f59690b.v(a.b.W0, "ActionSubmit", new RatingPushAnalysisBean(z10, str, str2, str3, num, str4, arrayList, str5 == null ? null : xd.a.e(str5)).toString());
    }

    public void k2(int i10, int i11, boolean z10) {
        this.f59690b.v(a.b.f59280g, a.C0470a.M0, new ClientListAnalysisBean(i10, i11, z10).toString());
    }

    public void k3(OwnerBean ownerBean, boolean z10, String str, Integer num, boolean z11) {
        if (ownerBean != null) {
            this.f59690b.v("CategoryParentalControl", a.C0470a.N, new ParentalControlTmProfileAnalysisBean(ownerBean, z10, str, num, z11).toString());
        }
    }

    public void l0() {
        this.f59690b.u(a.b.f59321w0, "ActionEntry");
    }

    public void l1(String str) {
        this.f59690b.v(a.b.f59282g1, "ActionEntry", rd.b.a().z(new ThirdPartyVpnEntryAnalysisBean(str)));
    }

    public void l2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        if (cVar != null) {
            String D = cVar.D();
            String z11 = cVar.z();
            if (!D.isEmpty() && !z11.isEmpty()) {
                G2(a.C0470a.X0, new ClientPriorityUsageLabel(D, z11, cVar.P() ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER, z10));
            }
        }
    }

    public void l3(boolean z10, boolean z11) {
        this.f59690b.v(a.b.F, a.C0470a.f59236w1, new SwitchBehaviorAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void m0(int i10, int i11) {
        this.f59690b.v(a.b.f59321w0, a.C0470a.C3, new CaptivePortalAnalysisBean(i10 + ":" + i11).toString());
    }

    public void m1(String str, boolean z10) {
        this.f59690b.v(a.b.f59282g1, a.C0470a.M5, rd.b.a().z(new ThirdPartyVpnEntryAnalysisBean(str, Boolean.valueOf(z10))));
    }

    public void m2(String str, ClientRequestAnalysisBean clientRequestAnalysisBean) {
        if (f59688f.add(s(str + a.b.f59280g + a.C0470a.f59191p5))) {
            this.f59690b.v(a.b.f59280g, a.C0470a.f59191p5, clientRequestAnalysisBean.toString());
        }
    }

    public void m3(boolean z10) {
        this.f59690b.v(a.b.F, a.C0470a.f59257z1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void n0(CaptivePortalBean captivePortalBean) {
        if (captivePortalBean != null) {
            this.f59690b.v(a.b.f59321w0, a.C0470a.T, new CaptivePortalAnalysisBean(captivePortalBean).toString());
        }
    }

    public void n1(boolean z10) {
        this.f59690b.v("CategoryClientDetail", a.C0470a.f59084a6, new TrafficUsageClientAnalysisBean(z10).toString());
    }

    public void n2(boolean z10) {
        this.f59690b.v(a.b.f59280g, a.C0470a.L0, new ClientListAnalysisBean(Boolean.valueOf(z10), (Boolean) null).toString());
    }

    public void n3(int i10, boolean z10) {
        this.f59690b.v(a.b.X, a.C0470a.T, new PortForwardingAnalysisBean(i10, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void o(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        AppLaunchLoadingAnalysisBean.TimestampRecord timestampRecord = this.f59692d;
        if (timestampRecord != null) {
            timestampRecord.addEvent(str, currentTimeMillis);
        }
    }

    public void o0(String str) {
        this.f59690b.v(a.b.f59265b, a.C0470a.f59192q, new LastScreenNameAnalysisBean(str).toString());
    }

    public void o1(String str, boolean z10, UsbDeviceListResult usbDeviceListResult, UsbServerInfoBean usbServerInfoBean, UsbSettingBean usbSettingBean, TimeMachineListResult timeMachineListResult) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str2 = a.b.K0;
        sb2.append(z10 ? str2 : a.b.L0);
        sb2.append(a.C0470a.J1);
        String s10 = s(sb2.toString());
        Set<String> set = f59688f;
        if (!set.contains(s10)) {
            UsbStorageAnalysisBean usbStorageAnalysisBean = z10 ? new UsbStorageAnalysisBean(usbDeviceListResult, usbSettingBean, timeMachineListResult) : new UsbStorageAnalysisBean(usbDeviceListResult, usbServerInfoBean);
            c cVar = this.f59690b;
            if (!z10) {
                str2 = a.b.L0;
            }
            cVar.v(str2, a.C0470a.J1, usbStorageAnalysisBean.toString());
            set.add(s10);
        }
    }

    public void o2(com.tplink.libtpnetwork.mesh.context.c cVar, List<NotificationInfoResult> list) {
        if (list != null && !list.isEmpty()) {
            for (NotificationInfoResult next : list) {
                if (next.getNotificationType() == 1) {
                    boolean isNotificationEnable = next.isNotificationEnable();
                    String z10 = cVar.z();
                    this.f59689a.r(z10).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new i(this, z10, isNotificationEnable)).subscribe();
                    return;
                }
            }
        }
    }

    public void o3(ClientBean clientBean, String str, boolean z10) {
        if (clientBean != null) {
            this.f59690b.v("CategoryClientDetail", a.C0470a.f59179o0, new ProfileSelectAnalysisBean(str, clientBean.getInterfaceType(), clientBean.getOnline(), z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
        }
    }

    public void p(String str) {
        AppDataStoreDAO.A().d().map(new j(this, str)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void p0() {
        this.f59690b.u(a.b.f59319v0, "ActionChangeServer");
    }

    public void p1(String str) {
        this.f59690b.v(a.b.M0, a.C0470a.f59162l4, new WanPortAnalysisBean(str).toString());
    }

    public void p2(boolean z10, int i10) {
        this.f59690b.v(a.b.f59263a0, a.C0470a.B2, new ConnectionAlertsAnalysisBean(z10, i10).toString());
    }

    public void p3(boolean z10) {
        this.f59690b.v(a.b.F, a.C0470a.A1, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void q0(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        ArrayList arrayList = new ArrayList();
        if (wirelessBandwidthSwitchBean.getChannelWidth2G4() != null) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band2", wirelessBandwidthSwitchBean.getChannelWidth2G4()));
        }
        if (wirelessBandwidthSwitchBean.getChannelWidth5G() != null) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band5", wirelessBandwidthSwitchBean.getChannelWidth5G()));
        }
        if (wirelessBandwidthSwitchBean.getChannelWidth6G() != null) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band6", wirelessBandwidthSwitchBean.getChannelWidth6G()));
        }
        this.f59690b.v(a.b.f59295l, a.C0470a.f59114e5, new ChannelWidthAnalysisBean(arrayList).toString());
    }

    public void q1(String str, boolean z10, String str2) {
        if (f59688f.add(s(str + a.b.M0 + "ActionEnter"))) {
            this.f59690b.v(a.b.M0, "ActionEnter", new WanPortAnalysisBean(Boolean.valueOf(z10), str2).toString());
        }
    }

    public void q2(CpeInternetInfoBean cpeInternetInfoBean) {
        this.f59690b.v(a.b.E, a.C0470a.f59222u1, new CpeInternetInfoAnalysisBean(cpeInternetInfoBean).toString());
    }

    public void q3(com.tplink.libtpnetwork.mesh.context.c cVar, ClientBean clientBean, int i10, boolean z10) {
        if (clientBean != null && cVar != null) {
            QosMultiAnalysisBean.QosAnalysisClientBean qosAnalysisClientBean = new QosMultiAnalysisBean.QosAnalysisClientBean(clientBean, i10, z10);
            qosAnalysisClientBean.setVersion(u(cVar));
            this.f59690b.v(a.b.f59322x, a.C0470a.f59110e1, qosAnalysisClientBean.toString());
        }
    }

    public void r0(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        ArrayList arrayList = new ArrayList();
        if (wirelessBandwidthSwitchBean.getChannelWidth2G4() != null && Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getChannelWidth2G4().getNotice())) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band2", ChannelWidthAnalysisBean.NoticeType.MESH));
        }
        if (wirelessBandwidthSwitchBean.getChannelWidth5G() != null && Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getChannelWidth5G().getNotice())) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band5", wirelessBandwidthSwitchBean.getChannelWidth5G().getChannelWidthDown5GNotice() == 1 ? ChannelWidthAnalysisBean.NoticeType.MESH : ChannelWidthAnalysisBean.NoticeType.RADAR));
        }
        if (wirelessBandwidthSwitchBean.getChannelWidth6G() != null && Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getChannelWidth6G().getNotice())) {
            arrayList.add(new ChannelWidthAnalysisBean.ChannelWidthBandBean("band6", ChannelWidthAnalysisBean.NoticeType.MESH));
        }
        this.f59690b.v(a.b.f59295l, a.C0470a.f59121f5, new ChannelWidthAnalysisBean(arrayList).toString());
    }

    public void r1(String str) {
        this.f59690b.u(a.b.f59296l0, str);
    }

    public void r2(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        String z11 = cVar.z();
        this.f59689a.s(z11).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new h(this, z11, z10)).subscribe();
    }

    public void r3(com.tplink.libtpnetwork.mesh.context.c cVar, List<ClientBean> list, Map<String, String> map, boolean z10) {
        if (list != null && !list.isEmpty() && cVar != null) {
            QosMultiAnalysisBean qosMultiAnalysisBean = new QosMultiAnalysisBean(list, map, z10);
            qosMultiAnalysisBean.setVersion(u(cVar));
            this.f59690b.v(a.b.f59322x, a.C0470a.f59103d1, qosMultiAnalysisBean.toString());
        }
    }

    public void s0(String str) {
        this.f59690b.v("CategoryClientDetail", "ActionEntry", new ClientDetailEntryAnalysisBean(str).toString());
    }

    public void s1(String str, String str2) {
        this.f59690b.v(a.b.f59296l0, a.C0470a.f59081a3, OcrAnalysisBean.getNotFoundInfo(str, str2).toString());
    }

    public void s2(DHCPServerBean dHCPServerBean, boolean z10) {
        this.f59690b.v(a.b.T, a.C0470a.A2, new DHCPServerAnalysisBean(dHCPServerBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void s3(com.tplink.libtpnetwork.mesh.context.c cVar, BandWidthBean bandWidthBean) {
        if (bandWidthBean != null && cVar != null) {
            QosMultiAnalysisBean qosMultiAnalysisBean = new QosMultiAnalysisBean(bandWidthBean);
            qosMultiAnalysisBean.setVersion(u(cVar));
            this.f59690b.v(a.b.f59322x, a.C0470a.f59095c1, qosMultiAnalysisBean.toString());
        }
    }

    public void t0(boolean z10, String str, String str2, String str3) {
        this.f59690b.v(a.b.W0, "ActionClose", new RatingPushAnalysisBean(z10, str, str2, str3).toString());
    }

    public void t1(String str, String str2, String str3) {
        this.f59690b.v(a.b.f59296l0, a.C0470a.f59081a3, OcrAnalysisBean.getNotFoundInfo(str, str2, xd.b.i(str3) ? OcrAnalysisBean.QRCODE : "barcode").toString());
    }

    public void t2(DataSettingBean dataSettingBean, long j10, boolean z10) {
        DataSettingAnalysisBean dataSettingAnalysisBean = new DataSettingAnalysisBean(dataSettingBean, j10);
        dataSettingAnalysisBean.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        this.f59690b.v(a.b.C, a.C0470a.f59173n1, dataSettingAnalysisBean.toString());
    }

    public void t3(EnumOperationMode enumOperationMode) {
        this.f59690b.v(a.b.f59268c, a.C0470a.B1, r(enumOperationMode));
    }

    public String u(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar == null) {
            return null;
        }
        return cVar.k4() ? "homecare_advanced" : (cVar.j1() || cVar.g3()) ? HomeShieldProviders.AVIRA : "tm";
    }

    public void u0(int i10, boolean z10) {
        FastSwitchAnalysisBean fastSwitchAnalysisBean = new FastSwitchAnalysisBean();
        fastSwitchAnalysisBean.setCompleteTime(Integer.valueOf(i10));
        this.f59690b.v(z10 ? a.b.f59294k1 : a.b.f59305o0, a.C0470a.f59077a, fastSwitchAnalysisBean.toString());
    }

    public void u1(String str, com.tplink.libtpnetwork.mesh.context.c cVar) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f59692d != null) {
            Set<String> set = f59688f;
            if (!set.contains(a.C0470a.O5) && !set.contains(a.C0470a.P5) && !set.contains(a.C0470a.Q5) && !set.contains(a.C0470a.R5) && !set.contains(a.C0470a.S5) && !set.contains(a.C0470a.N5) && !set.contains(AppLaunchTrace.EVENT_NETWORK_SWITCH)) {
                AppLaunchLoadingAnalysisBean.TimestampRecord copy = this.f59692d.copy();
                copy.addEvent("network", currentTimeMillis);
                String str2 = null;
                String r10 = cVar == null ? null : cVar.r();
                if (!(cVar == null || cVar.j() == null)) {
                    str2 = cVar.j().getFirmwareVersion();
                }
                AppLaunchLoadingAnalysisBean appLaunchLoadingAnalysisBean = new AppLaunchLoadingAnalysisBean();
                appLaunchLoadingAnalysisBean.setDeviceModel(r10);
                appLaunchLoadingAnalysisBean.setFirmwareVersion(str2);
                appLaunchLoadingAnalysisBean.setTimestampRecord(copy);
                appLaunchLoadingAnalysisBean.setFailReason(str);
                c.k().v("CategoryNetwork", a.C0470a.N5, appLaunchLoadingAnalysisBean.toString());
                set.add(a.C0470a.N5);
            }
        }
    }

    public void u2(ClientBean clientBean, boolean z10) {
        this.f59690b.v("CategoryClientDetail", a.C0470a.K0, new BlockClientAnalysisBean(clientBean, z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void u3(com.tplink.libtpnetwork.mesh.context.c cVar, ClientBean clientBean, boolean z10) {
        if (clientBean != null && cVar != null) {
            QosMultiAnalysisBean.QosAnalysisClientBean qosAnalysisClientBean = new QosMultiAnalysisBean.QosAnalysisClientBean(clientBean);
            qosAnalysisClientBean.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
            qosAnalysisClientBean.setVersion(u(cVar));
            this.f59690b.v(a.b.f59322x, a.C0470a.f59117f1, qosAnalysisClientBean.toString());
        }
    }

    public boolean v(String str) {
        AppLaunchLoadingAnalysisBean.TimestampRecord timestampRecord = this.f59692d;
        if (timestampRecord == null) {
            return false;
        }
        return timestampRecord.isContainEvent(str);
    }

    public void v0(long j10, long j11, boolean z10, List<String> list, String str) {
        this.f59690b.v(a.b.f59319v0, "ActionComplete", new SpeedTestAnalysisBean(j10, j11, z10, list, SpeedTestModeType.MULTIPLE.equals(str) ? "multi" : "single").toString());
    }

    public void v1(String str, com.tplink.libtpnetwork.mesh.context.c cVar) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f59692d != null) {
            Set<String> set = f59688f;
            if (!set.contains(str) && !set.contains(a.C0470a.N5) && !set.contains(AppLaunchTrace.EVENT_NETWORK_SWITCH)) {
                AppLaunchLoadingAnalysisBean.TimestampRecord copy = this.f59692d.copy();
                copy.addEvent("tmp", currentTimeMillis);
                String str2 = null;
                String r10 = cVar == null ? null : cVar.r();
                if (!(cVar == null || cVar.j() == null)) {
                    str2 = cVar.j().getFirmwareVersion();
                }
                AppLaunchLoadingAnalysisBean appLaunchLoadingAnalysisBean = new AppLaunchLoadingAnalysisBean();
                appLaunchLoadingAnalysisBean.setDeviceModel(r10);
                appLaunchLoadingAnalysisBean.setFirmwareVersion(str2);
                appLaunchLoadingAnalysisBean.setTimestampRecord(copy);
                c.k().v("CategoryNetwork", str, appLaunchLoadingAnalysisBean.toString());
                set.add(str);
            }
        }
    }

    public void v2(boolean z10) {
        this.f59690b.v(a.b.f59266b0, a.C0470a.C2, new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void v3(com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
        D1(cVar);
        this.f59690b.v("CategoryReport", a.C0470a.R1, new EnableAnalysisBean(z10).toString());
    }

    public void w0(boolean z10) {
        this.f59690b.v(a.b.f59300m1, "ActionClick", new ConfigBackupAnalysisBean(z10).toString());
    }

    public void w1(String str, String str2, List<String> list) {
        if (f59688f.add(s(str + "CategoryNetwork" + a.C0470a.f59163l5))) {
            this.f59690b.v("CategoryNetwork", a.C0470a.f59163l5, new LoopNetworkTopoAnalysisBean(str2, list).toString());
        }
    }

    public void w2(com.tplink.libtpnetwork.mesh.context.c cVar, List<DataAnalysisResult> list) {
        if (cVar != null) {
            String D = cVar.D();
            String z10 = cVar.z();
            if (!D.isEmpty() && !z10.isEmpty()) {
                UserRole userRole = cVar.P() ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER;
                String str = D + z10 + "_";
                String str2 = D + z10 + f59687e + "_";
                Gson a10 = rd.b.a();
                for (DataAnalysisResult next : list) {
                    String name = next.getName();
                    DataAnalysisInfo data = next.getData();
                    String str3 = str + name;
                    String str4 = str2 + name;
                    String P = this.f59689a.P(str3);
                    if (P == null || P.isEmpty()) {
                        this.f59689a.c(str3);
                    }
                    DataAnalysisInfo dataAnalysisInfo = (DataAnalysisInfo) a10.n(this.f59689a.P(str4), DataAnalysisInfo.class);
                    if (data != null && !data.equals(dataAnalysisInfo)) {
                        NetworkingLabel networkingLabel = new NetworkingLabel(D, z10, userRole, data);
                        td.a.B("hahahaha", networkingLabel.toString());
                        this.f59690b.v(a.b.f59316u, name, networkingLabel.toString());
                        this.f59689a.g1(str4, a10.z(data));
                    }
                }
            }
        }
    }

    public void w3(boolean z10, boolean z11) {
        this.f59690b.v(a.b.Y, a.C0470a.A2, new FastRoamingAnalysisBean(z10, z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void x0(AutoUpdateBean autoUpdateBean) {
        if (autoUpdateBean != null) {
            AutoUpdateBean autoUpdateBean2 = new AutoUpdateBean();
            autoUpdateBean2.setTimeBegin(autoUpdateBean.getTimeBegin());
            autoUpdateBean2.setTimeEnd(autoUpdateBean.getTimeEnd());
            this.f59690b.v(a.b.U0, a.C0470a.V4, autoUpdateBean2.toString());
        }
    }

    public void x1(com.tplink.libtpnetwork.mesh.context.c cVar, List<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, Integer> map2) {
        D1(cVar);
        if (cVar != null && list != null && this.f59691c.getParentalCtrl() == null) {
            this.f59691c.setParentalCtrl(new ParentalCtrlAnalysisBean(list, list2, map, map2));
            this.f59691c.setHomeShield(new HomeShieldAnalysisBean(HomeShieldProviders.AVIRA, Boolean.valueOf(cVar.h4())));
            Y2(cVar);
        }
    }

    public void x2(DSLSettingBean dSLSettingBean, boolean z10) {
        DSLSettingResult dSLSettingResult = new DSLSettingResult(dSLSettingBean);
        dSLSettingResult.setSaveResult(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL);
        this.f59690b.v(a.b.A, a.C0470a.f59166m1, rd.b.a().z(dSLSettingResult));
    }

    public void x3(boolean z10) {
        this.f59690b.v(a.b.O, "ActionStop", new SaveResultAnalysisBean(z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL).toString());
    }

    public void y0(String str, String str2, String str3, TMPDeviceBaseBean tMPDeviceBaseBean, int i10, int i11) {
        this.f59690b.v(a.b.f59305o0, a.C0470a.f59133h3, new FastSwitchAnalysisBean(str, str2, str3, tMPDeviceBaseBean.getDeviceModel(), tMPDeviceBaseBean.getHardwareVer(), tMPDeviceBaseBean.getSoftwareVer(), Integer.valueOf(i10), Integer.valueOf(i11)).toString());
    }

    public void y1(com.tplink.libtpnetwork.mesh.context.c cVar, List<HomeCareOwnerBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, Integer> map2) {
        D1(cVar);
        if (cVar != null && list != null && this.f59691c.getParentalCtrl() == null) {
            this.f59691c.setParentalCtrl(new ParentalCtrlAnalysisBean(list, map, map2, list2));
            this.f59691c.setHomeShield(new HomeShieldAnalysisBean("homecare_advanced"));
            Y2(cVar);
        }
    }

    public void y2(QsDslWanBean qsDslWanBean, boolean z10) {
        this.f59690b.v(a.b.f59326z, a.C0470a.f59131h1, new DslWanAnalysisBean(qsDslWanBean, z10).toString());
    }

    public void y3(String str) {
        this.f59690b.v(a.b.f59292k, a.C0470a.P1, new ContentAnalysisBean(str).toString());
    }

    public void z0(boolean z10, String str) {
        this.f59690b.v(a.b.V0, str, new FingAuthorizeAnalysisBean(z10).toString());
    }

    public void z1(com.tplink.libtpnetwork.mesh.context.c cVar, List<OwnerBean> list, Map<String, String> map, Map<String, Integer> map2) {
        D1(cVar);
        if (list != null && this.f59691c.getParentalCtrl() == null) {
            this.f59691c.setParentalCtrl(new ParentalCtrlAnalysisBean(list, map, map2));
            this.f59691c.setHomeShield(new HomeShieldAnalysisBean("tm"));
            Y2(cVar);
        }
    }

    public void z2(WirelessGuestBean wirelessGuestBean, WirelessGuestBean wirelessGuestBean2, boolean z10) {
        this.f59690b.v(a.b.L, "ActionEntry", new GuestNetworkStatusAnalysisBean(wirelessGuestBean, wirelessGuestBean2, z10).toString());
    }

    public void z3(String str, long j10, String str2) {
        this.f59690b.v(a.b.f59292k, a.C0470a.O1, new MoreSearchSuccessAnalysisBean(str, j10, str2).toString());
    }
}
