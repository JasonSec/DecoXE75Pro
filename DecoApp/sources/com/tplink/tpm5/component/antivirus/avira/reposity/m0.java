package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import com.tplink.apps.data.security.homeshield.model.AntivirusSettings;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusSettingsResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusResult;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;", "b", "Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusSettingsResult;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class m0 {
    @NotNull
    public static final AntivirusSeparateSettings a(@NotNull AntivirusSettingsResult antivirusSettingsResult) {
        f0.p(antivirusSettingsResult, "<this>");
        return new AntivirusSeparateSettings(antivirusSettingsResult.isWebProtection(), antivirusSettingsResult.isIntrusionPrevention(), antivirusSettingsResult.isIotPrevention());
    }

    @NotNull
    public static final AntivirusSettings b(@NotNull AntivirusResult antivirusResult) {
        f0.p(antivirusResult, "<this>");
        return new AntivirusSettings(antivirusResult.isEnable());
    }
}
