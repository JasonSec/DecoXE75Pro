package com.tplink.apps.feature.advanced.more.operationmode.viewmodel;

import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModeAnalysis;
import com.tplink.apps.feature.advanced.more.operationmode.bean.analysis.OperationModelUploadResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import l4.a;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll4/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ll4/a;)V"}, k = 3, mv = {1, 7, 1})
final class OperationModeViewModel$lteOpModeGet$1 extends Lambda implements l<a, d1> {
    final /* synthetic */ Boolean $isNeedToUpload;
    final /* synthetic */ OperationModeViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OperationModeViewModel$lteOpModeGet$1(OperationModeViewModel operationModeViewModel, Boolean bool) {
        super(1);
        this.this$0 = operationModeViewModel;
        this.$isNeedToUpload = bool;
    }

    public final void a(a aVar) {
        this.this$0.n().n(aVar.h());
        this.this$0.r().n(Boolean.valueOf(aVar.j()));
        if (f0.g(this.$isNeedToUpload, Boolean.TRUE)) {
            this.this$0.e(OperationModeAnalysis.CATEGORY_OPERATION_MODE, "Entry", b.a().z(new OperationModelUploadResult(aVar.h(), (String) null, (String) null)));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
