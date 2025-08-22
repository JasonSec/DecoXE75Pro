package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import com.tplink.apps.feature.nat.addressreservation.bean.analysis.AddressReservationAnalysis;
import com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListRemoveReportBean;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import rd.b;
import s5.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "errCode", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$removeReservation$1$2 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ String $mac;
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$removeReservation$1$2(AddressReservationViewModel addressReservationViewModel, String str) {
        super(1);
        this.this$0 = addressReservationViewModel;
        this.$mac = str;
    }

    public final void a(Integer num) {
        ArrayList f10;
        Object obj;
        if (!(num == null || num.intValue() != 0 || (f10 = this.this$0.O().f()) == null)) {
            String str = this.$mac;
            Iterator it2 = f10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (f0.g(((c) obj).k(), str)) {
                    break;
                }
            }
            t0.a(f10).remove(obj);
        }
        this.this$0.f32432e.n(num);
        this.this$0.e("DHCPServer", AddressReservationAnalysis.Action.ACTION_REMOVE_ADDRESS_RESERVATION, b.a().z(new ReservationListRemoveReportBean(u.l(this.$mac), SaveResult.SUCCESS, (String) null)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
