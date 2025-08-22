package com.tplink.apps.feature.lan.ip.lanip.viewmodel;

import com.google.gson.Gson;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.extensions.livedata.a;
import com.tplink.apps.feature.lan.ip.lanip.bean.analysis.LANIPSaveInfoReportBean;
import com.tplink.apps.feature.lan.ip.lanip.bean.analysis.SaveResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "throwable", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LanIpViewModel$lanIpSetV1$1$4 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ e $lanIpBean;
    final /* synthetic */ LanIpViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpViewModel$lanIpSetV1$1$4(LanIpViewModel lanIpViewModel, e eVar) {
        super(1);
        this.this$0 = lanIpViewModel;
        this.$lanIpBean = eVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.T().n(new a(1));
        LanIpViewModel lanIpViewModel = this.this$0;
        Gson a10 = b.a();
        com.tplink.apps.data.lan.ip.lanip.model.b e10 = this.$lanIpBean.e();
        String str = null;
        String o10 = e10 != null ? e10.o() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e11 = this.$lanIpBean.e();
        if (e11 != null) {
            str = e11.v();
        }
        lanIpViewModel.e(w7.a.f35201b, "Entry", a10.z(new LANIPSaveInfoReportBean(o10, str, SaveResult.SUCCESS, th2.getMessage())));
    }
}
