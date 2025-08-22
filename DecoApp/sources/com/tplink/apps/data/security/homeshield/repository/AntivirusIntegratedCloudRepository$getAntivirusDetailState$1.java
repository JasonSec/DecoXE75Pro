package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.data.security.homeshield.model.a;
import com.tplink.nbu.bean.homecare.AntivirusCommonResult;
import com.tplink.nbu.bean.homecare.AntivirusDetailStateResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;", "Lcom/tplink/nbu/bean/homecare/AntivirusDetailStateResult;", "kotlin.jvm.PlatformType", "result", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "a", "(Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;)Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getAntivirusDetailState$1 extends Lambda implements l<AntivirusCommonResult<AntivirusDetailStateResult>, AntivirusDetail> {

    /* renamed from: a  reason: collision with root package name */
    public static final AntivirusIntegratedCloudRepository$getAntivirusDetailState$1 f29118a = new AntivirusIntegratedCloudRepository$getAntivirusDetailState$1();

    AntivirusIntegratedCloudRepository$getAntivirusDetailState$1() {
        super(1);
    }

    /* renamed from: a */
    public final AntivirusDetail invoke(@NotNull AntivirusCommonResult<AntivirusDetailStateResult> antivirusCommonResult) {
        f0.p(antivirusCommonResult, "result");
        if (antivirusCommonResult.getErrorCode() != 0 || antivirusCommonResult.getData() == null) {
            return new AntivirusDetail(-1, new AntivirusModel(new AntivirusModelDetail(false, 0, 0, (List) null, 15, (u) null), new AntivirusModelDetail(false, 0, 0, (List) null, 15, (u) null), new AntivirusModelDetail(false, 0, 0, (List) null, 15, (u) null)));
        }
        AntivirusDetailStateResult data = antivirusCommonResult.getData();
        f0.o(data, "result.data");
        return a.a(data);
    }
}
