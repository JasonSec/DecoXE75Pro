package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationShortCutErrorBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryResult;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationListResult;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0004\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003*\b\u0012\u0004\u0012\u00020\u000b0\u0003\u001a\n\u0010\u000e\u001a\u00020\f*\u00020\u000b\u001a\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003*\b\u0012\u0004\u0012\u00020\u000f0\u0003\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\u000f\u001a\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00000\u0003\u001a\n\u0010\u0014\u001a\u00020\u000b*\u00020\f\u001a\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003*\b\u0012\u0004\u0012\u00020\u00100\u0003\u001a\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0003\u001a\n\u0010\u0017\u001a\u00020\u000f*\u00020\u0010\u001a\n\u0010\u0018\u001a\u00020\u0000*\u00020\u0001\u001a\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0003\u001a\n\u0010\u001a\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u001b\u001a\u00020\b*\u00020\t\u001a\n\u0010\u001e\u001a\u00020\u001d*\u00020\u001c\u001a\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0003*\b\u0012\u0004\u0012\u00020\u001f0\u0003\u001a\n\u0010\"\u001a\u00020 *\u00020\u001f\u001a\n\u0010%\u001a\u00020$*\u00020#\u001a\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u0003*\b\u0012\u0004\u0012\u00020#0\u0003\u001a\u0018\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u001a\n\u0010*\u001a\u00020)*\u00020(\u001a\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0003*\b\u0012\u0004\u0012\u00020 0\u0003\u001a\n\u0010,\u001a\u00020\u001f*\u00020 \u001a\n\u0010-\u001a\u00020#*\u00020$\u001a\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020#0\u0003*\b\u0012\u0004\u0012\u00020$0\u0003¨\u0006/"}, d2 = {"Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutActionBean;", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickActionBean;", "i", "", "Lcom/tplink/apps/data/smartaction/model/automation/TriggerActionClientBean;", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/TriggerActionClientBean;", "l", "k", "Lcom/tplink/apps/data/smartaction/model/automation/TriggerActionTypeEnum;", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/TriggerActionTypeEnum;", "m", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTaskBean;", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationTaskBean;", "f", "e", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTriggerBean;", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationTriggerBean;", "h", "g", "j", "t", "w", "y", "v", "x", "A", "z", "B", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationHistoryResult;", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryListBean;", "o", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationHistoryBean;", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryBean;", "p", "n", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationShortCutErrorBean;", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationShortCutErrorBean;", "r", "s", "u", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationListResult;", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationListBean;", "q", "b", "a", "c", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class f {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f79251a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f79252b;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003b */
        static {
            /*
                com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum[] r0 = com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum r2 = com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum.TRIGGER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum r3 = com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum.NONE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum r4 = com.tplink.apps.data.smartaction.model.automation.TriggerActionTypeEnum.ACTION     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f79251a = r0
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum[] r0 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r4 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.TRIGGER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r1 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.NONE     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum r1 = com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.ACTION     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                f79252b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.f.a.<clinit>():void");
        }
    }

    @NotNull
    public static final List<TriggerActionClientBean> A(@NotNull List<? extends com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean z10 : list) {
            arrayList.add(z(z10));
        }
        return arrayList;
    }

    @NotNull
    public static final TriggerActionTypeEnum B(@NotNull com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum triggerActionTypeEnum) {
        f0.p(triggerActionTypeEnum, "<this>");
        int i10 = a.f79252b[triggerActionTypeEnum.ordinal()];
        if (i10 == 1) {
            return TriggerActionTypeEnum.TRIGGER;
        }
        if (i10 == 2) {
            return TriggerActionTypeEnum.NONE;
        }
        if (i10 == 3) {
            return TriggerActionTypeEnum.ACTION;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final AutomationHistoryBean a(@NotNull com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean automationHistoryBean) {
        f0.p(automationHistoryBean, "<this>");
        AutomationHistoryBean automationHistoryBean2 = new AutomationHistoryBean();
        automationHistoryBean2.setHistory_id(automationHistoryBean.getHistoryId());
        automationHistoryBean2.setTask_id(automationHistoryBean.getTaskId());
        automationHistoryBean2.setTask_name(automationHistoryBean.getTaskName());
        List<AutomationShortCutErrorBean> errorList = automationHistoryBean.getErrorList();
        f0.o(errorList, "this.errorList");
        automationHistoryBean2.setError_list(d(errorList));
        automationHistoryBean2.setIs_success(automationHistoryBean.isSuccess());
        automationHistoryBean2.setTask_time(automationHistoryBean.getTaskTime());
        return automationHistoryBean2;
    }

    @NotNull
    public static final List<AutomationHistoryBean> b(@NotNull List<? extends com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean a10 : list) {
            arrayList.add(a(a10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean c(@NotNull AutomationShortCutErrorBean automationShortCutErrorBean) {
        f0.p(automationShortCutErrorBean, "<this>");
        com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean automationShortCutErrorBean2 = new com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean();
        EnumIotCategoryType category = automationShortCutErrorBean.getCategory();
        f0.o(category, "this.category");
        automationShortCutErrorBean2.setCategory(x.g(category));
        automationShortCutErrorBean2.setIot_client_id(automationShortCutErrorBean.getIot_client_id());
        automationShortCutErrorBean2.setModule(automationShortCutErrorBean.getModule());
        automationShortCutErrorBean2.setIot_client_name(automationShortCutErrorBean.getIot_client_name());
        automationShortCutErrorBean2.setError_code(automationShortCutErrorBean.getError_code());
        return automationShortCutErrorBean2;
    }

    @NotNull
    public static final List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean> d(@NotNull List<? extends AutomationShortCutErrorBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (AutomationShortCutErrorBean c10 : list) {
            arrayList.add(c(c10));
        }
        return arrayList;
    }

    @NotNull
    public static final AutomationTaskBean e(@NotNull com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "<this>");
        AutomationTaskBean automationTaskBean2 = new AutomationTaskBean();
        automationTaskBean2.setTask_id(automationTaskBean.getTask_id());
        automationTaskBean2.setTask_name(automationTaskBean.getTask_name());
        automationTaskBean2.setTask_mode(automationTaskBean.getTask_mode());
        automationTaskBean2.setFrom_time(automationTaskBean.getFrom_time());
        automationTaskBean2.setTo_time(automationTaskBean.getTo_time());
        automationTaskBean2.setIs_enable(automationTaskBean.is_enable());
        automationTaskBean2.setRepeat_time(automationTaskBean.getRepeat_time());
        List<AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        f0.o(trigger_list, "this.trigger_list");
        automationTaskBean2.setTrigger_list(h(trigger_list));
        List<ShortcutActionBean> action_list = automationTaskBean.getAction_list();
        f0.o(action_list, "this.action_list");
        automationTaskBean2.setAction_list(j(action_list));
        return automationTaskBean2;
    }

    @NotNull
    public static final List<AutomationTaskBean> f(@NotNull List<? extends com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean e10 : list) {
            arrayList.add(e(e10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean g(@NotNull AutomationTriggerBean automationTriggerBean) {
        f0.p(automationTriggerBean, "<this>");
        com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean automationTriggerBean2 = new com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean();
        automationTriggerBean2.setTrigger_id(automationTriggerBean.getTrigger_id());
        automationTriggerBean2.setTask_id(automationTriggerBean.getTask_id());
        automationTriggerBean2.setTrigger_name(automationTriggerBean.getTrigger_name());
        automationTriggerBean2.setLogic_type(automationTriggerBean.getLogic_type());
        EnumIotCategoryType category = automationTriggerBean.getCategory();
        f0.o(category, "this.category");
        automationTriggerBean2.setCategory(x.g(category));
        automationTriggerBean2.setTrigger_type(automationTriggerBean.getTrigger_type());
        automationTriggerBean2.setJsonDetail(automationTriggerBean.getJsonDetail());
        automationTriggerBean2.setDetail(automationTriggerBean.getDetail());
        List<TriggerActionClientBean> iot_client_list = automationTriggerBean.getIot_client_list();
        f0.o(iot_client_list, "this.iot_client_list");
        automationTriggerBean2.setIot_client_list(l(iot_client_list));
        return automationTriggerBean2;
    }

    @NotNull
    public static final List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean> h(@NotNull List<? extends AutomationTriggerBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (AutomationTriggerBean g10 : list) {
            arrayList.add(g(g10));
        }
        return arrayList;
    }

    @NotNull
    public static final OneClickActionBean i(@NotNull ShortcutActionBean shortcutActionBean) {
        f0.p(shortcutActionBean, "<this>");
        OneClickActionBean oneClickActionBean = new OneClickActionBean();
        oneClickActionBean.setAction_id(shortcutActionBean.getAction_id());
        EnumIotCategoryType category = shortcutActionBean.getCategory();
        f0.o(category, "this.category");
        oneClickActionBean.setCategory(x.g(category));
        oneClickActionBean.setTask_id(shortcutActionBean.getTask_id());
        oneClickActionBean.setScene_id(shortcutActionBean.getScene_id());
        oneClickActionBean.setAction_name(shortcutActionBean.getAction_name());
        oneClickActionBean.setDuration_switch(shortcutActionBean.isDuration_switch());
        oneClickActionBean.setDuration_time(shortcutActionBean.getDuration_time());
        oneClickActionBean.setDelay_time(shortcutActionBean.getDelay_time());
        oneClickActionBean.setDelay_switch(shortcutActionBean.isDelay_switch());
        oneClickActionBean.setSubcategory(shortcutActionBean.getSubcategory());
        oneClickActionBean.setJsonDetail(shortcutActionBean.getJsonDetail());
        oneClickActionBean.setDetail(shortcutActionBean.getDetail());
        List<TriggerActionClientBean> iot_client_list = shortcutActionBean.getIot_client_list();
        f0.o(iot_client_list, "this.iot_client_list");
        oneClickActionBean.setIot_client_list(l(iot_client_list));
        return oneClickActionBean;
    }

    @NotNull
    public static final List<OneClickActionBean> j(@NotNull List<? extends ShortcutActionBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ShortcutActionBean i10 : list) {
            arrayList.add(i(i10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean k(@NotNull TriggerActionClientBean triggerActionClientBean) {
        f0.p(triggerActionClientBean, "<this>");
        com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean triggerActionClientBean2 = new com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean();
        triggerActionClientBean2.setIot_client_id(triggerActionClientBean.getIot_client_id());
        EnumIotModuleType module = triggerActionClientBean.getModule();
        f0.o(module, "this.module");
        triggerActionClientBean2.setModule(x.h(module));
        EnumIotCategoryType category = triggerActionClientBean.getCategory();
        f0.o(category, "this.category");
        triggerActionClientBean2.setCategory(x.g(category));
        triggerActionClientBean2.setName(triggerActionClientBean.getName());
        triggerActionClientBean2.setType_name(triggerActionClientBean.getType_name());
        triggerActionClientBean2.setSpace_id(triggerActionClientBean.getSpace_id());
        triggerActionClientBean2.setSubcategory(triggerActionClientBean.getSubcategory());
        triggerActionClientBean2.setTrigger_type(triggerActionClientBean.getTrigger_type());
        triggerActionClientBean2.setDevice_type(triggerActionClientBean.getDevice_type());
        TriggerActionTypeEnum triggerActionType = triggerActionClientBean.getTriggerActionType();
        f0.o(triggerActionType, "this.triggerActionType");
        triggerActionClientBean2.setTriggerActionType(m(triggerActionType));
        return triggerActionClientBean2;
    }

    @NotNull
    public static final List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean> l(@NotNull List<? extends TriggerActionClientBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (TriggerActionClientBean k10 : list) {
            arrayList.add(k(k10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum m(@NotNull TriggerActionTypeEnum triggerActionTypeEnum) {
        f0.p(triggerActionTypeEnum, "<this>");
        int i10 = a.f79251a[triggerActionTypeEnum.ordinal()];
        if (i10 == 1) {
            return com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.TRIGGER;
        }
        if (i10 == 2) {
            return com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.NONE;
        }
        if (i10 == 3) {
            return com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum.ACTION;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean n(@NotNull AutomationHistoryBean automationHistoryBean) {
        f0.p(automationHistoryBean, "<this>");
        com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean automationHistoryBean2 = new com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean();
        automationHistoryBean2.setHistoryId(automationHistoryBean.getHistory_id());
        automationHistoryBean2.setTaskId(automationHistoryBean.getTask_id());
        automationHistoryBean2.setTaskName(automationHistoryBean.getTask_name());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean> error_list = automationHistoryBean.getError_list();
        f0.o(error_list, "this.error_list");
        automationHistoryBean2.setErrorList(s(error_list));
        automationHistoryBean2.setIsSuccess(automationHistoryBean.is_success());
        automationHistoryBean2.setTaskTime(automationHistoryBean.getTask_time());
        return automationHistoryBean2;
    }

    @NotNull
    public static final AutomationHistoryListBean o(@NotNull AutomationHistoryResult automationHistoryResult) {
        f0.p(automationHistoryResult, "<this>");
        AutomationHistoryListBean automationHistoryListBean = new AutomationHistoryListBean();
        List<AutomationHistoryBean> history_list = automationHistoryResult.getHistory_list();
        f0.o(history_list, "this.history_list");
        automationHistoryListBean.setHistory_list(p(history_list));
        return automationHistoryListBean;
    }

    @NotNull
    public static final List<com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean> p(@NotNull List<? extends AutomationHistoryBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (AutomationHistoryBean n10 : list) {
            arrayList.add(n(n10));
        }
        return arrayList;
    }

    @NotNull
    public static final AutomationListBean q(@NotNull AutomationListResult automationListResult) {
        f0.p(automationListResult, "<this>");
        return new AutomationListBean(automationListResult.getResultCode(), -1, automationListResult.getTaskCountMax(), automationListResult.getTriggerCountMax(), automationListResult.getActionCountMax(), u(automationListResult.getTaskList()));
    }

    @NotNull
    public static final AutomationShortCutErrorBean r(@NotNull com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean automationShortCutErrorBean) {
        f0.p(automationShortCutErrorBean, "<this>");
        AutomationShortCutErrorBean automationShortCutErrorBean2 = new AutomationShortCutErrorBean();
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType category = automationShortCutErrorBean.getCategory();
        f0.o(category, "this.category");
        automationShortCutErrorBean2.setCategory(x.v(category));
        automationShortCutErrorBean2.setIot_client_id(automationShortCutErrorBean.getIot_client_id());
        automationShortCutErrorBean2.setModule(automationShortCutErrorBean.getModule());
        automationShortCutErrorBean2.setIot_client_name(automationShortCutErrorBean.getIot_client_name());
        automationShortCutErrorBean2.setError_code(automationShortCutErrorBean.getError_code());
        return automationShortCutErrorBean2;
    }

    @NotNull
    public static final List<AutomationShortCutErrorBean> s(@NotNull List<? extends com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean r10 : list) {
            arrayList.add(r(r10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean t(@NotNull AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "<this>");
        com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean automationTaskBean2 = new com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean();
        automationTaskBean2.setTask_id(automationTaskBean.getTask_id());
        automationTaskBean2.setTask_name(automationTaskBean.getTask_name());
        automationTaskBean2.setTask_mode(automationTaskBean.getTask_mode());
        automationTaskBean2.setFrom_time(automationTaskBean.getFrom_time());
        automationTaskBean2.setTo_time(automationTaskBean.getTo_time());
        automationTaskBean2.setIs_enable(automationTaskBean.is_enable());
        automationTaskBean2.setRepeat_time(automationTaskBean.getRepeat_time());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        f0.o(trigger_list, "this.trigger_list");
        automationTaskBean2.setTrigger_list(w(trigger_list));
        List<OneClickActionBean> action_list = automationTaskBean.getAction_list();
        f0.o(action_list, "this.action_list");
        automationTaskBean2.setAction_list(y(action_list));
        if (automationTaskBean.getTask_name() != null) {
            automationTaskBean2.setSubType(ExtensionsKt.d(automationTaskBean) ? "schedule" : "automation");
        }
        return automationTaskBean2;
    }

    @NotNull
    public static final List<com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean> u(@Nullable List<? extends AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (AutomationTaskBean t10 : list) {
                arrayList.add(t(t10));
            }
        }
        return arrayList;
    }

    @NotNull
    public static final AutomationTriggerBean v(@NotNull com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean automationTriggerBean) {
        f0.p(automationTriggerBean, "<this>");
        AutomationTriggerBean automationTriggerBean2 = new AutomationTriggerBean();
        automationTriggerBean2.setTrigger_id(automationTriggerBean.getTrigger_id());
        automationTriggerBean2.setTask_id(automationTriggerBean.getTask_id());
        automationTriggerBean2.setTrigger_name(automationTriggerBean.getTrigger_name());
        automationTriggerBean2.setLogic_type(automationTriggerBean.getLogic_type());
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType category = automationTriggerBean.getCategory();
        automationTriggerBean2.setCategory(category != null ? x.v(category) : null);
        automationTriggerBean2.setTrigger_type(automationTriggerBean.getTrigger_type());
        automationTriggerBean2.setJsonDetail(automationTriggerBean.getJsonDetail());
        automationTriggerBean2.setDetail(automationTriggerBean.getDetail());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean> iot_client_list = automationTriggerBean.getIot_client_list();
        f0.o(iot_client_list, "this.iot_client_list");
        automationTriggerBean2.setIot_client_list(A(iot_client_list));
        return automationTriggerBean2;
    }

    @NotNull
    public static final List<AutomationTriggerBean> w(@NotNull List<? extends com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean v10 : list) {
            arrayList.add(v(v10));
        }
        return arrayList;
    }

    @NotNull
    public static final ShortcutActionBean x(@NotNull OneClickActionBean oneClickActionBean) {
        f0.p(oneClickActionBean, "<this>");
        ShortcutActionBean shortcutActionBean = new ShortcutActionBean();
        shortcutActionBean.setAction_id(oneClickActionBean.getAction_id());
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType category = oneClickActionBean.getCategory();
        shortcutActionBean.setCategory(category != null ? x.v(category) : null);
        shortcutActionBean.setTask_id(oneClickActionBean.getTask_id());
        shortcutActionBean.setScene_id(oneClickActionBean.getScene_id());
        shortcutActionBean.setAction_name(oneClickActionBean.getAction_name());
        shortcutActionBean.setDuration_switch(oneClickActionBean.isDuration_switch());
        shortcutActionBean.setDuration_time(oneClickActionBean.getDuration_time());
        shortcutActionBean.setDelay_time(oneClickActionBean.getDelay_time());
        shortcutActionBean.setDelay_switch(oneClickActionBean.isDelay_switch());
        shortcutActionBean.setSubcategory(oneClickActionBean.getSubcategory());
        shortcutActionBean.setJsonDetail(oneClickActionBean.getJsonDetail());
        shortcutActionBean.setDetail(oneClickActionBean.getDetail());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean> iot_client_list = oneClickActionBean.getIot_client_list();
        f0.o(iot_client_list, "this.iot_client_list");
        shortcutActionBean.setIot_client_list(A(iot_client_list));
        return shortcutActionBean;
    }

    @NotNull
    public static final List<ShortcutActionBean> y(@NotNull List<? extends OneClickActionBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (OneClickActionBean x10 : list) {
            arrayList.add(x(x10));
        }
        return arrayList;
    }

    @NotNull
    public static final TriggerActionClientBean z(@NotNull com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean triggerActionClientBean) {
        f0.p(triggerActionClientBean, "<this>");
        TriggerActionClientBean triggerActionClientBean2 = new TriggerActionClientBean();
        triggerActionClientBean2.setIot_client_id(triggerActionClientBean.getIot_client_id());
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType module = triggerActionClientBean.getModule();
        f0.o(module, "this.module");
        triggerActionClientBean2.setModule(x.w(module));
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType category = triggerActionClientBean.getCategory();
        f0.o(category, "this.category");
        triggerActionClientBean2.setCategory(x.v(category));
        triggerActionClientBean2.setName(triggerActionClientBean.getName());
        triggerActionClientBean2.setType_name(triggerActionClientBean.getType_name());
        triggerActionClientBean2.setSpace_id(triggerActionClientBean.getSpace_id());
        triggerActionClientBean2.setSubcategory(triggerActionClientBean.getSubcategory());
        triggerActionClientBean2.setTrigger_type(triggerActionClientBean.getTrigger_type());
        triggerActionClientBean2.setDevice_type(triggerActionClientBean.getDevice_type());
        com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionTypeEnum triggerActionType = triggerActionClientBean.getTriggerActionType();
        f0.o(triggerActionType, "this.triggerActionType");
        triggerActionClientBean2.setTriggerActionType(B(triggerActionType));
        return triggerActionClientBean2;
    }
}
