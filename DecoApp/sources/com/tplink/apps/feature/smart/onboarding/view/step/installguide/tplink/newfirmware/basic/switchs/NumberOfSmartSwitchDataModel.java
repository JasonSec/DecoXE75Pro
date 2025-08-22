package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.basic.switchs;

public class NumberOfSmartSwitchDataModel {

    /* renamed from: b  reason: collision with root package name */
    private static final NumberOfSmartSwitchDataModel f41328b = new NumberOfSmartSwitchDataModel();

    /* renamed from: a  reason: collision with root package name */
    private NumberOfSwitchUserInstalling f41329a = NumberOfSwitchUserInstalling.UNKNOWN;

    public enum NumberOfSwitchUserInstalling {
        ONE,
        TWO,
        UNKNOWN
    }

    private NumberOfSmartSwitchDataModel() {
    }

    public static NumberOfSmartSwitchDataModel a() {
        return f41328b;
    }

    public NumberOfSwitchUserInstalling b() {
        return this.f41329a;
    }

    public void c() {
        d(NumberOfSwitchUserInstalling.UNKNOWN);
    }

    public void d(NumberOfSwitchUserInstalling numberOfSwitchUserInstalling) {
        this.f41329a = numberOfSwitchUserInstalling;
    }
}
