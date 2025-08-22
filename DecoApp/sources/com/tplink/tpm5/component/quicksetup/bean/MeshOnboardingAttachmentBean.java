package com.tplink.tpm5.component.quicksetup.bean;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import java.io.Serializable;
import java.util.List;

public class MeshOnboardingAttachmentBean implements Serializable {
    private static final long serialVersionUID = 873609208276361987L;
    private EnumOperationMode appOnboardingMode;
    private List<DeviceTssBean> deviceTssResult;
    private ProviderExtraBean extraIsp;
    private boolean isAutoMeshGuide;
    private boolean isConnectedWifiModified;
    private boolean isDefaultBleOnBoarding;
    private boolean isEasyMeshAgentSetup;
    private boolean isEasyMeshSetup;
    private boolean isFastSwitchSetup;
    private boolean isMultiEasyMeshDevice;
    private boolean isPoEMode;
    private boolean isPreConnected;
    private boolean isReAddNewDevice;
    private boolean isReOnBoarding;
    private boolean isTlsBleDevice;
    private boolean isTssSyncGatewayConfigSetup;
    private MeshISPInfoBean ispInfoBean;
    private String manuallyGuideEntry;
    private OcrAnalyzeResult ocrAnalyzeResult;
    private OnboardingDeviceModel onboardingDeviceModel;
    private String preScanAddress;
    private List<String> preScanResult;
    private QsMasterResult qsMasterResult;
    private List<TssDeviceBean> tssDeviceList;

    public MeshOnboardingAttachmentBean(MeshISPInfoBean meshISPInfoBean) {
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_ROUTER;
        this.appOnboardingMode = enumOperationMode;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.ispInfoBean = meshISPInfoBean;
        this.onboardingDeviceModel = meshISPInfoBean.getIspDeviceModel();
        this.appOnboardingMode = enumOperationMode;
    }

    public MeshOnboardingAttachmentBean(OnboardingDeviceModel onboardingDeviceModel2) {
        this.appOnboardingMode = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.onboardingDeviceModel = onboardingDeviceModel2;
    }

    public MeshOnboardingAttachmentBean(OnboardingDeviceModel onboardingDeviceModel2, EnumOperationMode enumOperationMode) {
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.onboardingDeviceModel = onboardingDeviceModel2;
        this.appOnboardingMode = enumOperationMode;
    }

    public MeshOnboardingAttachmentBean(OnboardingDeviceModel onboardingDeviceModel2, EnumOperationMode enumOperationMode, boolean z10) {
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.onboardingDeviceModel = onboardingDeviceModel2;
        this.appOnboardingMode = enumOperationMode;
        this.isPoEMode = z10;
    }

    public MeshOnboardingAttachmentBean(OnboardingDeviceModel onboardingDeviceModel2, QsMasterResult qsMasterResult2) {
        this.appOnboardingMode = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.onboardingDeviceModel = onboardingDeviceModel2;
        this.qsMasterResult = qsMasterResult2;
    }

    public MeshOnboardingAttachmentBean(OnboardingDeviceModel onboardingDeviceModel2, List<String> list) {
        this.appOnboardingMode = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.onboardingDeviceModel = onboardingDeviceModel2;
        this.preScanResult = list;
    }

    public MeshOnboardingAttachmentBean(boolean z10, QsMasterResult qsMasterResult2) {
        this.appOnboardingMode = EnumOperationMode.MODE_ROUTER;
        this.isDefaultBleOnBoarding = false;
        this.isAutoMeshGuide = false;
        this.isFastSwitchSetup = false;
        this.isEasyMeshSetup = false;
        this.isMultiEasyMeshDevice = false;
        this.isEasyMeshAgentSetup = false;
        this.isReOnBoarding = true;
        this.qsMasterResult = qsMasterResult2;
        this.isReAddNewDevice = z10;
        this.onboardingDeviceModel = OnboardingDeviceModel.M5;
    }

    private boolean isIspDevice(String str) {
        ProviderExtraBean providerExtraBean = this.extraIsp;
        return providerExtraBean != null && str.equals(providerExtraBean.getProvider());
    }

    public EnumOperationMode getAppOnboardingMode() {
        EnumOperationMode enumOperationMode = this.appOnboardingMode;
        return enumOperationMode == null ? EnumOperationMode.MODE_ROUTER : enumOperationMode;
    }

    public List<DeviceTssBean> getDeviceTssResult() {
        return this.deviceTssResult;
    }

    public ProviderExtraBean getExtraIsp() {
        return this.extraIsp;
    }

    public MeshISPInfoBean getIspInfoBean() {
        return this.ispInfoBean;
    }

    public String getManuallyGuideEntry() {
        return this.manuallyGuideEntry;
    }

    public String getMasterDeviceColor() {
        QsMasterResult qsMasterResult2 = this.qsMasterResult;
        if (qsMasterResult2 != null) {
            return qsMasterResult2.getDeviceColor();
        }
        return null;
    }

    public OcrAnalyzeResult getOcrAnalyzeResult() {
        return this.ocrAnalyzeResult;
    }

    public OnboardingDeviceModel getOnboardingDeviceModel() {
        return this.onboardingDeviceModel;
    }

    public String getPreScanAddress() {
        return this.preScanAddress;
    }

    public List<String> getPreScanResult() {
        return this.preScanResult;
    }

    public QsMasterResult getQsMasterResult() {
        return this.qsMasterResult;
    }

    public List<TssDeviceBean> getTssDeviceList() {
        return this.tssDeviceList;
    }

    public boolean isAutoMeshGuide() {
        return this.isAutoMeshGuide;
    }

    public boolean isConnectedWifiModified() {
        return this.isConnectedWifiModified;
    }

    public boolean isDefaultBleOnBoarding() {
        return this.isDefaultBleOnBoarding;
    }

    public boolean isEasyMeshAgentSetup() {
        return this.isEasyMeshAgentSetup;
    }

    public boolean isEasyMeshSetup() {
        return this.isEasyMeshSetup;
    }

    public boolean isFastSwitchSetup() {
        return this.isFastSwitchSetup;
    }

    public boolean isMultiEasyMeshDevice() {
        return this.isMultiEasyMeshDevice;
    }

    public boolean isOnzDevice() {
        return isIspDevice("nzvdf") || isIspDevice("One NZ");
    }

    public boolean isPoEMode() {
        return this.isPoEMode;
    }

    public boolean isPreConnected() {
        return this.isPreConnected;
    }

    public boolean isReAddNewDevice() {
        return this.isReAddNewDevice;
    }

    public boolean isReOnBoarding() {
        return this.isReOnBoarding;
    }

    public boolean isTlsBleDevice() {
        return this.isTlsBleDevice;
    }

    public boolean isTssSetup() {
        List<DeviceTssBean> list = this.deviceTssResult;
        return list != null && !list.isEmpty();
    }

    public boolean isTssSyncGatewayConfigSetup() {
        return this.isTssSyncGatewayConfigSetup;
    }

    public boolean isTssV2Setup() {
        List<TssDeviceBean> list = this.tssDeviceList;
        return list != null && !list.isEmpty();
    }

    public void setAppOnboardingMode(EnumOperationMode enumOperationMode) {
        this.appOnboardingMode = enumOperationMode;
    }

    public void setAutoMeshGuide(boolean z10) {
        this.isAutoMeshGuide = z10;
    }

    public void setConnectedWifiModified(boolean z10) {
        this.isConnectedWifiModified = z10;
    }

    public void setDefaultBleOnBoarding(boolean z10) {
        this.isDefaultBleOnBoarding = z10;
    }

    public void setDeviceTssResult(List<DeviceTssBean> list) {
        this.deviceTssResult = list;
    }

    public void setEasyMeshAgentSetup(boolean z10) {
        this.isEasyMeshAgentSetup = z10;
    }

    public void setEasyMeshSetup(boolean z10) {
        this.isEasyMeshSetup = z10;
    }

    public void setExtraIsp(ProviderExtraBean providerExtraBean) {
        this.extraIsp = providerExtraBean;
    }

    public void setFastSwitchSetup(boolean z10) {
        this.isFastSwitchSetup = z10;
    }

    public void setIspInfoBean(MeshISPInfoBean meshISPInfoBean) {
        this.ispInfoBean = meshISPInfoBean;
    }

    public void setManuallyGuideEntry(String str) {
        this.manuallyGuideEntry = str;
    }

    public void setMultiEasyMeshDevice(boolean z10) {
        this.isMultiEasyMeshDevice = z10;
    }

    public void setOcrAnalyzeResult(OcrAnalyzeResult ocrAnalyzeResult2) {
        this.ocrAnalyzeResult = ocrAnalyzeResult2;
    }

    public void setOnboardingDeviceModel(OnboardingDeviceModel onboardingDeviceModel2) {
        this.onboardingDeviceModel = onboardingDeviceModel2;
    }

    public void setPoEMode(boolean z10) {
        this.isPoEMode = z10;
    }

    public void setPreConnected(boolean z10) {
        this.isPreConnected = z10;
    }

    public void setPreScanAddress(String str) {
        this.preScanAddress = str;
    }

    public void setPreScanResult(List<String> list) {
        this.preScanResult = list;
    }

    public void setQsMasterResult(QsMasterResult qsMasterResult2) {
        this.qsMasterResult = qsMasterResult2;
    }

    public void setReAddNewDevice(boolean z10) {
        this.isReAddNewDevice = z10;
    }

    public void setReOnBoarding(boolean z10) {
        this.isReOnBoarding = z10;
    }

    public void setTlsBleDevice(boolean z10) {
        this.isTlsBleDevice = z10;
    }

    public void setTssDeviceList(List<TssDeviceBean> list) {
        this.tssDeviceList = list;
    }

    public void setTssSyncGatewayConfigSetup(boolean z10) {
        this.isTssSyncGatewayConfigSetup = z10;
    }
}
