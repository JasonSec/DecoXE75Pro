package com.tplink.apps.network.kasa.bean;

import android.text.TextUtils;
import com.tplink.apps.network.kasa.base.common.DeviceCategory;
import com.tplink.apps.network.kasa.base.common.DeviceCipher;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceNewFeature;
import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.base.common.DiscoveryType;
import com.tplink.apps.network.kasa.base.common.NetworkType;
import com.tplink.apps.network.kasa.base.common.OnboardingSource;
import com.tplink.apps.network.kasa.base.common.OnboardingStatus;
import com.tplink.apps.network.kasa.base.common.PowerSource;
import com.tplink.apps.network.kasa.base.common.Protocol;
import com.tplink.apps.network.kasa.base.common.QuickResponseFile;
import com.tplink.apps.network.kasa.util.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DeviceContextImpl implements DeviceContext, Serializable {
    private static final long serialVersionUID = 1;
    private Long accountId;
    private String accountRegion;
    private Integer addressLength;
    private Boolean ans;
    private String appServerUrl;
    private Integer batteryLevel;
    private String bleDeviceAddress;
    private String boundEmail;
    private transient Map<String, DeviceContextImpl> childDevices;
    private Integer cloudStatus;
    private transient Integer cloudTTL;
    private Date createdOn;
    private String deviceAddress;
    private String deviceAlias;
    private DeviceCategory deviceCategory;
    private DeviceCipher deviceCipher;
    private String deviceData;
    private String deviceId;
    private String deviceKey;
    private String deviceModel;
    private String deviceName;
    private DeviceNewFeature deviceNewFeature;
    private String deviceServer;
    private DeviceState deviceState;
    private String deviceToken;
    private String deviceType;
    private Integer endPoint;
    private String environment;
    private String firmwareId;
    private String hardwareId;
    private String hardwareVersion;

    /* renamed from: id  reason: collision with root package name */
    private Long f44228id;
    private String ipAddress;
    private Boolean isBleSupport;
    private Boolean isBoundToCloud;
    private Boolean isKlap;
    private Boolean isLocal;
    private Boolean isParent;
    private Boolean isRemote;
    private Boolean isSameRegion;
    private Boolean isSupportIntLocation;
    private Integer klapVer;
    private Integer lnk_on;
    private transient Integer localTTL;
    private String manufacturer;
    private String model;
    private NetworkType networkType;
    private String oemId;
    private Long onboardedOn;
    private OnboardingSource onboardingSource;
    private OnboardingStatus onboardingStatus;
    private DeviceContextImpl parentDeviceContext;
    private String password;
    private PowerSource powerSource;
    private transient Protocol protocol;
    private List<QuickResponseFile> quickResponseFiles;
    private String region;
    private Integer role;
    private Integer rssi;
    private String serialNo;
    private String softwareVersion;
    private String source;
    private String stub;
    private String terminalId;
    private Date updatedOn;
    private String username;
    private Map<String, DeviceContextImpl> virtualDevices;

    public static final class Builder {
        private String deviceAlias;
        private DeviceCategory deviceCategory;
        private String deviceId;
        private String deviceModel;
        private String deviceToken;
        private String deviceType;
        private String hardwareVersion;
        private String model;
        private DeviceContextImpl parentDeviceContext;

        public DeviceContextImpl build() {
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            deviceContextImpl.setDeviceId(this.deviceId);
            deviceContextImpl.setDeviceType(this.deviceType);
            deviceContextImpl.setDeviceAlias(this.deviceAlias);
            deviceContextImpl.setDeviceCategory(this.deviceCategory);
            deviceContextImpl.setDeviceModel(this.deviceModel);
            deviceContextImpl.setModel(this.model);
            deviceContextImpl.setHardwareVersion(this.hardwareVersion);
            deviceContextImpl.setParentDeviceContext(this.parentDeviceContext);
            deviceContextImpl.setDeviceToken(this.deviceToken);
            return deviceContextImpl;
        }

        public Builder deviceAlias(String str) {
            this.deviceAlias = str;
            return this;
        }

        public Builder deviceCategory(DeviceCategory deviceCategory2) {
            this.deviceCategory = deviceCategory2;
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder deviceModel(String str) {
            this.deviceModel = str;
            return this;
        }

        public Builder deviceToken(String str) {
            this.deviceToken = str;
            return this;
        }

        public Builder deviceType(String str) {
            this.deviceType = str;
            return this;
        }

        public Builder hardwareVersion(String str) {
            this.hardwareVersion = str;
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder parent(DeviceContextImpl deviceContextImpl) {
            return parentDeviceContext(deviceContextImpl);
        }

        public Builder parentDeviceContext(DeviceContextImpl deviceContextImpl) {
            this.parentDeviceContext = deviceContextImpl;
            return this;
        }
    }

    private void ageVirtualDevices(DiscoveryType discoveryType, boolean z10) {
        HashMap hashMap = (HashMap) getVirtualDevices();
        if (hashMap != null && !hashMap.isEmpty()) {
            for (Map.Entry value : hashMap.entrySet()) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) value.getValue();
                if (discoveryType == DiscoveryType.CLOUD) {
                    deviceContextImpl.setIsRemote(Boolean.valueOf(z10));
                } else if (discoveryType == DiscoveryType.LOCAL) {
                    deviceContextImpl.setIsLocal(Boolean.valueOf(z10));
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private DeviceContext getDevice(Map<String, DeviceContext> map, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Map.Entry next : map.entrySet()) {
            DeviceContext deviceContext = (DeviceContext) next.getValue();
            if (str.equals((String) next.getKey())) {
                return deviceContext;
            }
        }
        return null;
    }

    public Boolean ageDevice(DiscoveryType discoveryType) {
        DiscoveryType discoveryType2 = DiscoveryType.CLOUD;
        if (discoveryType == discoveryType2) {
            if (this.cloudTTL == null) {
                this.cloudTTL = 0;
            }
            Integer valueOf = Integer.valueOf(this.cloudTTL.intValue() - 1);
            this.cloudTTL = valueOf;
            if (valueOf.intValue() < 0) {
                setIsRemote(Boolean.FALSE);
            }
            return Boolean.FALSE;
        }
        discoveryType2 = DiscoveryType.LOCAL;
        if (discoveryType == discoveryType2) {
            if (this.localTTL == null) {
                this.localTTL = 0;
            }
            Integer valueOf2 = Integer.valueOf(this.localTTL.intValue() - 1);
            this.localTTL = valueOf2;
            if (valueOf2.intValue() < 0) {
                setIsLocal(Boolean.FALSE);
            }
        }
        return Boolean.FALSE;
        ageVirtualDevices(discoveryType2, false);
        return Boolean.TRUE;
    }

    public DeviceContext clone() {
        DeviceContextImpl newInstance = newInstance();
        copy(newInstance, this);
        return newInstance;
    }

    public void copy(DeviceContextImpl deviceContextImpl, DeviceContextImpl deviceContextImpl2) {
        deviceContextImpl.setModel(deviceContextImpl2.getModel());
        deviceContextImpl.setDeviceModel(deviceContextImpl2.getDeviceModel());
        deviceContextImpl.setId(deviceContextImpl2.getId());
        deviceContextImpl.setAccountId(deviceContextImpl2.getAccountId());
        deviceContextImpl.setDeviceAlias(deviceContextImpl2.getDeviceAlias());
        deviceContextImpl.setHardwareId(deviceContextImpl2.getHardwareId());
        deviceContextImpl.setFirmwareId(deviceContextImpl2.getFirmwareId());
        deviceContextImpl.setHardwareVersion(deviceContextImpl2.getHardwareVersion());
        deviceContextImpl.setSoftwareVersion(deviceContextImpl2.getSoftwareVersion());
        deviceContextImpl.setOemId(deviceContextImpl2.getOemId());
        deviceContextImpl.setDeviceData(deviceContextImpl2.getDeviceData());
        deviceContextImpl.setDeviceAlias(deviceContextImpl2.getDeviceAlias());
        deviceContextImpl.setDeviceName(deviceContextImpl2.getDeviceName());
        deviceContextImpl.setAppServerUrl(deviceContextImpl2.getAppServerUrl());
        deviceContextImpl.setBoundEmail(deviceContextImpl2.getBoundEmail());
        deviceContextImpl.setDeviceKey(deviceContextImpl2.getDeviceKey());
        deviceContextImpl.setStub(deviceContextImpl2.getStub());
        deviceContextImpl.setDeviceId(deviceContextImpl2.getDeviceId());
        deviceContextImpl.setDeviceType(deviceContextImpl2.getDeviceType());
        deviceContextImpl.setIPAddress(deviceContextImpl2.getIPAddress());
        deviceContextImpl.setUsername(deviceContextImpl2.getUsername());
        deviceContextImpl.setPassword(deviceContextImpl2.getPassword());
        deviceContextImpl.setDeviceAddress(deviceContextImpl2.getDeviceAddress());
        deviceContextImpl.setSource(deviceContextImpl2.getSource());
        deviceContextImpl.setDeviceToken(deviceContextImpl2.getDeviceToken());
        deviceContextImpl.setProtocol(deviceContextImpl2.getProtocol());
        deviceContextImpl.setIsBoundToCloud(deviceContextImpl2.isBoundToCloud());
        deviceContextImpl.setIsLocal(deviceContextImpl2.isLocal());
        deviceContextImpl.setIsRemote(deviceContextImpl2.isRemote());
        deviceContextImpl.setCloudTTL(deviceContextImpl2.getCloudTTL());
        deviceContextImpl.setLocalTTL(deviceContextImpl2.getLocalTTL());
        deviceContextImpl.setIsSameRegion(deviceContextImpl2.isSameRegion());
        deviceContextImpl.setIsParent(deviceContextImpl2.isParent());
        deviceContextImpl.setRole(deviceContextImpl2.getRole());
        deviceContextImpl.setCloudStatus(deviceContextImpl2.getCloudStatus());
        deviceContextImpl.setRSSI(deviceContextImpl2.getRSSI());
        deviceContextImpl.setEndPoint(deviceContextImpl2.getEndPoint());
        deviceContextImpl.setAddressLength(deviceContextImpl2.getAddressLength());
        deviceContextImpl.setNetworkType(deviceContextImpl2.getNetworkType());
        deviceContextImpl.setDeviceCategory(deviceContextImpl2.getDeviceCategory());
        deviceContextImpl.setDeviceServer(deviceContextImpl2.getDeviceServer());
        deviceContextImpl.setCreatedOn(deviceContextImpl2.getCreatedOn());
        deviceContextImpl.setUpdatedOn(deviceContextImpl2.getUpdatedOn());
        deviceContextImpl.setManufacturer(deviceContextImpl2.getManufacturer());
        deviceContextImpl.setSerialNo(deviceContextImpl2.getSerialNo());
        deviceContextImpl.setTerminalId(deviceContextImpl2.getTerminalId());
        deviceContextImpl.setEnvironment(deviceContextImpl2.getEnvironment());
        deviceContextImpl.setVirtualDevices(deviceContextImpl2.getVirtualDevices());
        deviceContextImpl.setOnboardingStatus(deviceContextImpl2.getOnboardingStatus());
        deviceContextImpl.setOnboardedOn(deviceContextImpl2.getOnboardedOn());
        deviceContextImpl.setPowerSource(deviceContextImpl2.getPowerSource());
        deviceContextImpl.setBatteryLevel(deviceContextImpl2.getBatteryLevel());
        deviceContextImpl.setOnboardingSource(deviceContextImpl2.getOnboardingSource());
        deviceContextImpl.setDeviceCipher(deviceContextImpl2.getDeviceCipher());
        deviceContextImpl.setDeviceNewFeature(deviceContextImpl2.getDeviceNewFeature());
        deviceContextImpl.setIsSupportIntLocation(deviceContextImpl2.isSupportIntLocation());
        if (deviceContextImpl2.getDeviceState() != null) {
            deviceContextImpl.setDeviceState(deviceContextImpl2.getDeviceState().clone());
        }
        if (deviceContextImpl2.getParentDeviceContext() != null) {
            deviceContextImpl.setParentDeviceContext(deviceContextImpl2.getParentDeviceContext().clone());
        }
        deviceContextImpl.setKlap(deviceContextImpl2.getKlap());
        deviceContextImpl.setKlapVer(deviceContextImpl2.getKlapVer());
        deviceContextImpl.setANS(deviceContextImpl2.getANS());
        deviceContextImpl.setLnkOn(deviceContextImpl2.getLnkOn());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof DeviceContext)) {
            return false;
        }
        DeviceContext deviceContext = (DeviceContext) obj;
        if (g.Z(deviceContext.getDeviceId())) {
            return false;
        }
        return deviceContext.getDeviceId().equals(getDeviceId());
    }

    public Boolean getANS() {
        return this.ans;
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public String getAccountRegion() {
        return this.accountRegion;
    }

    public Integer getAddressLength() {
        return this.addressLength;
    }

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public String getBleAddress() {
        return this.bleDeviceAddress;
    }

    public String getBoundEmail() {
        return this.boundEmail;
    }

    public List<DeviceContext> getChildDevices() {
        Map<String, DeviceContextImpl> map = this.childDevices;
        if (map == null) {
            return null;
        }
        return new ArrayList(map.values());
    }

    public Integer getCloudStatus() {
        return this.cloudStatus;
    }

    public Integer getCloudTTL() {
        return this.cloudTTL;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    public String getDeviceAlias() {
        return this.deviceAlias;
    }

    public DeviceCategory getDeviceCategory() {
        return this.deviceCategory;
    }

    public DeviceCipher getDeviceCipher() {
        return this.deviceCipher;
    }

    public String getDeviceData() {
        return this.deviceData;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceKey() {
        return this.deviceKey;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public DeviceNewFeature getDeviceNewFeature() {
        return this.deviceNewFeature;
    }

    public String getDeviceServer() {
        return this.deviceServer;
    }

    public DeviceState getDeviceState() {
        return this.deviceState;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public Integer getEndPoint() {
        return this.endPoint;
    }

    public String getEnvironment() {
        return this.environment;
    }

    public String getFirmwareId() {
        return this.firmwareId;
    }

    public String getHardwareId() {
        return this.hardwareId;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public String getIPAddress() {
        return this.ipAddress;
    }

    public Long getId() {
        return this.f44228id;
    }

    public Boolean getKlap() {
        Boolean bool = this.isKlap;
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    public Integer getKlapVer() {
        return this.klapVer;
    }

    public DeviceContextImpl getLightweightDeviceContext() {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setAppServerUrl(getAppServerUrl());
        deviceContextImpl.setDeviceId(getDeviceId());
        deviceContextImpl.setDeviceType(getDeviceType());
        deviceContextImpl.setModel(getModel());
        deviceContextImpl.setDeviceModel(getDeviceModel());
        deviceContextImpl.setHardwareVersion(getHardwareVersion());
        deviceContextImpl.setSerialNo(getSerialNo());
        DeviceContextImpl deviceContextImpl2 = this.parentDeviceContext;
        if (deviceContextImpl2 != null) {
            deviceContextImpl.setParentDeviceContext(deviceContextImpl2.getLightweightDeviceContext());
        }
        return deviceContextImpl;
    }

    public Integer getLnkOn() {
        return this.lnk_on;
    }

    public Integer getLocalTTL() {
        return this.localTTL;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public NetworkType getNetworkType() {
        return this.networkType;
    }

    public String getOemId() {
        return this.oemId;
    }

    public Long getOnboardedOn() {
        return this.onboardedOn;
    }

    public OnboardingSource getOnboardingSource() {
        return this.onboardingSource;
    }

    public OnboardingStatus getOnboardingStatus() {
        return this.onboardingStatus;
    }

    public DeviceContextImpl getParentDeviceContext() {
        return this.parentDeviceContext;
    }

    public String getPassword() {
        return this.password;
    }

    public PowerSource getPowerSource() {
        return this.powerSource;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public List<QuickResponseFile> getQuickResponseFiles() {
        return this.quickResponseFiles;
    }

    public Integer getRSSI() {
        return this.rssi;
    }

    public String getRegion() {
        return this.region;
    }

    public Integer getRole() {
        return this.role;
    }

    public String getSerialNo() {
        return this.serialNo;
    }

    public String getSoftwareVersion() {
        return this.softwareVersion;
    }

    public String getSource() {
        return this.source;
    }

    public String getStub() {
        return this.stub;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public String getUsername() {
        return this.username;
    }

    public Map<String, ? extends DeviceContext> getVirtualDevices() {
        return this.virtualDevices;
    }

    public int hashCode() {
        String str = this.deviceId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public Boolean isBleSupport() {
        return this.isBleSupport;
    }

    public Boolean isBoundToCloud() {
        return this.isBoundToCloud;
    }

    public Boolean isDeviceOnline() {
        boolean z10 = false;
        if (g.J(isLocal(), false) || g.J(isRemote(), false)) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    public Boolean isLocal() {
        return this.isLocal;
    }

    public Boolean isParent() {
        return this.isParent;
    }

    public Boolean isRemote() {
        return this.isRemote;
    }

    public Boolean isSameRegion() {
        return this.isSameRegion;
    }

    public Boolean isSupportIntLocation() {
        return this.isSupportIntLocation;
    }

    public DeviceContextImpl mergeFrom(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return this;
        }
        if (deviceContextImpl.isLocal() != null) {
            setIsLocal(deviceContextImpl.isLocal());
        }
        if (deviceContextImpl.isRemote() != null) {
            setIsRemote(deviceContextImpl.isRemote());
        }
        if (deviceContextImpl.isBoundToCloud() != null) {
            setIsBoundToCloud(deviceContextImpl.isBoundToCloud());
        }
        if (deviceContextImpl.getCloudStatus() != null) {
            setCloudStatus(deviceContextImpl.getCloudStatus());
        }
        if (deviceContextImpl.getLocalTTL() != null) {
            setLocalTTL(deviceContextImpl.getLocalTTL());
        }
        if (deviceContextImpl.getCloudTTL() != null) {
            setCloudTTL(deviceContextImpl.getCloudTTL());
        }
        if (!g.Z(deviceContextImpl.getIPAddress())) {
            setIPAddress(deviceContextImpl.getIPAddress());
        }
        if (deviceContextImpl.getDeviceAlias() != null) {
            setDeviceAlias(deviceContextImpl.getDeviceAlias());
        }
        if (deviceContextImpl.getFirmwareId() != null) {
            setFirmwareId(deviceContextImpl.getFirmwareId());
        }
        if (deviceContextImpl.getNetworkType() != null) {
            setNetworkType(deviceContextImpl.getNetworkType());
        }
        if (deviceContextImpl.getSoftwareVersion() != null) {
            setSoftwareVersion(deviceContextImpl.getSoftwareVersion());
        }
        if (deviceContextImpl.getDeviceName() != null) {
            setDeviceName(deviceContextImpl.getDeviceName());
        }
        if (deviceContextImpl.getAppServerUrl() != null) {
            setAppServerUrl(deviceContextImpl.getAppServerUrl());
        }
        if (deviceContextImpl.isSameRegion() != null) {
            setIsSameRegion(deviceContextImpl.isSameRegion());
        }
        if (deviceContextImpl.getProtocol() != null) {
            setProtocol(deviceContextImpl.getProtocol());
        }
        if (deviceContextImpl.getRSSI() != null) {
            setRSSI(deviceContextImpl.getRSSI());
        }
        if (deviceContextImpl.getUsername() != null) {
            setUsername(deviceContextImpl.getUsername());
        }
        if (deviceContextImpl.getPassword() != null) {
            setPassword(deviceContextImpl.getPassword());
        }
        if (deviceContextImpl.getDeviceModel() != null) {
            setDeviceModel(deviceContextImpl.getDeviceModel());
        }
        if (deviceContextImpl.getModel() != null) {
            setModel(deviceContextImpl.getModel());
        }
        if (deviceContextImpl.getDeviceType() != null) {
            setDeviceType(deviceContextImpl.getDeviceType());
        }
        if (deviceContextImpl.getDeviceId() != null) {
            setDeviceId(deviceContextImpl.getDeviceId());
        }
        if (deviceContextImpl.getDeviceToken() != null) {
            setDeviceToken(deviceContextImpl.getDeviceToken());
        }
        if (deviceContextImpl.getDeviceCategory() != null) {
            setDeviceCategory(deviceContextImpl.getDeviceCategory());
        }
        if (deviceContextImpl.getDeviceServer() != null) {
            setDeviceServer(deviceContextImpl.getDeviceServer());
        }
        if (deviceContextImpl.getBoundEmail() != null) {
            setBoundEmail(deviceContextImpl.getBoundEmail());
        }
        if (deviceContextImpl.getOemId() != null) {
            setOemId(deviceContextImpl.getOemId());
        }
        if (deviceContextImpl.getManufacturer() != null) {
            setManufacturer(deviceContextImpl.getManufacturer());
        }
        if (deviceContextImpl.getSerialNo() != null) {
            setSerialNo(deviceContextImpl.getSerialNo());
        }
        if (deviceContextImpl.getTerminalId() != null) {
            setTerminalId(deviceContextImpl.getTerminalId());
        }
        if (deviceContextImpl.getEnvironment() != null) {
            setEnvironment(deviceContextImpl.getEnvironment());
        }
        if (deviceContextImpl.getHardwareVersion() != null) {
            setHardwareVersion(deviceContextImpl.getHardwareVersion());
        }
        if (deviceContextImpl.getOnboardingStatus() != null) {
            setOnboardingStatus(deviceContextImpl.getOnboardingStatus());
        }
        if (deviceContextImpl.getOnboardedOn() != null) {
            setOnboardedOn(deviceContextImpl.getOnboardedOn());
        }
        if (deviceContextImpl.getPowerSource() != null) {
            setPowerSource(deviceContextImpl.getPowerSource());
        }
        if (deviceContextImpl.getBatteryLevel() != null) {
            setBatteryLevel(deviceContextImpl.getBatteryLevel());
        }
        if (deviceContextImpl.getOnboardingSource() != null) {
            setOnboardingSource(deviceContextImpl.getOnboardingSource());
        }
        if (deviceContextImpl.getDeviceCipher() != null) {
            setDeviceCipher(deviceContextImpl.getDeviceCipher());
        }
        if (deviceContextImpl.getParentDeviceContext() != null) {
            setParentDeviceContext(getParentDeviceContext() == null ? deviceContextImpl.getParentDeviceContext().clone() : getParentDeviceContext().mergeFrom(deviceContextImpl.getParentDeviceContext()));
        } else if (deviceContextImpl.isParent() != null) {
            setIsParent(deviceContextImpl.isParent());
        }
        if (deviceContextImpl.getDeviceState() != null) {
            if (getDeviceState() == null) {
                setDeviceState(deviceContextImpl.getDeviceState().clone());
            } else {
                getDeviceState().merge(deviceContextImpl.getDeviceState());
            }
        }
        if (deviceContextImpl.getVirtualDevices() != null && deviceContextImpl.getVirtualDevices().size() > 0) {
            Map virtualDevices2 = getVirtualDevices();
            if (virtualDevices2 == null) {
                virtualDevices2 = new HashMap();
                setVirtualDevices(virtualDevices2);
            }
            for (Map.Entry next : deviceContextImpl.getVirtualDevices().entrySet()) {
                DeviceContext deviceContext = (DeviceContext) next.getValue();
                DeviceContext device = getDevice(getVirtualDevices(), deviceContext.getDeviceKey());
                if (device == null) {
                    virtualDevices2.put(next.getKey(), deviceContext);
                } else {
                    ((DeviceContextImpl) device).mergeFrom((DeviceContextImpl) deviceContext);
                }
            }
        }
        if (!g.Z(deviceContextImpl.getBoundEmail())) {
            setBoundEmail(deviceContextImpl.getBoundEmail());
        }
        if (deviceContextImpl.getKlap() != null) {
            setKlap(deviceContextImpl.getKlap());
        }
        if (deviceContextImpl.getKlapVer() != null) {
            setKlapVer(deviceContextImpl.getKlapVer());
        }
        if (deviceContextImpl.getANS() != null) {
            setANS(deviceContextImpl.getANS());
        }
        if (deviceContextImpl.getLnkOn() != null) {
            setLnkOn(deviceContextImpl.getLnkOn());
        }
        if (deviceContextImpl.getQuickResponseFiles() != null) {
            setQuickResponseFiles(deviceContextImpl.getQuickResponseFiles());
        }
        if (deviceContextImpl.getDeviceNewFeature() != null) {
            setDeviceNewFeature(deviceContextImpl.getDeviceNewFeature());
        }
        if (deviceContextImpl.isSupportIntLocation() != null) {
            setIsSupportIntLocation(deviceContextImpl.isSupportIntLocation());
        }
        if (deviceContextImpl.isBleSupport() != null) {
            setBleSupport(deviceContextImpl.isBleSupport());
        }
        if (deviceContextImpl.getBleAddress() != null) {
            setBleAddress(deviceContextImpl.getBleAddress());
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public DeviceContextImpl newInstance() {
        return new DeviceContextImpl();
    }

    public void setANS(Boolean bool) {
        this.ans = bool;
    }

    public DeviceContextImpl setAccountId(Long l10) {
        this.accountId = l10;
        return this;
    }

    public void setAccountRegion(String str) {
        this.accountRegion = str;
    }

    public DeviceContextImpl setAddressLength(Integer num) {
        this.addressLength = num;
        return this;
    }

    public DeviceContextImpl setAppServerUrl(String str) {
        this.appServerUrl = str;
        return this;
    }

    public void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public DeviceContextImpl setBleAddress(String str) {
        this.isBleSupport = Boolean.TRUE;
        this.bleDeviceAddress = str;
        return this;
    }

    public void setBleSupport(Boolean bool) {
        this.isBleSupport = bool;
    }

    public DeviceContextImpl setBoundEmail(String str) {
        this.boundEmail = str;
        return this;
    }

    public void setChildDevices(List<DeviceContext> list) {
        if (list == null) {
            this.childDevices = null;
            return;
        }
        this.childDevices = new LinkedHashMap();
        for (DeviceContext next : list) {
            this.childDevices.put(next.getDeviceId(), (DeviceContextImpl) next);
        }
    }

    public DeviceContextImpl setCloudStatus(Integer num) {
        this.cloudStatus = num;
        return this;
    }

    public void setCloudTTL(Integer num) {
        this.cloudTTL = num;
    }

    public DeviceContextImpl setCreatedOn(Date date) {
        this.createdOn = date;
        return this;
    }

    public DeviceContextImpl setDeviceAddress(String str) {
        this.deviceAddress = g.j(str);
        return this;
    }

    public DeviceContextImpl setDeviceAlias(String str) {
        this.deviceAlias = str;
        return this;
    }

    public DeviceContextImpl setDeviceCategory(DeviceCategory deviceCategory2) {
        this.deviceCategory = deviceCategory2;
        return this;
    }

    public DeviceContextImpl setDeviceCipher(DeviceCipher deviceCipher2) {
        this.deviceCipher = deviceCipher2;
        return this;
    }

    public DeviceContextImpl setDeviceData(String str) {
        this.deviceData = str;
        return this;
    }

    public DeviceContextImpl setDeviceId(String str) {
        this.deviceId = str;
        return this;
    }

    public DeviceContextImpl setDeviceKey(String str) {
        this.deviceKey = str;
        return this;
    }

    public DeviceContextImpl setDeviceModel(String str) {
        this.deviceModel = str;
        return this;
    }

    public DeviceContextImpl setDeviceName(String str) {
        this.deviceName = str;
        return this;
    }

    public void setDeviceNewFeature(DeviceNewFeature deviceNewFeature2) {
        this.deviceNewFeature = deviceNewFeature2;
    }

    public void setDeviceServer(String str) {
        this.deviceServer = str;
    }

    public DeviceContextImpl setDeviceState(DeviceState deviceState2) {
        this.deviceState = deviceState2;
        return this;
    }

    public DeviceContextImpl setDeviceToken(String str) {
        this.deviceToken = str;
        return this;
    }

    public DeviceContextImpl setDeviceType(String str) {
        this.deviceType = str;
        return this;
    }

    public DeviceContextImpl setEndPoint(Integer num) {
        this.endPoint = num;
        return this;
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public DeviceContextImpl setFirmwareId(String str) {
        this.firmwareId = str;
        return this;
    }

    public DeviceContextImpl setHardwareId(String str) {
        this.hardwareId = str;
        return this;
    }

    public DeviceContextImpl setHardwareVersion(String str) {
        this.hardwareVersion = str;
        return this;
    }

    public DeviceContextImpl setIPAddress(String str) {
        this.ipAddress = str;
        return this;
    }

    public void setId(Long l10) {
        this.f44228id = l10;
    }

    public DeviceContextImpl setIsBoundToCloud(Boolean bool) {
        if (bool != null) {
            this.isBoundToCloud = bool;
        }
        return this;
    }

    public DeviceContextImpl setIsLocal(Boolean bool) {
        if (bool != null) {
            this.isLocal = bool;
        }
        return this;
    }

    public DeviceContextImpl setIsParent(Boolean bool) {
        this.isParent = bool;
        return this;
    }

    public DeviceContextImpl setIsRemote(Boolean bool) {
        if (bool != null) {
            this.isRemote = bool;
        }
        return this;
    }

    public DeviceContextImpl setIsSameRegion(Boolean bool) {
        this.isSameRegion = bool;
        return this;
    }

    public DeviceContextImpl setIsSupportIntLocation(Boolean bool) {
        if (bool != null) {
            this.isSupportIntLocation = bool;
        }
        return this;
    }

    public DeviceContextImpl setKlap(Boolean bool) {
        this.isKlap = bool;
        return this;
    }

    public DeviceContextImpl setKlapVer(Integer num) {
        this.klapVer = num;
        return this;
    }

    public void setLnkOn(Integer num) {
        this.lnk_on = num;
    }

    public void setLocalTTL(Integer num) {
        this.localTTL = num;
    }

    public DeviceContextImpl setManufacturer(String str) {
        this.manufacturer = str;
        return this;
    }

    public DeviceContextImpl setModel(String str) {
        this.model = str;
        return this;
    }

    public DeviceContextImpl setNetworkType(NetworkType networkType2) {
        this.networkType = networkType2;
        return this;
    }

    public DeviceContextImpl setOemId(String str) {
        this.oemId = str;
        return this;
    }

    public void setOnboardedOn(Long l10) {
        this.onboardedOn = l10;
    }

    public void setOnboardingSource(OnboardingSource onboardingSource2) {
        this.onboardingSource = onboardingSource2;
    }

    public void setOnboardingStatus(OnboardingStatus onboardingStatus2) {
        this.onboardingStatus = onboardingStatus2;
    }

    public DeviceContext setParentDeviceContext(DeviceContext deviceContext) {
        this.parentDeviceContext = (DeviceContextImpl) deviceContext;
        return this;
    }

    public DeviceContextImpl setPassword(String str) {
        this.password = str;
        return this;
    }

    public void setPowerSource(PowerSource powerSource2) {
        this.powerSource = powerSource2;
    }

    public DeviceContextImpl setProtocol(Protocol protocol2) {
        this.protocol = protocol2;
        return this;
    }

    public void setQuickResponseFiles(List<QuickResponseFile> list) {
        this.quickResponseFiles = list;
    }

    public DeviceContextImpl setRSSI(Integer num) {
        this.rssi = num;
        return this;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public DeviceContextImpl setRole(Integer num) {
        this.role = num;
        return this;
    }

    public void setSerialNo(String str) {
        this.serialNo = str;
    }

    public DeviceContextImpl setSoftwareVersion(String str) {
        this.softwareVersion = str;
        return this;
    }

    public DeviceContextImpl setSource(String str) {
        this.source = str;
        return this;
    }

    public DeviceContextImpl setStub(String str) {
        this.stub = str;
        return this;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public DeviceContextImpl setUpdatedOn(Date date) {
        this.updatedOn = date;
        return this;
    }

    public DeviceContextImpl setUsername(String str) {
        this.username = str;
        return this;
    }

    public void setVirtualDevices(Map<String, ? extends DeviceContext> map) {
        this.virtualDevices = map;
    }
}
