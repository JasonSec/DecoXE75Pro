package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import com.tplink.apps.feature.nat.addressreservation.bean.analysis.AddressReservationAnalysis;
import com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListModifyReportBean;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;
import s5.c;
import s5.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "errCode", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$modifyReservation$2 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ c $modifiedPItem;
    final /* synthetic */ c $oldItem;
    final /* synthetic */ e $param;
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$modifyReservation$2(AddressReservationViewModel addressReservationViewModel, c cVar, e eVar, c cVar2) {
        super(1);
        this.this$0 = addressReservationViewModel;
        this.$oldItem = cVar;
        this.$param = eVar;
        this.$modifiedPItem = cVar2;
    }

    public final void a(Integer num) {
        ArrayList f10;
        if (!(num == null || num.intValue() != 0 || (f10 = this.this$0.O().f()) == null)) {
            int indexOf = f10.indexOf(this.$oldItem);
            AddressReservationViewModel addressReservationViewModel = this.this$0;
            c cVar = this.$modifiedPItem;
            ArrayList f11 = addressReservationViewModel.O().f();
            if (f11 != null) {
                c cVar2 = (c) f11.set(indexOf, cVar);
            }
        }
        this.this$0.f32434g.n(num);
        this.this$0.e("DHCPServer", AddressReservationAnalysis.Action.ACTION_MODIFY_ADDRESS_RESERVATION, b.a().z(new ReservationListModifyReportBean(this.$param.h(), this.$param.j(), this.$param.k(), this.$param.l(), SaveResult.SUCCESS, (String) null)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
