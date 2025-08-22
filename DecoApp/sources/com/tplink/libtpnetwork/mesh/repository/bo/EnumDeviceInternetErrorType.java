package com.tplink.libtpnetwork.mesh.repository.bo;

import android.text.TextUtils;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortStatus;
import com.tplink.tpm5.component.network.message.bean.MessageType;
import java.util.HashMap;
import java.util.Map;

public enum EnumDeviceInternetErrorType {
    INTERNET_WELL(0, EthPortStatus.WELL),
    INTERNET_UNPLUGGED(1, "unplugged"),
    INTERNET_PPPOE(2, "pppoe"),
    INTERNET_ISP(3, "isp"),
    INTERNET_MASTER_UNPLUGGED(4, "master_unplugged"),
    INTERNET_MASTER_UNKNOWN(5, "master_unknown"),
    INTERNET_STRONG(6, DeviceTopologyBean.PlcSignal.STRONG),
    INTERNET_WEAK(7, DeviceTopologyBean.PlcSignal.WEAK),
    INTERNET_UNKNOWN(8, "unknown"),
    INTERNET_ISOLATED(9, "isolated"),
    INTERNET_PLC(10, DeviceTopologyBean.BackhaulMode.PLC),
    INTERNET_MISSING(11, "missing"),
    INTERNET_WITH_IP_STATIC(12, "with_ip_static_ip"),
    INTERNET_WITH_IP_DYNAMIC(13, "with_ip_dynamic_ip"),
    INTERNET_WITH_IP_PPPOE(14, "with_ip_pppoe"),
    INTERNET_DISCONNECTED_MASTER(15, "disconnected_master"),
    INTERNET_ONCE_ONLINE(16, "once_online"),
    INTERNET_WITHOUT_IP_DYNAMIC(17, "without_ip_dynamic_ip"),
    INTERNET_WITHOUT_IP_PPPOE_NO_RES(18, "without_ip_pppoe_not_respond"),
    INTERNET_WITHOUT_IP_PPPOE(19, "without_ip_pppoe"),
    INTERNET_UNKNOWN_SLAVE(20, "unknown_slave"),
    INTERNET_DISCONNECTED(21, "disconnected"),
    INTERNET_L2TP_AUTH_FAILED(22, "l2tp_auth_failed"),
    INTERNET_L2TP_ISP_SERVER_OFFLINE(23, "l2tp_isp_server_offline"),
    INTERNET_L2TP_ISP_NO_RESPOND_ERROR_STATIC_IP(24, "l2tp_isp_server_not_respond_with_error_static_ip"),
    INTERNET_L2TP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP(25, "l2tp_isp_server_not_respond_with_error_dynamic_ip"),
    INTERNET_PPTP_AUTH_FAILED(26, "pptp_auth_failed"),
    INTERNET_PPTP_ISP_SERVER_OFFLINE(27, "pptp_isp_server_offline"),
    INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP(28, "pptp_isp_server_not_respond_with_error_static_ip"),
    INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP(29, "pptp_isp_server_not_respond_with_error_dynamic_ip"),
    INTERNET_L2TP_ISP_SERVER_ERROR_VPN_NAME(30, "l2tp_isp_error_server_name"),
    INTERNET_PPTP_ISP_SERVER_ERROR_VPN_NAME(31, "pptp_isp_error_server_name"),
    INTERNET_WITH_IP_L2TP(34, "with_ip_l2tp"),
    INTERNET_WITH_IP_PPTP(35, "with_ip_pptp"),
    DSL_TRAINING(36, "dsl_training"),
    DSL_TRAINED_ERROR(37, "dsl_trained_error"),
    DSL_TRAINED_MISMATCH(38, "dsl_trained_mismatch"),
    INTERNET_WITH_IP_PPPOA(39, "with_ip_pppoa"),
    INTERNET_WITHOUT_IP_PPPOA_NO_RES(40, "without_ip_pppoa_not_respond"),
    INTERNET_WITHOUT_IP_PPPOA(41, "without_ip_pppoa"),
    INTERNET_WITH_IP_IPOA(42, "with_ip_ipoa_ip"),
    SIM_UNPLUGGED(43, "sim_unplugged"),
    SIM_PIN_LOCK(44, "sim_pin_lock"),
    SIM_PUK_LOCK(45, "sim_puk_lock"),
    SIM_BLOCKED(46, "sim_blocked"),
    CPE_WAN_ERROR(47, "cpe_wan_error"),
    LTE_BACKUP_ONLINE(48, "lte_backup_online"),
    MOBILE_5G_BACKUP_ONLINE(49, "5g_backup_online"),
    SIM_NO_SIGNAL(50, "sim_no_signal"),
    SIM_NO_SERVICE(51, "sim_no_service"),
    SIM_ERROR(52, "sim_error"),
    CPE_DATA_DISABLE(53, "cpe_data_disable"),
    CPE_DATA_LIMITED(54, "cpe_data_limited"),
    CPE_ROAMING_DISABLE(55, "cpe_roaming_disable"),
    RE_LTE_BACKUP_ONLINE(56, "re_lte_backup_online"),
    RE_NR_BACKUP_ONLINE(57, "re_nr_backup_online"),
    FIXED_WAN_PORT_UNPLUGGED(58, "fixed_wan_port_unplugged"),
    LOW_CONNECTION(59, MessageType.LOW_CONNECTION),
    LOOP(60, "loop");
    
    private static final Map<String, EnumDeviceInternetErrorType> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        stringToEnum = new HashMap();
        for (EnumDeviceInternetErrorType enumDeviceInternetErrorType : values()) {
            stringToEnum.put(enumDeviceInternetErrorType.getName(), enumDeviceInternetErrorType);
        }
    }

    private EnumDeviceInternetErrorType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumDeviceInternetErrorType fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return stringToEnum.get(str);
        }
        return null;
    }

    public static boolean isNetworkStatusWeak(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        return enumDeviceInternetErrorType == INTERNET_WEAK || enumDeviceInternetErrorType == LOW_CONNECTION;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
