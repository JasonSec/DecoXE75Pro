package com.tplink.apps.feature.smart.smartaction.utils;

import android.content.Context;
import b7.a;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class d {
    public static TriggerActionClientBean a() {
        TriggerActionClientBean triggerActionClientBean = new TriggerActionClientBean();
        EnumIotCategoryType enumIotCategoryType = EnumIotCategoryType.NOTIFICATION;
        triggerActionClientBean.setIot_client_id(enumIotCategoryType.toString());
        triggerActionClientBean.setModule(EnumIotModuleType.NOTIFICATION);
        triggerActionClientBean.setCategory(enumIotCategoryType);
        return triggerActionClientBean;
    }

    public static TriggerActionClientBean b() {
        TriggerActionClientBean triggerActionClientBean = new TriggerActionClientBean();
        triggerActionClientBean.setIot_client_id(EnumIotCategoryType.NETWORK_DEVICE.toString());
        triggerActionClientBean.setModule(EnumIotModuleType.NETWORK_DEVICE);
        triggerActionClientBean.setCategory(EnumIotCategoryType.SECURITY);
        return triggerActionClientBean;
    }

    public static List<SelectTriggerActionClientBean> c(List<IotClientBean> list, TriggerActionTypeEnum triggerActionTypeEnum) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                IotClientBean iotClientBean = list.get(i10);
                if (iotClientBean != null) {
                    SelectTriggerActionClientBean selectTriggerActionClientBean = new SelectTriggerActionClientBean();
                    selectTriggerActionClientBean.setMac(iotClientBean.getMac());
                    selectTriggerActionClientBean.setIp((String) null);
                    selectTriggerActionClientBean.setIot_client_id(iotClientBean.getIot_client_id());
                    selectTriggerActionClientBean.setCategory(iotClientBean.getCategory());
                    selectTriggerActionClientBean.setModule(iotClientBean.getModule());
                    selectTriggerActionClientBean.setSpace_id(iotClientBean.getSpace_id() == null ? "" : iotClientBean.getSpace_id());
                    selectTriggerActionClientBean.setName(iotClientBean.getName());
                    selectTriggerActionClientBean.setType_name(iotClientBean.getType_name());
                    selectTriggerActionClientBean.setSubcategory(iotClientBean.getSubcategory().intValue());
                    selectTriggerActionClientBean.setTrigger_type(iotClientBean.getTrigger_type().intValue());
                    selectTriggerActionClientBean.setTriggerActionType(triggerActionTypeEnum);
                    selectTriggerActionClientBean.setOnlineIoTDevice(iotClientBean.isOnline());
                    arrayList.add(selectTriggerActionClientBean);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List<TriggerActionClientBean> d(List<IotClientBean> list, TriggerActionTypeEnum triggerActionTypeEnum) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                IotClientBean iotClientBean = list.get(i10);
                if (iotClientBean != null) {
                    TriggerActionClientBean triggerActionClientBean = new TriggerActionClientBean();
                    triggerActionClientBean.setIot_client_id(iotClientBean.getIot_client_id());
                    triggerActionClientBean.setCategory(iotClientBean.getCategory());
                    triggerActionClientBean.setModule(iotClientBean.getModule());
                    triggerActionClientBean.setSpace_id(iotClientBean.getSpace_id() == null ? "" : iotClientBean.getSpace_id());
                    triggerActionClientBean.setName(iotClientBean.getName());
                    triggerActionClientBean.setType_name(iotClientBean.getType_name());
                    triggerActionClientBean.setSubcategory(iotClientBean.getSubcategory().intValue());
                    triggerActionClientBean.setTrigger_type(iotClientBean.getTrigger_type().intValue());
                    triggerActionClientBean.setTriggerActionType(triggerActionTypeEnum);
                    arrayList.add(triggerActionClientBean);
                }
            }
        }
        return arrayList;
    }

    public static List<SelectTriggerActionClientBean> e(Context context, List<SimpleClientBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                SimpleClientBean simpleClientBean = list.get(i10);
                if (simpleClientBean != null) {
                    SelectTriggerActionClientBean selectTriggerActionClientBean = new SelectTriggerActionClientBean();
                    selectTriggerActionClientBean.setMac(simpleClientBean.getMac());
                    selectTriggerActionClientBean.setIp(simpleClientBean.getIp());
                    selectTriggerActionClientBean.setIot_client_id(simpleClientBean.getMac());
                    selectTriggerActionClientBean.setCategory(EnumIotCategoryType.NETWORK_DEVICE);
                    selectTriggerActionClientBean.setModule(EnumIotModuleType.NETWORK_DEVICE);
                    selectTriggerActionClientBean.setSpace_id("");
                    selectTriggerActionClientBean.setName(simpleClientBean.getName());
                    selectTriggerActionClientBean.setType_name(a.b(context, selectTriggerActionClientBean.getName(), selectTriggerActionClientBean.getDevice_type()));
                    selectTriggerActionClientBean.setSubcategory(0);
                    selectTriggerActionClientBean.setTrigger_type(0);
                    selectTriggerActionClientBean.setDevice_type(simpleClientBean.getClientType());
                    selectTriggerActionClientBean.setIsOnlineNetworkDevice(Boolean.valueOf(simpleClientBean.isOnline()));
                    arrayList.add(selectTriggerActionClientBean);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
