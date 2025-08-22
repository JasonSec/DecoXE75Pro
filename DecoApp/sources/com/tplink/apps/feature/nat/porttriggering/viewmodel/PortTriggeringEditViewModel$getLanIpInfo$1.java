package com.tplink.apps.feature.nat.porttriggering.viewmodel;

import com.tplink.apps.data.nat.porttriggering.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/nat/porttriggering/model/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/nat/porttriggering/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class PortTriggeringEditViewModel$getLanIpInfo$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ PortTriggeringEditViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortTriggeringEditViewModel$getLanIpInfo$1(PortTriggeringEditViewModel portTriggeringEditViewModel) {
        super(1);
        this.this$0 = portTriggeringEditViewModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r2 = r5.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.tplink.apps.data.nat.porttriggering.model.b r5) {
        /*
            r4 = this;
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r4.this$0
            r1 = 0
            if (r5 == 0) goto L_0x0010
            java.lang.Integer r2 = r5.e()
            if (r2 == 0) goto L_0x0010
            int r2 = r2.intValue()
            goto L_0x0011
        L_0x0010:
            r2 = r1
        L_0x0011:
            if (r5 == 0) goto L_0x001e
            java.lang.Integer r3 = r5.f()
            if (r3 == 0) goto L_0x001e
            int r3 = r3.intValue()
            goto L_0x001f
        L_0x001e:
            r3 = r1
        L_0x001f:
            int r3 = r3 + 1
            r2 = r2 & r3
            java.lang.String r2 = vd.b.b(r2)
            java.lang.String r3 = "getIPv4StringValue(\n    …+ 1\n                    )"
            kotlin.jvm.internal.f0.o(r2, r3)
            r0.f32990e = r2
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r4.this$0
            if (r5 == 0) goto L_0x003d
            java.lang.Integer r2 = r5.e()
            if (r2 == 0) goto L_0x003d
            int r2 = r2.intValue()
            goto L_0x003e
        L_0x003d:
            r2 = r1
        L_0x003e:
            if (r5 == 0) goto L_0x004b
            java.lang.Integer r3 = r5.f()
            if (r3 == 0) goto L_0x004b
            int r3 = r3.intValue()
            goto L_0x004c
        L_0x004b:
            r3 = r1
        L_0x004c:
            r2 = r2 & r3
            java.lang.Integer r5 = r5.f()
            if (r5 == 0) goto L_0x0058
            int r5 = r5.intValue()
            int r1 = ~r5
        L_0x0058:
            int r2 = r2 + r1
            int r2 = r2 + -1
            java.lang.String r5 = vd.b.b(r2)
            java.lang.String r1 = "getIPv4StringValue(\n    …- 1\n                    )"
            kotlin.jvm.internal.f0.o(r5, r1)
            r0.f32991f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel$getLanIpInfo$1.a(com.tplink.apps.data.nat.porttriggering.model.b):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
