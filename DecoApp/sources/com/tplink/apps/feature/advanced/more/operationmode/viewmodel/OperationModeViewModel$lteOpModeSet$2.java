package com.tplink.apps.feature.advanced.more.operationmode.viewmodel;

import androidx.lifecycle.f0;
import com.tplink.apps.extensions.livedata.a;
import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModeAnalysis;
import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModelUploadResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class OperationModeViewModel$lteOpModeSet$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ String $mode;
    final /* synthetic */ OperationModeViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OperationModeViewModel$lteOpModeSet$2(OperationModeViewModel operationModeViewModel, String str) {
        super(1);
        this.this$0 = operationModeViewModel;
        this.$mode = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        a aVar;
        f0<a<Boolean>> f0Var;
        m4.a k10 = this.this$0.f30180c;
        kotlin.jvm.internal.f0.o(th2, "it");
        if (!k10.h(th2)) {
            f0Var = this.this$0.o();
            aVar = new a(Boolean.FALSE);
        } else {
            f0Var = this.this$0.o();
            aVar = new a(Boolean.TRUE);
        }
        f0Var.n(aVar);
        this.this$0.e(OperationModeAnalysis.CATEGORY_OPERATION_MODE, "Entry", b.a().z(new OperationModelUploadResult(this.$mode, "failed", th2.getMessage())));
    }
}
