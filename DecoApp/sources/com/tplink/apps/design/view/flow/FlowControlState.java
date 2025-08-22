package com.tplink.apps.design.view.flow;

import android.content.Intent;
import androidx.annotation.Nullable;

public enum FlowControlState {
    NEXT("NEXT"),
    RESTART("RESTART"),
    EXIT("EXIT"),
    NAVIGATE_PREV_STEP("NAVIGATE_PREV_STEP"),
    NAVIGATE_END_OF_PREV_STEP("NAVIGATE_END_OF_PREV_STEP"),
    NAVIGATE_END_OF_STEP("NAVIGATE_END_OF_STEP");
    
    public static final String EXTRA_FLOW_CONTROL_STATE = "EXTRA_FLOW_CONTROL_STATE";
    private final String value;

    private FlowControlState(String str) {
        this.value = str;
    }

    @Nullable
    public static FlowControlState extractFrom(Intent intent) {
        if (intent != null && intent.hasExtra("EXTRA_FLOW_CONTROL_STATE")) {
            return fromValue(intent.getStringExtra("EXTRA_FLOW_CONTROL_STATE"));
        }
        return null;
    }

    public static FlowControlState fromValue(String str) {
        for (FlowControlState flowControlState : values()) {
            if (flowControlState.getValue().equalsIgnoreCase(str)) {
                return flowControlState;
            }
        }
        return null;
    }

    public static Intent setFor(Intent intent, FlowControlState flowControlState) {
        intent.putExtra("EXTRA_FLOW_CONTROL_STATE", flowControlState.getValue());
        return intent;
    }

    public String getValue() {
        return this.value;
    }
}
