package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusSettingsResult;
import java.util.concurrent.Callable;

public final /* synthetic */ class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AntivirusSettingsResult f59745a;

    public /* synthetic */ i(AntivirusSettingsResult antivirusSettingsResult) {
        this.f59745a = antivirusSettingsResult;
    }

    public final Object call() {
        return t.j0(this.f59745a);
    }
}
