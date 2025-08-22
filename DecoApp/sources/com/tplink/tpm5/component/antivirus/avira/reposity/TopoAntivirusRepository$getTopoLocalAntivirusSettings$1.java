package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusSettings;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusResult;", "it", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/antivirus/avira/reposity/bo/AntivirusResult;)Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$getTopoLocalAntivirusSettings$1 extends Lambda implements l<AntivirusResult, AntivirusSettings> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoAntivirusRepository$getTopoLocalAntivirusSettings$1 f59711a = new TopoAntivirusRepository$getTopoLocalAntivirusSettings$1();

    TopoAntivirusRepository$getTopoLocalAntivirusSettings$1() {
        super(1);
    }

    /* renamed from: a */
    public final AntivirusSettings invoke(@NotNull AntivirusResult antivirusResult) {
        f0.p(antivirusResult, "it");
        return m0.b(antivirusResult);
    }
}
