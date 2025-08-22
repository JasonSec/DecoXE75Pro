package com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class OnTheGoRemindAnalysisBean {
    @SerializedName("reminder_setup")
    private Boolean reminderSetup;

    public OnTheGoRemindAnalysisBean(Boolean bool) {
        this.reminderSetup = bool;
    }

    public Boolean getReminderSetup() {
        return this.reminderSetup;
    }

    public void setReminderSetup(Boolean bool) {
        this.reminderSetup = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
