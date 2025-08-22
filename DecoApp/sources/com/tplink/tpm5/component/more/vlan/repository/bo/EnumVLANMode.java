package com.tplink.tpm5.component.more.vlan.repository.bo;

import com.tplink.apps.network.tapo.b;
import java.util.ArrayList;
import java.util.List;
import org.xbill.DNS.WKSRecord;

public enum EnumVLANMode {
    AMERICA_CENTURYLINK_FIBER("America-CenturyLink Fiber", 201, 0, "", -1, -1, (int) null),
    AUSTRALIA_HFC_NETWORK("Australia-HFC Network", 100, 0, "", -1, -1, (int) null),
    AUSTRALIA_LBN_NETWORK("Australia-LBN Network", 10, 0, "", -1, -1, (int) null),
    AUSTRALIA_NBN("Australia-NBN", 100, 0, "", -1, -1, (int) null),
    AUSTRALIA_TPG_NETWORK("Australia-TPG Network", 2, 0, "", -1, -1, (int) null),
    MALAYSIA_CELCOM("Malaysia-Celcom", 101, 0, "", -1, -1, (int) null),
    MALAYSIA_CELCOM_EAST_BIZ("Malaysia-CELCOM EAST(BIZ)", 601, 0, "", -1, -1, (int) null),
    MALAYSIA_CELCOM_WEST_BIZ("Malaysia-CELCOM WEST(BIZ)", 626, 0, "", -1, -1, (int) null),
    MALAYSIA_CELCOM_WEST_HOME("Malaysia-CELCOM WEST(HOME)", 623, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_ALLO("Malaysia-Digi-ALLO", 1600, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_CTS("Malaysia-Digi-CTS", 150, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_DIGI("Malaysia-Digi-DIGI", 1001, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_SACOFA("Malaysia-Digi-SACOFA", 1000, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_TIME("Malaysia-Digi-TIME", 221, 0, "", -1, -1, (int) null),
    MALAYSIA_DIGI_TM("Malaysia-Digi-TM", 629, 0, "", -1, -1, (int) null),
    MALAYSIA_MAXIS_1("Malaysia-Maxis 1", 621, 0, "Malaysia-Maxis 1", 823, 0, "Malaysia-Maxis1"),
    MALAYSIA_MAXIS_2("Malaysia-Maxis 2", 11, 0, "Malaysia-Maxis 2", 17, 0, "Malaysia-Maxis2"),
    MALAYSIA_TM_UNIFI("Malaysia-TM Unifi", 500, 0, "Malaysia-TM Unifi", 600, 0, "Malaysia-Unifi"),
    NEW_ZEALAND_UFB_SPARK_FIBRE("New Zealand UFB/Spark fibre", 10, 0, "", -1, -1, (int) null),
    PORTUGAL_MEO("Portugal-MEO", 12, 0, "", -1, -1, (int) null),
    PHILIPPINES_PLDT("Philippines-PLDT", 1030, 0, "Philippines-PLDT", -1, -1, (int) null),
    PORTUGAL_VODAFONE("Portugal-Vodafone", 100, 0, "Portugal-Vodafone", 105, 0, (int) null),
    SINGAPORE_SINGTEL("Singapore-Singtel", 10, 0, "Singapore-Singtel", 20, 4, (int) null),
    VIETNAM_VIETTEL("Vietnam-Viettel", 35, 0, "Vietnam-Viettel", 36, 4, (int) null),
    BRIDGE("bridge", -1, -1, "bridge", -1, -1, (int) null),
    CUSTOM("Customized Internet VLAN ID", -1, -1, "Customized Internet VLAN ID", -1, -1, "Custom"),
    TELEKOM("Telekom", 7, 0, "Telekom", -1, -1, (int) null),
    ONE_AND_ONE("1&1", 7, 0, "1&1", -1, -1, (int) null),
    VODAFONE("Vodafone", WKSRecord.Service.CISCO_SYS, 0, "Vodafone", -1, -1, (int) null),
    O2("O2", 7, 0, "O2", -1, -1, (int) null),
    DEUTSCHE_GLASFASER("Deutsche Glasfaser", 360, 0, "Deutsche Glasfaser", -1, -1, (int) null),
    M_NET("M-net", 40, 0, "M-net", -1, -1, (int) null),
    NETCOLOGNE_NETAACHEN("NetCologne/NetAachen", 10, 0, "NetCologne/NetAachen", -1, -1, (int) null),
    EWE_TEL("EWE TEL", 7, 0, "EWE TEL", -1, -1, (int) null),
    WILHELM_TEL("wilhelm.tel", 1002, 0, "wilhelm.tel", -1, -1, (int) null),
    WILLY_TEL("Willy.tel", 2511, 0, "Willy.tel", -1, -1, (int) null),
    DOKOM21("Dokom21", b.a.f44713k, 0, "Dokom21", -1, -1, (int) null);
    
    private final String iptvAlternativeName;
    private final boolean iptvEnable;
    private final String iptvIspName;
    private final int iptvVlanId;
    private final int iptvVlanPriority;
    private final int vlanId;
    private final String vlanIspName;
    private final int vlanPriority;

    private EnumVLANMode(String str, int i10, int i11, String str2, int i12, int i13, String str3) {
        this.vlanIspName = str;
        this.vlanId = i10;
        this.vlanPriority = i11;
        this.iptvIspName = str2;
        this.iptvVlanId = i12;
        this.iptvVlanPriority = i13;
        this.iptvAlternativeName = str3;
        this.iptvEnable = str2 != null && !str2.isEmpty();
    }

    public static boolean existMode(VlanBean vlanBean) {
        String ispName = vlanBean.getIspName();
        for (EnumVLANMode enumVLANMode : values()) {
            if (enumVLANMode.getVlanIspName().equals(ispName)) {
                int vlanId2 = vlanBean.getVlanId();
                int i10 = -1;
                int intValue = vlanBean.getPriority() != null ? vlanBean.getPriority().intValue() : -1;
                String iptvIspName2 = vlanBean.getIptvIspName();
                int intValue2 = vlanBean.getIptvVlanId() != null ? vlanBean.getIptvVlanId().intValue() : -1;
                if (vlanBean.getIptvVlanPriority() != null) {
                    i10 = vlanBean.getIptvVlanPriority().intValue();
                }
                return vlanId2 == enumVLANMode.getVlanId() && intValue == enumVLANMode.getVlanPriority() && intValue2 == enumVLANMode.getIptvVlanId() && i10 == enumVLANMode.getIptvVlanPriority() && enumVLANMode.iptvIspNameEquals(iptvIspName2);
            }
        }
        return false;
    }

    public static List<EnumVLANMode> getWanIspList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TELEKOM);
        arrayList.add(ONE_AND_ONE);
        arrayList.add(VODAFONE);
        arrayList.add(O2);
        arrayList.add(DEUTSCHE_GLASFASER);
        arrayList.add(M_NET);
        arrayList.add(NETCOLOGNE_NETAACHEN);
        arrayList.add(EWE_TEL);
        arrayList.add(WILHELM_TEL);
        arrayList.add(WILLY_TEL);
        arrayList.add(DOKOM21);
        arrayList.add(CUSTOM);
        return arrayList;
    }

    public static boolean isSkipModeBelowV3(EnumVLANMode enumVLANMode) {
        return enumVLANMode == BRIDGE || enumVLANMode == AUSTRALIA_NBN || enumVLANMode == PORTUGAL_VODAFONE || enumVLANMode == VIETNAM_VIETTEL || enumVLANMode == AMERICA_CENTURYLINK_FIBER || enumVLANMode == MALAYSIA_CELCOM || enumVLANMode == MALAYSIA_CELCOM_EAST_BIZ || enumVLANMode == MALAYSIA_CELCOM_WEST_HOME || enumVLANMode == MALAYSIA_CELCOM_WEST_BIZ || enumVLANMode == MALAYSIA_DIGI_ALLO || enumVLANMode == MALAYSIA_DIGI_DIGI || enumVLANMode == MALAYSIA_DIGI_CTS || enumVLANMode == MALAYSIA_DIGI_SACOFA || enumVLANMode == MALAYSIA_DIGI_TIME || enumVLANMode == MALAYSIA_DIGI_TM;
    }

    public static boolean isSkipWanIspMode(EnumVLANMode enumVLANMode) {
        return enumVLANMode == TELEKOM || enumVLANMode == ONE_AND_ONE || enumVLANMode == VODAFONE || enumVLANMode == O2 || enumVLANMode == DEUTSCHE_GLASFASER || enumVLANMode == M_NET || enumVLANMode == NETCOLOGNE_NETAACHEN || enumVLANMode == EWE_TEL || enumVLANMode == WILHELM_TEL || enumVLANMode == WILLY_TEL || enumVLANMode == DOKOM21;
    }

    public String getIptvAlternativeName() {
        return this.iptvAlternativeName;
    }

    public String getIptvIspName() {
        return this.iptvIspName;
    }

    public int getIptvVlanId() {
        return this.iptvVlanId;
    }

    public int getIptvVlanPriority() {
        return this.iptvVlanPriority;
    }

    public int getVlanId() {
        return this.vlanId;
    }

    public String getVlanIspName() {
        return this.vlanIspName;
    }

    public int getVlanPriority() {
        return this.vlanPriority;
    }

    public boolean iptvIspNameEquals(String str) {
        return getIptvIspName().equals(str) || (getIptvAlternativeName() != null && getIptvAlternativeName().equals(str));
    }

    public boolean isIptvEnable() {
        return this.iptvEnable;
    }
}
