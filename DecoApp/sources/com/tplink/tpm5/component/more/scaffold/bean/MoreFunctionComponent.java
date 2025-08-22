package com.tplink.tpm5.component.more.scaffold.bean;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.nat.dmz.bean.analysis.DmzAnalysis;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.about.view.DiscoverActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.alert.view.ConnectionAlertsActivity;
import com.tplink.tpm5.component.more.antenas.view.ExternalAntennasActivity;
import com.tplink.tpm5.component.more.avs.view.AvsActivity;
import com.tplink.tpm5.component.more.backhaul.view.BackhaulOptimizationActivity;
import com.tplink.tpm5.component.more.backhaul.view.DedicatedBackhaulActivity;
import com.tplink.tpm5.component.more.bandwidthenhance.view.BandwidthEnhanceSettingActivity;
import com.tplink.tpm5.component.more.beamforming.view.BeamformingActivity;
import com.tplink.tpm5.component.more.bridgeport.view.BridgePortActivity;
import com.tplink.tpm5.component.more.clientisolation.view.ClientIsolationActivity;
import com.tplink.tpm5.component.more.comboport.view.ComboPortActivity;
import com.tplink.tpm5.component.more.configbackup.view.ConfigBackupActivity;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity;
import com.tplink.tpm5.component.more.ddns.view.DDNSActivity;
import com.tplink.tpm5.component.more.doh.view.DohActivity;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingActivity;
import com.tplink.tpm5.component.more.dslstatus.view.DslStatusActivity;
import com.tplink.tpm5.component.more.dslwan.view.DSLWanActivity;
import com.tplink.tpm5.component.more.easymesh.view.EasyMeshActivity;
import com.tplink.tpm5.component.more.firewall.view.FirewallSettingActivity;
import com.tplink.tpm5.component.more.firewall_ipv6.view.FirewallRulesActivity;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.more.fixedwanport.view.AutoWanPortActivity;
import com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupActivity;
import com.tplink.tpm5.component.more.internetbackup.view.InternetBackupModeActivity;
import com.tplink.tpm5.component.more.ipreservation.view.AddressReservationActivity;
import com.tplink.tpm5.component.more.iptv.view.IPTVSettingActivity;
import com.tplink.tpm5.component.more.lab.LaboratoryFeatureActivity;
import com.tplink.tpm5.component.more.lan.view.LanIPSettingActivity;
import com.tplink.tpm5.component.more.led.view.LedSettingActivity;
import com.tplink.tpm5.component.more.location.view.LocationOptimizeActivity;
import com.tplink.tpm5.component.more.macclone.view.MacCloneSettingActivity;
import com.tplink.tpm5.component.more.managers.view.ManagersActivity;
import com.tplink.tpm5.component.more.mounting.view.MountingGuideActivity;
import com.tplink.tpm5.component.more.ofdma.view.OfdmaActivity;
import com.tplink.tpm5.component.more.optimization.avira.view.NetworkOptimizationArivaActivity;
import com.tplink.tpm5.component.more.optimization.tm.view.NetworkOptimizationTMActivity;
import com.tplink.tpm5.component.more.pair.view.PairActivity;
import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.pin.view.PinManagementActivity;
import com.tplink.tpm5.component.more.portforwarding.view.PortForwardingActivity;
import com.tplink.tpm5.component.more.pp.view.FingAuthorizationActivity;
import com.tplink.tpm5.component.more.preamblepuncturing.view.PreamblePuncturingActivity;
import com.tplink.tpm5.component.more.rebootschedule.view.RebootDeviceSelectActivity;
import com.tplink.tpm5.component.more.rebootschedule.view.RebootScheduleSettingActivity;
import com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity;
import com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportSettingActivity;
import com.tplink.tpm5.component.more.roaming.view.FastRoamingActivity;
import com.tplink.tpm5.component.more.routestatic.view.RouteStaticActivity;
import com.tplink.tpm5.component.more.scaffold.view.AdvancedNatForwardingActivity;
import com.tplink.tpm5.component.more.scaffold.view.AdvancedSettingV2Activity;
import com.tplink.tpm5.component.more.scaffold.view.SystemScaffoldActivity;
import com.tplink.tpm5.component.more.sip.view.SipAlgSettingActivity;
import com.tplink.tpm5.component.more.smartantenna.view.SmartAntennaActivity;
import com.tplink.tpm5.component.more.smartdhcp.view.SmartDHCPSettingActivity;
import com.tplink.tpm5.component.more.sms.view.SmsActivity;
import com.tplink.tpm5.component.more.speednegotiation.view.SpeedNegotiationActivity;
import com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity;
import com.tplink.tpm5.component.more.systemtime.view.SystemTimeSettingActivity;
import com.tplink.tpm5.component.more.upnp.view.UPnPSettingActivity;
import com.tplink.tpm5.component.more.usb.view.TimeMachineActivity;
import com.tplink.tpm5.component.more.usb.view.UsbSharingActivity;
import com.tplink.tpm5.component.more.vlan.view.VlanSettingActivity;
import com.tplink.tpm5.component.more.voip.callblocking.view.CallBlockingActivity;
import com.tplink.tpm5.component.more.voip.callforwarding.view.CallForwardingActivity;
import com.tplink.tpm5.component.more.voip.calllog.view.CallLogActivity;
import com.tplink.tpm5.component.more.voip.dnd.view.DoNotDisturbActivity;
import com.tplink.tpm5.component.more.voip.emergency.view.EmergencyActivity;
import com.tplink.tpm5.component.more.voip.telephonebook.view.TelephoneBookActivity;
import com.tplink.tpm5.component.more.voip.telephonenumber.view.TelephoneNumberActivity;
import com.tplink.tpm5.component.more.voip.telephonydevice.view.TelephonyDeviceActivity;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceMailActivity;
import com.tplink.tpm5.component.more.vpn.view.VPNFunctionActivity;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.server.VPNServerActivity;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionActivity;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionSettingActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessAmazonFFSSettingActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessHomeActivity;
import com.tplink.tpm5.component.more.wireless.view.WirelessIoTSettingHomeActivity;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.more.workingmode.view.BackupActivity;
import com.tplink.tpm5.component.more.workingmode.view.DslBackupActivity;
import com.tplink.tpm5.component.more.workingmode.view.WorkingModeActivity;
import com.tplink.tpm5.component.more.wps.view.WPSListActivity;
import com.tplink.tpm5.component.network.client.view.ClientAccessControlActivity;
import com.tplink.tpm5.component.network.client.view.ClientBlockListActivity;
import com.tplink.tpm5.component.network.qos.view.QoSSettingActivity;
import com.tplink.tpm5.component.network.qos.view.QosAviraActivity;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.Locale;
import org.jsoup.nodes.g;

public enum MoreFunctionComponent {
    WIFI("WIFI", R.drawable.svg_more_wifi_settings, R.string.wireless_settings, "wifi", WirelessHomeActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.u9();
        }
    },
    WIFI_SSID("WIFI_SSID", -1, (String) R.string.wireless_network_name, (int) null, (int) null, (String) r8),
    BAND_2_4_AND_5_NETWORK("BAND_2_4_AND_5_NETWORK", -1, R.string.wireless_band_2_4_band_5_network, (int) null, (int) null, r8) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.l9();
        }
    },
    BAND_6_NETWORK("BAND_6_NETWORK", -1, R.string.wireless_band_6_network, (int) null, (int) null, r8) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.l9();
        }
    },
    GUEST_NETWORK("GUEST_NETWORK", R.drawable.svg_more_guest_network, R.string.wireless_guest_network, "guest", WirelessGuestHomeActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.u9() && cVar.U3();
        }
    },
    IOT_NETWORK("IOT_NETWORK", R.drawable.svg_more_iot_network, R.string.wireless_iot_network, "iot", WirelessIoTSettingHomeActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.q9();
        }
    },
    WPS("WPS", R.drawable.svg_more_wps, R.string.m6_setting_setting_wps, "wps", WPSListActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.W8();
        }
    },
    INTERNET_CONNECTION_ROUTER("INTERNET_CONNECTION_ROUTER", R.drawable.svg_more_internet_connection, R.string.quicksetup_ip_setting, a.c.f59334a5, InternetConnectionActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar.b9() && (!cVar.W4() || !cVar.Y4());
        }
    },
    IPV4("IPV4", -1, R.string.advanced_ipv4, (int) null, (int) null, r30) {
        public Bundle getBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(InternetConnectionActivity.X, 1);
            return bundle;
        }

        public boolean isSearchSupport(c cVar) {
            return MoreFunctionComponent.super.isSearchSupport(cVar) && !cVar.W4();
        }
    },
    INTERNET_CONNECTION_IGNORE_PING("INTERNET_CONNECTION_IGNORE_PING", -1, (String) R.string.advanced_ping, (int) null, (int) null, (String) r22),
    INTERNET_CONNECTION_ROUTER_CONNECT_TYPE("INTERNET_CONNECTION_ROUTER_CONNECT_TYPE", -1, (String) R.string.advanced_internet_connection_type, (int) null, (int) InternetConnectionSettingActivity.class, (String) r22),
    INTERNET_CONNECTION_IP_ADDRESS("INTERNET_CONNECTION_IP_ADDRESS", -1, (String) R.string.advanced_ip, (int) null, (int) null, (String) r22),
    INTERNET_CONNECTION_SUBNET_MASK("INTERNET_CONNECTION_SUBNET_MASK", -1, (String) R.string.advanced_subnet_mask, (int) null, (int) null, (String) r22),
    INTERNET_CONNECTION_DEFAULT_GATEWAY("INTERNET_CONNECTION_DEFAULT_GATEWAY", -1, (String) R.string.advanced_default_gateway, (int) null, (int) null, (String) r22),
    INTERNET_CONNECTION_PRIMARY_DNS("INTERNET_CONNECTION_PRIMARY_DNS", -1, (String) R.string.advanced_primary_dns, (int) null, (int) null, (String) r22),
    INTERNET_CONNECTION_SECONDARY_DNS("INTERNET_CONNECTION_SECONDARY_DNS", -1, (String) R.string.advanced_alternate_dns, (int) null, (int) null, (String) r22),
    IPV6("IPV6", -1, R.string.advanced_ipv6, (int) null, (int) null, r30) {
        public Bundle getBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(InternetConnectionActivity.X, 2);
            return bundle;
        }

        public boolean isSearchSupport(c cVar) {
            return MoreFunctionComponent.super.isSearchSupport(cVar) && !cVar.Y4();
        }
    },
    INTERNET_CONNECTION_ROUTER_V6_CONNECT_TYPE("INTERNET_CONNECTION_ROUTER_V6_CONNECT_TYPE", -1, R.string.advanced_internet_connection_type_ipv6, (int) null, InternetConnectionSettingActivity.class, r30) {
        public boolean isSearchSupport(c cVar) {
            if (cVar == null) {
                return false;
            }
            s sVar = (s) t.a(cVar, s.class);
            return sVar.I() != null && sVar.I().isEnable();
        }
    },
    INTERNET_CONNECTION_ROUTER_V6_FIREWALL_RULES("INTERNET_CONNECTION_ROUTER_V6_FIREWALL_RULES", -1, R.string.advanced_ipv6_firewall_rules, (int) null, FirewallRulesActivity.class, r30) {
        public boolean isSearchSupport(c cVar) {
            if (cVar == null || !cVar.H3()) {
                return false;
            }
            s sVar = (s) t.a(cVar, s.class);
            return sVar.I() != null && sVar.I().isEnable();
        }
    },
    INTERNET_CONNECTION_CPE("INTERNET_CONNECTION_CPE", R.drawable.svg_more_internet_connection, R.string.common_internet, a.c.f59407m4, InternetSettingActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.j6();
        }
    },
    INTERNET_CONNECTION_CELLULAR("INTERNET_CONNECTION_CELLULAR", R.drawable.svg_more_internet_connection, R.string.common_internet, a.c.f59341b5, InternetConnectionActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.j6() && cVar.U1();
        }
    },
    INTERNET_CONNECTION_MOBILE_ISP("INTERNET_CONNECTION_MOBILE_ISP", -1, (String) R.string.cpe_profile_mobile_isp, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_MOBILE_DATA("INTERNET_CONNECTION_MOBILE_DATA", -1, (String) R.string.advanced_data_setting_mobile_data, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_DATA_ROAMING("INTERNET_CONNECTION_DATA_ROAMING", -1, (String) R.string.advanced_data_setting_data_roaming, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_NETWORK_MODE("INTERNET_CONNECTION_NETWORK_MODE", -1, (String) R.string.advanced_data_setting_network_mode, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_CARRIER("INTERNET_CONNECTION_CARRIER", -1, (String) R.string.cpe_profile_carrier, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_STATUS("INTERNET_CONNECTION_STATUS", -1, (String) R.string.advanced_internet_status, (int) null, (int) null, (String) r41),
    INTERNET_CONNECTION_STATUS_PHONE_NUMBER("INTERNET_CONNECTION_STATUS_PHONE_NUMBER", -1, (String) R.string.cpe_profile_local_phone_number, (int) null, (int) null, (String) r49),
    INTERNET_CONNECTION_STATUS_NETWORK_TYPE("INTERNET_CONNECTION_STATUS_NETWORK_TYPE", -1, (String) R.string.internet_network_type_title, (int) null, (int) null, (String) r49),
    INTERNET_CONNECTION_STATUS_DATA_ROAMING("INTERNET_CONNECTION_STATUS_DATA_ROAMING", -1, (String) R.string.advanced_data_setting_data_roaming, (int) null, (int) null, (String) r49),
    INTERNET_CONNECTION_STATUS_SIM_STATUS("INTERNET_CONNECTION_STATUS_SIM_STATUS", -1, (String) R.string.cpe_profile_sim_card_status, (int) null, (int) null, (String) r49),
    INTERNET_CELLULAR_WAN("INTERNET_CELLULAR_WAN", R.drawable.svg_internet_cellular_wan, R.string.cpe_cellular_wan, (int) null, InternetSettingActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.U1();
        }
    },
    BLOCKLIST("BLOCKLIST", R.drawable.svg_more_block_list, R.string.block_list_title, a.c.L, ClientBlockListActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.I1() && !cVar.d9();
        }
    },
    WHITELIST("WHITELIST", R.drawable.svg_more_wifi_access_control, R.string.wifi_access_control_title, a.c.M, ClientAccessControlActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.d9();
        }
    },
    CLIENT_ISOLATION("CLIENT_ISOLATION", R.drawable.svg_more_client_isolation, R.string.setting_client_isolation, "deviceIsolation", ClientIsolationActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.c2() && (!cVar.h1() || !cVar.v1());
        }
    },
    TELEPHONY("TELEPHONY", R.drawable.svg_more_telephony, R.string.voip_telephony, a.c.T, (int) null) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/voip";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.q8();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    TELEPHONY_NUMBER("TELEPHONY_NUMBER", -1, (String) R.string.telephone_numbers, (int) null, (int) TelephoneNumberActivity.class, (String) r58),
    TELEPHONY_BOOK("TELEPHONY_BOOK", -1, (String) R.string.voip_telephone_book, (int) null, (int) TelephoneBookActivity.class, (String) r58),
    TELEPHONY_CALL_LOG("TELEPHONY_CALL_LOG", -1, (String) R.string.voip_call_log, (int) null, (int) CallLogActivity.class, (String) r58),
    TELEPHONY_EMERGENCY_NUMBER("TELEPHONY_EMERGENCY_NUMBER", -1, (String) R.string.voip_emergency_number, (int) null, (int) EmergencyActivity.class, (String) r58),
    TELEPHONY_DEVICES("TELEPHONY_DEVICES", -1, (String) R.string.voip_telephony_devices, (int) null, (int) TelephonyDeviceActivity.class, (String) r58),
    TELEPHONY_CALL_FORWARDING("TELEPHONY_CALL_FORWARDING", -1, R.string.voip_call_forwarding, (int) null, CallForwardingActivity.class, r58) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && !cVar.U8();
        }
    },
    TELEPHONY_DO_NOT_DISTURB("TELEPHONY_DO_NOT_DISTURB", -1, (String) R.string.voip_do_not_disturb, (int) null, (int) DoNotDisturbActivity.class, (String) r58),
    TELEPHONY_CALL_BLOCKING("TELEPHONY_CALL_BLOCKING", -1, (String) R.string.call_blocking_calls, (int) null, (int) CallBlockingActivity.class, (String) r58),
    VOIP_PROFILE("VOIP_PROFILE", -1, R.string.mp_wl_voip_profile, (int) null, (int) null, r58) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/wan/voip_multiwan_profile";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.o8();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    USAGE("USAGE", R.drawable.svg_more_data_setting, R.string.advanced_data_setting_title, a.c.G, DataSettingActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.S1() && cVar.u2();
        }
    },
    USAGE_TYPE("USAGE_TYPE", -1, (String) R.string.advanced_data_setting_usage_type, (int) null, (int) null, (String) r66),
    USAGE_MONTHLY_DATA_USAGE_LIMIT("USAGE_MONTHLY_DATA_USAGE_LIMIT", -1, R.string.advanced_data_setting_data_limit_monthly, (int) null, (int) null, r66) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar)) {
                return false;
            }
            k f10 = ((b) t.a(cVar, b.class)).g().f();
            DataSettingBean dataSettingBean = f10 != null ? (DataSettingBean) f10.c() : null;
            return dataSettingBean != null && "monthly".equals(dataSettingBean.getLimitMode());
        }
    },
    USAGE_TOTAL_USED("USAGE_TOTAL_USED", -1, R.string.advanced_data_setting_data_usage_total, (int) null, (int) null, r66) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar)) {
                return false;
            }
            k f10 = ((b) t.a(cVar, b.class)).g().f();
            DataSettingBean dataSettingBean = f10 != null ? (DataSettingBean) f10.c() : null;
            return dataSettingBean != null && DataSettingBean.LimitMode.DATA_FLOW.equals(dataSettingBean.getLimitMode());
        }
    },
    USAGE_TOTAL_DATA_USAGE_LIMIT("USAGE_TOTAL_DATA_USAGE_LIMIT", -1, R.string.advanced_data_setting_data_limit_total, (int) null, (int) null, r66) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar)) {
                return false;
            }
            k f10 = ((b) t.a(cVar, b.class)).g().f();
            DataSettingBean dataSettingBean = f10 != null ? (DataSettingBean) f10.c() : null;
            return dataSettingBean != null && DataSettingBean.LimitMode.DATA_FLOW.equals(dataSettingBean.getLimitMode());
        }
    },
    USAGE_USAGE_ALERT("USAGE_USAGE_ALERT", -1, R.string.advanced_data_setting_usage_alert, (int) null, (int) null, r66) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar)) {
                return false;
            }
            k f10 = ((b) t.a(cVar, b.class)).g().f();
            DataSettingBean dataSettingBean = f10 != null ? (DataSettingBean) f10.c() : null;
            return (dataSettingBean == null || dataSettingBean.getEnable() == null || !dataSettingBean.getEnable().booleanValue()) ? false : true;
        }
    },
    NETWORK_OPTIMIZATION("NETWORK_OPTIMIZATION", R.drawable.svg_more_network_performance_optimization, R.string.setting_network_optimization, a.c.U, NetworkOptimizationTMActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.t6() && !cVar.v1() && !cVar.k1();
        }
    },
    NETWORK_PERFORMANCE_OPTIMIZATION("NETWORK_PERFORMANCE_OPTIMIZATION", R.drawable.svg_more_network_performance_optimization, R.string.setting_network_optimization, a.c.V, NetworkOptimizationArivaActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.v1();
        }
    },
    ADVANCED("ADVANCED", R.drawable.svg_more_advanced, R.string.advanced_title, "advanced", AdvancedSettingV2Activity.class),
    WORKING_MODE("WORKING_MODE", -1, R.string.working_mode_operation_mode, a.c.f59355e0, WorkingModeActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.D6();
        }
    },
    OPT_MODE_4_5_ROUTER("OPT_MODE_4_5_ROUTER", -1, R.string.working_mode_5g, (int) null, (int) null, r68) {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3.r()).getSupportedOperationMode();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSearchSupport(com.tplink.libtpnetwork.mesh.context.c r3) {
            /*
                r2 = this;
                boolean r0 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.super.isSearchSupport(r3)
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.String r3 = r3.r()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3)
                java.util.List r3 = r3.getSupportedOperationMode()
                if (r3 == 0) goto L_0x001e
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G
                boolean r3 = r3.contains(r0)
                if (r3 == 0) goto L_0x001e
                r1 = 1
            L_0x001e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.AnonymousClass29.isSearchSupport(com.tplink.libtpnetwork.mesh.context.c):boolean");
        }
    },
    OPT_MODE_3_4_ROUTER("OPT_MODE_3_4_ROUTER", -1, R.string.working_mode_lte, (int) null, (int) null, r68) {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3.r()).getSupportedOperationMode();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSearchSupport(com.tplink.libtpnetwork.mesh.context.c r3) {
            /*
                r2 = this;
                boolean r0 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.super.isSearchSupport(r3)
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.String r3 = r3.r()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3)
                java.util.List r3 = r3.getSupportedOperationMode()
                if (r3 == 0) goto L_0x001e
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE
                boolean r3 = r3.contains(r0)
                if (r3 == 0) goto L_0x001e
                r1 = 1
            L_0x001e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.AnonymousClass30.isSearchSupport(com.tplink.libtpnetwork.mesh.context.c):boolean");
        }
    },
    OPT_MODE_DSL_MODEM_ROUTER("OPT_MODE_DSL_MODEM_ROUTER", -1, R.string.working_mode_dsl, (int) null, (int) null, r68) {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3.r()).getSupportedOperationMode();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSearchSupport(com.tplink.libtpnetwork.mesh.context.c r3) {
            /*
                r2 = this;
                boolean r0 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.super.isSearchSupport(r3)
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.String r3 = r3.r()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3)
                java.util.List r3 = r3.getSupportedOperationMode()
                if (r3 == 0) goto L_0x001e
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM
                boolean r3 = r3.contains(r0)
                if (r3 == 0) goto L_0x001e
                r1 = 1
            L_0x001e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.AnonymousClass31.isSearchSupport(com.tplink.libtpnetwork.mesh.context.c):boolean");
        }
    },
    OPT_MODE_WIRELESS_ROUTER("OPT_MODE_WIRELESS_ROUTER", -1, R.string.working_mode_wifi_router, (int) null, (int) null, r68) {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3.r()).getSupportedOperationMode();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSearchSupport(com.tplink.libtpnetwork.mesh.context.c r3) {
            /*
                r2 = this;
                boolean r0 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.super.isSearchSupport(r3)
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.String r3 = r3.r()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3)
                java.util.List r3 = r3.getSupportedOperationMode()
                if (r3 == 0) goto L_0x001e
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER
                boolean r3 = r3.contains(r0)
                if (r3 == 0) goto L_0x001e
                r1 = 1
            L_0x001e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.AnonymousClass32.isSearchSupport(com.tplink.libtpnetwork.mesh.context.c):boolean");
        }
    },
    OPT_MODE_ACCESS_POINT("OPT_MODE_ACCESS_POINT", -1, R.string.working_mode_ap, (int) null, (int) null, r68) {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3.r()).getSupportedOperationMode();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isSearchSupport(com.tplink.libtpnetwork.mesh.context.c r3) {
            /*
                r2 = this;
                boolean r0 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.super.isSearchSupport(r3)
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.String r3 = r3.r()
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r3 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromModelOrDefault(r3)
                java.util.List r3 = r3.getSupportedOperationMode()
                if (r3 == 0) goto L_0x001e
                com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_AP
                boolean r3 = r3.contains(r0)
                if (r3 == 0) goto L_0x001e
                r1 = 1
            L_0x001e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.AnonymousClass33.isSearchSupport(com.tplink.libtpnetwork.mesh.context.c):boolean");
        }
    },
    DSL_QUICK_SETUP("DSL_QUICK_SETUP", -1, R.string.advanced_quick_setup, a.c.f59361f0, DSLWanActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.o3() && (cVar.O() || cVar.N());
        }
    },
    MULTI_BACKUP("MULTI_BACKUP", -1, R.string.internet_backup_title, (int) null, InternetBackupModeActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && isMultiBackupSupport(cVar);
        }
    },
    LTE_BACKUP("LTE_BACKUP", -1, R.string.working_mode_backup_lte, (int) null, BackupActivity.class, r84) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar) || !cVar.B6()) {
                return false;
            }
            return ((j) t.a(cVar, j.class)).w("lte");
        }
    },
    NR_BACKUP("NR_BACKUP", -1, R.string.working_mode_backup_5g, (int) null, BackupActivity.class, r84) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar) || !cVar.B6()) {
                return false;
            }
            return ((j) t.a(cVar, j.class)).w(BackupBean.BackupType.MOBILE_5G);
        }
    },
    HYBRID_MESH_BACKUP("HYBRID_MESH_BACKUP", -1, R.string.internet_backup_hybrid_backup_title, (int) null, HybridMeshActivity.class, r84) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.d5() && isMultiBackupSupport(cVar);
        }
    },
    HOTSPOT_BACKUP("HOTSPOT_BACKUP", -1, R.string.internet_backup_hotspot_backup_title, (int) null, InternetBackupActivity.class, r84) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.d5() && isMultiBackupSupport(cVar);
        }
    },
    INTERNET_BACKUP("INTERNET_BACKUP", -1, R.string.internet_backup_title, a.c.f59367g0, InternetBackupActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.d5() && !isMultiBackupSupport(cVar);
        }
    },
    COMBO_PORT("COMBO_PORT", -1, R.string.common_combo_port, a.c.f59379i0, ComboPortActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.p2();
        }
    },
    WAN_PORT("WAN_PORT", -1, R.string.advanced_fixed_wan_port, a.c.f59385j0, AutoWanPortActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.M3();
        }
    },
    ROUTE_STATIC("ROUTE_STATIC", -1, R.string.route_static_title, a.c.f59391k0, RouteStaticActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.o7();
        }
    },
    DSL_SETTING("DSL_SETTING", -1, R.string.advanced_dsl_setting_title, a.c.f59373h0, DSLSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.A2();
        }
    },
    IPTV_VLAN("IPTV_VLAN", -1, R.string.advanced_iptv_vlan_title, a.c.f59397l0, VlanSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.I8() && cVar.J8(3);
        }
    },
    IPTV_MULTIWAN("IPTV_MULTIWAN", -1, R.string.advanced_iptv_title, "iptv", (int) null, r76) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/wan/iptv";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.Q4();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    VLAN("VLAN", -1, R.string.quicksetup_vlan_setting_vlan, a.c.f59403m0, VlanSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.I8() && !cVar.J8(3);
        }
    },
    IPTV("IPTV", -1, R.string.advanced_iptv_title, "iptv", IPTVSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.T4();
        }
    },
    MAC_CLONE("MAC_CLONE", -1, R.string.advanced_mac_clone_title, a.c.f59415o0, MacCloneSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.a6() && !cVar.e5();
        }
    },
    SPEED_NEGOTIATION("SPEED_NEGOTIATION", -1, R.string.advanced_speed_negotiation, a.c.f59421p0, SpeedNegotiationActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.T7();
        }
    },
    FIREWALL("FIREWALL", -1, R.string.advanced_firewall_title, a.c.N0, FirewallSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.J3();
        }
    },
    DDNS("DDNS", -1, R.string.ddns_title, a.c.f59427q0, DDNSActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.w2();
        }
    },
    DMZ(DmzAnalysis.CATEGORY_DMZ, -1, R.string.common_dmz, "dmz", (int) null, r76) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/lan/nat/dmz";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.y2();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    DOH_DOT("DOH_DOT", -1, R.string.advanced_doh_dot_title, a.c.f59439s0, DohActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.e3();
        }
    },
    HYBRID_MESH("HYBRID_MESH", -1, R.string.internet_backup_hybrid_backup_title, a.c.f59457v0, HybridMeshActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.M4() && !isMultiBackupSupport(cVar);
        }
    },
    BACKUP_NR("BACKUP_NR", -1, R.string.working_mode_backup_5g, "backup", BackupActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar) || !cVar.B6() || isMultiBackupSupport(cVar)) {
                return false;
            }
            k f10 = ((j) t.a(cVar, j.class)).u().f();
            WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
            if (workingModeBean == null) {
                return false;
            }
            for (BackupBean next : workingModeBean.getBackupList()) {
                if (workingModeBean.getMode() == next.getMode() && BackupBean.BackupType.MOBILE_5G.equals(next.getType())) {
                    return true;
                }
            }
            return false;
        }
    },
    BACKUP_LTE("BACKUP_LTE", -1, R.string.working_mode_backup_lte, "backup", BackupActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar) || !cVar.B6() || isMultiBackupSupport(cVar)) {
                return false;
            }
            k f10 = ((j) t.a(cVar, j.class)).u().f();
            WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
            if (workingModeBean == null) {
                return false;
            }
            for (BackupBean next : workingModeBean.getBackupList()) {
                if (workingModeBean.getMode() == next.getMode() && "lte".equals(next.getType())) {
                    return true;
                }
            }
            return false;
        }
    },
    BACKUP_DSL_LTE("BACKUP_DSL_LTE", -1, R.string.working_mode_backup_lte, "backup", DslBackupActivity.class, r76) {
        private boolean a(BackupBean backupBean) {
            if (backupBean.getBackupComponentList() == null) {
                return false;
            }
            for (NegotiationComponentBean componentId : backupBean.getBackupComponentList()) {
                if (componentId.getComponentId().equals(EnumComponent.DSL_LTE_BACKUP)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isSearchSupport(c cVar) {
            if (MoreFunctionComponent.super.isSearchSupport(cVar) && cVar.B6()) {
                k f10 = ((j) t.a(cVar, j.class)).u().f();
                WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
                if (workingModeBean == null) {
                    return false;
                }
                for (BackupBean next : workingModeBean.getBackupList()) {
                    if (workingModeBean.getMode() == next.getMode() && BackupBean.BackupType.DSL_LTE.equals(next.getType()) && a(next)) {
                        return true;
                    }
                }
            }
            return false;
        }
    },
    AMAZON_FFS("AMAZON_FFS", -1, R.string.wireless_setting_ffs_title, a.c.f59445t0, WirelessAmazonFFSSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.b1();
        }
    },
    BRIDGE_PORT("BRIDGE_PORT", -1, R.string.bridge_port_title, a.c.f59469x0, BridgePortActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && (cVar.M1() || (cVar.J1() && EnumOperationMode.MODE_MOBILE_BRIDGE.equals(cVar.F0())));
        }
    },
    LAN_IP("LAN_IP", -1, R.string.advanced_lan_ip_title, a.c.f59463w0, LanIPSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.T5();
        }
    },
    DHCP("DHCP", -1, R.string.advanced_dhcp_server_title, a.c.f59475y0, (int) null, r76) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/lan/ip/dhcp";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.b3();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    DHCP_SERVER_DEFAULT_GATEWAY("DHCP_SERVER_DEFAULT_GATEWAY", -1, (String) R.string.advanced_default_gateway, (int) null, (int) null, (String) r87),
    DHCP_SERVER_PRIMARY_DNS("DHCP_SERVER_PRIMARY_DNS", -1, (String) R.string.advanced_primary_dns, (int) null, (int) null, (String) r87),
    DHCP_SERVER_SECONDARY_DNS("DHCP_SERVER_SECONDARY_DNS", -1, (String) R.string.advanced_alternate_dns, (int) null, (int) null, (String) r87),
    BACKHAUL_OPTIMIZATION("BACKHAUL_OPTIMIZATION", -1, R.string.wireless_network_mode_title, a.c.f59431q4, BackhaulOptimizationActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.x1();
        }
    },
    SMART_DHCP("SMART_DHCP", -1, R.string.advanced_smart_dhcp_title, a.c.f59481z0, SmartDHCPSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.N7();
        }
    },
    ADDRESS_RESERVATION("ADDRESS_RESERVATION", -1, R.string.address_reservation_title, a.c.C0, AddressReservationActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.P4();
        }
    },
    DEDICATED_BACKHAUL("DEDICATED_BACKHAUL", -1, R.string.advanced_dedicated_backhaul_title, a.c.D0, DedicatedBackhaulActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.K2();
        }
    },
    BANDWIDTH_ENHANCE("BANDWIDTH_ENHANCE", -1, R.string.advanced_bandwidth_enhance_title, a.c.E0, BandwidthEnhanceSettingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.A1();
        }
    },
    PREAMBLE_PUNCTURING("PREAMBLE_PUNCTURING", -1, R.string.preamble_puncturing_title, a.c.Z0, PreamblePuncturingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.b7();
        }
    },
    VPN_FUNCTION("VPN_FUNCTION", R.drawable.svg_more_vpn, R.string.fing_client_type_vpn, a.c.A0, VPNFunctionActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && (cVar.T8() || cVar.O8());
        }
    },
    VPN_SERVER("VPN_SERVER", -1, R.string.advanced_vpn_server, a.c.A0, VPNServerActivity.class, r87) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.T8();
        }
    },
    VPN_CLIENT("VPN_CLIENT", -1, R.string.vpn_client, a.c.B0, VPNClientActivity.class, r87) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.O8();
        }
    },
    USB_SHARING("USB_SHARING", -1, R.string.usb_sharing, a.c.F0, UsbSharingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && (cVar.E8() || (cVar.C8() && cVar.j7()));
        }
    },
    TIME_MACHINE("time_machine", -1, R.string.usb_time_machine, a.c.G0, TimeMachineActivity.class, r68) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.C8() && cVar.j7();
        }
    },
    DSL_STATUS("DSL_STATUS", -1, R.string.advanced_dsl_status, (int) null, DslStatusActivity.class, r68) {
        public boolean isSearchSupport(c cVar) {
            return MoreFunctionComponent.super.isSearchSupport(cVar) && cVar.p3();
        }
    },
    PIN_MANAGEMENT("PIN_MANAGEMENT", -1, R.string.advanced_pin_management_title, a.c.H0, PinManagementActivity.class, r68) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.Q6();
        }
    },
    PIN_CARD_STATUS("PIN_CARD_STATUS", -1, (String) R.string.cpe_profile_sim_card_status, (int) null, (int) null, (String) r76),
    PIN_CODE("PIN_CODE", -1, R.string.pin_management_code, (int) null, (int) null, r76) {
        public boolean isSearchSupport(c cVar) {
            if (!MoreFunctionComponent.super.isSearchSupport(cVar)) {
                return false;
            }
            PinSettingsBean v10 = ((com.tplink.tpm5.component.more.pin.repository.j) t.a(cVar, com.tplink.tpm5.component.more.pin.repository.j.class)).v();
            String simStatus = v10 == null ? null : v10.getSimStatus();
            return SimStatus.READY.equals(simStatus) || SimStatus.PIN_VERIFIED.equals(simStatus);
        }
    },
    EASY_MESH("EASY_MESH", -1, R.string.advanced_easy_mesh, a.c.f59330a1, EasyMeshActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.x3();
        }
    },
    AFC("AFC", -1, R.string.mp_ad_afc_title, a.c.I0, (int) null, r76) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/more/afc";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.U0() && ExtensionsKt.M(cVar.f44350a);
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    FAST_ROAMING("FAST_ROAMING", -1, R.string.advanced_11r_title, a.c.J0, FastRoamingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.O0();
        }
    },
    BEAMFORMING("BEAMFORMING", -1, R.string.advanced_beamforming_title, a.c.K0, BeamformingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.G1();
        }
    },
    OFDMA("OFDMA", -1, R.string.ofdma_mu_mimo, "ofdma", OfdmaActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.y6();
        }
    },
    SMART_ANTENNA("SMART_ANTENNA", -1, R.string.smart_antennas, a.c.L0, SmartAntennaActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.M7();
        }
    },
    NAT_FORWARDING("NAT_FORWARDING", -1, R.string.advanced_nat_forwarding_title, a.c.M0, AdvancedNatForwardingActivity.class, r76) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X6() && cVar.I7() && cVar.u8();
        }
    },
    PORT_FORWARDING("PORT_FORWARDING", -1, R.string.port_forwarding_title, "portForwarding", PortForwardingActivity.class, r130) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X6();
        }
    },
    SIP_ALG("SIP_ALG", -1, R.string.advanced_sip_alg_title, a.c.P0, SipAlgSettingActivity.class, r130) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.I7();
        }
    },
    UPNP("UPNP", -1, R.string.advanced_upnp_title, "upnp", UPnPSettingActivity.class, r130) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.u8();
        }
    },
    ECO_MODE("ECO_MODE", R.drawable.svg_more_eco_mode, R.string.eco_mode_title, "ecoMode", (int) null) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/more/ecomode/general";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.B3() && !cVar.y3();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    ECO_MODE_ADVANCED("ECO_MODE_ADVANCED", R.drawable.svg_more_eco_mode, R.string.eco_mode_title, a.c.P, (int) null) {
        public String getSubmoduleUrl() {
            return "tplink://modular.platform/feature/more/ecomode";
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.y3();
        }

        public boolean isSubmoduleSupport() {
            return true;
        }
    },
    CONNECTION_ALERTS("CONNECTION_ALERTS", R.drawable.svg_more_connection_alerts, R.string.advanced_connection_alerts, a.c.Y, ConnectionAlertsActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && !cVar.Q0() && !cVar.h6();
        }
    },
    MANAGER("MANAGER", R.drawable.svg_more_managers, R.string.m6_setting_setting_manager, a.c.Z, ManagersActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.b6() && !cVar.h6();
        }
    },
    MANAGER_OWNER("MANAGER_OWNER", -1, (String) R.string.common_owner, (int) null, (int) null, (String) r122),
    LED("LED", R.drawable.svg_more_led_control, R.string.advanced_led, a.c.f59329a0, LedSettingActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.P5();
        }
    },
    LED_CONTROL("LED_CONTROL", -1, (String) R.string.advanced_led, (int) null, (int) null, (String) r140),
    LED_OFF_TIME("LED_OFF_TIME", -1, (String) R.string.led_off_time, (int) null, (int) null, (String) r140),
    EXT_ANTENNAS("EXT_ANTENNAS", R.drawable.svg_more_external_antennas, R.string.advanced_notify_external_antennas_title, a.c.f59336b0, ExternalAntennasActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.D3();
        }
    },
    SYSTEM(g.f103024g, R.drawable.svg_more_system, R.string.common_system, "system", SystemScaffoldActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && (cVar.h8() || cVar.y8() || cVar.W2());
        }
    },
    SYSTEM_TIME("SYSTEM_TIME", -1, R.string.advanced_system_time_title, a.c.S0, SystemTimeSettingActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.h8();
        }
    },
    FIRMWARE("FIRMWARE", -1, R.string.firmware_title, a.c.V0, FirmwareActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.y8();
        }
    },
    REBOOT_DECO("REBOOT_DECO", -1, R.string.reboot_deco, a.c.T0, RebootDeviceSelectActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.W2();
        }
    },
    REBOOT_SCHEDULE("REBOOT_SCHEDULE", -1, R.string.reboot_schedule, a.c.U0, RebootScheduleSettingActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.k7() && cVar.W2();
        }
    },
    FING_PRIVACY_POLICY("FING_PRIVACY_POLICY", -1, R.string.third_party_authorization_fing_title, a.c.W0, FingAuthorizationActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.W1();
        }
    },
    CONFIG_BACKUP("CONFIG_BACKUP", -1, R.string.system_backup_title, a.c.X0, ConfigBackupActivity.class, r140) {
        public boolean isSearchSupport(c cVar) {
            return cVar.q2();
        }
    },
    LOCATION_OPTIMIZE("LOCATION_OPTIMIZE", R.drawable.svg_more_location, R.string.advanced_location_optimize_title, a.c.f59343c0, LocationOptimizeActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X5();
        }
    },
    POE_MOUNTING("POE_MOUNTING", R.drawable.svg_more_guide, R.string.setting_poe_mounting, a.c.f59349d0, MountingGuideActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.T6();
        }
    },
    BAND_WIDTH("BAND_WIDTH", R.drawable.svg_more_qos, R.string.qos_main_title, "qosTM", QoSSettingActivity.class) {
        public String getTrackerLabel(c cVar) {
            return (cVar == null || !cVar.k4()) ? "qosTM" : a.c.f59401l4;
        }

        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.B1();
        }
    },
    QOS_AVIRA("QOS_AVIRA", R.drawable.svg_more_qos, R.string.qos_main_title, a.c.f59389j4, QosAviraActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && !cVar.d7() && cVar.j1() && !cVar.g3();
        }
    },
    QOS_DPI("QOS_DPI", R.drawable.svg_more_qos, R.string.qos_main_title, a.c.f59395k4, (int) null) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.g3();
        }
    },
    CONNECTIVITY_CHECK("CONNECTIVITY_CHECK", R.drawable.svg_more_test_internet_speed, R.string.connectivity_check_title, "speedTest", SpeedTestActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X7() && cVar.s2();
        }
    },
    SPEED_TEST("SPEED_TEST", R.drawable.svg_more_test_internet_speed, R.string.m6_speed_test_title_new, "speedTest", SpeedTestActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X7() && !cVar.s2();
        }
    },
    ALEXA_VOICE_SERVICE("ALEXA_VOICE_SERVICE", R.drawable.svg_more_alexa_voice_service, R.string.avs_title, a.c.E, AvsActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.X0();
        }
    },
    WIFI_ASSISTANCE("WIFI_ASSISTANCE", R.drawable.svg_more_wifi_assistance, R.string.laboratory_title, a.c.C, LaboratoryFeatureActivity.class),
    PAIR("PAIR", R.drawable.svg_more_pair, R.string.setting_pair, a.c.I, PairActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.I6();
        }
    },
    MONTHLY_REPORT("MONTHLY_REPORT", R.drawable.svg_more_monthly_report, R.string.m6_setting_setting_monthly_report, a.c.D, TMMonthlyReportActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.k6();
        }
    },
    MONTHLY_REPORT_MGR("MONTHLY_REPORT_MGR", R.drawable.svg_more_monthly_report, R.string.m6_setting_setting_monthly_report, a.c.D, TMMonthlyReportSettingActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && !cVar.n6() && cVar.l6();
        }
    },
    MONTHLY_REPORT_AVIRA("MONTHLY_REPORT_AVIRA", R.drawable.svg_more_monthly_report, R.string.common_reports, a.c.D, (int) null) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.Y3() && cVar.r1();
        }
    },
    SMS("SMS", R.drawable.svg_more_sms, R.string.m6_setting_sms_title, "sms", SmsActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.Q7();
        }
    },
    VOICE_MAIL("VOICE_MAIL", R.drawable.svg_more_voice_mail, R.string.voip_voice_mail, a.c.U3, VoiceMailActivity.class) {
        public boolean isSearchSupport(c cVar) {
            return cVar != null && cVar.q8();
        }
    },
    DISCOVER("DISCOVER", R.drawable.svg_sidebar_discover, R.string.common_discover, "discover", DiscoverActivity.class) {
        public boolean isSearchSupport(c cVar) {
            if (cVar == null) {
                return false;
            }
            return Boolean.TRUE.equals(((TCAccountRepository) com.tplink.apps.network.cloud.c.c(cVar.g()).a(TCAccountRepository.class)).Y4().f());
        }
    };
    
    private final Class<? extends Activity> componentTarget;
    @StringRes
    private final int descriptionResource;
    @DrawableRes
    private final int iconResource;

    /* renamed from: id  reason: collision with root package name */
    private final String f64746id;
    private final MoreFunctionComponent parentComponent;
    private final String trackerLabel;

    private MoreFunctionComponent(String str, int i10, int i11, String str2, Class<? extends Activity> cls) {
        this(r10, r11, str, i10, i11, str2, cls, (MoreFunctionComponent) null);
    }

    private MoreFunctionComponent(String str, int i10, int i11, String str2, Class<? extends Activity> cls, MoreFunctionComponent moreFunctionComponent) {
        this.f64746id = str;
        this.iconResource = i10;
        this.descriptionResource = i11;
        this.trackerLabel = str2;
        this.componentTarget = cls;
        this.parentComponent = moreFunctionComponent;
    }

    public Bundle getBundle() {
        MoreFunctionComponent moreFunctionComponent = this.parentComponent;
        if (moreFunctionComponent != null) {
            return moreFunctionComponent.getBundle();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.parentComponent;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Class<? extends android.app.Activity> getComponentTarget() {
        /*
            r1 = this;
            java.lang.Class<? extends android.app.Activity> r0 = r1.componentTarget
            if (r0 != 0) goto L_0x0015
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r0 = r1.parentComponent
            if (r0 == 0) goto L_0x0015
            java.lang.Class r0 = r0.getComponentTarget()
            if (r0 == 0) goto L_0x0015
            com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r0 = r1.parentComponent
            java.lang.Class r0 = r0.getComponentTarget()
            return r0
        L_0x0015:
            java.lang.Class<? extends android.app.Activity> r0 = r1.componentTarget
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.getComponentTarget():java.lang.Class");
    }

    public int getDescriptionResource() {
        return this.descriptionResource;
    }

    public String getEnglishString(Context context, int i10) {
        Locale locale = Locale.ENGLISH;
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getResources().getString(i10);
    }

    public int getIconResource() {
        return this.iconResource;
    }

    public String getId() {
        return this.f64746id;
    }

    public MoreFunctionComponent getParentComponent() {
        return this.parentComponent;
    }

    public String getSearchContent(Context context) {
        if (this.parentComponent == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(context.getString(this.descriptionResource));
        for (MoreFunctionComponent moreFunctionComponent = this.parentComponent; moreFunctionComponent != null; moreFunctionComponent = moreFunctionComponent.parentComponent) {
            sb2.insert(0, context.getString(moreFunctionComponent.getDescriptionResource()) + " > ");
        }
        return sb2.toString();
    }

    public String getSearchContentDescription(Context context) {
        if (this.parentComponent == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(context.getString(this.descriptionResource));
        for (MoreFunctionComponent moreFunctionComponent = this.parentComponent; moreFunctionComponent != null; moreFunctionComponent = moreFunctionComponent.parentComponent) {
            sb2.insert(0, context.getString(moreFunctionComponent.getDescriptionResource()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getString(R.string.accessibility_right_arrow) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return sb2.toString();
    }

    public String getSearchLabel(Context context) {
        if (this.parentComponent == null) {
            return getEnglishString(context, this.descriptionResource);
        }
        StringBuilder sb2 = new StringBuilder(getEnglishString(context, this.descriptionResource));
        for (MoreFunctionComponent moreFunctionComponent = this.parentComponent; moreFunctionComponent != null; moreFunctionComponent = moreFunctionComponent.parentComponent) {
            sb2.insert(0, getEnglishString(context, moreFunctionComponent.getDescriptionResource()) + " > ");
        }
        return sb2.toString();
    }

    public String getSearchTitle(Context context) {
        return context.getString(this.descriptionResource);
    }

    public String getSubmoduleUrl() {
        return "";
    }

    public String getTrackerLabel() {
        return this.trackerLabel;
    }

    public String getTrackerLabel(c cVar) {
        if (!xd.b.i(this.trackerLabel)) {
            return this.trackerLabel;
        }
        if (cVar == null) {
            return null;
        }
        return getTrackerLabel(cVar);
    }

    public boolean isMultiBackupSupport(c cVar) {
        return ((j) t.a(cVar, j.class)).z();
    }

    public boolean isSearchSupport(c cVar) {
        if (cVar == null) {
            return false;
        }
        MoreFunctionComponent moreFunctionComponent = this.parentComponent;
        if (moreFunctionComponent != null) {
            return moreFunctionComponent.isSearchSupport(cVar);
        }
        return true;
    }

    public boolean isSubmoduleSupport() {
        return false;
    }

    @NonNull
    public String toString() {
        return this.f64746id;
    }
}
