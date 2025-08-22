package com.tplink.apps.feature.lan.ip.lanip.viewmodel;

import com.tplink.apps.data.lan.ip.lanip.model.a;
import com.tplink.apps.data.lan.ip.lanip.model.b;
import com.tplink.apps.data.lan.ip.lanip.model.c;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.data.lan.ip.lanip.model.h;
import com.tplink.apps.data.lan.ip.lanip.model.i;
import com.tplink.apps.data.lan.ip.lanip.model.j;
import com.tplink.apps.data.lan.ip.lanip.model.k;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/lan/ip/lanip/model/e;)V"}, k = 3, mv = {1, 7, 1})
final class LanIpViewModel$lanIpGetV1$1 extends Lambda implements l<e, d1> {
    final /* synthetic */ LanIpViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpViewModel$lanIpGetV1$1(LanIpViewModel lanIpViewModel) {
        super(1);
        this.this$0 = lanIpViewModel;
    }

    public final void a(e eVar) {
        b bVar;
        e eVar2;
        c cVar;
        a m10;
        String g10;
        a m11;
        String h10;
        j jVar;
        j r10;
        j r11;
        k j10;
        j r12;
        j r13;
        a m12;
        h o10;
        i s10;
        LanIpViewModel lanIpViewModel = this.this$0;
        b e10 = eVar.e();
        String str = null;
        if (e10 != null) {
            b e11 = eVar.e();
            String p10 = e11 != null ? e11.p() : null;
            b e12 = eVar.e();
            String o11 = e12 != null ? e12.o() : null;
            b e13 = eVar.e();
            String v10 = e13 != null ? e13.v() : null;
            b e14 = eVar.e();
            Boolean t10 = e14 != null ? e14.t() : null;
            b e15 = eVar.e();
            bVar = b.l(e10, p10, o11, v10, t10, (e15 == null || (s10 = e15.s()) == null) ? null : i.e(s10, (Boolean) null, (String) null, (String) null, 7, (Object) null), (String) null, (String) null, (String) null, (String) null, (String) null, 992, (Object) null);
        } else {
            bVar = null;
        }
        c f10 = eVar.f();
        if (f10 != null) {
            c f11 = eVar.f();
            Boolean n10 = f11 != null ? f11.n() : null;
            c f12 = eVar.f();
            String l10 = f12 != null ? f12.l() : null;
            c f13 = eVar.f();
            h i10 = (f13 == null || (o10 = f13.o()) == null) ? null : h.i(o10, (Boolean) null, (Boolean) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, 127, (Object) null);
            c f14 = eVar.f();
            a e16 = (f14 == null || (m12 = f14.m()) == null) ? null : a.e(m12, (String) null, (String) null, (Integer) null, 7, (Object) null);
            c f15 = eVar.f();
            String t11 = f15 != null ? f15.t() : null;
            c f16 = eVar.f();
            String q10 = f16 != null ? f16.q() : null;
            c f17 = eVar.f();
            Integer s11 = f17 != null ? f17.s() : null;
            c f18 = eVar.f();
            Boolean p11 = f18 != null ? f18.p() : null;
            c f19 = eVar.f();
            if (f19 == null || (r10 = f19.r()) == null) {
                jVar = null;
            } else {
                c f20 = eVar.f();
                String i11 = (f20 == null || (r13 = f20.r()) == null) ? null : r13.i();
                c f21 = eVar.f();
                Integer h11 = (f21 == null || (r12 = f21.r()) == null) ? null : r12.h();
                c f22 = eVar.f();
                jVar = j.f(r10, i11, (String) null, h11, (f22 == null || (r11 = f22.r()) == null || (j10 = r11.j()) == null) ? null : k.g(j10, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, 31, (Object) null), 2, (Object) null);
            }
            cVar = f10.j(n10, l10, i10, e16, t11, q10, s11, p11, jVar);
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            cVar = null;
        }
        lanIpViewModel.N0(eVar2.c(bVar, cVar));
        LanIpViewModel lanIpViewModel2 = this.this$0;
        c f23 = eVar.f();
        lanIpViewModel2.W0((f23 == null || (m11 = f23.m()) == null || (h10 = m11.h()) == null) ? null : this.this$0.Q(h10));
        LanIpViewModel lanIpViewModel3 = this.this$0;
        c f24 = eVar.f();
        if (!(f24 == null || (m10 = f24.m()) == null || (g10 = m10.g()) == null)) {
            str = this.this$0.Q(g10);
        }
        lanIpViewModel3.O0(str);
        this.this$0.S().n(new com.tplink.apps.extensions.livedata.a(Boolean.TRUE));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((e) obj);
        return d1.f92397a;
    }
}
