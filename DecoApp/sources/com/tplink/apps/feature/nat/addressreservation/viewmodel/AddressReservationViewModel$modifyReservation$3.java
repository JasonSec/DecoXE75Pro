package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum;
import com.tplink.apps.feature.nat.addressreservation.bean.analysis.AddressReservationAnalysis;
import com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListModifyReportBean;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;
import s5.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$modifyReservation$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ e $param;
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$modifyReservation$3(AddressReservationViewModel addressReservationViewModel, e eVar) {
        super(1);
        this.this$0 = addressReservationViewModel;
        this.$param = eVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.f32434g.n(Integer.valueOf(RequestResultEnum.UNKNOWN_ERROR.getErrorCode()));
        this.this$0.e("DHCPServer", AddressReservationAnalysis.Action.ACTION_MODIFY_ADDRESS_RESERVATION, b.a().z(new ReservationListModifyReportBean(this.$param.h(), this.$param.j(), this.$param.k(), this.$param.l(), SaveResult.FAILED, th2.getMessage())));
    }
}
