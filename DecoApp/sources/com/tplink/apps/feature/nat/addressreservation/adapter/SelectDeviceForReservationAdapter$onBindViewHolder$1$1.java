package com.tplink.apps.feature.nat.addressreservation.adapter;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import y7.p;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class SelectDeviceForReservationAdapter$onBindViewHolder$1$1 extends Lambda implements a<String> {
    final /* synthetic */ s5.a $item;
    final /* synthetic */ p $this_with;
    final /* synthetic */ SelectDeviceForReservationAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SelectDeviceForReservationAdapter$onBindViewHolder$1$1(s5.a aVar, SelectDeviceForReservationAdapter selectDeviceForReservationAdapter, p pVar) {
        super(0);
        this.$item = aVar;
        this.this$0 = selectDeviceForReservationAdapter;
        this.$this_with = pVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String str2;
        int i10;
        Context context;
        String string;
        Context l10;
        String[] strArr = new String[6];
        strArr[0] = this.$item.i();
        strArr[1] = this.$item.l();
        String str3 = "";
        if (!this.$item.m() || (l10 = this.this$0.l()) == null || (str = l10.getString(c.e.mp_wl_address_address_reservation_accessibility_my_device_tag)) == null) {
            str = str3;
        }
        strArr[2] = str;
        Context l11 = this.this$0.l();
        if (l11 == null || (str2 = l11.getString(c.e.mp_wl_address_reservation_ip_with_placeholder, new Object[]{this.$item.j()})) == null) {
            str2 = str3;
        }
        strArr[3] = str2;
        Context l12 = this.this$0.l();
        if (!(l12 == null || (string = l12.getString(c.e.mp_wl_address_reservation_mac_with_placeholder, new Object[]{this.$item.k()})) == null)) {
            str3 = string;
        }
        strArr[4] = str3;
        if (this.$item.n()) {
            context = this.$this_with.getRoot().getContext();
            i10 = c.k.common_online;
        } else {
            context = this.$this_with.getRoot().getContext();
            i10 = c.k.common_offline;
        }
        String string2 = context.getString(i10);
        f0.o(string2, "if (item.isOnline) {\n   …ne)\n                    }");
        strArr[5] = string2;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
