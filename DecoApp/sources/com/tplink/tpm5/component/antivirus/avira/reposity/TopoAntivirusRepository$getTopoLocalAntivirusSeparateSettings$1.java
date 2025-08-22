package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusSettingsResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusSettingsResult;", "it", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusSettingsResult;)Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$getTopoLocalAntivirusSeparateSettings$1 extends Lambda implements l<AntivirusSettingsResult, AntivirusSeparateSettings> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoAntivirusRepository$getTopoLocalAntivirusSeparateSettings$1 f59710a = new TopoAntivirusRepository$getTopoLocalAntivirusSeparateSettings$1();

    TopoAntivirusRepository$getTopoLocalAntivirusSeparateSettings$1() {
        super(1);
    }

    /* renamed from: a */
    public final AntivirusSeparateSettings invoke(@NotNull AntivirusSettingsResult antivirusSettingsResult) {
        f0.p(antivirusSettingsResult, "it");
        return m0.a(antivirusSettingsResult);
    }
}
