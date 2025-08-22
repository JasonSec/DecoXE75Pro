package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import s5.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "errCode", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class AddressReservationViewModel$addReservationItem$2 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ List<c> $list;
    final /* synthetic */ AddressReservationViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddressReservationViewModel$addReservationItem$2(List<c> list, AddressReservationViewModel addressReservationViewModel) {
        super(1);
        this.$list = list;
        this.this$0 = addressReservationViewModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (r3.contains(r5.$list.get(r2)) == true) goto L_0x003d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Integer r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            goto L_0x0059
        L_0x0003:
            int r0 = r6.intValue()
            if (r0 != 0) goto L_0x0059
            java.util.List<s5.c> r0 = r5.$list
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L_0x0011:
            if (r2 >= r0) goto L_0x0059
            java.util.List<s5.c> r3 = r5.$list
            java.lang.Object r3 = r3.get(r2)
            s5.c r3 = (s5.c) r3
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.m(r4)
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r3 = r5.this$0
            androidx.lifecycle.f0 r3 = r3.O()
            java.lang.Object r3 = r3.f()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L_0x003c
            java.util.List<s5.c> r4 = r5.$list
            java.lang.Object r4 = r4.get(r2)
            boolean r3 = r3.contains(r4)
            r4 = 1
            if (r3 != r4) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r4 = r1
        L_0x003d:
            if (r4 != 0) goto L_0x0056
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r3 = r5.this$0
            androidx.lifecycle.f0 r3 = r3.O()
            java.lang.Object r3 = r3.f()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L_0x0056
            java.util.List<s5.c> r4 = r5.$list
            java.lang.Object r4 = r4.get(r2)
            r3.add(r4)
        L_0x0056:
            int r2 = r2 + 1
            goto L_0x0011
        L_0x0059:
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r0 = r5.this$0
            com.tplink.apps.extensions.livedata.SingleLiveEvent r0 = r0.f32433f
            r0.n(r6)
            com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListAddReportBean r6 = new com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListAddReportBean
            java.util.List<s5.c> r0 = r5.$list
            com.tplink.apps.feature.nat.analysis.SaveResult r1 = com.tplink.apps.feature.nat.analysis.SaveResult.SUCCESS
            r2 = 0
            r6.<init>(r0, r1, r2)
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r0 = r5.this$0
            com.google.gson.Gson r1 = rd.b.a()
            java.lang.String r6 = r1.z(r6)
            java.lang.String r1 = "DHCPServer"
            java.lang.String r2 = "AddAddressReservation"
            r0.e(r1, r2, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel$addReservationItem$2.a(java.lang.Integer):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
