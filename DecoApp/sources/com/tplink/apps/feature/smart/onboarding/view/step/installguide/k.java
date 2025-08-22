package com.tplink.apps.feature.smart.onboarding.view.step.installguide;

import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import e9.b;
import g9.c;
import g9.e;

public class k {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41284a;

        /* JADX WARNING: Can't wrap try/catch for region: R(74:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(76:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|76) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0150 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x018c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x01b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType[] r0 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41284a = r0
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_BULB     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_PLUG_WIFI     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_PLUG_BLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_POWER_STRIP_BLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG_MINI_REMODEL_BLE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_WIFI     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_WIFI     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_BLE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_BLE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_BULB     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_BULB_LB100_SERIES     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_BULB_FILAMENT_SERIES     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_BULB_LB200_SERIES     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG_MINI     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG_TWO_OUTLET     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_INDOOR_POWER_OUTLET     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_POWER_STRIP     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG_OUTDOOR     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_PLUG_OUTDOOR_TWO_OUTLET     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_SWITCH     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_SWITCH_210_SERIES     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_HS220     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS230     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_SWITCH_KS200     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS220     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_BULB     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_SWITCH     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_LOCK     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_SENSOR     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_PLUG     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_TP_LINK_DEVICE_OLD_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_TP_LINK_DEVICE_LOCAL     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_PHILIPS_BRIDGE     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_TAPO_SMART_LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f41284a     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_SMART_LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.installguide.k.a.<clinit>():void");
        }
    }

    private k() {
    }

    public static d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> a(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        switch (a.f41284a[ioTOnboardingDeviceModel.getAddDeviceType().ordinal()]) {
            case 1:
                return new g9.a(ioTOnboardingDeviceModel);
            case 2:
            case 3:
            case 4:
            case 5:
                return new c(ioTOnboardingDeviceModel);
            case 6:
            case 7:
                return new e(ioTOnboardingDeviceModel);
            case 8:
            case 9:
                return new g9.d(ioTOnboardingDeviceModel);
            case 10:
            case 11:
            case 12:
            case 13:
                return new c9.a(ioTOnboardingDeviceModel);
            case 14:
            case 15:
            case 16:
                return new b(ioTOnboardingDeviceModel);
            case 17:
                return new e9.a(ioTOnboardingDeviceModel);
            case 18:
                return new e9.d(ioTOnboardingDeviceModel);
            case 19:
            case 20:
                return new e9.c(ioTOnboardingDeviceModel);
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return new f9.a(ioTOnboardingDeviceModel);
            case 27:
            case 28:
                return new a9.a(ioTOnboardingDeviceModel);
            case 29:
            case 30:
            case 31:
            case 32:
                return new a9.b(ioTOnboardingDeviceModel);
            case 33:
            case 34:
                return new m9.a(ioTOnboardingDeviceModel);
            case 35:
                return new b9.a(ioTOnboardingDeviceModel);
            case 36:
                return new g9.b(ioTOnboardingDeviceModel);
            case 37:
                return new d9.a(ioTOnboardingDeviceModel);
            default:
                return null;
        }
    }
}
