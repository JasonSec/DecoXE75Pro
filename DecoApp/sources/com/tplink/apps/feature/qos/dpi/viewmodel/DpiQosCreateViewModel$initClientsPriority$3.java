package com.tplink.apps.feature.qos.dpi.viewmodel;

import com.tplink.apps.data.qos.dpi.model.a;
import com.tplink.apps.data.qos.dpi.model.d;
import gm.l;
import io.reactivex.g;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class DpiQosCreateViewModel$initClientsPriority$3 extends Lambda implements l<Boolean, g> {
    final /* synthetic */ DpiQosCreateViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosCreateViewModel$initClientsPriority$3(DpiQosCreateViewModel dpiQosCreateViewModel) {
        super(1);
        this.this$0 = dpiQosCreateViewModel;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Boolean bool) {
        z<a> zVar;
        f0.p(bool, "it");
        if (bool.booleanValue()) {
            DpiQosCreateViewModel dpiQosCreateViewModel = this.this$0;
            zVar = dpiQosCreateViewModel.j0(CollectionsKt___CollectionsKt.Q5(dpiQosCreateViewModel.h0()));
        } else {
            zVar = this.this$0.p().b(new d(true, this.this$0.X().e(), this.this$0.X().c(), (List) null, 8, (u) null));
        }
        return zVar.ignoreElements();
    }
}
