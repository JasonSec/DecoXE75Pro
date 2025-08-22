package com.tplink.tpm5.component.more.report.avira.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerListResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerListResult;)V"}, k = 3, mv = {1, 7, 1})
final class TopoReportRepository$fetchParentControlOwnerList$1 extends Lambda implements l<OwnerListResult, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoReportRepository$fetchParentControlOwnerList$1 f64454a = new TopoReportRepository$fetchParentControlOwnerList$1();

    TopoReportRepository$fetchParentControlOwnerList$1() {
        super(1);
    }

    public final void a(OwnerListResult ownerListResult) {
        if (ownerListResult.getOwnerList().isEmpty()) {
            throw new Exception();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((OwnerListResult) obj);
        return d1.f92397a;
    }
}
