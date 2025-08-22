package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class EcoModeViewModel$switchEcoModeAdvancedScheduleType$1 extends MutablePropertyReference0Impl {
    EcoModeViewModel$switchEcoModeAdvancedScheduleType$1(Object obj) {
        super(obj, PowerModeBean.class, "scheduleMode", "getScheduleMode()Ljava/lang/String;", 0);
    }

    @Nullable
    public Object get() {
        return ((PowerModeBean) this.receiver).getScheduleMode();
    }

    public void set(@Nullable Object obj) {
        ((PowerModeBean) this.receiver).setScheduleMode((String) obj);
    }
}
