package com.tplink.apps.data.iot.client.model;

import com.google.gson.l;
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

public class c {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28403a;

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
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28403a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f28403a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iot.client.model.c.a.<clinit>():void");
        }
    }

    public static <T> boolean a(T t10, T t11) {
        if ((t10 == null && t11 == null) || t10 == null) {
            return true;
        }
        return t10.equals(t11);
    }

    public static a b(IotClientBean iotClientBean) {
        a aVar = new a();
        if (iotClientBean != null) {
            aVar.R(iotClientBean.getIot_client_id());
            aVar.W(iotClientBean.getModule());
            aVar.e0(iotClientBean.getType_name());
            aVar.X(iotClientBean.getName());
            aVar.O(iotClientBean.getInet_status());
            aVar.F(iotClientBean.getBind_status());
            aVar.Z(iotClientBean.getSpace_id());
            aVar.H(iotClientBean.getBrief_state());
            aVar.I(iotClientBean.getCategory());
            aVar.b0(iotClientBean.getSubcategory());
            aVar.d0(iotClientBean.getTrigger_type());
            aVar.E(iotClientBean.getAvatar());
            aVar.U(iotClientBean.getLinked_device_info());
            aVar.J(iotClientBean.getClient_mesh());
            aVar.N(iotClientBean.getGroup());
            aVar.T(iotClientBean.getLinkPriorityBean());
            aVar.L(iotClientBean.getEnableIsolation());
            aVar.Q(iotClientBean.getInterfaceType());
            aVar.D(iotClientBean.getAccessTime());
            aVar.a0(iotClientBean.getSpeedLimit());
            aVar.P(iotClientBean.getInnerStatus());
            if (iotClientBean.getDetail() != null) {
                aVar.K(new l().c(iotClientBean.getDetail().toString()));
            }
            if (iotClientBean.getBrand() != null) {
                aVar.G(iotClientBean.getBrand());
            }
            if (iotClientBean.getSystemVersion() != null) {
                aVar.c0(iotClientBean.getSystemVersion());
            }
            if (aVar.r() != null) {
                aVar.V(iotClientBean.getModel());
            }
            if (iotClientBean.isFirstConnected() != null) {
                aVar.M(iotClientBean.isFirstConnected());
            }
            if (iotClientBean.getOnlineTime() != null) {
                aVar.Y(iotClientBean.getOnlineTime());
            }
            if (iotClientBean.getLastOnlineTime() != null) {
                aVar.S(iotClientBean.getLastOnlineTime());
            }
        }
        return aVar;
    }

    public static IotClientBean c(a aVar) {
        IotClientBean iotClientBean;
        if (aVar.f() != null) {
            if (EnumIotModuleType.TPRA != aVar.s() && EnumIotModuleType.TAPO != aVar.s()) {
                if (EnumIotModuleType.HUE != aVar.s()) {
                    if (EnumIotModuleType.NEST != aVar.s()) {
                        switch (a.f28403a[aVar.f().ordinal()]) {
                            case 1:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotLightBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterLightBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleLightBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeLightBean(aVar.h());
                                    break;
                                }
                            case 2:
                                iotClientBean = new IotLightStripBean(aVar.h());
                                break;
                            case 3:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotSwitchBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterSwitchBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleSwitchBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeSwitchBean(aVar.h());
                                    break;
                                }
                            case 4:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotSensorBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterSensorBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleSensorBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeSensorBean(aVar.h());
                                    break;
                                }
                            case 5:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotThermostatBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterThermostatBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleThermostatBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeThermostatBean(aVar.h());
                                    break;
                                }
                            case 6:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotOccupancyTagBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterOccupancyTagBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleOccupancyTagBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeOccupancyTagBean(aVar.h());
                                    break;
                                }
                            case 7:
                                if (aVar.s() != EnumIotModuleType.ZIGBEE) {
                                    if (aVar.s() != EnumIotModuleType.BLE) {
                                        if (aVar.s() != EnumIotModuleType.MATTER) {
                                            iotClientBean = new IotLockBean(aVar.h());
                                            break;
                                        } else {
                                            iotClientBean = new MatterLockBean(aVar.h());
                                            break;
                                        }
                                    } else {
                                        iotClientBean = new BleLockBean(aVar.h());
                                        break;
                                    }
                                } else {
                                    iotClientBean = new ZigbeeLockBean(aVar.h());
                                    break;
                                }
                            default:
                                iotClientBean = new IotClientBean();
                                break;
                        }
                    } else {
                        int i10 = a.f28403a[aVar.f().ordinal()];
                        iotClientBean = i10 != 4 ? i10 != 5 ? i10 != 6 ? new IotClientBean() : new NestOccupancyTagBean(aVar.h()) : new NestThermostatBean(aVar.h()) : new NestSensorBean(aVar.h());
                    }
                } else {
                    iotClientBean = EnumIotCategoryType.LIGHT == aVar.f() ? new HueLightBean(aVar.h()) : EnumIotCategoryType.HUEBRIDGE == aVar.f() ? new HueBridgeBean(aVar.h()) : new IotClientBean();
                }
            } else {
                int i11 = a.f28403a[aVar.f().ordinal()];
                iotClientBean = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new IotClientBean() : new TpraSensorBean(aVar.h()) : new TpraSwitchBean(aVar.h()) : new TpraLightStripBean(aVar.h()) : new TpraLightBean(aVar.h());
            }
        } else {
            iotClientBean = new IotClientBean();
        }
        iotClientBean.setIot_client_id(aVar.n());
        iotClientBean.setModule(aVar.s());
        iotClientBean.setType_name(aVar.A());
        iotClientBean.setName(aVar.t());
        iotClientBean.setInet_status(aVar.k());
        iotClientBean.setBind_status(aVar.c());
        iotClientBean.setSpace_id(aVar.v());
        iotClientBean.setBrief_state(aVar.e());
        iotClientBean.setCategory(aVar.f());
        iotClientBean.setSubcategory(aVar.x());
        iotClientBean.setTrigger_type(aVar.z());
        iotClientBean.setAvatar(aVar.b());
        iotClientBean.setLinked_device_info(aVar.q());
        iotClientBean.setClient_mesh(aVar.g());
        iotClientBean.setGroup(aVar.j());
        iotClientBean.setLinkPriorityBean(aVar.p());
        iotClientBean.setEnableIsolation(aVar.i());
        iotClientBean.setInterfaceType(aVar.m());
        iotClientBean.setSpeedLimit(aVar.w());
        iotClientBean.setAccessTime(aVar.a());
        iotClientBean.setInnerStatus(aVar.l());
        if (aVar.d() != null) {
            iotClientBean.setBrand(aVar.d());
        }
        if (aVar.y() != null) {
            iotClientBean.setSystemVersion(aVar.y());
        }
        if (aVar.r() != null) {
            iotClientBean.setModel(aVar.r());
        }
        if (aVar.B() != null) {
            iotClientBean.setFirstConnected(aVar.B());
        }
        if (aVar.u() != null) {
            iotClientBean.setOnlineTime(aVar.u());
        }
        if (aVar.o() != null) {
            iotClientBean.setLastOnlineTime(aVar.o());
        }
        return iotClientBean;
    }
}
