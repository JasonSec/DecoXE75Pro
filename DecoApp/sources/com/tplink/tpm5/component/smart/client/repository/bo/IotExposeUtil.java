package com.tplink.tpm5.component.smart.client.repository.bo;

import com.google.gson.l;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.IotLockBean;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.data.iot.client.model.base.IotThermostatBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleLightBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleLockBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleSensorBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleSwitchBean;
import com.tplink.apps.data.iot.client.model.base.ble.BleThermostatBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueLightBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterLightBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterLockBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterSensorBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterSwitchBean;
import com.tplink.apps.data.iot.client.model.base.matter.MatterThermostatBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestSensorBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestThermostatBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraLightBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraLightStripBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraSensorBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraSwitchBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeLightBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeLockBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeSensorBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeSwitchBean;
import com.tplink.apps.data.iot.client.model.base.zigbee.ZigbeeThermostatBean;
import com.tplink.tpm5.component.smart.repository.x;

public class IotExposeUtil {

    /* renamed from: com.tplink.tpm5.component.smart.client.repository.bo.IotExposeUtil$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.client.repository.bo.IotExposeUtil.AnonymousClass1.<clinit>():void");
        }
    }

    public static <T> boolean iotFunctionCompare(T t10, T t11) {
        if ((t10 == null && t11 == null) || t10 == null) {
            return true;
        }
        return t10.equals(t11);
    }

    public static BaseIotDeviceBean parseIotDeviceBean(IotClientBean iotClientBean) {
        BaseIotDeviceBean baseIotDeviceBean = new BaseIotDeviceBean();
        if (iotClientBean != null) {
            baseIotDeviceBean.setIot_client_id(iotClientBean.getIot_client_id());
            baseIotDeviceBean.setModule(x.h(iotClientBean.getModule()));
            baseIotDeviceBean.setType_name(iotClientBean.getType_name());
            baseIotDeviceBean.setName(iotClientBean.getName());
            baseIotDeviceBean.setInet_status(x.m(iotClientBean.getInet_status()));
            baseIotDeviceBean.setBind_status(x.l(iotClientBean.getBind_status()));
            baseIotDeviceBean.setSpace_id(iotClientBean.getSpace_id());
            baseIotDeviceBean.setBrief_state(iotClientBean.getBrief_state());
            baseIotDeviceBean.setCategory(x.g(iotClientBean.getCategory()));
            baseIotDeviceBean.setSubcategory(iotClientBean.getSubcategory());
            baseIotDeviceBean.setTrigger_type(Integer.valueOf(iotClientBean.getTrigger_type() == null ? 0 : iotClientBean.getTrigger_type().intValue()));
            baseIotDeviceBean.setAvatar(iotClientBean.getAvatar());
            baseIotDeviceBean.setLinked_device_info(x.n(iotClientBean.getLinked_device_info()));
            baseIotDeviceBean.setClient_mesh(iotClientBean.getClient_mesh());
            baseIotDeviceBean.setGroup(x.i(iotClientBean.getGroup()));
            baseIotDeviceBean.setLinkPriorityBean(x.j(iotClientBean.getLinkPriorityBean()));
            baseIotDeviceBean.setEnableIsolation(iotClientBean.getEnableIsolation());
            baseIotDeviceBean.setInterfaceType(iotClientBean.getInterfaceType());
            baseIotDeviceBean.setAccessTime(iotClientBean.getAccessTime());
            baseIotDeviceBean.setSpeedLimit(x.o(iotClientBean.getSpeedLimit()));
            baseIotDeviceBean.setInnerStatus(x.c(iotClientBean.getInnerStatus()));
            if (iotClientBean.getDetail() != null) {
                baseIotDeviceBean.setDetail(new l().c(iotClientBean.getDetail().toString()));
            }
            if (iotClientBean.isFirstConnected() != null) {
                baseIotDeviceBean.setFirstConnected(iotClientBean.isFirstConnected());
            }
            if (iotClientBean.getBrand() != null) {
                baseIotDeviceBean.setBrand(iotClientBean.getBrand());
            }
            if (iotClientBean.getSystemVersion() != null) {
                baseIotDeviceBean.setSystemVersion(iotClientBean.getSystemVersion());
            }
            if (iotClientBean.getModel() != null) {
                baseIotDeviceBean.setModel(iotClientBean.getModel());
            }
            if (iotClientBean.getOnlineTime() != null) {
                baseIotDeviceBean.setOnlineTime(iotClientBean.getOnlineTime());
            }
            if (iotClientBean.getLastOnlineTime() != null) {
                baseIotDeviceBean.setLastOnlineTime(iotClientBean.getLastOnlineTime());
            }
        }
        return baseIotDeviceBean;
    }

    public static IotClientBean toIotDeviceBean(BaseIotDeviceBean baseIotDeviceBean) {
        IotClientBean iotClientBean;
        if (baseIotDeviceBean.getCategory() != null) {
            if (EnumIotModuleType.TPRA != x.w(baseIotDeviceBean.getModule()) && EnumIotModuleType.TAPO != x.w(baseIotDeviceBean.getModule())) {
                if (EnumIotModuleType.HUE != x.w(baseIotDeviceBean.getModule())) {
                    if (EnumIotModuleType.NEST != x.w(baseIotDeviceBean.getModule())) {
                        switch (AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType[baseIotDeviceBean.getCategory().ordinal()]) {
                            case 1:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotLightBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterLightBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleLightBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeLightBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            case 2:
                                iotClientBean = new IotLightStripBean(baseIotDeviceBean.getDetail());
                                break;
                            case 3:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotSwitchBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterSwitchBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleSwitchBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeSwitchBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            case 4:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotSensorBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterSensorBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleSensorBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeSensorBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            case 5:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotThermostatBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterThermostatBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleThermostatBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeThermostatBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            case 6:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotOccupancyTagBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterOccupancyTagBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleOccupancyTagBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeOccupancyTagBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            case 7:
                                if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.ZIGBEE)) {
                                    if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.BLE)) {
                                        if (baseIotDeviceBean.getModule() != x.h(EnumIotModuleType.MATTER)) {
                                            iotClientBean = new IotLockBean(baseIotDeviceBean.getDetail());
                                            break;
                                        } else {
                                            iotClientBean = new MatterLockBean(baseIotDeviceBean.getDetail());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleLockBean(baseIotDeviceBean.getDetail());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeLockBean(baseIotDeviceBean.getDetail());
                                    break;
                                }
                            default:
                                iotClientBean = new IotClientBean();
                                break;
                        }
                    } else {
                        int i10 = AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType[baseIotDeviceBean.getCategory().ordinal()];
                        iotClientBean = i10 != 4 ? i10 != 5 ? i10 != 6 ? new IotClientBean() : new NestOccupancyTagBean(baseIotDeviceBean.getDetail()) : new NestThermostatBean(baseIotDeviceBean.getDetail()) : new NestSensorBean(baseIotDeviceBean.getDetail());
                    }
                } else {
                    iotClientBean = EnumIotCategoryType.LIGHT == x.v(baseIotDeviceBean.getCategory()) ? new HueLightBean(baseIotDeviceBean.getDetail()) : EnumIotCategoryType.HUEBRIDGE == x.v(baseIotDeviceBean.getCategory()) ? new HueBridgeBean(baseIotDeviceBean.getDetail()) : new IotClientBean();
                }
            } else {
                int i11 = AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType[baseIotDeviceBean.getCategory().ordinal()];
                iotClientBean = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new IotClientBean() : new TpraSensorBean(baseIotDeviceBean.getDetail()) : new TpraSwitchBean(baseIotDeviceBean.getDetail()) : new TpraLightStripBean(baseIotDeviceBean.getDetail()) : new TpraLightBean(baseIotDeviceBean.getDetail());
            }
        } else {
            iotClientBean = new IotClientBean();
        }
        iotClientBean.setIot_client_id(baseIotDeviceBean.getIot_client_id());
        iotClientBean.setModule(x.w(baseIotDeviceBean.getModule()));
        iotClientBean.setType_name(baseIotDeviceBean.getType_name());
        iotClientBean.setName(baseIotDeviceBean.getName());
        iotClientBean.setInet_status(x.C(baseIotDeviceBean.getInet_status()));
        iotClientBean.setBind_status(x.B(baseIotDeviceBean.getBind_status()));
        iotClientBean.setSpace_id(baseIotDeviceBean.getSpace_id());
        iotClientBean.setBrief_state(baseIotDeviceBean.getBrief_state());
        iotClientBean.setCategory(x.v(baseIotDeviceBean.getCategory()));
        iotClientBean.setSubcategory(baseIotDeviceBean.getSubcategory());
        iotClientBean.setTrigger_type(Integer.valueOf(baseIotDeviceBean.getTrigger_type() == null ? 0 : baseIotDeviceBean.getTrigger_type().intValue()));
        iotClientBean.setAvatar(baseIotDeviceBean.getAvatar());
        iotClientBean.setLinked_device_info(x.F(baseIotDeviceBean.getLinked_device_info()));
        iotClientBean.setClient_mesh(baseIotDeviceBean.getClient_mesh());
        iotClientBean.setGroup(x.y(baseIotDeviceBean.getGroup()));
        iotClientBean.setLinkPriorityBean(x.A(baseIotDeviceBean.getLinkPriorityBean()));
        iotClientBean.setEnableIsolation(baseIotDeviceBean.getEnableIsolation());
        iotClientBean.setInterfaceType(baseIotDeviceBean.getInterfaceType());
        iotClientBean.setSpeedLimit(x.M(baseIotDeviceBean.getSpeedLimit()));
        iotClientBean.setAccessTime(baseIotDeviceBean.getAccessTime());
        iotClientBean.setInnerStatus(x.z(baseIotDeviceBean.getInnerStatus()));
        if (baseIotDeviceBean.getBrand() != null) {
            iotClientBean.setBrand(baseIotDeviceBean.getBrand());
        }
        if (baseIotDeviceBean.getSystemVersion() != null) {
            iotClientBean.setSystemVersion(baseIotDeviceBean.getSystemVersion());
        }
        if (baseIotDeviceBean.getModel() != null) {
            iotClientBean.setModel(baseIotDeviceBean.getModel());
        }
        if (baseIotDeviceBean.isFirstConnected() != null) {
            iotClientBean.setFirstConnected(baseIotDeviceBean.isFirstConnected());
        }
        if (baseIotDeviceBean.getOnlineTime() != null) {
            iotClientBean.setOnlineTime(baseIotDeviceBean.getOnlineTime());
        }
        if (baseIotDeviceBean.getLastOnlineTime() != null) {
            iotClientBean.setLastOnlineTime(baseIotDeviceBean.getLastOnlineTime());
        }
        return iotClientBean;
    }
}
