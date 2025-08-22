package com.tplink.apps.data.ecomode.advanced.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "Ljava/io/Serializable;", "()V", "eco", "", "wifi", "led", "(III)V", "(I)V", "ecoModeDuration", "getEcoModeDuration", "()Ljava/lang/Integer;", "setEcoModeDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "ledControlDuration", "getLedControlDuration", "setLedControlDuration", "wifiScheduleDuration", "getWifiScheduleDuration", "setWifiScheduleDuration", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DurationBean implements Serializable {
    @Nullable
    private Integer ecoModeDuration;
    @Nullable
    private Integer ledControlDuration;
    @Nullable
    private Integer wifiScheduleDuration;

    public DurationBean() {
    }

    public DurationBean(int i10) {
        this.ecoModeDuration = Integer.valueOf(i10);
    }

    public DurationBean(int i10, int i11, int i12) {
        this.ecoModeDuration = Integer.valueOf(i10);
        this.wifiScheduleDuration = Integer.valueOf(i11);
        this.ledControlDuration = Integer.valueOf(i12);
    }

    @Nullable
    public final Integer getEcoModeDuration() {
        return this.ecoModeDuration;
    }

    @Nullable
    public final Integer getLedControlDuration() {
        return this.ledControlDuration;
    }

    @Nullable
    public final Integer getWifiScheduleDuration() {
        return this.wifiScheduleDuration;
    }

    public final void setEcoModeDuration(@Nullable Integer num) {
        this.ecoModeDuration = num;
    }

    public final void setLedControlDuration(@Nullable Integer num) {
        this.ledControlDuration = num;
    }

    public final void setWifiScheduleDuration(@Nullable Integer num) {
        this.wifiScheduleDuration = num;
    }
}
