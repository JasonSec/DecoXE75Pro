package com.tplink.apps.feature.nat.alg.viewmodel;

import com.tplink.apps.feature.nat.alg.bean.analysis.ALGAnalysis;
import com.tplink.apps.feature.nat.alg.bean.analysis.ALGSaveReportBean;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;
import u5.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AlgViewModel$setALGInfo$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ a $algInfo;
    final /* synthetic */ AlgViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AlgViewModel$setALGInfo$3(AlgViewModel algViewModel, a aVar) {
        super(1);
        this.this$0 = algViewModel;
        this.$algInfo = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.t().n(Boolean.FALSE);
        this.this$0.e(ALGAnalysis.CATEGORY_ALG, "Save", b.a().z(new ALGSaveReportBean(this.$algInfo, SaveResult.FAILED, th2.getMessage())));
    }
}
