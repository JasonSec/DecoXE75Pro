package com.tplink.apps.feature.qos.dpi.viewmodel;

import com.tplink.apps.data.qos.dpi.model.a;
import com.tplink.apps.data.qos.dpi.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/a;", "it", "", "a", "(Lcom/tplink/apps/data/qos/dpi/model/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class DpiQosCreateViewModel$handleScenePriorityModify$1 extends Lambda implements l<a, Boolean> {
    final /* synthetic */ DpiQosCreateViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosCreateViewModel$handleScenePriorityModify$1(DpiQosCreateViewModel dpiQosCreateViewModel) {
        super(1);
        this.this$0 = dpiQosCreateViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull a aVar) {
        f0.p(aVar, "it");
        boolean z10 = true;
        if (!this.this$0.Y() || this.this$0.V()) {
            b j10 = this.this$0.j();
            if (!(j10 != null && j10.s())) {
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
