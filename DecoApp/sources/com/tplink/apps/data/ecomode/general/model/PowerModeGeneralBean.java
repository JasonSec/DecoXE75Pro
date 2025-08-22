package com.tplink.apps.data.ecomode.general.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\u0003B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;", "Ljava/io/Serializable;", "bean", "(Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;)V", "type", "", "scheduleMode", "timeBegin", "", "timeEnd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getScheduleMode", "()Ljava/lang/String;", "setScheduleMode", "(Ljava/lang/String;)V", "getTimeBegin", "()Ljava/lang/Integer;", "setTimeBegin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeEnd", "setTimeEnd", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;", "equals", "", "other", "", "hashCode", "toString", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PowerModeGeneralBean implements Serializable {
    @Nullable
    private String scheduleMode;
    @Nullable
    private Integer timeBegin;
    @Nullable
    private Integer timeEnd;
    @Nullable
    private String type;

    public PowerModeGeneralBean() {
        this((String) null, (String) null, (Integer) null, (Integer) null, 15, (u) null);
    }

    public PowerModeGeneralBean(@Nullable PowerModeGeneralBean powerModeGeneralBean) {
        this((String) null, (String) null, (Integer) null, (Integer) null, 15, (u) null);
        Integer num = null;
        this.type = powerModeGeneralBean != null ? powerModeGeneralBean.type : null;
        this.scheduleMode = powerModeGeneralBean != null ? powerModeGeneralBean.scheduleMode : null;
        this.timeBegin = powerModeGeneralBean != null ? powerModeGeneralBean.timeBegin : null;
        this.timeEnd = powerModeGeneralBean != null ? powerModeGeneralBean.timeEnd : num;
    }

    public PowerModeGeneralBean(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2) {
        this.type = str;
        this.scheduleMode = str2;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PowerModeGeneralBean(String str, String str2, Integer num, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ PowerModeGeneralBean copy$default(PowerModeGeneralBean powerModeGeneralBean, String str, String str2, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = powerModeGeneralBean.type;
        }
        if ((i10 & 2) != 0) {
            str2 = powerModeGeneralBean.scheduleMode;
        }
        if ((i10 & 4) != 0) {
            num = powerModeGeneralBean.timeBegin;
        }
        if ((i10 & 8) != 0) {
            num2 = powerModeGeneralBean.timeEnd;
        }
        return powerModeGeneralBean.copy(str, str2, num, num2);
    }

    @Nullable
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final String component2() {
        return this.scheduleMode;
    }

    @Nullable
    public final Integer component3() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer component4() {
        return this.timeEnd;
    }

    @NotNull
    public final PowerModeGeneralBean copy(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2) {
        return new PowerModeGeneralBean(str, str2, num, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PowerModeGeneralBean)) {
            return false;
        }
        PowerModeGeneralBean powerModeGeneralBean = (PowerModeGeneralBean) obj;
        return f0.g(this.type, powerModeGeneralBean.type) && f0.g(this.scheduleMode, powerModeGeneralBean.scheduleMode) && f0.g(this.timeBegin, powerModeGeneralBean.timeBegin) && f0.g(this.timeEnd, powerModeGeneralBean.timeEnd);
    }

    @Nullable
    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    @Nullable
    public final Integer getTimeBegin() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer getTimeEnd() {
        return this.timeEnd;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheduleMode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.timeBegin;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeEnd;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setScheduleMode(@Nullable String str) {
        this.scheduleMode = str;
    }

    public final void setTimeBegin(@Nullable Integer num) {
        this.timeBegin = num;
    }

    public final void setTimeEnd(@Nullable Integer num) {
        this.timeEnd = num;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "PowerModeGeneralBean(type=" + this.type + ", scheduleMode=" + this.scheduleMode + ", timeBegin=" + this.timeBegin + ", timeEnd=" + this.timeEnd + ')';
    }
}
