package com.tplink.tpm5.component.quicksetup.bean;

import android.text.TextUtils;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.more.avs.bean.AvsDeviceReItem;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import java.util.ArrayList;
import java.util.List;

public class MeshOnboardingCriteria {
    private List<AvsDeviceReItem> avsDeviceList;
    private ConfigBackupSetResult configBackupBean;
    private CpeProfileBean cpeWan;
    private List<DiscoveredDeviceAliasBean> deviceAliasList;
    private MeshOnboardingAttachmentBean deviceAttachment;
    private OnboardingDeviceModel deviceModel;
    private QsDslWanBean dslWan;
    private boolean hasIndoorOutdoorSuitDevice;
    private boolean hasOutdoorDevice;
    private boolean hasPoeDevice;
    private boolean iptvIncompatible;
    private boolean isAlreadyShowDeviceTooFar;
    private boolean isAppLocalConfigImport = false;
    private boolean isConfigImport = false;
    private boolean isReWifiOnboarding = true;
    private boolean isSwitchBle = false;
    private boolean isSwitchWiFi = false;
    private boolean isSwitchWiFiWithNoAnimate = false;
    private boolean isSyncFromIotDevice;
    private boolean isWifiSaved;
    private QsMacCloneBean macCloneBean;
    private MeshInfoBean meshInfoBean;
    private DiscoveredDeviceAliasBean newFap = null;
    private QsNickNameBean nickNameBean;
    private int onboardingApVersion;
    private long startProgressTime;
    private long startReplaceTime;
    private TssDeviceBean tssApDevice;
    private List<DiscoveredDeviceAliasBean> tssBindDeviceList;
    private List<DiscoveredDeviceAliasBean> tssReDeviceList;
    private QsWirelessBean tssWirelessInfo;
    private QsVlanBean vlanBean;
    private QsWanBean wanBean;
    private QsIspBean wanIspBean;

    public MeshOnboardingCriteria(OnboardingDeviceModel onboardingDeviceModel) {
        this.deviceModel = onboardingDeviceModel;
    }

    public MeshOnboardingCriteria(OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.deviceModel = onboardingDeviceModel;
        this.deviceAttachment = meshOnboardingAttachmentBean;
        if (meshOnboardingAttachmentBean == null) {
            return;
        }
        if (meshOnboardingAttachmentBean.isFastSwitchSetup() || meshOnboardingAttachmentBean.isTssSetup()) {
            setReWifiOnboarding(true);
        }
    }

    public void clearPreScanResult() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean != null) {
            meshOnboardingAttachmentBean.setPreScanResult((List<String>) null);
        }
    }

    public EnumOperationMode getAppOnboardingMode() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean == null ? EnumOperationMode.MODE_ROUTER : meshOnboardingAttachmentBean.getAppOnboardingMode();
    }

    public List<AvsDeviceReItem> getAvsDeviceList() {
        return this.avsDeviceList;
    }

    public ConfigBackupSetResult getConfigBackupBean() {
        return this.configBackupBean;
    }

    public CpeProfileBean getCpeWan() {
        return this.cpeWan;
    }

    public List<DiscoveredDeviceAliasBean> getDeviceAliasList() {
        return this.deviceAliasList;
    }

    public OnboardingDeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    public List<DeviceTssBean> getDeviceTssResult() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean == null ? new ArrayList() : meshOnboardingAttachmentBean.getDeviceTssResult();
    }

    public QsDslWanBean getDslWan() {
        return this.dslWan;
    }

    public MeshISPInfoBean getIspInfoBean() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getIspInfoBean();
    }

    public QsMacCloneBean getMacCloneBean() {
        return this.macCloneBean;
    }

    public String getManuallyGuideEntry() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getManuallyGuideEntry();
    }

    public QsMasterResult getMasterResult() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getQsMasterResult();
    }

    public MeshInfoBean getMeshInfoBean() {
        return this.meshInfoBean;
    }

    public DiscoveredDeviceAliasBean getNewFap() {
        return this.newFap;
    }

    public QsNickNameBean getNickNameBean() {
        QsNickNameBean qsNickNameBean = this.nickNameBean;
        return qsNickNameBean == null ? new QsNickNameBean() : qsNickNameBean;
    }

    public OcrAnalyzeResult getOcrAnalyzeResult() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getOcrAnalyzeResult();
    }

    public String getOcrDeviceMac() {
        if (getOcrAnalyzeResult() == null) {
            return null;
        }
        return getOcrAnalyzeResult().getDeviceMac();
    }

    public String getOcrSsid() {
        if (getOcrAnalyzeResult() == null) {
            return null;
        }
        return getOcrAnalyzeResult().getSsid();
    }

    public int getOnboardingApVersion() {
        return this.onboardingApVersion;
    }

    public String getPreScanAddress() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getPreScanAddress();
    }

    public List<String> getPreScanResult() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            return null;
        }
        return meshOnboardingAttachmentBean.getPreScanResult();
    }

    public String getRealDeviceModel() {
        MeshInfoBean meshInfoBean2 = this.meshInfoBean;
        return (meshInfoBean2 == null || TextUtils.isEmpty(meshInfoBean2.getDeviceModel())) ? this.deviceModel.getModel() : this.meshInfoBean.getDeviceModel();
    }

    public long getStartProgressTime() {
        return this.startProgressTime;
    }

    public long getStartReplaceTime() {
        return this.startReplaceTime;
    }

    public TssDeviceBean getTssApDevice() {
        return this.tssApDevice;
    }

    public List<DiscoveredDeviceAliasBean> getTssBindDeviceList() {
        return this.tssBindDeviceList;
    }

    public List<TssDeviceBean> getTssDeviceList() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean == null ? new ArrayList() : meshOnboardingAttachmentBean.getTssDeviceList();
    }

    public List<DiscoveredDeviceAliasBean> getTssReDeviceList() {
        return this.tssReDeviceList;
    }

    public QsWirelessBean getTssWirelessInfo() {
        return this.tssWirelessInfo;
    }

    public QsVlanBean getVlanBean() {
        return this.vlanBean;
    }

    public QsWanBean getWanBean() {
        return this.wanBean;
    }

    public QsIspBean getWanIspBean() {
        return this.wanIspBean;
    }

    public boolean isAlreadyShowDeviceTooFar() {
        return this.isAlreadyShowDeviceTooFar;
    }

    public boolean isAppLocalConfigImport() {
        return this.isAppLocalConfigImport;
    }

    public boolean isConfigImport() {
        return this.isConfigImport;
    }

    public boolean isConnectedWifiModified() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isConnectedWifiModified();
    }

    public boolean isDefaultApModeSetup() {
        MeshInfoBean meshInfoBean2 = this.meshInfoBean;
        return meshInfoBean2 != null && meshInfoBean2.isDefaultApModeSetup();
    }

    public boolean isEasyMeshAgentSetup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isEasyMeshAgentSetup();
    }

    public boolean isEasyMeshSetup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isEasyMeshSetup();
    }

    public boolean isFastSwitchSetup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isFastSwitchSetup();
    }

    public boolean isHasIndoorOutdoorSuitDevice() {
        return this.hasIndoorOutdoorSuitDevice;
    }

    public boolean isHasOutdoorDevice() {
        return this.hasOutdoorDevice;
    }

    public boolean isHasPoeDevice() {
        return this.hasPoeDevice;
    }

    public boolean isIptvIncompatible() {
        return this.iptvIncompatible;
    }

    public boolean isIspOnboarding() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return (meshOnboardingAttachmentBean == null || meshOnboardingAttachmentBean.getIspInfoBean() == null) ? false : true;
    }

    public boolean isPoEMode() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isPoEMode();
    }

    public boolean isPreConnected() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isPreConnected();
    }

    public boolean isReAddNewDevice() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isReAddNewDevice();
    }

    public boolean isReWifiOnboarding() {
        return this.isReWifiOnboarding;
    }

    public boolean isSupportAutoMesh() {
        QsMasterResult masterResult = getMasterResult();
        return (masterResult == null || masterResult.getSuitCount() == null || masterResult.getSuitCount().intValue() <= 1) ? false : true;
    }

    public boolean isSupportAvs() {
        MeshInfoBean meshInfoBean2 = this.meshInfoBean;
        return meshInfoBean2 != null && meshInfoBean2.isAvsSupport();
    }

    public boolean isSwitchBle() {
        return this.isSwitchBle;
    }

    public boolean isSwitchWiFi() {
        return this.isSwitchWiFi;
    }

    public boolean isSwitchWiFiWithNoAnimate() {
        return this.isSwitchWiFiWithNoAnimate;
    }

    public boolean isTlsBleDevice() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isTlsBleDevice();
    }

    public boolean isTssApSyncFromIotDevice() {
        return this.isSyncFromIotDevice;
    }

    public boolean isTssSetup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isTssSetup();
    }

    public boolean isTssSyncGatewayConfigSetup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isTssSyncGatewayConfigSetup();
    }

    public boolean isTssV2Setup() {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        return meshOnboardingAttachmentBean != null && meshOnboardingAttachmentBean.isTssV2Setup();
    }

    public boolean isWifiSaved() {
        return this.isWifiSaved;
    }

    public void setAlreadyShowDeviceTooFar(boolean z10) {
        this.isAlreadyShowDeviceTooFar = z10;
    }

    public void setAppLocalConfigImport(boolean z10) {
        this.isAppLocalConfigImport = z10;
    }

    public void setAppOnboardingMode(EnumOperationMode enumOperationMode) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean != null) {
            meshOnboardingAttachmentBean.setAppOnboardingMode(enumOperationMode);
        } else {
            this.deviceAttachment = new MeshOnboardingAttachmentBean(this.deviceModel, enumOperationMode);
        }
    }

    public void setAvsDeviceList(List<AvsDeviceReItem> list) {
        this.avsDeviceList = list;
    }

    public void setConfigBackupBean(ConfigBackupSetResult configBackupSetResult) {
        this.configBackupBean = configBackupSetResult;
    }

    public void setConfigImport(boolean z10) {
        this.isConfigImport = z10;
    }

    public void setCpeWan(CpeProfileBean cpeProfileBean) {
        this.cpeWan = cpeProfileBean;
    }

    public void setDeviceAliasList(List<DiscoveredDeviceAliasBean> list) {
        this.deviceAliasList = list;
    }

    public void setDeviceModel(OnboardingDeviceModel onboardingDeviceModel) {
        this.deviceModel = onboardingDeviceModel;
    }

    public void setDeviceTssResult(List<DeviceTssBean> list) {
        if (this.deviceAttachment == null) {
            this.deviceAttachment = new MeshOnboardingAttachmentBean(this.deviceModel, getAppOnboardingMode());
        }
        this.deviceAttachment.setDeviceTssResult(list);
    }

    public void setDslWan(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public void setHasIndoorOutdoorSuitDevice(boolean z10) {
        this.hasIndoorOutdoorSuitDevice = z10;
    }

    public void setHasOutdoorDevice(boolean z10) {
        this.hasOutdoorDevice = z10;
    }

    public void setHasPoeDevice(boolean z10) {
        this.hasPoeDevice = z10;
    }

    public void setIptvIncompatible(boolean z10) {
        this.iptvIncompatible = z10;
    }

    public void setMacCloneBean(QsMacCloneBean qsMacCloneBean) {
        this.macCloneBean = qsMacCloneBean;
    }

    public void setMasterResult(QsMasterResult qsMasterResult) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            this.deviceAttachment = new MeshOnboardingAttachmentBean(this.deviceModel, qsMasterResult);
        } else {
            meshOnboardingAttachmentBean.setQsMasterResult(qsMasterResult);
        }
    }

    public void setMeshInfoBean(MeshInfoBean meshInfoBean2) {
        this.meshInfoBean = meshInfoBean2;
    }

    public void setNewFap(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.newFap = discoveredDeviceAliasBean;
    }

    public void setNickNameBean(QsNickNameBean qsNickNameBean) {
        this.nickNameBean = qsNickNameBean;
    }

    public void setOnboardingApVersion(int i10) {
        this.onboardingApVersion = i10;
    }

    public void setPoEMode(boolean z10) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(this.deviceModel);
            this.deviceAttachment = meshOnboardingAttachmentBean;
        }
        meshOnboardingAttachmentBean.setPoEMode(z10);
    }

    public void setReWifiOnboarding(boolean z10) {
        this.isReWifiOnboarding = z10;
    }

    public void setStartProgressTime(long j10) {
        this.startProgressTime = j10;
    }

    public void setStartReplaceTime(long j10) {
        this.startReplaceTime = j10;
    }

    public void setSwitchBle() {
        this.isSwitchWiFi = false;
        this.isSwitchBle = true;
    }

    public void setSwitchWiFi() {
        this.isSwitchWiFi = true;
        this.isSwitchBle = false;
    }

    public void setSwitchWiFiWithNoAnimate(boolean z10) {
        this.isSwitchWiFiWithNoAnimate = z10;
    }

    public void setSyncFromIotDevice(boolean z10) {
        this.isSyncFromIotDevice = z10;
    }

    public void setTssApDevice(TssDeviceBean tssDeviceBean) {
        this.tssApDevice = tssDeviceBean;
    }

    public void setTssBindDeviceList(List<DiscoveredDeviceAliasBean> list) {
        this.tssBindDeviceList = list;
    }

    public void setTssDeviceList(List<TssDeviceBean> list) {
        if (this.deviceAttachment == null) {
            this.deviceAttachment = new MeshOnboardingAttachmentBean(this.deviceModel);
        }
        this.deviceAttachment.setTssDeviceList(list);
    }

    public void setTssReDeviceList(List<DiscoveredDeviceAliasBean> list) {
        this.tssReDeviceList = list;
    }

    public void setTssSyncGatewayConfigSetup(boolean z10) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean != null) {
            meshOnboardingAttachmentBean.setTssSyncGatewayConfigSetup(z10);
        }
    }

    public void setTssWirelessInfo(QsWirelessBean qsWirelessBean) {
        this.tssWirelessInfo = qsWirelessBean;
    }

    public void setVlanBean(QsVlanBean qsVlanBean) {
        this.vlanBean = qsVlanBean;
    }

    public void setWanBean(QsWanBean qsWanBean) {
        this.wanBean = qsWanBean;
    }

    public void setWanIspBean(QsIspBean qsIspBean) {
        this.wanIspBean = qsIspBean;
    }

    public void setWifiSaved(boolean z10) {
        this.isWifiSaved = z10;
    }

    public void updateDeviceAttachment(OcrAnalyzeResult ocrAnalyzeResult) {
        OnboardingDeviceModel onboardingDeviceModel = ocrAnalyzeResult.getOnboardingDeviceModel();
        this.deviceModel = onboardingDeviceModel;
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
            this.deviceAttachment = meshOnboardingAttachmentBean;
        }
        meshOnboardingAttachmentBean.setOcrAnalyzeResult(ocrAnalyzeResult);
    }

    public void updateQsMasterResult(QsMasterResult qsMasterResult) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
        if (meshOnboardingAttachmentBean == null) {
            meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(this.deviceModel);
            this.deviceAttachment = meshOnboardingAttachmentBean;
        }
        meshOnboardingAttachmentBean.setQsMasterResult(qsMasterResult);
    }

    public void updateReFlowDeviceModel(OnboardingDeviceModel onboardingDeviceModel) {
        if (onboardingDeviceModel != null) {
            this.deviceModel = onboardingDeviceModel;
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = this.deviceAttachment;
            if (meshOnboardingAttachmentBean == null) {
                MeshOnboardingAttachmentBean meshOnboardingAttachmentBean2 = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
                this.deviceAttachment = meshOnboardingAttachmentBean2;
                meshOnboardingAttachmentBean2.setReOnBoarding(true);
                return;
            }
            meshOnboardingAttachmentBean.setOnboardingDeviceModel(onboardingDeviceModel);
        }
    }
}
