package com.tplink.apps.feature.nat.addressreservation.adapter;

import gm.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import s5.c;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SelectDeviceForReservationAdapter$onBindViewHolder$1$2 extends Lambda implements a<Boolean> {
    final /* synthetic */ s5.a $item;
    final /* synthetic */ SelectDeviceForReservationAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SelectDeviceForReservationAdapter$onBindViewHolder$1$2(SelectDeviceForReservationAdapter selectDeviceForReservationAdapter, s5.a aVar) {
        super(0);
        this.this$0 = selectDeviceForReservationAdapter;
        this.$item = aVar;
    }

    @NotNull
    public final Boolean invoke() {
        boolean z10;
        Object obj;
        boolean z11;
        ArrayList k10 = this.this$0.f32327c;
        s5.a aVar = this.$item;
        Iterator it2 = k10.iterator();
        while (true) {
            z10 = true;
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            c cVar = (c) obj;
            if (!f0.g(cVar.k(), aVar.k()) || !f0.g(cVar.i(), aVar.j())) {
                z11 = false;
                continue;
            } else {
                z11 = true;
                continue;
            }
            if (z11) {
                break;
            }
        }
        if (obj == null) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
