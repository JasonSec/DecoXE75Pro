package com.tplink.apps.network.kasa.base.common;

import com.tplink.apps.network.kasa.base.common.schema.Attributes;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Attributes(description = "Context of the device", title = "Device Context")
public interface DeviceContext {
    Boolean ageDevice(DiscoveryType discoveryType);

    DeviceContext clone();

    Boolean getANS();

    Long getAccountId();

    String getAccountRegion();

    Integer getAddressLength();

    String getAppServerUrl();

    Integer getBatteryLevel();

    String getBleAddress();

    String getBoundEmail();

    List<DeviceContext> getChildDevices();

    Integer getCloudStatus();

    Integer getCloudTTL();

    Date getCreatedOn();

    String getDeviceAddress();

    String getDeviceAlias();

    DeviceCategory getDeviceCategory();

    DeviceCipher getDeviceCipher();

    String getDeviceData();

    String getDeviceId();

    String getDeviceKey();

    String getDeviceModel();

    String getDeviceName();

    DeviceNewFeature getDeviceNewFeature();

    String getDeviceServer();

    DeviceState getDeviceState();

    String getDeviceToken();

    String getDeviceType();

    Integer getEndPoint();

    String getEnvironment();

    String getFirmwareId();

    String getHardwareId();

    String getHardwareVersion();

    String getIPAddress();

    Long getId();

    Boolean getKlap();

    Integer getKlapVer();

    DeviceContext getLightweightDeviceContext();

    Integer getLocalTTL();

    String getManufacturer();

    String getModel();

    NetworkType getNetworkType();

    String getOemId();

    Long getOnboardedOn();

    OnboardingSource getOnboardingSource();

    OnboardingStatus getOnboardingStatus();

    DeviceContext getParentDeviceContext();

    String getPassword();

    PowerSource getPowerSource();

    Protocol getProtocol();

    List<QuickResponseFile> getQuickResponseFiles();

    Integer getRSSI();

    String getRegion();

    Integer getRole();

    String getSerialNo();

    String getSoftwareVersion();

    String getSource();

    String getTerminalId();

    Date getUpdatedOn();

    String getUsername();

    @Deprecated
    Map<String, ? extends DeviceContext> getVirtualDevices();

    Boolean isBleSupport();

    Boolean isBoundToCloud();

    Boolean isDeviceOnline();

    Boolean isLocal();

    Boolean isParent();

    Boolean isRemote();

    Boolean isSameRegion();

    Boolean isSupportIntLocation();
}
