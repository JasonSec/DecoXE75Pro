package com.tplink.apps.data.report.model;

import com.tplink.lib.networktoolsbox.common.utils.h;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/report/model/SmartReportBean;", "Ljava/io/Serializable;", "shortcut", "Lcom/tplink/apps/data/report/model/SmartBean;", "automation", "(Lcom/tplink/apps/data/report/model/SmartBean;Lcom/tplink/apps/data/report/model/SmartBean;)V", "getAutomation", "()Lcom/tplink/apps/data/report/model/SmartBean;", "getShortcut", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartReportBean implements Serializable {
    @NotNull
    private final SmartBean automation;
    @NotNull
    private final SmartBean shortcut;

    public SmartReportBean(@NotNull SmartBean smartBean, @NotNull SmartBean smartBean2) {
        f0.p(smartBean, h.f54090c);
        f0.p(smartBean2, "automation");
        this.shortcut = smartBean;
        this.automation = smartBean2;
    }

    public static /* synthetic */ SmartReportBean copy$default(SmartReportBean smartReportBean, SmartBean smartBean, SmartBean smartBean2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            smartBean = smartReportBean.shortcut;
        }
        if ((i10 & 2) != 0) {
            smartBean2 = smartReportBean.automation;
        }
        return smartReportBean.copy(smartBean, smartBean2);
    }

    @NotNull
    public final SmartBean component1() {
        return this.shortcut;
    }

    @NotNull
    public final SmartBean component2() {
        return this.automation;
    }

    @NotNull
    public final SmartReportBean copy(@NotNull SmartBean smartBean, @NotNull SmartBean smartBean2) {
        f0.p(smartBean, h.f54090c);
        f0.p(smartBean2, "automation");
        return new SmartReportBean(smartBean, smartBean2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartReportBean)) {
            return false;
        }
        SmartReportBean smartReportBean = (SmartReportBean) obj;
        return f0.g(this.shortcut, smartReportBean.shortcut) && f0.g(this.automation, smartReportBean.automation);
    }

    @NotNull
    public final SmartBean getAutomation() {
        return this.automation;
    }

    @NotNull
    public final SmartBean getShortcut() {
        return this.shortcut;
    }

    public int hashCode() {
        return (this.shortcut.hashCode() * 31) + this.automation.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartReportBean(shortcut=" + this.shortcut + ", automation=" + this.automation + ')';
    }
}
