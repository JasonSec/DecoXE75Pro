package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.LocalOnlyModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.List;
import rd.b;

public class CameraSecurityAnalysisBean {
    @SerializedName("camera_list_statistics")
    private ClientListStaticsBean cameraListStatistics;
    @SerializedName("home_mode")
    private ModeAnalysisBean homeMode;
    @SerializedName("local_mode")
    private ModeAnalysisBean localMode;
    private String mode;
    private SaveResultType saveResult;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CameraSecurityStatus {
        public static final String DEFAULT = "default";
        public static final String OFF = "off";
        public static final String ON = "on";
    }

    public static class ModeAnalysisBean {
        @SerializedName("auto_block_enable")
        private Boolean autoBlockEnable;
        private Boolean blocked;
        @SerializedName("camera_list_statistics")
        private ClientListStaticsBean cameraListStatistics;
        private Boolean enable;
        @SerializedName("quit_type")
        private String quitType;
        private SaveResultType saveResult;
        private String status;
        @SerializedName("timing_block")
        private TimeBlockBean timingBlock;
        @SerializedName("timing_block_enable")
        private Boolean timingBlockEnable;
        @SerializedName("trigger_client_count")
        private Integer triggerClientCount;

        public ModeAnalysisBean() {
        }

        public ModeAnalysisBean(HomeModeBean homeModeBean) {
            if (homeModeBean != null) {
                this.status = getHomeModeStatus(homeModeBean);
                this.blocked = Boolean.valueOf("blocked".equals(homeModeBean.getStatus()));
                this.cameraListStatistics = CameraSecurityAnalysisBean.generateClientListStatics(homeModeBean.getCameraList());
                this.timingBlockEnable = Boolean.valueOf(getTimeBlockStatus(homeModeBean));
                this.autoBlockEnable = Boolean.valueOf(getAutoBlockStatus(homeModeBean));
            }
        }

        public ModeAnalysisBean(HomeModeBean homeModeBean, boolean z10) {
            if (homeModeBean != null) {
                this.timingBlock = homeModeBean.getTimingBlock();
                this.triggerClientCount = Integer.valueOf(getAutoBlockClientLength(homeModeBean.getAutoBlock()));
                this.cameraListStatistics = CameraSecurityAnalysisBean.generateClientListStatics(homeModeBean.getCameraList());
                this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
            }
        }

        public ModeAnalysisBean(LocalOnlyModeBean localOnlyModeBean) {
            if (localOnlyModeBean != null) {
                this.status = getLocalOnlyStatus(localOnlyModeBean);
                this.cameraListStatistics = CameraSecurityAnalysisBean.generateClientListStatics(localOnlyModeBean.getCameraList());
            }
        }

        public ModeAnalysisBean(TimeBlockBean timeBlockBean, boolean z10) {
            this.timingBlock = timeBlockBean;
            this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
        }

        public ModeAnalysisBean(String str) {
            this.quitType = str;
        }

        public ModeAnalysisBean(boolean z10, boolean z11) {
            this.status = z10 ? "block" : "unblock";
            this.saveResult = z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
        }

        private int getAutoBlockClientLength(AutoBlockBean autoBlockBean) {
            if (autoBlockBean == null || autoBlockBean.getTriggerClientList() == null) {
                return 0;
            }
            return autoBlockBean.getTriggerClientList().size();
        }

        private boolean getAutoBlockStatus(HomeModeBean homeModeBean) {
            return (homeModeBean.getAutoBlock() == null || homeModeBean.getAutoBlock().getTriggerClientList() == null || homeModeBean.getAutoBlock().getTriggerClientList().isEmpty()) ? false : true;
        }

        private String getHomeModeStatus(HomeModeBean homeModeBean) {
            return (homeModeBean.getCameraList() == null || homeModeBean.getCameraList().isEmpty()) ? "default" : homeModeBean.isTimeBlockOff() ? "off" : "on";
        }

        private String getLocalOnlyStatus(LocalOnlyModeBean localOnlyModeBean) {
            return (localOnlyModeBean.getCameraList() == null || localOnlyModeBean.getCameraList().isEmpty()) ? "default" : (localOnlyModeBean.isEnable() == null || !localOnlyModeBean.isEnable().booleanValue()) ? "off" : "on";
        }

        private boolean getTimeBlockStatus(HomeModeBean homeModeBean) {
            return (homeModeBean.getTimingBlock() == null || homeModeBean.getTimingBlock().getEnable() == null || !homeModeBean.getTimingBlock().getEnable().booleanValue()) ? false : true;
        }

        public ClientListStaticsBean getCameraListStatistics() {
            return this.cameraListStatistics;
        }

        public String getQuitType() {
            return this.quitType;
        }

        public SaveResultType getSaveResult() {
            return this.saveResult;
        }

        public String getStatus() {
            return this.status;
        }

        public TimeBlockBean getTimingBlock() {
            return this.timingBlock;
        }

        public int getTriggerClientCount() {
            Integer num = this.triggerClientCount;
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }

        public boolean isAutoBlockEnable() {
            return this.autoBlockEnable.booleanValue();
        }

        public boolean isBlocked() {
            return this.blocked.booleanValue();
        }

        public Boolean isEnable() {
            return this.enable;
        }

        public boolean isTimingBlockEnable() {
            return this.timingBlockEnable.booleanValue();
        }

        public void setAutoBlockEnable(boolean z10) {
            this.autoBlockEnable = Boolean.valueOf(z10);
        }

        public void setBlocked(boolean z10) {
            this.blocked = Boolean.valueOf(z10);
        }

        public void setCameraListStatistics(ClientListStaticsBean clientListStaticsBean) {
            this.cameraListStatistics = clientListStaticsBean;
        }

        public void setEnable(boolean z10) {
            this.enable = Boolean.valueOf(z10);
        }

        public void setQuitType(String str) {
            this.quitType = str;
        }

        public void setSaveResult(SaveResultType saveResultType) {
            this.saveResult = saveResultType;
        }

        public void setSaveStatus(boolean z10) {
            this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setTimingBlock(TimeBlockBean timeBlockBean) {
            this.timingBlock = timeBlockBean;
        }

        public void setTimingBlockEnable(boolean z10) {
            this.timingBlockEnable = Boolean.valueOf(z10);
        }

        public void setTriggerClientCount(int i10) {
            this.triggerClientCount = Integer.valueOf(i10);
        }

        @NonNull
        public String toString() {
            return b.a().z(this);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface QuitType {
        public static final String ADD_CAMERA = "addCamara";
        public static final String AUTO_BLOCK = "autoBlock";
        public static final String SET_BLOCK_TIME = "setBlockTime";
        public static final String TIMING_BLOCK = "timingBlock";
    }

    public CameraSecurityAnalysisBean() {
    }

    public CameraSecurityAnalysisBean(CameraSecurityBean cameraSecurityBean) {
        if (cameraSecurityBean != null) {
            this.homeMode = new ModeAnalysisBean(cameraSecurityBean.getHomeMode());
            this.localMode = new ModeAnalysisBean(cameraSecurityBean.getLocalOnlyMode());
        }
    }

    public CameraSecurityAnalysisBean(List<CameraClientBean> list, boolean z10) {
        this.cameraListStatistics = generateClientListStatics(list);
        this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
    }

    public CameraSecurityAnalysisBean(boolean z10, List<CameraClientBean> list, boolean z11) {
        this.mode = z10 ? "home" : ImagesContract.LOCAL;
        this.cameraListStatistics = generateClientListStatics(list);
        this.saveResult = z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
    }

    /* access modifiers changed from: private */
    public static ClientListStaticsBean generateClientListStatics(List<CameraClientBean> list) {
        int i10;
        String str;
        if (list == null) {
            return null;
        }
        ClientListStaticsBean clientListStaticsBean = new ClientListStaticsBean();
        HashMap hashMap = new HashMap();
        for (CameraClientBean next : list) {
            if (!hashMap.containsKey(next.getClientType()) || hashMap.get(next.getClientType()) == null) {
                str = next.getClientType();
                i10 = 1;
            } else {
                Integer num = (Integer) hashMap.get(next.getClientType());
                str = next.getClientType();
                i10 = Integer.valueOf((num == null ? 0 : num.intValue()) + 1);
            }
            hashMap.put(str, i10);
        }
        Integer num2 = (Integer) hashMap.get(EnumTMPClientType.PHONE.toString());
        if (num2 != null) {
            clientListStaticsBean.setPhoneCount(num2.intValue());
        }
        Integer num3 = (Integer) hashMap.get(EnumTMPClientType.PC.toString());
        if (num3 != null) {
            clientListStaticsBean.setPcCount(num3.intValue());
        }
        Integer num4 = (Integer) hashMap.get(EnumTMPClientType.TABLET.toString());
        if (num4 != null) {
            clientListStaticsBean.setTabletCount(num4.intValue());
        }
        Integer num5 = (Integer) hashMap.get(EnumTMPClientType.ENTERTAINMENT.toString());
        if (num5 != null) {
            clientListStaticsBean.setEntertainmentCount(num5.intValue());
        }
        Integer num6 = (Integer) hashMap.get(EnumTMPClientType.IOT_DEVICE.toString());
        if (num6 != null) {
            clientListStaticsBean.setIotDeviceCount(num6.intValue());
        }
        Integer num7 = (Integer) hashMap.get(EnumTMPClientType.OTHER.toString());
        if (num7 != null) {
            clientListStaticsBean.setOtherCount(num7.intValue());
        }
        return clientListStaticsBean;
    }

    public ClientListStaticsBean getCameraListStatistics() {
        return this.cameraListStatistics;
    }

    public ModeAnalysisBean getHomeMode() {
        return this.homeMode;
    }

    public ModeAnalysisBean getLocalMode() {
        return this.localMode;
    }

    public String getMode() {
        return this.mode;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setCameraListStatistics(ClientListStaticsBean clientListStaticsBean) {
        this.cameraListStatistics = clientListStaticsBean;
    }

    public void setHomeMode(ModeAnalysisBean modeAnalysisBean) {
        this.homeMode = modeAnalysisBean;
    }

    public void setLocalMode(ModeAnalysisBean modeAnalysisBean) {
        this.localMode = modeAnalysisBean;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
