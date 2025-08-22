package com.tplink.libtpnetwork.mesh.repository.bo;

import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.pp.repository.bo.AcceptPpInfo;
import com.tplink.tpm5.component.more.routestatic.repository.bo.InterfaceType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import xd.b;

public enum EnumComponent {
    UNKNOWN("unknown", (int) null),
    ACCOUNT(a.c.Y3, Arrays.asList(new Integer[]{1, 2})),
    TLAP("tlap", Collections.singletonList(1)),
    DASHBOARD("dashboard", Collections.singletonList(1)),
    DATA_ANALYSIS("ga", Arrays.asList(new Integer[]{1, 2, 3})),
    DEVICE(c.N, Arrays.asList(new Integer[]{1, 2, 3, 4, 5})),
    GOOGLE_ASSISTANT(l.f58368o, Collections.singletonList(1)),
    FEEDBACK_LOG("feedback_log", Collections.singletonList(1)),
    FIRMWARE("firmware", Arrays.asList(new Integer[]{1, 2, 3, 4})),
    FIRMWARE_AUTO("firmware_auto", Collections.singletonList(1)),
    FIRMWARE_RE("firmware_re", Collections.singletonList(1)),
    MANAGER("manager", Arrays.asList(new Integer[]{1, 2})),
    MESSAGE_CENTER("message_center", Collections.singletonList(1)),
    NETWORK_OPTIMIZATION(a.c.f59485z4, Collections.singletonList(1)),
    SYNCHRONIZE("synchronize", Collections.singletonList(1)),
    PLC_PAIR("plc_pair", Collections.singletonList(1)),
    BLACKLIST("blacklist", Collections.singletonList(1)),
    CLIENT("client", Arrays.asList(new Integer[]{1, 2})),
    CLIENT_DEVICE("client_device", Collections.singletonList(1)),
    CLIENT_IPV6("client_ipv6", Collections.singletonList(1)),
    CLIENT_LEASE("client_lease", Collections.singletonList(1)),
    CLIENT_MESH("client_mesh", Arrays.asList(new Integer[]{1, 2})),
    CLIENT_SPEED("client_speed", Collections.singletonList(1)),
    CLIENT_LINK("client_link", Collections.singletonList(1)),
    QUICK_SETUP(c.f77932j, Arrays.asList(new Integer[]{1, 2, 3})),
    QS_SUPPORT_RE_MODEL("qs_support_re_model", Collections.singletonList(1)),
    QUICK_SETUP_ISP("qs_isp", Collections.singletonList(1)),
    BANDWIDTH("bandwidth", Arrays.asList(new Integer[]{1, 2})),
    HOMECARE("homecare", Arrays.asList(new Integer[]{0, 1})),
    MONTHLY_REPORT("monthly_report", Collections.singletonList(1)),
    MONTHLY_REPORT_MGR("monthly_report_mgr", Collections.singletonList(1)),
    PARENTAL_CONTROL("parental_control", Arrays.asList(new Integer[]{1, 2, 3, 4, 5, 6})),
    QOS("qos", Arrays.asList(new Integer[]{1, 2})),
    DPI_QOS("dpi_qos", Collections.singletonList(1)),
    SECURITY("security", Arrays.asList(new Integer[]{1, 2, 3, 4})),
    SPEED_TEST("speed_test", Arrays.asList(new Integer[]{1, 2, 3})),
    HOMECARE_AVIRA("homecare_avira", Arrays.asList(new Integer[]{1, 2, 3, 4, 5})),
    HOMECARE_AVIRA_ISP("homecare_avira_isp", Collections.singletonList(1)),
    AVIRA_ANTIVIRUS("avira_antivirus", Arrays.asList(new Integer[]{1, 2})),
    AVIRA_BANDWIDTH("avira_bandwidth", Collections.singletonList(1)),
    AVIRA_SCAN("avira_scan", Arrays.asList(new Integer[]{1, 2})),
    AVIRA_CLIENT_SCAN("avira_client_scan", Collections.singletonList(2)),
    AVIRA_FAMILY_CARE("avira_family_care", Collections.singletonList(1)),
    AVIRA_FAMILY_CARE_PRO("avira_family_care_pro", Collections.singletonList(1)),
    SAFE_SEARCH("safe_search", Collections.singletonList(1)),
    YOUTUBE_RESTRICTED("youtube_restricted", Collections.singletonList(1)),
    APP_BLOCK("app_block", Collections.singletonList(1)),
    DPI_BLOCK("dpi_block", Collections.singletonList(1)),
    AVIRA_REPORT(a.c.f59467w4, Collections.singletonList(1)),
    WIRELESS("wireless", Arrays.asList(new Integer[]{1, 2, 3})),
    WIRELESS_11BE("wireless_11be", Collections.singletonList(1)),
    WIRELESS_BAND("wireless_band", Collections.singletonList(1)),
    WIRELESS_BANDWIDTH_ENHANCE("wireless_bandwidth_enhance", Collections.singletonList(1)),
    WIRELESS_ISOLATION("wireless_isolation", Collections.singletonList(1)),
    WIRELESS_NO_OWE("wireless_no_owe", Collections.singletonList(1)),
    WIRELESS_VLAN("wireless_vlan", Collections.singletonList(1)),
    WIRELESS_WPA3("wireless_wpa3", Collections.singletonList(1)),
    WIRELESS_ENCRYPTION("wireless_encryption", Collections.singletonList(1)),
    WIRELESS_GUEST_NETWORK_LIMIT("wireless_guest_network_limit", Collections.singletonList(1)),
    WPS("wps", Arrays.asList(new Integer[]{1, 2})),
    IOT_AUTOMATION("automation", Collections.singletonList(1)),
    IOT_BLE("iot_bluetooth", Collections.singletonList(1)),
    IOT_CLIENT("iot_client", Collections.singletonList(1)),
    IOT_CLIENT_MESH("iot_client_mesh", Collections.singletonList(1)),
    IOT_CLIENT_LINK("iot_client_link", Collections.singletonList(1)),
    IOT_NEST("nest", Collections.singletonList(1)),
    IOT_PHILIPS_HUE("philips_hue", Collections.singletonList(1)),
    IOT_SPACE("space", Collections.singletonList(1)),
    IOT_SHORTCUT("one_click", Collections.singletonList(1)),
    IOT_TPRA("tpra", Arrays.asList(new Integer[]{1, 2})),
    IOT_TAPO("tapo", Arrays.asList(new Integer[]{1, 2, 3})),
    IOT_ZIGBEE("zigbee", Collections.singletonList(1)),
    WAN("wan", Arrays.asList(new Integer[]{1, 2})),
    INTERNET_MULTI_WAN("internet_multi_wan", Collections.singletonList(1)),
    DS_LITE("dslite", Arrays.asList(new Integer[]{1, 2, 3})),
    FIREWALL_IPV6("firewall_ipv6", Collections.singletonList(1)),
    L2TP("l2tp", Collections.singletonList(1)),
    PPTP("pptp", Collections.singletonList(1)),
    V6_PLUS("v6_plus", Arrays.asList(new Integer[]{1, 2})),
    PPPOE_SERVICE("pppoe_service", Collections.singletonList(1)),
    IPV6_6RD(DialType.IPV6_6RD, Collections.singletonList(1)),
    DHCP("dhcp", Collections.singletonList(1)),
    SMART_DHCP("smart_dhcp", Collections.singletonList(1)),
    IPTV("iptv", Arrays.asList(new Integer[]{1, 2})),
    IPTV_PORT("iptv_port", Collections.singletonList(1)),
    FAP_IPTV_PORT("fap_iptv_port", Collections.singletonList(1)),
    IPTV_WAN("iptv_wan", Collections.singletonList(1)),
    IPTV_MULTI_WAN("iptv_multi_wan", Collections.singletonList(1)),
    LAN_IP("lan_ip", Collections.singletonList(1)),
    MAC_CLONE("mac_clone", Collections.singletonList(1)),
    MAC_CLONE_CLIENT("mac_clone_client", Collections.singletonList(1)),
    VLAN(a.c.f59403m0, Arrays.asList(new Integer[]{1, 2, 3, 4})),
    DDNS(a.c.f59427q0, Arrays.asList(new Integer[]{2, 3})),
    IP_RESERVATION("ip_reservation", Arrays.asList(new Integer[]{2, 3})),
    PORT_FORWARDING("port_forwarding", Arrays.asList(new Integer[]{2, 3, 4})),
    SIP_ALG("sip_alg", Collections.singletonList(1)),
    UPNP("upnp", Collections.singletonList(1)),
    BEAMFORMING(a.c.K0, Collections.singletonList(1)),
    OFDMA("ofdma", Collections.singletonList(1)),
    LED("led", Arrays.asList(new Integer[]{1, 2, 3, 4})),
    OPERATION_MODE("operation_mode", Arrays.asList(new Integer[]{1, 2})),
    R_11R("11r", Collections.singletonList(1)),
    SMART_ANTENNA("smart_antenna", Collections.singletonList(1)),
    DSL_QUICK_SETUP("dsl_quick_setup", Collections.singletonList(1)),
    DSL_MAC_CLONE("dsl_mac_clone", Collections.singletonList(1)),
    DSL_VLAN("dsl_vlan", Collections.singletonList(1)),
    DSL_WAN("dsl_wan", Collections.singletonList(1)),
    DSL_SETTING("dsl_setting", Collections.singletonList(1)),
    TELEPHONY(a.c.T, Collections.singletonList(1)),
    TELEPHONY_MULTI_WAN("multi_wan_voip", Collections.singletonList(1)),
    USB_SHARING("usb_storage", Collections.singletonList(1)),
    RE_USB_CONTROL("re_usb_control", Collections.singletonList(1)),
    USB_SERVICE("usb_service", Collections.singletonList(1)),
    TIME_MACHINE("time_machine", Collections.singletonList(1)),
    DECT("dect", Collections.singletonList(1)),
    DSL_LTE_BACKUP("dsl_lte_backup", Collections.singletonList(1)),
    DSL_STATUS("dsl_status", Collections.singletonList(1)),
    SIP_INFO("sip_info", Collections.singletonList(1)),
    MOBILE_CPE("mobile_cpe", Collections.singletonList(1)),
    NETWORK_SEARCH("network_search", Collections.singletonList(1)),
    BAND_SEARCH("band_search", Collections.singletonList(1)),
    CELLULAR_DATA("cellular_data", Collections.singletonList(1)),
    PIN("pin", Collections.singletonList(1)),
    EXT_ANTENNA("ext_antenna", Collections.singletonList(1)),
    SMS("sms", Arrays.asList(new Integer[]{1, 2})),
    OFFLINE_DETECTION("offline_detection", Collections.singletonList(1)),
    SYSTEM_TIME("system_time", Collections.singletonList(1)),
    REBOOT_SCHEDULE("reboot_schedule", Collections.singletonList(1)),
    ALEXA_VOICE_SERVICE(a.c.f59371g4, Collections.singletonList(1)),
    ALEXA_ACCOUNT_LINK("alexa_account_link", Collections.singletonList(1)),
    AMAZON_FFS("amazon_ffs", Collections.singletonList(1)),
    BANDWIDTH_SWITCH("bandwidth_switch", Arrays.asList(new Integer[]{1, 2})),
    DEDICATED_BACKHAUL("dedicated_backhaul", Collections.singletonList(1)),
    WIRELESS_BAND_6G("wireless_band_6g", Collections.singletonList(1)),
    WIRELESS_MLO("wireless_mlo", Collections.singletonList(1)),
    WIRELESS_6G_SYNC_MLO("wireless_6g_sync_mlo", Collections.singletonList(1)),
    WIRELESS_BAND_5G2("wireless_band_5g2", Collections.singletonList(1)),
    WIRELESS_BAND_6G2("wireless_band_6g2", Collections.singletonList(1)),
    CAPTIVE_PORTAL("captive_portal", Collections.singletonList(1)),
    VPN_SERVER("vpn_server", Collections.singletonList(1)),
    VPN_SERVER_OPEN("vpn_server_open", Collections.singletonList(1)),
    VPN_SERVER_PPTP("vpn_server_pptp", Collections.singletonList(1)),
    VPN_SERVER_L2TP("vpn_server_l2tp", Collections.singletonList(1)),
    VPN_SERVER_WIRE_GUARD("vpn_server_wire_guard", Collections.singletonList(1)),
    VPN_CLIENT(InterfaceType.VPN_CLIENT, Collections.singletonList(1)),
    VPN_CLIENT_OPEN("vpn_client_open", Collections.singletonList(1)),
    VPN_CLIENT_PPTP("vpn_client_pptp", Collections.singletonList(1)),
    VPN_CLIENT_L2TP("vpn_client_l2tp", Collections.singletonList(1)),
    VPN_CLIENT_WIRE_GUARD("vpn_client_wire_guard", Collections.singletonList(1)),
    VPN_CLIENT_NORD_VPN("vpn_client_nordvpn", Collections.singletonList(1)),
    VPN_CLIENT_SURF_SHARK("vpn_client_surfshark", Collections.singletonList(1)),
    RADIO_FREQUENCY("radio_frequency", Collections.singletonList(1)),
    LOCATION_OPTIMIZE("location_optimize", Collections.singletonList(1)),
    TPG_SECURITY("tpg_security", Collections.singletonList(1)),
    HYBRID_MESH_GW("hybrid_mesh_gw", Collections.singletonList(1)),
    HYBRID_MESH_RE("hybrid_mesh_re", Collections.singletonList(1)),
    HY_OFFLINE_DETECTION("hy_offline_detection", Collections.singletonList(1)),
    HY_MOBILE_CPE("hy_mobile_cpe", Collections.singletonList(1)),
    HY_CELLULAR_DATA("hy_cellular_data", Collections.singletonList(1)),
    HY_SMS("hy_sms", Arrays.asList(new Integer[]{1, 2})),
    HY_PIN("hy_pin", Collections.singletonList(1)),
    HY_NETWORK_SEARCH("hy_network_search", Collections.singletonList(1)),
    HY_BAND_SEARCH("hy_band_search", Collections.singletonList(1)),
    HY_RADIO_FREQUENCY("hy_radio_frequency", Collections.singletonList(1)),
    HY_EXT_ANTENNA("hy_ext_antenna", Collections.singletonList(1)),
    HY_CELL_LOCK("hy_cell_lock", Collections.singletonList(1)),
    QUICK_SETUP_AP_MODE("quick_setup_ap_mode", Collections.singletonList(1)),
    WIRELESS_IOT("wireless_iot", Collections.singletonList(1)),
    CLIENT_ISOLATION("client_isolation", Collections.singletonList(1)),
    POE_MOUNTING("poe_mounting", Collections.singletonList(1)),
    FIXED_WAN_PORT("fixed_wan_port", Collections.singletonList(1)),
    COMBO_PORT("combo_port", Collections.singletonList(1)),
    DIFFERENT_NICKNAME("different_nickname", Collections.singletonList(1)),
    OUTDOOR_MOUNTING("outdoor_mounting", Collections.singletonList(1)),
    CHANNEL_LIMITS("channel_limits", Collections.singletonList(1)),
    ROUTE_STATIC("route_static", Collections.singletonList(1)),
    WIFI_SCHEDULE("wifi_schedule", Collections.singletonList(1)),
    ECO_MODE("eco_mode", Collections.singletonList(1)),
    SPEED_NEGOTIATION("speed_negotiation", Collections.singletonList(1)),
    CAMERA_SECURITY("camera_security", Collections.singletonList(1)),
    LOCATION_CUSTOM("location_custom", Collections.singletonList(1)),
    DECO_TSS("deco_tss", Arrays.asList(new Integer[]{1, 2})),
    IOT_TSS("iot_tss", Arrays.asList(new Integer[]{1, 2})),
    WIFI_ACCESS_CONTROL("wifi_access_control", Collections.singletonList(1)),
    MATTER("matter", Collections.singletonList(1)),
    PREAMBLE_PUNCTURING("preamble_puncturing", Collections.singletonList(1)),
    ANTIVIRUS_WHITE_LIST("antivirus_white_list", Collections.singletonList(1)),
    SPEED_LIMIT("speed_limit", Collections.singletonList(1)),
    CLIENT_INTERFACE("client_interface", Collections.singletonList(1)),
    IOT_CLIENT_INTERFACE("iot_client_interface", Collections.singletonList(1)),
    KLAP("klap", Arrays.asList(new Integer[]{1, 2})),
    IOT_LIGHT_STRIP("iot_light_strip", Collections.singletonList(1)),
    BRIDGE_PORT("bridge_port", Arrays.asList(new Integer[]{1, 2})),
    CLIENT_FING("client_fing", Collections.singletonList(1)),
    F_SECURE(AcceptPpInfo.PrivacyPolicy.FSECURE, Collections.singletonList(1)),
    PP_STATE("pp_state", Arrays.asList(new Integer[]{1, 2})),
    SECURITY_PRO("security_pro", Collections.singletonList(1)),
    ECO_MODE_ADVANCED("eco_mode_advanced", Arrays.asList(new Integer[]{1, 2})),
    CELL_LOCK("cell_lock", Collections.singletonList(1)),
    DOH_DOT("doh_dot", Collections.singletonList(1)),
    DEVICE_RESOURCE("device_resource", Collections.singletonList(1)),
    BACKHAUL_OPTIMIZATION("backhaul_optimization", Collections.singletonList(1)),
    INTERNET_BACKUP("internet_backup", Collections.singletonList(1)),
    EASY_MESH_CONTROLLER("easy_mesh_controller", Collections.singletonList(1)),
    EASY_MESH_QUICK_SETUP("easy_mesh_quick_setup", Collections.singletonList(1)),
    FRONTHAUL_BACKHAUL_LINKAGE("fronthaul_backhaul_linkage", Collections.singletonList(1)),
    QUICK_SETUP_IPV6("quick_setup_ipv6", Collections.singletonList(1)),
    ANTIVIRUS_ALLOWED_WEBSITES("antivirus_allowed_website", Collections.singletonList(1)),
    DMZ("dmz", Collections.singletonList(1)),
    DEVICE_ETH_PORT("device_eth_port", Collections.singletonList(1)),
    WAN_ISP("wan_isp", Collections.singletonList(1)),
    CELLULAR_WAN_INTERNET("cellular_wan_internet", Collections.singletonList(1)),
    AFC(a.c.I0, Collections.singletonList(1)),
    WIRELESS_6G_SYNC_AFC("wireless_6g_sync_afc", Collections.singletonList(1)),
    SYNC_CONFIG("sync_config", Collections.singletonList(1)),
    WIFI_STATUS("check_wifi_status", Collections.singletonList(1)),
    HOMECARE_PARENTAL_CONTROL("homecare_parental_control", Collections.singletonList(1)),
    HOMECARE_PARENTAL_CONTROL_PRO("homecare_parental_control_pro", Collections.singletonList(1)),
    REPLACE_FAP("replace_fap", Collections.singletonList(1)),
    TRAFFIC_USAGE("traffic_usage", Collections.singletonList(1)),
    CONFIG_BACKUP("config_backup", Collections.singletonList(1));
    
    private final List<Integer> appSupportVersions;
    private final String name;

    private EnumComponent(String str, List<Integer> list) {
        this.name = str;
        this.appSupportVersions = list;
    }

    public static EnumComponent nameOf(String str) {
        for (EnumComponent enumComponent : values()) {
            if (b.a(enumComponent.getName(), str)) {
                return enumComponent;
            }
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public boolean isTargetComponentSupport(List<Integer> list) {
        List<Integer> list2;
        if (list == null || list.isEmpty() || (list2 = this.appSupportVersions) == null || list2.isEmpty()) {
            return false;
        }
        for (Integer intValue : list) {
            if (!this.appSupportVersions.contains(Integer.valueOf(intValue.intValue()))) {
                return false;
            }
        }
        return true;
    }

    public boolean isTargetComponentVersionAPPSupport(int i10) {
        List<Integer> list = this.appSupportVersions;
        return list != null && list.contains(Integer.valueOf(i10));
    }

    public boolean isTargetComponentVersionUponAPPSupport(int i10) {
        List<Integer> list = this.appSupportVersions;
        if (list != null && !list.isEmpty()) {
            for (Integer intValue : this.appSupportVersions) {
                if (intValue.intValue() >= i10) {
                    return true;
                }
            }
        }
        return false;
    }
}
