package ch;

import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.data.ecomode.advanced.model.b;
import com.tplink.apps.data.ecomode.advanced.model.c;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u0018\u0010\b\u001a\u00020\u0007*\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\n\u0010\f\u001a\u00020\u0000*\u00020\u0004\u001a\n\u0010\r\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\u000e\u001a\u00020\t*\u00020\n\u001a\n\u0010\u0011\u001a\u00020\u0010*\u00020\u000f\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012\u001a\u0018\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u001a\u0010\u0019\u001a\u00020\u0007*\u0004\u0018\u00010\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u001a"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoModeAdvancedBean;", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "devices", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "d", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoModeItemBean;", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "e", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/PowerModeAdvancedBean;", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "i", "f", "c", "h", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/SavingPowerPeriodBean;", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "g", "Lcom/tplink/tpm5/component/more/ecomode/general/repository/bo/DurationBean;", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "a", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoDeviceListResult;", "Lcom/tplink/apps/data/ecomode/advanced/model/b;", "j", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoDeviceBean;", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final DurationBean a(@NotNull com.tplink.tpm5.component.more.ecomode.general.repository.bo.DurationBean durationBean) {
        f0.p(durationBean, "<this>");
        Integer ecoModeDuration = durationBean.getEcoModeDuration();
        f0.o(ecoModeDuration, "ecoModeDuration");
        return new DurationBean(ecoModeDuration.intValue());
    }

    @NotNull
    public static final EcoModeDeviceItem b(@Nullable EcoDeviceBean ecoDeviceBean, @NotNull List<GenericDevice> list) {
        f0.p(list, "devices");
        if (ecoDeviceBean == null) {
            return new EcoModeDeviceItem((String) null, (String) null, 0, (Boolean) null, (PowerModeBean) null, (Boolean) null, (Boolean) null, false, (String) null, (Boolean) null, (String) null, 2047, (u) null);
        }
        EcoModeDeviceItem ecoModeDeviceItem = new EcoModeDeviceItem(ecoDeviceBean.getDeviceId(), ecoDeviceBean.getSupportAutoMode());
        for (GenericDevice next : list) {
            if (f0.g(ecoDeviceBean.getDeviceId(), next.getDeviceId())) {
                ecoModeDeviceItem.setDeviceName(next.getDeviceNickname());
                ecoModeDeviceItem.setDeviceModelResId(OnboardingDeviceModel.fromCloudModelOrDefault(next.getDeviceModel()).getDeviceLargeImageResource());
                ecoModeDeviceItem.setMaster(next.isMasterDevice());
            }
        }
        return ecoModeDeviceItem;
    }

    @NotNull
    public static final EcoModeItemBean c(@NotNull EcoModeDeviceItem ecoModeDeviceItem) {
        f0.p(ecoModeDeviceItem, "<this>");
        String deviceId = ecoModeDeviceItem.getDeviceId();
        Boolean enable = ecoModeDeviceItem.getEnable();
        PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
        return new EcoModeItemBean(deviceId, enable, powerMode != null ? h(powerMode) : null);
    }

    @NotNull
    public static final EcoModeAdvancedSettingsInfo d(@Nullable EcoModeAdvancedBean ecoModeAdvancedBean, @NotNull List<GenericDevice> list) {
        List<GenericDevice> list2 = list;
        f0.p(list2, "devices");
        if (ecoModeAdvancedBean == null) {
            return new EcoModeAdvancedSettingsInfo();
        }
        Boolean isSetEcoMode = ecoModeAdvancedBean.isSetEcoMode();
        Boolean hasSetEcoModeAuto = ecoModeAdvancedBean.getHasSetEcoModeAuto();
        Boolean enable = ecoModeAdvancedBean.getEnable();
        PowerModeAdvancedBean powerModeBean = ecoModeAdvancedBean.getPowerModeBean();
        ArrayList arrayList = null;
        PowerModeBean i10 = powerModeBean != null ? i(powerModeBean) : null;
        Long systemTime = ecoModeAdvancedBean.getSystemTime();
        Integer timezone = ecoModeAdvancedBean.getTimezone();
        String tzRegion = ecoModeAdvancedBean.getTzRegion();
        Boolean active = ecoModeAdvancedBean.getActive();
        Boolean canSkipSchedule = ecoModeAdvancedBean.getCanSkipSchedule();
        com.tplink.tpm5.component.more.ecomode.general.repository.bo.DurationBean durationBean = ecoModeAdvancedBean.getDurationBean();
        DurationBean a10 = durationBean != null ? a(durationBean) : null;
        Long timeStamp = ecoModeAdvancedBean.getTimeStamp();
        Boolean allSet = ecoModeAdvancedBean.getAllSet();
        List<EcoModeItemBean> ecoModeList = ecoModeAdvancedBean.getEcoModeList();
        if (ecoModeList != null) {
            Iterable iterable = ecoModeList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (Iterator it2 = iterable.iterator(); it2.hasNext(); it2 = it2) {
                EcoModeItemBean ecoModeItemBean = (EcoModeItemBean) it2.next();
                f0.o(ecoModeItemBean, "it");
                arrayList.add(e(ecoModeItemBean, list2));
            }
        }
        return new EcoModeAdvancedSettingsInfo(isSetEcoMode, hasSetEcoModeAuto, enable, i10, systemTime, timezone, tzRegion, active, canSkipSchedule, a10, timeStamp, allSet, t0.g(arrayList));
    }

    @NotNull
    public static final EcoModeDeviceItem e(@NotNull EcoModeItemBean ecoModeItemBean, @NotNull List<GenericDevice> list) {
        f0.p(ecoModeItemBean, "<this>");
        f0.p(list, "devices");
        String deviceId = ecoModeItemBean.getDeviceId();
        Boolean valueOf = Boolean.valueOf(ecoModeItemBean.isEnable());
        PowerModeAdvancedBean powerMode = ecoModeItemBean.getPowerMode();
        EcoModeDeviceItem ecoModeDeviceItem = new EcoModeDeviceItem(deviceId, valueOf, powerMode != null ? i(powerMode) : null, ecoModeItemBean.getActive(), ecoModeItemBean.getCanSkipSchedule());
        ecoModeDeviceItem.setSupportAutoMode(Boolean.TRUE);
        for (GenericDevice next : list) {
            if (f0.g(ecoModeItemBean.getDeviceId(), next.getDeviceId())) {
                ecoModeDeviceItem.setMac(next.getDeviceMac());
                ecoModeDeviceItem.setDeviceName(next.getDeviceNickname());
                ecoModeDeviceItem.setDeviceModelResId(OnboardingDeviceModel.fromCloudModelOrDefault(next.getDeviceModel()).getDeviceLargeImageResource());
                ecoModeDeviceItem.setMaster(next.isMasterDevice());
                ecoModeDeviceItem.setDeviceModel(next.getDeviceModel());
            }
        }
        return ecoModeDeviceItem;
    }

    @NotNull
    public static final EcoModeAdvancedBean f(@NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        f0.p(ecoModeAdvancedSettingsInfo, "<this>");
        PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
        ArrayList arrayList = null;
        PowerModeAdvancedBean h10 = powerMode != null ? h(powerMode) : null;
        Boolean enable = ecoModeAdvancedSettingsInfo.getEnable();
        Boolean isAllSet = ecoModeAdvancedSettingsInfo.isAllSet();
        List<EcoModeDeviceItem> ecoModeList = ecoModeAdvancedSettingsInfo.getEcoModeList();
        if (ecoModeList != null) {
            Iterable<EcoModeDeviceItem> iterable = ecoModeList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (EcoModeDeviceItem c10 : iterable) {
                arrayList.add(c(c10));
            }
        }
        return new EcoModeAdvancedBean(h10, enable, isAllSet, arrayList, ecoModeAdvancedSettingsInfo.getHasSetEcoModeAuto());
    }

    @NotNull
    public static final c g(@NotNull SavingPowerPeriodBean savingPowerPeriodBean) {
        f0.p(savingPowerPeriodBean, "<this>");
        return new c((ArrayList) savingPowerPeriodBean.getSavingPowerPeriod(), savingPowerPeriodBean.getAutoMode(), savingPowerPeriodBean.getSavingPowerPeriodAutoMax(), savingPowerPeriodBean.getSavingPowerPeriodAuto());
    }

    @NotNull
    public static final PowerModeAdvancedBean h(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "<this>");
        return new PowerModeAdvancedBean(powerModeBean.getType(), powerModeBean.getScheduleMode(), powerModeBean.getDailyTime(), powerModeBean.getWorkdayConfig(), powerModeBean.getWorkdayTime(), powerModeBean.getWeekendTime(), powerModeBean.getCustomTime());
    }

    @NotNull
    public static final PowerModeBean i(@NotNull PowerModeAdvancedBean powerModeAdvancedBean) {
        f0.p(powerModeAdvancedBean, "<this>");
        return new PowerModeBean(powerModeAdvancedBean.getType(), powerModeAdvancedBean.getScheduleMode(), powerModeAdvancedBean.getDailyTime(), powerModeAdvancedBean.getWorkdayConfigure(), powerModeAdvancedBean.getWorkdayTime(), powerModeAdvancedBean.getWeekendTime(), powerModeAdvancedBean.getCustomTime());
    }

    @NotNull
    public static final b j(@NotNull EcoDeviceListResult ecoDeviceListResult, @NotNull List<GenericDevice> list) {
        f0.p(ecoDeviceListResult, "<this>");
        f0.p(list, "devices");
        List<EcoDeviceBean> deviceList = ecoDeviceListResult.getDeviceList();
        f0.o(deviceList, "deviceList");
        Iterable<EcoDeviceBean> iterable = deviceList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (EcoDeviceBean b10 : iterable) {
            arrayList.add(b(b10, list));
        }
        return new b(arrayList);
    }
}
