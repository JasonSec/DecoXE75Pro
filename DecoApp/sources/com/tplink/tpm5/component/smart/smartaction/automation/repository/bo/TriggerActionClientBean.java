package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import java.io.Serializable;
import java.util.ArrayList;

@JsonAdapter(TriggerActionTypeAdapter.class)
public class TriggerActionClientBean implements Serializable, Cloneable {
    private EnumIotCategoryType category;
    private String device_type;
    private String iot_client_id;
    private EnumIotModuleType module;
    private String name;
    private String space_id = "";
    private int subcategory;
    private TriggerActionTypeEnum triggerActionType = TriggerActionTypeEnum.NONE;
    private int trigger_type;
    private String type_name;

    /* renamed from: com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$component$smart$smartaction$automation$repository$bo$TriggerActionTypeEnum;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum[] r0 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$component$smart$smartaction$automation$repository$bo$TriggerActionTypeEnum = r0
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r1 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.TRIGGER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$smartaction$automation$repository$bo$TriggerActionTypeEnum     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r1 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.ACTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$smartaction$automation$repository$bo$TriggerActionTypeEnum     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r1 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.NONE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean.AnonymousClass1.<clinit>():void");
        }
    }

    public TriggerActionClientBean() {
    }

    public TriggerActionClientBean(TriggerActionClientBean triggerActionClientBean) {
        if (triggerActionClientBean != null) {
            this.iot_client_id = triggerActionClientBean.getIot_client_id();
            this.module = triggerActionClientBean.getModule();
            this.category = triggerActionClientBean.getCategory();
            this.name = triggerActionClientBean.getName();
            this.type_name = triggerActionClientBean.getType_name();
            this.space_id = triggerActionClientBean.getSpace_id();
            this.subcategory = triggerActionClientBean.getSubcategory();
            this.trigger_type = triggerActionClientBean.getTrigger_type();
            this.device_type = triggerActionClientBean.getDevice_type();
            this.triggerActionType = triggerActionClientBean.getTriggerActionType();
        }
    }

    public TriggerActionClientBean clone() {
        try {
            return (TriggerActionClientBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof TriggerActionClientBean) {
            return isSameDevice((TriggerActionClientBean) obj);
        }
        return false;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getDevice_type() {
        return this.device_type;
    }

    public String getIot_client_id() {
        return this.iot_client_id;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public String getName() {
        return this.name;
    }

    public String getSpace_id() {
        return this.space_id;
    }

    public int getSubcategory() {
        return this.subcategory;
    }

    public TriggerActionTypeEnum getTriggerActionType() {
        return this.triggerActionType;
    }

    public int getTrigger_type() {
        return this.trigger_type;
    }

    public String getType_name() {
        return this.type_name;
    }

    public boolean isSameDevice(TriggerActionClientBean triggerActionClientBean) {
        return (triggerActionClientBean == null || triggerActionClientBean.getIot_client_id() == null || triggerActionClientBean.getModule() == null || !triggerActionClientBean.getIot_client_id().equals(getIot_client_id()) || !triggerActionClientBean.getModule().equals(getModule())) ? false : true;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDevice_type(String str) {
        this.device_type = str;
    }

    public void setIot_client_id(String str) {
        this.iot_client_id = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSpace_id(String str) {
        this.space_id = str;
    }

    public void setSubcategory(int i10) {
        this.subcategory = i10;
    }

    public void setTriggerActionType(TriggerActionTypeEnum triggerActionTypeEnum) {
        this.triggerActionType = triggerActionTypeEnum;
    }

    public void setTrigger_type(int i10) {
        this.trigger_type = i10;
    }

    public void setType_name(String str) {
        this.type_name = str;
    }

    public String toString() {
        int i10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.iot_client_id != null) {
            arrayList.add("iot_client_id");
            arrayList2.add(this.iot_client_id);
        }
        if (this.module != null) {
            arrayList.add("module");
            arrayList2.add(this.module.toString());
        }
        if (this.category != null) {
            arrayList.add("category");
            arrayList2.add(this.category.toString());
        }
        int i11 = AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$smartaction$automation$repository$bo$TriggerActionTypeEnum[this.triggerActionType.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                arrayList.add("subcategory");
                i10 = this.subcategory;
            }
            return b.c(arrayList, arrayList2);
        }
        arrayList.add("trigger_type");
        i10 = this.trigger_type;
        arrayList2.add(Integer.valueOf(i10));
        return b.c(arrayList, arrayList2);
    }
}
