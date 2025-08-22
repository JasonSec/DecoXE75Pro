package com.tplink.tpm5.component.quicksetup.bean;

import android.util.Pair;
import androidx.fragment.app.f0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.base.util.wireless.tdp.common.b;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.posick.mdns.j;
import wj.c;

public enum OnboardingDeviceModel {
    M5(r3, "M5", "M5", 5000, (String) null, "M5/M9 Plus", "M5/M9 Plus") {
        public int getCategoryDeviceRes() {
            return R.mipmap.ic_m5_category_image;
        }

        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_m5;
        }

        public long getCreateNetworkDelayTime() {
            return 11000;
        }

        public int getCreateNetworkFailedRes() {
            return R.drawable.svg_create_network_failed_m5;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_top_m5;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_m5_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_left_and_right;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.device_ready_connect : R.mipmap.plug_in_your_devices;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_device_default_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_default : R.drawable.svg_working_mode_router_default;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_m5_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_m5_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.device_introduce_default;
        }

        public String getPriorityCategoryText() {
            return "M5/M1300";
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_m5_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.M4R.getSort() + 1;
        }

        public boolean isCakeShapedDevice() {
            return true;
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isPureReOnboardingEnable(boolean z10, int i10) {
            return true;
        }

        public boolean isREOnlyWifiOnBoarding() {
            return false;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    M5PLUS(r3, b.E, b.f45859g, 5600, (String) null, r0, "M1300", "M1300") {
        public int getSort() {
            return OnboardingDeviceModel.M5.getSort() + 1;
        }
    },
    M1300(r3, "M1300", "M1300", 5550, r7, (int) null, (OnboardingDeviceModel) null),
    M4R(r15, "M4R", "M4R", 4500, (String) null, "M3/M4", "M4") {
        public int getCategoryDeviceRes() {
            return R.mipmap.ic_m4_category_image;
        }

        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_m4;
        }

        public int getCreateNetworkFailedRes() {
            return R.drawable.svg_create_network_failed_m4;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_m4;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_top_m4;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_m4_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_m4;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_m4 : R.mipmap.plug_in_your_devices_m4;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_m4_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_m4_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_m4_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_m4_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_m4r_introduce;
        }

        public String getPriorityCategoryText() {
            return "M4/HC4/S4/S7/S1900/E4/W2400/AC1200";
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_m4_router_unplugged;
        }

        public int getSort() {
            return 1;
        }

        public boolean isCylindricalShapedDevice() {
            return true;
        }

        public boolean isDefaultSupportGateway() {
            return false;
        }

        public boolean isHardwareConfigLow() {
            return true;
        }

        public boolean isQosBandwidthLimited() {
            return true;
        }
    },
    M4(r15, "M4", "M4", 4495, r19, (int) null, (OnboardingDeviceModel) null),
    M3(r15, "M3", "M3", 4490, r19, (int) null, (OnboardingDeviceModel) null),
    M9PLUS(r3, b.f45878z, b.f45856d, 7000, r7, (int) null, (OnboardingDeviceModel) null) {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_m5;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_m9_introduce;
        }

        public String getPriorityCategoryText() {
            return b.f45856d;
        }

        public boolean isPureReOnboardingEnable(boolean z10, int i10) {
            return OnboardingDeviceModel.super.isPureReOnboardingEnable(z10, i10) || i10 > 1;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    M3W(r15, "M3W", "M3W", 3200, (String) null, (int) null, "M3W") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_m3w;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_m3w;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.power_label_m3w;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_m3w_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_m3w_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_m3w_introduce;
        }

        public String getPriorityCategoryText() {
            return getReModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.M5PLUS.getSort() + 1;
        }

        public boolean isApOnboardingEnable() {
            return false;
        }

        public boolean isDefaultSupportGateway() {
            return false;
        }

        public boolean isSupportGatewayDevice() {
            return false;
        }
    },
    P9(r13, "P9", "P9", 4800, (String) null, r33, "P9", "P9") {
        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_p9 : R.mipmap.plug_in_your_devices_p9;
        }

        public String getPriorityCategoryText() {
            return getApModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.P7.getSort() + 1;
        }

        public boolean isPLC() {
            return true;
        }
    },
    P7(r13, "P7", "P7", j.D3, (String) null, r0, "P7", "P7") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_m5;
        }

        public long getCreateNetworkDelayTime() {
            return 11000;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_p7_introduce;
        }

        public String getPriorityCategoryText() {
            return getApModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.PX50.getSort() + 1;
        }

        public boolean isPLC() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    S4(r28, "S4", "S4", 4000, (String) null, r33, "S4/S7", "S4/S7") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_s4;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_s4;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_s4_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_s4;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_s7 : R.mipmap.plug_in_your_devices_s7;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_s4_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_s4_wrong;
        }

        public int getSort() {
            return 1;
        }
    },
    S7(r28, "S7", "S7", 3900, r25, (int) null, (OnboardingDeviceModel) null) {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_s7 : R.mipmap.plug_in_your_devices_s7;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_s7_introduce;
        }

        public List<String> getTopologyLimitModels() {
            return Collections.singletonList(OnboardingDeviceModel.S7.getModel());
        }
    },
    S1900(r3, "S1900", "S1900", 3850, (String) null, r25, "S1900", "S1900") {
        public int getSort() {
            return OnboardingDeviceModel.S4.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X20(r28, "X20", "X20", 8500, (String) null, "X20/X21", "X20/X21") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x20;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x20;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x20_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x20;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x20 : R.mipmap.plug_in_your_devices_x20;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x20_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_x20 : R.drawable.svg_working_mode_router_x20;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x20_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x20_introduce;
        }

        public int getSort() {
            return OnboardingDeviceModel.X10_4G.getSort() + 1;
        }
    },
    X10(r28, "X10", "X10", 8510, (String) null, r33, "X10/X1500", "X10/X1500") {
        public String getPriorityCategoryText() {
            return "X10/X15/X20/X21/X1500/W3000/W3600/X25/HX20";
        }

        public int getSort() {
            return 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X60(r28, "X60", "X60", 9200, (String) null, r33, "X60/X60F", "X60/X60F") {
        public String getPriorityCategoryText() {
            return "X60/X60F/X5400 Pro/X5000/X4300 Pro/XM73/XM73-Outdoor";
        }

        public int getSort() {
            return OnboardingDeviceModel.X58_4G.getSort() + 1;
        }
    },
    X60F(r3, "X60F", "X60F", 9196, r25, (int) null, (OnboardingDeviceModel) null),
    XM73(r3, "XM73", "XM73", 9180, (String) null, r8, "XM73/XM73-Outdoor", "XM73/XM73-Outdoor") {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.XM73;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.XM73_OUTDOOR;
        }

        public int getSort() {
            return OnboardingDeviceModel.XM50.getSort() + 1;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X50(r3, "X50", "X50", 9100, (String) null, r8, "X50/X50 Pro", "X50/X50 Pro") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x50 : R.mipmap.plug_in_your_devices_x50;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_introduce;
        }

        public int getSort() {
            return OnboardingDeviceModel.X25.getSort() + 1;
        }
    },
    X73(r3, "X73", "X73", 9410, (String) null, r0, "X73", "X73") {
        public String getPriorityCategoryText() {
            return getApModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.XE70_PRO.getSort() + 1;
        }

        public boolean isApOnboardingEnable() {
            return false;
        }
    },
    X1500(r3, "X1500", "X1500", 8450, r25, (int) null, (OnboardingDeviceModel) null) {
        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X3000(r3, "X3000", "X3000", 8700, (String) null, r0, "X3000", "X3000") {
        public int getSort() {
            return OnboardingDeviceModel.X1500_4G.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X20_4G(r3, "X20-4G", "X20-4G", 9800, (String) null, "X20-4G", "X20-4G") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x20_4g;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x20_4g;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x20_4g_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x20_4g;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x20_4g : z10 ? R.mipmap.ready_connect_x20_4g : R.mipmap.plug_in_your_devices_x20_4g;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x20_4g_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : enumOperationMode == EnumOperationMode.MODE_LTE ? R.drawable.svg_working_mode_lte_x20_4g : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x20_4g_wrong;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_LTE;
        }

        public int getSort() {
            return OnboardingDeviceModel.X20.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_LTE, EnumOperationMode.MODE_ROUTER});
        }
    },
    X10_4G(r3, "X10-4G", "X10-4G", 9690, (String) null, r0, "X10-4G", "X10-4G") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_LTE;
        }

        public int getSort() {
            return OnboardingDeviceModel.X10_5G.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_LTE, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X10_5G(r3, "X10-5G", "X10-5G", 9695, (String) null, "X10-5G", "X10-5G") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_device_deco_x10_5g;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x10_5g;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x10_5g_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x10_5g;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x10_5g : z10 ? R.mipmap.ready_connect_x10_5g : R.mipmap.plug_in_your_devices_x10_5g;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x10_5g_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : enumOperationMode == EnumOperationMode.MODE_MOBILE_5G ? R.drawable.svg_working_mode_lte_x20_4g : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x10_5g_wrong;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.X15.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    X1500_4G(r3, "X1500-4G", "X1500-4G", 9688, (String) null, r0, "X1500-4G", "X1500-4G") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_LTE;
        }

        public int getSort() {
            return OnboardingDeviceModel.XE200.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_LTE, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X1500_5G(r3, "X1500-5G", "X1500-5G", 9689, (String) null, r0, "X1500-5G", "X1500-5G") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.X1500.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    X50_4G(r3, "X50-4G", "X50-4G", 9825, (String) null, r0, "X50-4G", "X50-4G") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_LTE;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_LTE, EnumOperationMode.MODE_ROUTER});
        }
    },
    X58_4G(r3, "X58-4G", "X58-4G", 9830, (String) null, "X58-4G", "X58-4G") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x58_4g;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x58_4g;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x58_4g_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x58_4g;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x58_4g : z10 ? R.mipmap.ready_connect_x58_4g : R.mipmap.plug_in_your_devices_x58_4g;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x58_4g_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_MOBILE_BRIDGE ? R.drawable.svg_working_mode_bridge_x58_4g : enumOperationMode == EnumOperationMode.MODE_LTE ? R.drawable.svg_working_mode_lte_x20_4g : enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x58_4g_wrong;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_LTE;
        }

        public int getSort() {
            return OnboardingDeviceModel.X55.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_LTE, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isDevicePlacementShow() {
            return true;
        }
    },
    X20_DSL(r3, "X20-DSL", "X20-DSL", 9700, (String) null, "X20-DSL", "X20-DSL") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x20_dsl;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x20_dsl;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x20_dsl_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x20_dsl;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_four;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.mipmap.ill_ready_connect_dsl_spliter : z10 ? R.mipmap.ready_connect_x20_dsl : R.mipmap.plug_in_your_devices_x20_dsl;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x20_dsl_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.drawable.svg_working_mode_dsl_x20 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x20_dsl_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_dsl_router_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_dsl_router_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x20_dsl_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_DSL_MODEM;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_dsl_router_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.X20_4G.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_DSL_MODEM, EnumOperationMode.MODE_ROUTER});
        }
    },
    X50_DSL(r3, "X50-DSL", "X50-DSL", 9820, (String) null, r8, "X50-DSL", "X50-DSL") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_four;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.mipmap.ready_connect_dsl_spliter_x50_dsl : z10 ? R.mipmap.ready_connect_x50_dsl : R.mipmap.plug_in_your_devices_x50_dsl;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_dsl_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_DSL_MODEM;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50_5G.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_DSL_MODEM, EnumOperationMode.MODE_ROUTER});
        }
    },
    X53_DSL(r3, "X53-DSL", "X53-DSL", 9820, (String) null, r8, "X53-DSL", "X53-DSL") {
        public long getCreateNetworkDelayTime() {
            return 37000;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.mipmap.ready_connect_dsl_spliter_x53_dsl : z10 ? R.mipmap.ready_connect_x53_dsl : R.mipmap.plug_in_your_devices_x53_dsl;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x53_dsl_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_DSL_MODEM;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50_POE.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_DSL_MODEM, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isDslOnzGuide() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isRecommendConnectWifiManually() {
            return true;
        }

        public boolean isTelephonySupport() {
            return true;
        }
    },
    X20_VOICE(OnboardingDeviceSeries.Voice, "VoiceX20", "Voice X20", 8050, (String) null, "Voice X20", "Voice X20") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_voice_x20;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_voice_x20;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_voice_x20_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_voice_x20;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_voice_x20 : R.mipmap.plug_in_your_devices_voice_x20;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_voice_x20_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_voice_x20_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_voice_x20_introduce;
        }

        public String getPriorityCategoryText() {
            return "Voice X20";
        }

        public int getSort() {
            return 1;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    X25(r28, "X25", "X25", 8300, (String) null, r33, "X25", "X25") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x25;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x25;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x25;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x25_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x25_wrong;
        }

        public int getMeshGroupImageRes() {
            return R.mipmap.ic_device_group_deco_x25;
        }

        public int getSort() {
            return OnboardingDeviceModel.X20_OUTDOOR.getSort() + 1;
        }
    },
    X55(r3, "X55", "X55", 9000, (String) null, r8, "X55/X55 Pro", "X55/X55 Pro") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x55 : R.mipmap.plug_in_your_devices_x55;
        }

        public int getSort() {
            return OnboardingDeviceModel.X53_DSL.getSort() + 1;
        }
    },
    X15(r3, "X15", "X15", 8508, (String) null, r8, "X15", "X15") {
        public int getSort() {
            return OnboardingDeviceModel.X1500_5G.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X80_5G(r3, "X80-5G", "X80-5G", 9900, (String) null, "X80-5G", "X80-5G") {
        public int getCategoryImageResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.mipmap.ic_category_deco_x80_5g : R.mipmap.ic_category_deco_x80_5g_eu;
        }

        public int getCategoryImageResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.mipmap.ic_category_deco_x80_5g_black : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.mipmap.ic_category_deco_x80_5g_eu : getCategoryImageResource();
        }

        public int getDeviceLargeImageResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.mipmap.ic_device_deco_x80_5g : R.mipmap.ic_device_deco_x90;
        }

        public int getDeviceLargeImageResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.mipmap.ic_device_deco_x80_5g : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.mipmap.ic_device_deco_x90 : getDeviceLargeImageResource();
        }

        public int getDeviceLedColorSolidBlueResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.drawable.svg_deco_black_led_blue_bottom_side : R.drawable.svg_deco_led_blue_bottom_side;
        }

        public int getDeviceLedColorSolidBlueResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.drawable.svg_deco_black_led_blue_bottom_side : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.drawable.svg_deco_led_blue_bottom_side : getDeviceLedColorSolidBlueResource();
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x80_5g_dot;
        }

        public int getDeviceLedOffResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.mipmap.device_led_x80_5g : R.mipmap.device_led_x80_5g_eu;
        }

        public int getDeviceLedOffResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.mipmap.device_led_x80_5g : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.mipmap.device_led_x80_5g_eu : getDeviceLedOffResource();
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x80_5g : z10 ? R.mipmap.ready_connect_x80_5g : R.mipmap.plug_in_your_devices_x80_5g : (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x80_5g_eu : z10 ? R.mipmap.ready_connect_x80_5g_eu : R.mipmap.plug_in_your_devices_x80_5g_eu;
        }

        public int getDeviceWellSmallImageResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.mipmap.ic_deco_x80_5g_well : R.mipmap.ic_deco_x90_well;
        }

        public int getDeviceWellSmallImageResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.mipmap.ic_deco_x80_5g_well : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.mipmap.ic_deco_x90_well : getDeviceWellSmallImageResource();
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_MOBILE_BRIDGE ? R.drawable.svg_working_mode_bridge_x50_5g : enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_x90 : enumOperationMode == EnumOperationMode.MODE_MOBILE_5G ? R.drawable.svg_working_mode_mobile_5g_x80 : R.drawable.svg_working_mode_router_x90;
        }

        public int getDeviceWrongSmallImageResource() {
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand() ? R.mipmap.ic_deco_x80_5g_wrong : R.mipmap.ic_deco_x90_wrong;
        }

        public int getDeviceWrongSmallImageResource(String str) {
            return OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str) ? R.mipmap.ic_deco_x80_5g_wrong : OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str) ? R.mipmap.ic_deco_x90_wrong : getDeviceWrongSmallImageResource();
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.X80.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        /* access modifiers changed from: protected */
        public boolean isDeviceMultiColor() {
            return true;
        }

        public boolean isDevicePlacementShow() {
            return true;
        }

        public boolean isNrLightColorPurple(String str) {
            if (OnboardingDeviceModel.DEVICE_COLOR_BLACK.equals(str)) {
                return true;
            }
            if (OnboardingDeviceModel.DEVICE_COLOR_WHITE.equals(str)) {
                return false;
            }
            return OnboardingDeviceModel.isBelongToAustraliaOrNewZealand();
        }
    },
    X68(r3, "X68", "X68", 9400, (String) null, "X68", "X68") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x68;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x68;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x68_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x68;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x68 : R.mipmap.plug_in_your_devices_x68;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x68_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x68_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x68_introduce;
        }

        public String getPriorityCategoryText() {
            return "X68/X3600/W7200";
        }

        public int getSort() {
            return OnboardingDeviceModel.X60.getSort() + 1;
        }
    },
    X75(r3, "X75", "X75", 9430, (String) null, r0, "X75/XE75/XE75 Pro", "X75/XE75/XE75 Pro") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x75 : R.mipmap.plug_in_your_devices_x75;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x80_introduce;
        }

        public String getPriorityCategoryText() {
            return "X75/XE75/XE5300/WE10800";
        }

        public int getSort() {
            return OnboardingDeviceModel.XM73.getSort() + 1;
        }
    },
    X80(r3, "X80", "X80", 9440, (String) null, r0, "X80", "X80") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x80_introduce;
        }

        public String getPriorityCategoryText() {
            return getApModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.X75.getSort() + 1;
        }
    },
    XE75_PRO(r3, "XE75Pro", "XE75 Pro", 9435, r0, (int) null, (OnboardingDeviceModel) null) {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_xe75pro;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_xe75pro;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_xe75pro;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x80 : R.mipmap.plug_in_your_devices_x80;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x75_introduce;
        }

        public String getPriorityCategoryText() {
            return "XE75 Pro/XE70 Pro";
        }

        public int getSort() {
            return OnboardingDeviceModel.XE75.getSort() + 1;
        }
    },
    XE70_PRO(r3, "XE70Pro", "XE70 Pro", 9437, (String) null, r0, "XE70 Pro", "XE70 Pro") {
        public int getSort() {
            return OnboardingDeviceModel.X68.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    XE75(r3, "XE75", "XE75", 9425, r0, (int) null, (OnboardingDeviceModel) null),
    X3600(r3, "X3600", "X3600", 9350, (String) null, r0, "X3600", "X3600") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x3600;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x3600;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x3600;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x3600_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x3600_wrong;
        }

        public int getSort() {
            return OnboardingDeviceModel.X3000_5G.getSort() + 1;
        }
    },
    XE5300(r3, "XE5300", "XE5300", 9420, (String) null, r0, "XE5300", "XE5300") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x75 : R.mipmap.plug_in_your_devices_x75;
        }

        public int getSort() {
            return OnboardingDeviceModel.X5000.getSort() + 1;
        }
    },
    X90(r3, "X90", "X90", 9500, (String) null, "X90/X95", "X90/X95") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x90;
        }

        public long getCreateNetworkDelayTime() {
            return 11000;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x90;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom_side;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x90_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x90;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x90 : R.mipmap.plug_in_your_devices_x90;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x90_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_x90 : R.drawable.svg_working_mode_router_x90;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x90_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x90_introduce;
        }

        public String getPriorityCategoryText() {
            return "X90/X5700";
        }

        public int getSort() {
            return OnboardingDeviceModel.X80_5G.getSort() + 1;
        }

        public boolean isCat5eAbove() {
            return true;
        }
    },
    X95(r3, "X95", "X95", 9510, r0, (int) null, (OnboardingDeviceModel) null) {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x95 : R.mipmap.plug_in_your_devices_x95;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x95_introduce;
        }

        public String getPriorityCategoryText() {
            return "X95";
        }
    },
    XE200(r3, "XE200", "XE200", 9600, (String) null, r8, "XE200", "XE200") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_xe200;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_xe200;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_xe200_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_xe200;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_xe200 : R.mipmap.plug_in_your_devices_xe200;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x95_introduce;
        }

        public String getPriorityCategoryText() {
            return getApModelDisplay();
        }

        public int getSort() {
            return OnboardingDeviceModel.X90.getSort() + 1;
        }
    },
    X73_DSL(r3, "X73-DSL", "X73-DSL", 9850, (String) null, r8, "X73-DSL", "X73-DSL") {
        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x73_dsl;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_four;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.mipmap.ready_connect_dsl_spliter_x73_dsl : z10 ? R.mipmap.ready_connect_x73_dsl : R.mipmap.plug_in_your_devices_x73_dsl;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_x90 : enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.drawable.svg_working_mode_dsl_x73 : R.drawable.svg_working_mode_router_x90;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_dsl_router_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_dsl_router_modem_unplugged;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_DSL_MODEM;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_dsl_router_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.X73.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_DSL_MODEM, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isTelephonySupport() {
            return true;
        }
    },
    X50_5G(r3, "X50-5G", "X50-5G", 9827, (String) null, r8, "X50-5G", "X50-5G") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_x80_5g_eu : z10 ? R.mipmap.ready_connect_x50_5g : R.mipmap.plug_in_your_devices_x50_5g;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_MOBILE_BRIDGE ? R.drawable.svg_working_mode_bridge_x50_5g : enumOperationMode == EnumOperationMode.MODE_MOBILE_5G ? R.drawable.svg_working_mode_mobile_5g_x80 : OnboardingDeviceModel.super.getDeviceWorkingModeImageResource(enumOperationMode);
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_5g_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50_4G.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }
    },
    X3000_5G(r3, "X3000-5G", "X3000-5G", 9826, (String) null, r0, "X3000-5G", "X3000-5G") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.X3000.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X50_POE(r3, "X50-POE", "X50-PoE", 9150, (String) null, (int) null, "X50-PoE", "X50-PoE") {
        public int getCategoryDeviceRes() {
            return R.mipmap.ic_poe_category_image;
        }

        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x50_poe;
        }

        public int getCreateNetworkFailedRes() {
            return R.drawable.svg_create_network_failed_poe;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x50_poe;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_top_x50_poe;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x50_poe_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x50_poe;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_left_and_right;
        }

        public int getDevicePoESwitchAssistGuideImageSource(boolean z10) {
            return z10 ? R.mipmap.ready_connect_poe_switch_guide_x50_poe : R.mipmap.ready_connect_poe_switch_guide_x50_poe_no_modem;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x50_poe : R.mipmap.plug_in_your_devices_x50_poe;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x50_poe_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_x50_poe : R.drawable.svg_working_mode_router_x50_poe;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x50_poe_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_poe_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_poe_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_poe_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_ROUTER;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_poe_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50_OUTDOOR.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_ROUTER, EnumOperationMode.MODE_AP});
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isPoE() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    X50_OUTDOOR(r3, "X50-Outdoor", "X50-Outdoor", 9120, (String) null, (int) null, "X50-Outdoor", "X50-Outdoor") {
        public int getCategoryDeviceRes() {
            return R.mipmap.ic_outdoor_category_image;
        }

        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_x50_outdoor;
        }

        public int getCreateNetworkFailedRes() {
            return R.drawable.svg_create_network_failed_outdoor;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_x50_outdoor;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_x50_outdoor_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_x50_outdoor;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x50_outdoor : R.mipmap.plug_in_your_devices_x50_outdoor;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_x50_outdoor_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_x50_outdoor_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_outdoor_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_outdoor_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_outdoor_introduce;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_outdoor_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.X50_DSL.getSort();
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    X20_OUTDOOR(r3, "X20-Outdoor", "X20-Outdoor", 9110, (String) null, r0, "X20-Outdoor", "X20-Outdoor") {
        public int getSort() {
            return OnboardingDeviceModel.X20_DSL.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    PX50(r13, "PX50", "PX50", 9170, (String) null, r0, "PX50", "PX50") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_px50 : R.mipmap.plug_in_your_devices_px50;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_px50_introduce;
        }

        public String getPriorityCategoryText() {
            return "PX50/X50-PoE/XM50-Outdoor/X50-Outdoor/X20-Outdoor/X50/XM50/X50 Pro/X55/X55 Pro/HB6300/HB6300-Outdoor/HB6300-PoE/W8100";
        }

        public int getSort() {
            return 1;
        }

        public boolean isPLC() {
            return true;
        }
    },
    X4300_PRO(r3, "X4300Pro", "X4300 Pro", 9190, (String) null, r25, "X4300 Pro/X5400 Pro", "X4300 Pro/X5400 Pro") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x50 : R.mipmap.plug_in_your_devices_x50;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_x50_introduce;
        }

        public int getSort() {
            return OnboardingDeviceModel.X3600.getSort() + 1;
        }
    },
    X5400_PRO(r3, "X5400Pro", "X5400 Pro", 9190, r0, (int) null, (OnboardingDeviceModel) null),
    X5000(r3, "X5000", "X5000", 9195, (String) null, r25, "X5000", "X5000") {
        public int getSort() {
            return OnboardingDeviceModel.X4300_PRO.getSort() + 1;
        }
    },
    X5700(r3, "X5700", "X5700", 9450, (String) null, r0, "X5700", "X5700") {
        public long getCreateNetworkDelayTime() {
            return 11000;
        }

        public int getSort() {
            return OnboardingDeviceModel.XE5300.getSort() + 1;
        }
    },
    X50_PRO((String) r28, (int) "X50Pro", (OnboardingDeviceSeries) "X50 Pro", (String) 9050, (String) null, (int) r33, (OnboardingDeviceModel) null, (OnboardingDeviceModel) null),
    X55_PRO(r3, "X55Pro", "X55 Pro", 8950, r0, (int) null, (OnboardingDeviceModel) null) {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_up_and_down;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_x20 : R.mipmap.plug_in_your_devices_x20;
        }
    },
    WE10800(r28, "WE10800", "WE10800", 9415, (String) null, r0, "WE10800", "WE10800") {
        public int getSort() {
            return OnboardingDeviceModel.WB7200.getSort() + 1;
        }
    },
    XM73_OUTDOOR(r3, "XM73-Outdoor", "XM73-Outdoor", 8945, (String) null, r0, (OnboardingDeviceModel) null, (OnboardingDeviceModel) null) {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.XM73;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.XM73_OUTDOOR;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    XM50(r3, "XM50", "XM50", 9080, (String) null, r0, "XM50/XM50-Outdoor", "XM50/XM50-Outdoor") {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.XM50;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.XM50_OUTDOOR;
        }

        public int getSort() {
            return OnboardingDeviceModel.X73_DSL.getSort() + 1;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    XM50_OUTDOOR(r3, "XM50-Outdoor", "XM50-Outdoor", 9130, (String) null, r0, (OnboardingDeviceModel) null, (OnboardingDeviceModel) null) {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.XM50;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.XM50_OUTDOOR;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    W7200(r28, "W7200", "W7200", 9300, (String) null, r0, "W7200", "W7200") {
        public int getSort() {
            return OnboardingDeviceModel.W3600.getSort() + 1;
        }
    },
    W8100(r28, "W8100", "W8100", 8918, (String) null, r0, "W8100", "W8100") {
        public int getSort() {
            return OnboardingDeviceModel.W7200.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    WM9000(r28, "WM9000", "WM9000", 8912, r0, "WM9000/WM9000-Outdoor", "WM9000/WM9000-Outdoor") {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.WM9000;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.WM9000_OUTDOOR;
        }

        public String getPriorityCategoryText() {
            return "WM9000/WM9000-Outdoor/W6000/W4500/X3000";
        }

        public int getSort() {
            return OnboardingDeviceModel.W8100.getSort() + 1;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    WM9000_OUTDOOR(r28, "WM9000-Outdoor", "WM9000-Outdoor", 8910, (String) null, r0, (OnboardingDeviceModel) null, (OnboardingDeviceModel) null) {
        public OnboardingDeviceModel getIndoorModel() {
            return OnboardingDeviceModel.WM9000;
        }

        public OnboardingDeviceModel getOutdoorModel() {
            return OnboardingDeviceModel.WM9000_OUTDOOR;
        }

        public boolean isIndoorOutdoorSuit() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    W3600(r28, "W3600", "W3600", 8400, (String) null, r25, "W3600/W4500/W6000", "W3600/W4500/W6000") {
        public int getSort() {
            return OnboardingDeviceModel.W3000.getSort() + 1;
        }
    },
    W6000(r3, "W6000", "W6000", 8900, r7, (int) null, (OnboardingDeviceModel) null),
    W4500(r3, "W4500", "W4500", 8800, r7, (int) null, (OnboardingDeviceModel) null) {
        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    W3000(r3, "W3000", "W3000", 8430, (String) null, r25, "W3000", "W3000") {
        public int getSort() {
            return OnboardingDeviceModel.W2400.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    X21(r19, "X21", "X21", 8490, r25, (int) null, (OnboardingDeviceModel) null) {
        public int getSort() {
            return OnboardingDeviceModel.X20.getSort();
        }
    },
    W2400(r85, "W2400", "W2400", 3700, (String) null, r33, "W2400", "W2400") {
        public int getSort() {
            return 1;
        }
    },
    HC4(r28, "HC4", "HC4", f0.L, (String) null, r33, "HC4", "HC4") {
        public int getSort() {
            return OnboardingDeviceModel.HX20.getSort() + 1;
        }
    },
    HX20(r28, "HX20", "HX20", 8200, (String) null, r25, "HX20", "HX20") {
        public int getSort() {
            return OnboardingDeviceModel.HB6300_POE.getSort() + 1;
        }
    },
    HB6300(r28, "HB6300", "HB6300", 8940, (String) null, r0, "HB6300", "HB6300") {
        public int getSort() {
            return 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    HB6300_OUTDOOR(r28, "HB6300-Outdoor", "HB6300-Outdoor", 8930, (String) null, r0, "HB6300-Outdoor", "HB6300-Outdoor") {
        public int getSort() {
            return OnboardingDeviceModel.HB6300.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    HB6300_POE(r28, "HB6300-POE", "HB6300-PoE", 8920, (String) null, r0, "HB6300-PoE", "HB6300-PoE") {
        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_ROUTER;
        }

        public int getSort() {
            return OnboardingDeviceModel.HB6300_OUTDOOR.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_ROUTER, EnumOperationMode.MODE_AP});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isPoE() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    E4R(r0, "E4R", "E4R", 3800, (String) null, r33, "E3/E4", "E4") {
        public int getSort() {
            return 1;
        }
    },
    E4(r4, "E4", "E4", 3795, r8, (int) null, (OnboardingDeviceModel) null),
    E3(r4, "E3", "E3", 3790, r8, (int) null, (OnboardingDeviceModel) null),
    E4S(r4, "E4S", "E4S", 3300, r8, (int) null, (OnboardingDeviceModel) null) {
        public boolean isSupportGatewayDevice() {
            return false;
        }
    },
    AC1200(OnboardingDeviceSeries.AC, "AC1200", "AC1200", 3600, (String) null, r33, "AC1200", "AC1200") {
        public int getSort() {
            return 1;
        }
    },
    BE65(r3, "BE65", "BE65", 9610, (String) null, "BE63/BE65/BE65 Pro/BE68", "BE63/BE65/BE65 Pro/BE68") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be65;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be65;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be65_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be65;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_four;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be65 : R.mipmap.plug_in_your_devices_be65;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be65_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be65_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_combo_port_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_combo_port_modem_unplugged;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_combo_port_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE65_OUTDOOR.getSort() + 1;
        }
    },
    BE65_PRO(r3, "BE65Pro", "BE65 Pro", 9615, r7, (int) null, (OnboardingDeviceModel) null) {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE65_OUTDOOR(r28, "BE65-Outdoor", "BE65-Outdoor", 9681, (String) null, r0, "BE65-Outdoor", "BE65-Outdoor") {
        public int[] getOutdoorMountPoleGuide() {
            return new int[]{R.mipmap.ill_special_outdoor_mounting_waterproof_spot_1, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_2, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_3, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_4, R.mipmap.ill_special_outdoor_mounting_pole_spot_1, R.mipmap.ill_special_outdoor_mounting_pole_spot_2};
        }

        public int[] getOutdoorMountPoleGuideTips() {
            return new int[]{R.string.outdoor_mounting_pole_be65_tip1, R.string.outdoor_mounting_pole_be65_tip2};
        }

        public int[] getOutdoorMountWallGuide() {
            return new int[]{R.mipmap.ill_special_outdoor_mounting_waterproof_spot_1, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_2, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_3, R.mipmap.ill_special_outdoor_mounting_waterproof_spot_4, R.mipmap.ill_special_outdoor_mounting_wall_spot_1, R.mipmap.ill_special_outdoor_mounting_wall_spot_2, R.mipmap.ill_special_outdoor_mounting_wall_spot_3};
        }

        public int getSort() {
            return OnboardingDeviceModel.BE48_5G.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE68(r3, "BE68", "BE68", 9617, r7, (int) null, (OnboardingDeviceModel) null) {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be68 : R.mipmap.plug_in_your_devices_be68;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE67(r28, "BE67", "BE67", 9616, (String) null, r0, (OnboardingDeviceModel) null, (OnboardingDeviceModel) null) {
        public int getSort() {
            return OnboardingDeviceModel.BE68.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return true;
        }
    },
    BE85(r3, "BE85", "BE85", 9630, (String) null, r0, "BE75/BE77/BE85", "BE75/BE77/BE85") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be85;
        }

        public int getComboPortImageResource() {
            return R.mipmap.introduce_port_be95;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be85;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be85_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be85;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_four_vertical_combo;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be95_ethernet : R.mipmap.plug_in_your_devices_be95_ethernet;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be85_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be85_wrong;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE65_POE.getSort() + 1;
        }

        public boolean isSupportCombo() {
            return true;
        }
    },
    BE75(r28, "BE75", "BE75", 9620, r32, (int) null, (OnboardingDeviceModel) null) {
        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE77(r28, "BE77", "BE77", 9625, r32, (int) null, (OnboardingDeviceModel) null) {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be77;
        }

        public int getComboPortImageResource() {
            return R.mipmap.introduce_port_be77;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be77;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_three_vertical_combo;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be77_ethernet : R.mipmap.plug_in_your_devices_be77_ethernet;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isSupportCombo() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE95(r28, "BE95", "BE95", 9680, (String) null, r33, "BE95", "BE95") {
        public int getComboPortImageResource() {
            return R.mipmap.introduce_port_be95;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_four_vertical_combo;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be95_ethernet : R.mipmap.plug_in_your_devices_be95_ethernet;
        }

        public int getPriorityCategoryImageResource() {
            return R.drawable.svg_deco_be95_introduce;
        }

        public String getPriorityCategoryText() {
            return "BE95/BE85/BE79/BE77/BE75/BE16000/BE68/BE67/BE65 Pro/BE65/BE65-PoE/BE65-Outdoor/BE63/BE5000/BE9300/BE11000/WB10800/WB14400/WB7200";
        }

        public int getSort() {
            return OnboardingDeviceModel.BE85.getSort() + 1;
        }

        public boolean isSupportCombo() {
            return true;
        }
    },
    BE63(r3, "BE63", "BE63", 9608, r0, (int) null, (OnboardingDeviceModel) null) {
        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE11000(r3, "BE11000", "BE11000", 9606, (String) null, r0, "BE11000", "BE11000") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be11000;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be11000;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be11000;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE9300.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE16000(r28, "BE16000", "BE16000", 9605, (String) null, r33, "BE16000", "BE16000") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_four;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be16000 : R.mipmap.plug_in_your_devices_be16000;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE11000.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE65_5G(r28, "BE65-5G", "BE65-5G", 9995, (String) null, "BE65-5G", "BE65-5G") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be65_5g;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be65_5g;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be65_5g_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be65_5g;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_vertical_three;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_be65_5g : z10 ? R.mipmap.ready_connect_be65_5g : R.mipmap.plug_in_your_devices_be65_5g;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be85_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_m4 : enumOperationMode == EnumOperationMode.MODE_MOBILE_5G ? R.drawable.svg_working_mode_lte_x20_4g : R.drawable.svg_working_mode_router_m4;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be85_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_combo_port_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_combo_port_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_be65_5g_introduce;
        }

        public String getPriorityCategoryText() {
            return "BE65-5G/BE48-5G/X80-5G/X73-DSL/X58-4G/X53-DSL/X50-5G/X3000-5G/X50-4G/X50-DSL/X20-4G/X20-DSL/X10-5G/X10-4G/X1500-4G/X1500-5G";
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_combo_port_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE65.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE48_5G(r28, "BE48-5G", "BE48-5G", 9994, (String) null, r25, "BE48-5G", "BE48-5G") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be48_5g;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be48_5g;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be48_5g_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be48_5g;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) ? R.mipmap.ready_connect_sim_card_be48_5g : z10 ? R.mipmap.ready_connect_be48_5g : R.mipmap.plug_in_your_devices_be48_5g;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be48_5g_well;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be48_5g_wrong;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_MOBILE_5G;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE28.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_MOBILE_5G, EnumOperationMode.MODE_ROUTER});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE65_POE(r19, "BE65-POE", "BE65-PoE", 9609, (String) null, r0, "BE65-PoE", "BE65-PoE") {
        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be65_poe;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be65_poe;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be65_poe_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be65_poe;
        }

        public int getDevicePoESwitchAssistGuideImageSource(boolean z10) {
            return z10 ? R.mipmap.ready_connect_poe_switch_guide_be65_poe : R.mipmap.ready_connect_poe_switch_guide_be65_poe_no_modem;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be65_poe : R.mipmap.plug_in_your_devices_be65_poe;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be65_poe_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_be25 : R.drawable.svg_working_mode_router_be25;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be65_poe_wrong;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_be65_poe_introduce;
        }

        public EnumOperationMode getRecommendOperationMode() {
            return EnumOperationMode.MODE_ROUTER;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE65_5G.getSort() + 1;
        }

        public List<EnumOperationMode> getSupportedOperationMode() {
            return Arrays.asList(new EnumOperationMode[]{EnumOperationMode.MODE_ROUTER, EnumOperationMode.MODE_AP});
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isPoE() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE25(r3, "BE25", "BE25", 9683, (String) null, r8, "BE25", "BE25") {
        public int getCategoryDeviceRes() {
            return R.mipmap.ic_be25_category_image;
        }

        public int getCategoryImageResource() {
            return R.mipmap.ic_category_deco_be25;
        }

        public int getCreateNetworkFailedRes() {
            return R.drawable.svg_create_network_failed_be25;
        }

        public int getDeviceLargeImageResource() {
            return R.mipmap.ic_device_deco_be25;
        }

        public int getDeviceLedColorSolidBlueResource() {
            return R.drawable.svg_deco_led_blue_bottom_be25;
        }

        public int getDeviceLedDotResource() {
            return R.mipmap.device_led_be25_dot;
        }

        public int getDeviceLedOffResource() {
            return R.mipmap.device_led_be25;
        }

        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_port_left_and_right;
        }

        public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
            return z10 ? R.mipmap.ready_connect_be25 : R.mipmap.plug_in_your_devices_be25;
        }

        public int getDeviceWellSmallImageResource() {
            return R.mipmap.ic_deco_be25_well;
        }

        public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
            return enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_be25 : R.drawable.svg_working_mode_router_be25;
        }

        public int getDeviceWrongSmallImageResource() {
            return R.mipmap.ic_deco_be25_wrong;
        }

        public int getEthernetOutletUnpluggedRes() {
            return R.drawable.svg_be25_ethernet_outlet_unplugged;
        }

        public int getModemUnpluggedRes() {
            return R.drawable.svg_be25_modem_unplugged;
        }

        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_be25_introduce;
        }

        public int getRouterUnpluggedRes() {
            return R.drawable.svg_be25_router_unplugged;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE23.getSort() + 1;
        }

        public boolean isFlatShapedDevice() {
            return true;
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE25_OUTDOOR(r28, "BE25-Outdoor", "BE25-Outdoor", 9682, (String) null, r0, "BE25-Outdoor", "BE25-Outdoor") {
        public int getSort() {
            return OnboardingDeviceModel.BE25.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isOutdoor() {
            return true;
        }

        public boolean isSupportPoESwitch() {
            return true;
        }
    },
    BE22(r28, "BE22", "BE22", 9687, r0, "BE22", "BE22") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_special_port_be22;
        }

        public int getSort() {
            return 1;
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    },
    BE23(r28, "BE23", "BE23", 9686, (String) null, r33, "BE23", "BE23") {
        public int getSort() {
            return OnboardingDeviceModel.BE22.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE28(r28, "BE28", "BE28", 9185, (String) null, r33, "BE28", "BE28") {
        public int getPriorityCategoryImageResource() {
            return R.mipmap.deco_be25_introduce;
        }

        public String getPriorityCategoryText() {
            return "BE28/BE25/BE25-outdoor/BE23/BE22/BE3600 Pro/BE3600";
        }

        public int getSort() {
            return OnboardingDeviceModel.BE25_OUTDOOR.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE3600(r28, "BE3600", "BE3600", 9684, (String) null, r25, "BE3600", "BE3600") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_special_port_be22;
        }

        public int getSort() {
            return OnboardingDeviceModel.BE95.getSort() + 1;
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE3600_PRO(r28, "BE3600Pro", "BE3600 Pro", 9685, (String) null, r33, "BE3600 Pro", "BE3600 Pro") {
        public int getSort() {
            return OnboardingDeviceModel.BE3600.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE5000(r28, "BE5000", "BE5000", 9608, (String) null, r33, "BE5000", "BE5000") {
        public int getSort() {
            return OnboardingDeviceModel.BE3600_PRO.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    BE9300(r3, "BE9300", "BE9300", 9607, (String) null, r8, "BE9300", "BE9300") {
        public int getSort() {
            return OnboardingDeviceModel.BE5000.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    WB10800(r3, "WB10800", "WB10800", 9603, (String) null, r0, "WB10800", "WB10800") {
        public int getDeviceMultiPortImageResource() {
            return R.drawable.svg_special_port_be22;
        }

        public int getSort() {
            return OnboardingDeviceModel.WM9000.getSort() + 1;
        }

        public boolean isHorizontalPorts() {
            return true;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    WB14400(r3, "WB14400", "WB14400", 9602, (String) null, r8, "WB14400", "WB14400") {
        public int getSort() {
            return OnboardingDeviceModel.WB10800.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }
    },
    WB7200(r3, "WB7200", "WB7200", 9601, (String) null, r8, "WB7200", "WB7200") {
        public int getSort() {
            return OnboardingDeviceModel.WB14400.getSort() + 1;
        }

        public boolean isOnboardingOcrPreferred() {
            return true;
        }

        public boolean isWifiOnboardingPreferred() {
            return false;
        }
    };
    
    public static final String DEVICE_COLOR_BLACK = "black";
    public static final String DEVICE_COLOR_WHITE = "white";
    private static final String M5_IND = "M5INDHW";
    private static final String MODEL_PRIORITY_NOT_MAIN = "M4/HC4/E4/W2400/AC1200/S4";
    private static final String MODEL_PRIORITY_PLC = "Deco PX50/P9/P7";
    private final String apModelDisplay;
    private final OnboardingDeviceModel delegate;
    private final String model;
    private final String modelDisplay;
    private final int priority;
    private final String reModelDisplay;
    private final OnboardingDeviceModel resourceDelegate;
    private final OnboardingDeviceSeries series;
    private final int sort;

    private OnboardingDeviceModel(OnboardingDeviceSeries onboardingDeviceSeries, String str, String str2, int i10, OnboardingDeviceModel onboardingDeviceModel, OnboardingDeviceModel onboardingDeviceModel2, String str3, String str4) {
        this.sort = -1;
        this.series = onboardingDeviceSeries;
        this.model = str;
        this.modelDisplay = str2;
        this.priority = i10;
        this.delegate = onboardingDeviceModel;
        this.resourceDelegate = onboardingDeviceModel2;
        this.apModelDisplay = str3;
        this.reModelDisplay = str4;
    }

    private OnboardingDeviceModel(OnboardingDeviceSeries onboardingDeviceSeries, String str, String str2, int i10, OnboardingDeviceModel onboardingDeviceModel, String str3, String str4) {
        this(r12, r13, onboardingDeviceSeries, str, str2, i10, onboardingDeviceModel, (OnboardingDeviceModel) null, str3, str4);
    }

    public static OnboardingDeviceModel fromCloudModelOrDefault(String str) {
        if (xd.b.i(str)) {
            return M5;
        }
        String trim = str.replace("Deco".toLowerCase(), "").trim();
        int indexOf = trim.indexOf(40);
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        for (OnboardingDeviceModel onboardingDeviceModel : values()) {
            if (trim.equals(onboardingDeviceModel.getModel())) {
                return onboardingDeviceModel;
            }
        }
        return getDefaultModel(trim);
    }

    public static OnboardingDeviceModel fromModel(String str) {
        if (xd.b.i(str)) {
            return null;
        }
        for (OnboardingDeviceModel onboardingDeviceModel : values()) {
            if (str.equals(onboardingDeviceModel.getModel())) {
                return onboardingDeviceModel;
            }
        }
        if ("M5INDHW".equals(str)) {
            return M5;
        }
        return null;
    }

    public static OnboardingDeviceModel fromModelForOcr(String str) {
        if (xd.b.i(str)) {
            return null;
        }
        for (OnboardingDeviceModel onboardingDeviceModel : values()) {
            if (!onboardingDeviceModel.getModel().equals(onboardingDeviceModel.getModelDisplay()) && str.contains(onboardingDeviceModel.getModelDisplay())) {
                return onboardingDeviceModel;
            }
            String replace = str.replace("-", "");
            if (replace.equals(onboardingDeviceModel.getModel().replace("-", "")) || replace.equals(onboardingDeviceModel.getModelDisplay().replace("-", ""))) {
                return onboardingDeviceModel;
            }
        }
        return null;
    }

    public static OnboardingDeviceModel fromModelOrDefault(String str) {
        OnboardingDeviceModel fromModel = fromModel(str);
        return fromModel == null ? getDefaultModel(str) : fromModel;
    }

    public static List<String> getApDeviceCategoryList() {
        ArrayList<OnboardingDeviceModel> arrayList = new ArrayList<>();
        for (OnboardingDeviceModel onboardingDeviceModel : values()) {
            if (onboardingDeviceModel.getPriorityCategoryText() != null && onboardingDeviceModel.isApOnboardingEnable()) {
                arrayList.add(onboardingDeviceModel);
            }
        }
        Collections.sort(arrayList, new h());
        ArrayList arrayList2 = new ArrayList();
        for (OnboardingDeviceModel model2 : arrayList) {
            arrayList2.add(model2.getModel());
        }
        return arrayList2;
    }

    public static Pair<List<String>, Map<String, String>> getApOnboardingCategoryList(OnboardingDeviceSeries onboardingDeviceSeries, String str) {
        Comparator comparator;
        OnboardingDeviceModel onboardingDeviceModel;
        ArrayList<OnboardingDeviceModel> arrayList = new ArrayList<>();
        HashMap hashMap = new HashMap();
        for (OnboardingDeviceModel onboardingDeviceModel2 : values()) {
            if (onboardingDeviceModel2.series == onboardingDeviceSeries && onboardingDeviceModel2.isApOnboardingEnable()) {
                if (onboardingDeviceModel2.getApModelDisplay() == null || ((onboardingDeviceModel = onboardingDeviceModel2.delegate) != null && onboardingDeviceModel.series == onboardingDeviceSeries)) {
                    hashMap.put(onboardingDeviceModel2.getModelDisplay(), onboardingDeviceModel2.getModel());
                } else {
                    arrayList.add(onboardingDeviceModel2);
                }
            }
        }
        if (RegionCode.US.getRegionCode().equals(str)) {
            new e
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004d: CONSTRUCTOR  (r7v7 ? I:com.tplink.tpm5.component.quicksetup.bean.e) =  call: com.tplink.tpm5.component.quicksetup.bean.e.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.getApOnboardingCategoryList(com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries, java.lang.String):android.util.Pair<java.util.List<java.lang.String>, java.util.Map<java.lang.String, java.lang.String>>, dex: classes6.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v7 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel[] r2 = values()
                int r3 = r2.length
                r4 = 0
            L_0x0010:
                if (r4 >= r3) goto L_0x003f
                r5 = r2[r4]
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries r6 = r5.series
                if (r6 != r7) goto L_0x003c
                boolean r6 = r5.isApOnboardingEnable()
                if (r6 != 0) goto L_0x001f
                goto L_0x003c
            L_0x001f:
                java.lang.String r6 = r5.getApModelDisplay()
                if (r6 == 0) goto L_0x0031
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r6 = r5.delegate
                if (r6 == 0) goto L_0x002d
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries r6 = r6.series
                if (r6 == r7) goto L_0x0031
            L_0x002d:
                r0.add(r5)
                goto L_0x003c
            L_0x0031:
                java.lang.String r6 = r5.getModelDisplay()
                java.lang.String r5 = r5.getModel()
                r1.put(r6, r5)
            L_0x003c:
                int r4 = r4 + 1
                goto L_0x0010
            L_0x003f:
                com.tplink.tpm5.component.account.login.bean.RegionCode r7 = com.tplink.tpm5.component.account.login.bean.RegionCode.US
                java.lang.String r7 = r7.getRegionCode()
                boolean r7 = r7.equals(r8)
                if (r7 == 0) goto L_0x0051
                com.tplink.tpm5.component.quicksetup.bean.e r7 = new com.tplink.tpm5.component.quicksetup.bean.e
                r7.<init>()
                goto L_0x0056
            L_0x0051:
                com.tplink.tpm5.component.quicksetup.bean.f r7 = new com.tplink.tpm5.component.quicksetup.bean.f
                r7.<init>()
            L_0x0056:
                java.util.Collections.sort(r0, r7)
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r8 = r0.iterator()
            L_0x0062:
                boolean r0 = r8.hasNext()
                if (r0 == 0) goto L_0x0076
                java.lang.Object r0 = r8.next()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = (com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel) r0
                java.lang.String r0 = r0.getModel()
                r7.add(r0)
                goto L_0x0062
            L_0x0076:
                android.util.Pair r8 = new android.util.Pair
                r8.<init>(r7, r1)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.getApOnboardingCategoryList(com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries, java.lang.String):android.util.Pair");
        }

        private static OnboardingDeviceModel getDefaultModel(String str) {
            return xd.b.i(str) ? M5 : str.contains("-4G") ? X20_4G : str.contains("-5G") ? X50_5G : str.contains("-DSL") ? X73_DSL : str.contains("-POE") ? X50_POE : str.contains("-Outdoor") ? X50_OUTDOOR : X60;
        }

        public static String getDeviceModelForNoRecommend() {
            return MODEL_PRIORITY_NOT_MAIN;
        }

        public static String getDeviceModelForPowerLine() {
            return MODEL_PRIORITY_PLC;
        }

        public static String getDeviceModelFullText(String str) {
            OnboardingDeviceModel fromModel = fromModel(str);
            return fromModel != null ? fromModel.getFullModelDisplay() : str == null ? "" : str;
        }

        public static int getDeviceModelPriority(String str) {
            OnboardingDeviceModel fromModel = fromModel(str);
            if (fromModel != null) {
                return fromModel.getPriority();
            }
            return 0;
        }

        public static String getDeviceModelText(String str) {
            OnboardingDeviceModel fromModel = fromModel(str);
            return fromModel != null ? fromModel.getModelDisplay() : str == null ? "" : str;
        }

        public static String getDisplayDeviceModel(String str) {
            OnboardingDeviceModel fromModel = fromModel(str);
            if (fromModel != null) {
                return fromModel.getFullModelDisplay();
            }
            if (str == null) {
                return "";
            }
            return c.f87493e + str;
        }

        public static String getFeedbackDeviceModel(List<String> list, boolean z10) {
            if (z10) {
                OnboardingDeviceModel onboardingDeviceModel = M9PLUS;
                if (list.contains(onboardingDeviceModel.getModel())) {
                    return onboardingDeviceModel.getModel();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = M5PLUS;
                if (list.contains(onboardingDeviceModel2.getModel())) {
                    return onboardingDeviceModel2.getModel();
                }
                OnboardingDeviceModel onboardingDeviceModel3 = M5;
                if (list.contains(onboardingDeviceModel3.getModel())) {
                    return onboardingDeviceModel3.getModel();
                }
                OnboardingDeviceModel onboardingDeviceModel4 = M1300;
                if (list.contains(onboardingDeviceModel4.getModel())) {
                    return onboardingDeviceModel4.getModel();
                }
            }
            OnboardingDeviceModel onboardingDeviceModel5 = null;
            for (OnboardingDeviceModel onboardingDeviceModel6 : values()) {
                if ((onboardingDeviceModel5 == null || onboardingDeviceModel6.getPriority() > onboardingDeviceModel5.getPriority()) && list.contains(onboardingDeviceModel6.getModel())) {
                    onboardingDeviceModel5 = onboardingDeviceModel6;
                }
            }
            if (onboardingDeviceModel5 == null) {
                if (list.contains("M5INDHW")) {
                    onboardingDeviceModel5 = M5;
                } else {
                    onboardingDeviceModel5 = z10 ? M9PLUS : M5;
                }
            }
            return onboardingDeviceModel5.getModel();
        }

        public static List<String> getReDeviceCategoryList() {
            ArrayList<OnboardingDeviceModel> arrayList = new ArrayList<>();
            for (OnboardingDeviceModel onboardingDeviceModel : values()) {
                if (onboardingDeviceModel.getPriorityCategoryText() != null && onboardingDeviceModel.isReOnboardingEnable()) {
                    arrayList.add(onboardingDeviceModel);
                }
            }
            Collections.sort(arrayList, new g());
            ArrayList arrayList2 = new ArrayList();
            for (OnboardingDeviceModel model2 : arrayList) {
                arrayList2.add(model2.getModel());
            }
            return arrayList2;
        }

        public static List<String> getReOnboardingCategoryList(OnboardingDeviceSeries onboardingDeviceSeries, String str) {
            Comparator comparator;
            OnboardingDeviceModel onboardingDeviceModel;
            ArrayList<OnboardingDeviceModel> arrayList = new ArrayList<>();
            for (OnboardingDeviceModel onboardingDeviceModel2 : values()) {
                if (onboardingDeviceModel2.series == onboardingDeviceSeries && onboardingDeviceModel2.getReModelDisplay() != null && onboardingDeviceModel2.isReOnboardingEnable() && ((onboardingDeviceModel = onboardingDeviceModel2.delegate) == null || onboardingDeviceModel.series != onboardingDeviceSeries)) {
                    arrayList.add(onboardingDeviceModel2);
                }
            }
            if (RegionCode.US.getRegionCode().equals(str)) {
                new i
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003c: CONSTRUCTOR  (r6v7 ? I:com.tplink.tpm5.component.quicksetup.bean.i) =  call: com.tplink.tpm5.component.quicksetup.bean.i.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.getReOnboardingCategoryList(com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries, java.lang.String):java.util.List<java.lang.String>, dex: classes6.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.util.ArrayList.forEach(ArrayList.java:1259)
                    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v7 ?
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                    	... 34 more
                    */
                /*
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel[] r1 = values()
                    int r2 = r1.length
                    r3 = 0
                L_0x000b:
                    if (r3 >= r2) goto L_0x002e
                    r4 = r1[r3]
                    com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries r5 = r4.series
                    if (r5 != r6) goto L_0x002b
                    java.lang.String r5 = r4.getReModelDisplay()
                    if (r5 == 0) goto L_0x002b
                    boolean r5 = r4.isReOnboardingEnable()
                    if (r5 != 0) goto L_0x0020
                    goto L_0x002b
                L_0x0020:
                    com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r5 = r4.delegate
                    if (r5 == 0) goto L_0x0028
                    com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries r5 = r5.series
                    if (r5 == r6) goto L_0x002b
                L_0x0028:
                    r0.add(r4)
                L_0x002b:
                    int r3 = r3 + 1
                    goto L_0x000b
                L_0x002e:
                    com.tplink.tpm5.component.account.login.bean.RegionCode r6 = com.tplink.tpm5.component.account.login.bean.RegionCode.US
                    java.lang.String r6 = r6.getRegionCode()
                    boolean r6 = r6.equals(r7)
                    if (r6 == 0) goto L_0x0040
                    com.tplink.tpm5.component.quicksetup.bean.i r6 = new com.tplink.tpm5.component.quicksetup.bean.i
                    r6.<init>()
                    goto L_0x0045
                L_0x0040:
                    com.tplink.tpm5.component.quicksetup.bean.j r6 = new com.tplink.tpm5.component.quicksetup.bean.j
                    r6.<init>()
                L_0x0045:
                    java.util.Collections.sort(r0, r6)
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>()
                    java.util.Iterator r7 = r0.iterator()
                L_0x0051:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto L_0x0065
                    java.lang.Object r0 = r7.next()
                    com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = (com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel) r0
                    java.lang.String r0 = r0.getModel()
                    r6.add(r0)
                    goto L_0x0051
                L_0x0065:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.getReOnboardingCategoryList(com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries, java.lang.String):java.util.List");
            }

            /* access modifiers changed from: private */
            public static boolean isBelongToAustraliaOrNewZealand() {
                String country = Locale.getDefault().getCountry();
                return RegionCode.AU.getRegionCode().equals(country) || RegionCode.NZ.getRegionCode().equals(country);
            }

            public final String getApModelDisplay() {
                String str = this.apModelDisplay;
                if (str != null) {
                    return str;
                }
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getApModelDisplay();
                }
                return null;
            }

            public int getCategoryDeviceRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getCategoryDeviceRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getCategoryDeviceRes() : R.mipmap.ic_common_category_image;
            }

            public int getCategoryImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getCategoryImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getCategoryImageResource();
                }
                return -1;
            }

            public int getCategoryImageResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getCategoryImageResource(str);
                }
                return getCategoryImageResource();
            }

            public String getCloudModelPrefix() {
                return "Deco".toLowerCase() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.model;
            }

            public int getComboPortImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getComboPortImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getComboPortImageResource();
                }
                return -1;
            }

            public long getCreateNetworkDelayTime() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getCreateNetworkDelayTime();
                }
                return 27000;
            }

            public int getCreateNetworkFailedRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getCreateNetworkFailedRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getCreateNetworkFailedRes() : R.drawable.svg_create_network_failed;
            }

            public int getDeviceLargeImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceLargeImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceLargeImageResource();
                }
                return -1;
            }

            public int getDeviceLargeImageResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getDeviceLargeImageResource(str);
                }
                return getDeviceLargeImageResource();
            }

            public int getDeviceLedColorSolidBlueResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceLedColorSolidBlueResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceLedColorSolidBlueResource();
                }
                return 0;
            }

            public int getDeviceLedColorSolidBlueResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getDeviceLedColorSolidBlueResource(str);
                }
                return getDeviceLedColorSolidBlueResource();
            }

            public int getDeviceLedDotResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceLedDotResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceLedDotResource();
                }
                return -1;
            }

            public int getDeviceLedOffResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceLedOffResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceLedOffResource();
                }
                return -1;
            }

            public int getDeviceLedOffResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getDeviceLedOffResource(str);
                }
                return getDeviceLedOffResource();
            }

            public int getDeviceMultiPortImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceMultiPortImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getDeviceMultiPortImageResource() : R.drawable.svg_port_vertical_three;
            }

            public int getDeviceMultiPortTextResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceMultiPortTextResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getDeviceMultiPortTextResource() : R.string.iptv_port_select_title;
            }

            public int getDevicePoESwitchAssistGuideImageSource(boolean z10) {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDevicePoESwitchAssistGuideImageSource(z10);
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDevicePoESwitchAssistGuideImageSource(z10);
                }
                return -1;
            }

            public int getDeviceWanAssistImageResource(EnumOperationMode enumOperationMode, boolean z10) {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceWanAssistImageResource(enumOperationMode, z10);
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceWanAssistImageResource(enumOperationMode, z10);
                }
                return -1;
            }

            public int getDeviceWellSmallImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceWellSmallImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceWellSmallImageResource();
                }
                return -1;
            }

            public int getDeviceWellSmallImageResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getDeviceWellSmallImageResource(str);
                }
                return getDeviceWellSmallImageResource();
            }

            public int getDeviceWorkingModeImageResource(EnumOperationMode enumOperationMode) {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceWorkingModeImageResource(enumOperationMode);
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getDeviceWorkingModeImageResource(enumOperationMode) : enumOperationMode == EnumOperationMode.MODE_MOBILE_BRIDGE ? R.drawable.svg_working_mode_bridge_x50_5g : enumOperationMode == EnumOperationMode.MODE_MOBILE_5G ? R.drawable.svg_working_mode_mobile_5g_x80 : enumOperationMode == EnumOperationMode.MODE_LTE ? R.drawable.svg_working_mode_lte_x20_4g : enumOperationMode == EnumOperationMode.MODE_DSL_MODEM ? R.drawable.svg_working_mode_dsl_x20 : enumOperationMode == EnumOperationMode.MODE_AP ? R.drawable.svg_working_mode_ap_default : R.drawable.svg_working_mode_router_default;
            }

            public int getDeviceWrongSmallImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getDeviceWrongSmallImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getDeviceWrongSmallImageResource();
                }
                return -1;
            }

            public int getDeviceWrongSmallImageResource(String str) {
                OnboardingDeviceModel onboardingDeviceModel;
                if (str != null) {
                    OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                    if (onboardingDeviceModel2 == null || !onboardingDeviceModel2.isDeviceMultiColor()) {
                        OnboardingDeviceModel onboardingDeviceModel3 = this.resourceDelegate;
                        if (onboardingDeviceModel3 != null && onboardingDeviceModel3.isDeviceMultiColor()) {
                            onboardingDeviceModel = this.resourceDelegate;
                        }
                    } else {
                        onboardingDeviceModel = this.delegate;
                    }
                    return onboardingDeviceModel.getDeviceWrongSmallImageResource(str);
                }
                return getDeviceWrongSmallImageResource();
            }

            public int getEthernetOutletUnpluggedRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getEthernetOutletUnpluggedRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getEthernetOutletUnpluggedRes() : R.drawable.svg_lan_ethernet_outlet_unplugged;
            }

            public String getFullModelDisplay() {
                if (this.modelDisplay == null) {
                    return null;
                }
                return c.f87493e + this.modelDisplay;
            }

            public OnboardingDeviceModel getIndoorModel() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel : this.resourceDelegate;
            }

            public int getMeshGroupImageRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getMeshGroupImageRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getMeshGroupImageRes();
                }
                return -1;
            }

            public final String getModel() {
                return this.model;
            }

            public final String getModelDisplay() {
                return this.modelDisplay;
            }

            public int getModemUnpluggedRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getModemUnpluggedRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getModemUnpluggedRes() : R.drawable.svg_lan_modem_unplugged;
            }

            public OnboardingDeviceModel getOutdoorModel() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel : this.resourceDelegate;
            }

            public int[] getOutdoorMountPoleGuide() {
                OnboardingDeviceModel onboardingDeviceModel = this.resourceDelegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.getOutdoorMountPoleGuide() : new int[]{R.mipmap.ill_outdoor_mounting_waterproof_spot_1, R.mipmap.ill_outdoor_mounting_waterproof_spot_2, R.mipmap.ill_outdoor_mounting_waterproof_spot_3, R.mipmap.ill_outdoor_mounting_waterproof_spot_4, R.mipmap.ill_outdoor_mounting_pole_spot_1, R.mipmap.ill_outdoor_mounting_pole_spot_2};
            }

            public int[] getOutdoorMountPoleGuideTips() {
                OnboardingDeviceModel onboardingDeviceModel = this.resourceDelegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.getOutdoorMountPoleGuideTips() : new int[]{R.string.outdoor_mounting_pole_tip1, R.string.outdoor_mounting_pole_tip2};
            }

            public int[] getOutdoorMountWallGuide() {
                OnboardingDeviceModel onboardingDeviceModel = this.resourceDelegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.getOutdoorMountWallGuide() : new int[]{R.mipmap.ill_outdoor_mounting_waterproof_spot_1, R.mipmap.ill_outdoor_mounting_waterproof_spot_2, R.mipmap.ill_outdoor_mounting_waterproof_spot_3, R.mipmap.ill_outdoor_mounting_waterproof_spot_4, R.mipmap.ill_outdoor_mounting_wall_spot_1, R.mipmap.ill_outdoor_mounting_wall_spot_2, R.mipmap.ill_outdoor_mounting_wall_spot_3};
            }

            public final int getPriority() {
                return this.priority;
            }

            public int getPriorityCategoryImageResource() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getPriorityCategoryImageResource();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.getPriorityCategoryImageResource();
                }
                return -1;
            }

            public String getPriorityCategoryText() {
                return null;
            }

            public final String getReModelDisplay() {
                String str = this.reModelDisplay;
                if (str != null) {
                    return str;
                }
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getReModelDisplay();
                }
                return null;
            }

            public EnumOperationMode getRecommendOperationMode() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.getRecommendOperationMode() : EnumOperationMode.MODE_ROUTER;
            }

            public int getRouterUnpluggedRes() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getRouterUnpluggedRes();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                return onboardingDeviceModel2 != null ? onboardingDeviceModel2.getRouterUnpluggedRes() : R.drawable.svg_lan_router_unplugged;
            }

            public int getSort() {
                return -1;
            }

            public int getSpecialSort() {
                return getSort();
            }

            public List<EnumOperationMode> getSupportedOperationMode() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getSupportedOperationMode();
                }
                return null;
            }

            public List<String> getTopologyLimitModels() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.getTopologyLimitModels();
                }
                return null;
            }

            public boolean isApOnboardingEnable() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isApOnboardingEnable();
                }
                return true;
            }

            public boolean isCakeShapedDevice() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isCakeShapedDevice();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isCakeShapedDevice();
                }
                return false;
            }

            public boolean isCat5eAbove() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isCat5eAbove();
                }
                return false;
            }

            public boolean isCylindricalShapedDevice() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isCylindricalShapedDevice();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isCylindricalShapedDevice();
                }
                return false;
            }

            public boolean isDefaultSupportGateway() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isDefaultSupportGateway();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isDefaultSupportGateway();
                }
                return true;
            }

            /* access modifiers changed from: protected */
            public boolean isDeviceMultiColor() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isDeviceMultiColor();
                }
                return false;
            }

            public boolean isDevicePlacementShow() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isDevicePlacementShow();
                }
                return false;
            }

            public boolean isDslOnzGuide() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isDslOnzGuide();
                }
                return false;
            }

            public boolean isFlatShapedDevice() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isFlatShapedDevice();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isFlatShapedDevice();
                }
                return false;
            }

            public boolean isHardwareConfigLow() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isHardwareConfigLow();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isHardwareConfigLow();
                }
                return false;
            }

            public boolean isHorizontalPorts() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isHorizontalPorts();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isHorizontalPorts();
                }
                return false;
            }

            public boolean isIndoorOutdoorSuit() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isIndoorOutdoorSuit();
                }
                return false;
            }

            public boolean isNrLightColorPurple(String str) {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.isNrLightColorPurple(str) : DEVICE_COLOR_BLACK.equals(str);
            }

            public boolean isOnboardingOcrPreferred() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isOnboardingOcrPreferred();
                }
                return false;
            }

            public boolean isOutdoor() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isOutdoor();
                }
                return false;
            }

            public boolean isPLC() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isPLC();
                }
                return false;
            }

            public boolean isPoE() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isPoE();
                }
                return false;
            }

            public boolean isPureReOnboardingEnable(boolean z10, int i10) {
                return z10 || i10 > 2;
            }

            public boolean isQosBandwidthLimited() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isQosBandwidthLimited();
                }
                return false;
            }

            public boolean isREOnlyWifiOnBoarding() {
                return true;
            }

            public boolean isReOnboardingEnable() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isReOnboardingEnable();
                }
                return true;
            }

            public boolean isRecommendConnectWifiManually() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isOnboardingOcrPreferred();
                }
                return false;
            }

            public boolean isShowWifiLabel() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                return onboardingDeviceModel != null ? onboardingDeviceModel.isShowWifiLabel() : isWifiOnboardingPreferred();
            }

            public boolean isSupportCombo() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isSupportCombo();
                }
                return false;
            }

            public boolean isSupportGatewayDevice() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isSupportGatewayDevice();
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.resourceDelegate;
                if (onboardingDeviceModel2 != null) {
                    return onboardingDeviceModel2.isSupportGatewayDevice();
                }
                return true;
            }

            public boolean isSupportPoESwitch() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isSupportPoESwitch();
                }
                return false;
            }

            public boolean isSwitchGatewaySupport() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isSwitchGatewaySupport();
                }
                return true;
            }

            public boolean isTelephonySupport() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isTelephonySupport();
                }
                return false;
            }

            public boolean isWifi7SeriesDevice() {
                return this.series == OnboardingDeviceSeries.BE;
            }

            public boolean isWifiOnboardingPreferred() {
                OnboardingDeviceModel onboardingDeviceModel = this.delegate;
                if (onboardingDeviceModel != null) {
                    return onboardingDeviceModel.isWifiOnboardingPreferred();
                }
                return true;
            }

            /* access modifiers changed from: protected */
            public boolean similarTo(OnboardingDeviceModel onboardingDeviceModel) {
                if (onboardingDeviceModel == null) {
                    return false;
                }
                if (this == onboardingDeviceModel || this.model.equals(onboardingDeviceModel.getModel())) {
                    return true;
                }
                OnboardingDeviceModel onboardingDeviceModel2 = this.delegate;
                if (onboardingDeviceModel2 == null && onboardingDeviceModel.delegate == null) {
                    return false;
                }
                if (onboardingDeviceModel2 != null && onboardingDeviceModel2.similarTo(onboardingDeviceModel)) {
                    return true;
                }
                if ((this.delegate == null || onboardingDeviceModel.delegate == null) && onboardingDeviceModel.delegate != null) {
                    return onboardingDeviceModel.similarTo(this);
                }
                return false;
            }

            public boolean similarTo(String str) {
                return similarTo(fromModel(str));
            }
        }
