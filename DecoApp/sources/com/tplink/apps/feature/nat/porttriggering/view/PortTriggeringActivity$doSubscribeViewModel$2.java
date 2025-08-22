package com.tplink.apps.feature.nat.porttriggering.view;

import com.tplink.apps.data.nat.porttriggering.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class PortTriggeringActivity$doSubscribeViewModel$2 extends FunctionReferenceImpl implements l<c, d1> {
    PortTriggeringActivity$doSubscribeViewModel$2(Object obj) {
        super(1, obj, PortTriggeringActivity.class, "handlePortTriggeringListChangedEvent", "handlePortTriggeringListChangedEvent(Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfoList;)V", 0);
    }

    public final void i(@Nullable c cVar) {
        ((PortTriggeringActivity) this.receiver).J2(cVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((c) obj);
        return d1.f92397a;
    }
}
