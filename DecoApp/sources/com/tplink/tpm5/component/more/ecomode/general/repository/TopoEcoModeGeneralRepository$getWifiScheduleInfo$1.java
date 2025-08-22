package com.tplink.tpm5.component.more.ecomode.general.repository;

import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import dh.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/wifischedule/repository/bo/WifiScheduleBean;", "it", "Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/wifischedule/repository/bo/WifiScheduleBean;)Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;"}, k = 3, mv = {1, 7, 1})
final class TopoEcoModeGeneralRepository$getWifiScheduleInfo$1 extends Lambda implements l<WifiScheduleBean, com.tplink.apps.data.ecomode.general.model.WifiScheduleBean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoEcoModeGeneralRepository$getWifiScheduleInfo$1 f62734a = new TopoEcoModeGeneralRepository$getWifiScheduleInfo$1();

    TopoEcoModeGeneralRepository$getWifiScheduleInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final com.tplink.apps.data.ecomode.general.model.WifiScheduleBean invoke(@NotNull WifiScheduleBean wifiScheduleBean) {
        f0.p(wifiScheduleBean, "it");
        return a.i(wifiScheduleBean);
    }
}
