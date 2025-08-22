package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import com.tplink.apps.feature.nat.addressreservation.bean.analysis.AddressReservationAnalysis;
import com.tplink.apps.feature.nat.addressreservation.bean.analysis.AddressReservationReportBean;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;
import s5.c;
import s5.d;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ls5/d;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ls5/d;)V"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$requestAddressReservationData$3 extends Lambda implements l<d, d1> {
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$requestAddressReservationData$3(AddressReservationViewModel addressReservationViewModel) {
        super(1);
        this.this$0 = addressReservationViewModel;
    }

    public final void a(d dVar) {
        this.this$0.P().n(Boolean.TRUE);
        Integer f10 = dVar.f();
        if (f10 != null) {
            this.this$0.s0(f10.intValue());
        }
        List<c> e10 = dVar.e();
        if (e10 != null) {
            AddressReservationViewModel addressReservationViewModel = this.this$0;
            ArrayList f11 = addressReservationViewModel.O().f();
            if (f11 != null) {
                f11.clear();
            }
            addressReservationViewModel.O().n(new ArrayList(e10));
        }
        List<c> e11 = dVar.e();
        this.this$0.e("DHCPServer", AddressReservationAnalysis.Action.ACTION_ENTRY_ADDRESS_RESERVATION, b.a().z(new AddressReservationReportBean(e11 != null ? Integer.valueOf(e11.size()) : null, dVar.e())));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return d1.f92397a;
    }
}
