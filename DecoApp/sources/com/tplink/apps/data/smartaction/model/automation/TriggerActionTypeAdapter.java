package com.tplink.apps.data.smartaction.model.automation;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import java.io.IOException;

public class TriggerActionTypeAdapter extends TypeAdapter<TriggerActionClientBean> {
    /* renamed from: a */
    public TriggerActionClientBean read(a aVar) throws IOException {
        TriggerActionTypeEnum triggerActionTypeEnum;
        TriggerActionClientBean triggerActionClientBean = new TriggerActionClientBean();
        aVar.c();
        while (aVar.q()) {
            String D = aVar.D();
            D.hashCode();
            char c10 = 65535;
            switch (D.hashCode()) {
                case -1542869117:
                    if (D.equals("device_type")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1068784020:
                    if (D.equals("module")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -685228258:
                    if (D.equals("iot_client_id")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3373707:
                    if (D.equals("name")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 50511102:
                    if (D.equals("category")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 375833953:
                    if (D.equals("trigger_type")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 519182448:
                    if (D.equals("type_name")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1300380478:
                    if (D.equals("subcategory")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 2047449844:
                    if (D.equals("space_id")) {
                        c10 = 8;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    triggerActionClientBean.setDevice_type(aVar.N());
                    continue;
                case 1:
                    triggerActionClientBean.setModule(EnumIotModuleType.fromString(aVar.N()));
                    continue;
                case 2:
                    triggerActionClientBean.setIot_client_id(aVar.N());
                    continue;
                case 3:
                    triggerActionClientBean.setName(xd.a.e(aVar.N()));
                    continue;
                case 4:
                    triggerActionClientBean.setCategory(EnumIotCategoryType.fromString(aVar.N()));
                    continue;
                case 5:
                    triggerActionClientBean.setTrigger_type(aVar.B());
                    triggerActionTypeEnum = TriggerActionTypeEnum.TRIGGER;
                    break;
                case 6:
                    triggerActionClientBean.setType_name(xd.a.e(aVar.N()));
                    continue;
                case 7:
                    triggerActionClientBean.setSubcategory(aVar.B());
                    triggerActionTypeEnum = TriggerActionTypeEnum.ACTION;
                    break;
                case 8:
                    triggerActionClientBean.setSpace_id(aVar.N());
                    continue;
            }
            triggerActionClientBean.setTriggerActionType(triggerActionTypeEnum);
        }
        aVar.l();
        return triggerActionClientBean;
    }

    /* renamed from: b */
    public void write(c cVar, TriggerActionClientBean triggerActionClientBean) throws IOException {
        if (triggerActionClientBean != null) {
            cVar.g();
            cVar.y("iot_client_id").l0(triggerActionClientBean.getIot_client_id());
            cVar.y("module").l0(triggerActionClientBean.getModule().getName());
            cVar.y("category").l0(triggerActionClientBean.getCategory().getName());
            cVar.y("subcategory").U((long) triggerActionClientBean.getSubcategory());
            cVar.y("trigger_type").U((long) triggerActionClientBean.getTrigger_type());
            cVar.y("name").l0(triggerActionClientBean.getName());
            cVar.y("type_name").l0(triggerActionClientBean.getType_name());
            cVar.y("space_id").l0(triggerActionClientBean.getSpace_id());
            cVar.y("device_type").l0(triggerActionClientBean.getDevice_type());
            cVar.l();
        }
    }
}
