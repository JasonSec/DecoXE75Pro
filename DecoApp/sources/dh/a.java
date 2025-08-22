package dh;

import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.PowerModeBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\n\u0010\r\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u000e\u001a\u00020\u000b*\u00020\f\u001a\n\u0010\u0011\u001a\u00020\u0010*\u00020\u000f\u001a\n\u0010\u0012\u001a\u00020\u000f*\u00020\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/general/repository/bo/EcoModeBean;", "Lcom/tplink/apps/data/ecomode/general/model/a;", "c", "b", "Lcom/tplink/tpm5/component/more/ecomode/general/repository/bo/PowerModeBean;", "Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;", "g", "f", "Lcom/tplink/tpm5/component/more/ecomode/general/repository/bo/DurationBean;", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "a", "Lcom/tplink/tpm5/component/more/wifischedule/repository/bo/WifiScheduleBean;", "Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "i", "h", "Lcom/tplink/tpm5/component/more/led/repository/bo/LEDBean;", "Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;", "e", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final DurationBean a(@NotNull com.tplink.tpm5.component.more.ecomode.general.repository.bo.DurationBean durationBean) {
        f0.p(durationBean, "<this>");
        Integer ecoModeDuration = durationBean.getEcoModeDuration();
        f0.o(ecoModeDuration, "ecoModeDuration");
        int intValue = ecoModeDuration.intValue();
        Integer wifiScheduleDuration = durationBean.getWifiScheduleDuration();
        f0.o(wifiScheduleDuration, "wifiScheduleDuration");
        int intValue2 = wifiScheduleDuration.intValue();
        Integer ledControlDuration = durationBean.getLedControlDuration();
        f0.o(ledControlDuration, "ledControlDuration");
        return new DurationBean(intValue, intValue2, ledControlDuration.intValue());
    }

    @NotNull
    public static final EcoModeBean b(@NotNull com.tplink.apps.data.ecomode.general.model.a aVar) {
        f0.p(aVar, "<this>");
        Boolean i10 = aVar.i();
        Boolean h10 = aVar.h();
        PowerModeGeneralBean j10 = aVar.j();
        return new EcoModeBean(i10, h10, j10 != null ? f(j10) : null);
    }

    @NotNull
    public static final com.tplink.apps.data.ecomode.general.model.a c(@NotNull EcoModeBean ecoModeBean) {
        f0.p(ecoModeBean, "<this>");
        Boolean valueOf = Boolean.valueOf(ecoModeBean.isSetEcoMode());
        Boolean valueOf2 = Boolean.valueOf(ecoModeBean.isEnable());
        PowerModeBean powerModeBean = ecoModeBean.getPowerModeBean();
        DurationBean durationBean = null;
        PowerModeGeneralBean g10 = powerModeBean != null ? g(powerModeBean) : null;
        com.tplink.tpm5.component.more.ecomode.general.repository.bo.DurationBean durationBean2 = ecoModeBean.getDurationBean();
        if (durationBean2 != null) {
            durationBean = a(durationBean2);
        }
        return new com.tplink.apps.data.ecomode.general.model.a(valueOf, valueOf2, g10, durationBean);
    }

    @NotNull
    public static final LEDBean d(@NotNull LedControlBean ledControlBean) {
        f0.p(ledControlBean, "<this>");
        return new LEDBean(ledControlBean.getEnable(), ledControlBean.getEnableNightMode(), ledControlBean.getTimeBegin(), ledControlBean.getTimeEnd());
    }

    @NotNull
    public static final LedControlBean e(@NotNull LEDBean lEDBean) {
        f0.p(lEDBean, "<this>");
        return new LedControlBean(lEDBean.getEnable(), lEDBean.getEnableNightMode(), lEDBean.getTimeBegin(), lEDBean.getTimeEnd());
    }

    @NotNull
    public static final PowerModeBean f(@NotNull PowerModeGeneralBean powerModeGeneralBean) {
        f0.p(powerModeGeneralBean, "<this>");
        return new PowerModeBean(powerModeGeneralBean.getType(), powerModeGeneralBean.getScheduleMode(), powerModeGeneralBean.getTimeBegin(), powerModeGeneralBean.getTimeEnd());
    }

    @NotNull
    public static final PowerModeGeneralBean g(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "<this>");
        return new PowerModeGeneralBean(powerModeBean.getType(), powerModeBean.getScheduleMode(), powerModeBean.getTimeBegin(), powerModeBean.getTimeEnd());
    }

    @NotNull
    public static final WifiScheduleBean h(@NotNull com.tplink.apps.data.ecomode.general.model.WifiScheduleBean wifiScheduleBean) {
        f0.p(wifiScheduleBean, "<this>");
        return new WifiScheduleBean(f0.g(wifiScheduleBean.getEnable(), Boolean.TRUE), wifiScheduleBean.getTimeBegin(), wifiScheduleBean.getTimeEnd(), wifiScheduleBean.getEnableBand24());
    }

    @NotNull
    public static final com.tplink.apps.data.ecomode.general.model.WifiScheduleBean i(@NotNull WifiScheduleBean wifiScheduleBean) {
        f0.p(wifiScheduleBean, "<this>");
        return new com.tplink.apps.data.ecomode.general.model.WifiScheduleBean(Boolean.valueOf(wifiScheduleBean.isSetWifiSchedule()), Boolean.valueOf(wifiScheduleBean.isEnable()), wifiScheduleBean.getTimeBegin(), wifiScheduleBean.getTimeEnd(), wifiScheduleBean.isEnableBand24());
    }
}
