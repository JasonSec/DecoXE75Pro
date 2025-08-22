package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDateTimeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssReDeviceInfo;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import java.util.List;

public class QsMasterParams {
    @SerializedName("afc_enable")
    private Boolean afcEnable;
    @SerializedName("firmware")
    private AutoUpdateBean autoUpdate;
    @SerializedName("cloud_account")
    private QsCloudAccountBean cloudAccount;
    @SerializedName("combo_efficient_port")
    private Integer comboEfficientPort;
    @SerializedName("config_import")
    private Boolean configImport;
    @SerializedName("country_code")
    private String country;
    @SerializedName("mobile_cpe")
    private CpeProfileBean cpeWan;
    @SerializedName("data_analysis_enable")
    private Boolean dataAnalysisEnable;
    @SerializedName("date_time")
    private QsDateTimeBean dateTime;
    @SerializedName("auto_dev_list")
    private List<QsTssReDeviceInfo> deviceList;
    @SerializedName("dsl_wan")
    private QsDslWanBean dslWan;
    @SerializedName("enable_auto_backup")
    private Boolean enableAutoBackup;
    private QsIspBean isp;
    private QsNickNameBean nickname;
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode;
    private AccountRegionBean region;
    private QsWanBean wan;
    private QsWirelessBean wireless;

    public QsMasterParams() {
        this.operationMode = EnumOperationMode.MODE_ROUTER;
    }

    public QsMasterParams(CpeProfileBean cpeProfileBean, QsNickNameBean qsNickNameBean, QsWirelessBean qsWirelessBean, QsCloudAccountBean qsCloudAccountBean, QsDateTimeBean qsDateTimeBean, AutoUpdateBean autoUpdateBean, EnumOperationMode enumOperationMode, Boolean bool) {
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        this.operationMode = enumOperationMode;
        this.cpeWan = cpeProfileBean;
        this.nickname = qsNickNameBean;
        this.wireless = qsWirelessBean;
        this.cloudAccount = qsCloudAccountBean;
        this.dateTime = qsDateTimeBean;
        this.autoUpdate = autoUpdateBean;
        this.dataAnalysisEnable = bool;
    }

    public QsMasterParams(QsDslWanBean qsDslWanBean, QsNickNameBean qsNickNameBean, QsWirelessBean qsWirelessBean, QsCloudAccountBean qsCloudAccountBean, QsDateTimeBean qsDateTimeBean, AutoUpdateBean autoUpdateBean, EnumOperationMode enumOperationMode, String str, Boolean bool) {
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        this.operationMode = enumOperationMode;
        this.dslWan = qsDslWanBean;
        this.nickname = qsNickNameBean;
        this.wireless = qsWirelessBean;
        this.cloudAccount = qsCloudAccountBean;
        this.dateTime = qsDateTimeBean;
        this.autoUpdate = autoUpdateBean;
        this.country = str;
        this.dataAnalysisEnable = bool;
    }

    public QsMasterParams(QsNickNameBean qsNickNameBean, QsWirelessBean qsWirelessBean, QsCloudAccountBean qsCloudAccountBean, QsDateTimeBean qsDateTimeBean, AutoUpdateBean autoUpdateBean, EnumOperationMode enumOperationMode, String str, Boolean bool) {
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        this.operationMode = enumOperationMode;
        this.nickname = qsNickNameBean;
        this.wireless = qsWirelessBean;
        this.cloudAccount = qsCloudAccountBean;
        this.dateTime = qsDateTimeBean;
        this.autoUpdate = autoUpdateBean;
        this.country = str;
        this.dataAnalysisEnable = bool;
    }

    public QsMasterParams(QsWanBean qsWanBean, Integer num, QsNickNameBean qsNickNameBean, QsWirelessBean qsWirelessBean, QsCloudAccountBean qsCloudAccountBean, QsDateTimeBean qsDateTimeBean, AutoUpdateBean autoUpdateBean, String str, Boolean bool) {
        this.operationMode = EnumOperationMode.MODE_ROUTER;
        this.wan = qsWanBean;
        this.comboEfficientPort = num;
        this.nickname = qsNickNameBean;
        this.wireless = qsWirelessBean;
        this.cloudAccount = qsCloudAccountBean;
        this.dateTime = qsDateTimeBean;
        this.autoUpdate = autoUpdateBean;
        this.country = str;
        this.dataAnalysisEnable = bool;
    }

    public Boolean getAfcEnable() {
        return this.afcEnable;
    }

    public AutoUpdateBean getAutoUpdate() {
        return this.autoUpdate;
    }

    public QsCloudAccountBean getCloudAccount() {
        return this.cloudAccount;
    }

    public Integer getComboEfficientPort() {
        return this.comboEfficientPort;
    }

    public Boolean getConfigImport() {
        return this.configImport;
    }

    public String getCountry() {
        return this.country;
    }

    public CpeProfileBean getCpeWan() {
        return this.cpeWan;
    }

    public Boolean getDataAnalysisEnable() {
        return this.dataAnalysisEnable;
    }

    public QsDateTimeBean getDateTime() {
        return this.dateTime;
    }

    public List<QsTssReDeviceInfo> getDeviceList() {
        return this.deviceList;
    }

    public QsDslWanBean getDslWan() {
        return this.dslWan;
    }

    public Boolean getEnableAutoBackup() {
        return this.enableAutoBackup;
    }

    public QsIspBean getIsp() {
        return this.isp;
    }

    public QsNickNameBean getNickname() {
        return this.nickname;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public AccountRegionBean getRegion() {
        return this.region;
    }

    public QsWanBean getWan() {
        return this.wan;
    }

    public QsWirelessBean getWireless() {
        return this.wireless;
    }

    public void setAfcEnable(Boolean bool) {
        this.afcEnable = bool;
    }

    public void setAutoUpdate(AutoUpdateBean autoUpdateBean) {
        this.autoUpdate = autoUpdateBean;
    }

    public void setCloudAccount(QsCloudAccountBean qsCloudAccountBean) {
        this.cloudAccount = qsCloudAccountBean;
    }

    public void setComboEfficientPort(Integer num) {
        this.comboEfficientPort = num;
    }

    public void setConfigImport(Boolean bool) {
        this.configImport = bool;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCpeWan(CpeProfileBean cpeProfileBean) {
        this.cpeWan = cpeProfileBean;
    }

    public void setDataAnalysisEnable(Boolean bool) {
        this.dataAnalysisEnable = bool;
    }

    public void setDateTime(QsDateTimeBean qsDateTimeBean) {
        this.dateTime = qsDateTimeBean;
    }

    public void setDeviceList(List<QsTssReDeviceInfo> list) {
        this.deviceList = list;
    }

    public void setDslWan(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public void setEnableAutoBackup(Boolean bool) {
        this.enableAutoBackup = bool;
    }

    public void setIsp(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setNickname(QsNickNameBean qsNickNameBean) {
        this.nickname = qsNickNameBean;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setRegion(AccountRegionBean accountRegionBean) {
        this.region = accountRegionBean;
    }

    public void setWan(QsWanBean qsWanBean) {
        this.wan = qsWanBean;
    }

    public void setWireless(QsWirelessBean qsWirelessBean) {
        this.wireless = qsWirelessBean;
    }
}
