package com.tplink.apps.feature.qos.dpi.viewmodel;

import android.view.View;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "Landroid/view/View;", "a", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;"}, k = 3, mv = {1, 7, 1})
final class DpiQosCreateViewModel$mHideDialogImeEvent$2 extends Lambda implements a<SingleLiveEvent<View>> {
    final /* synthetic */ DpiQosCreateViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosCreateViewModel$mHideDialogImeEvent$2(DpiQosCreateViewModel dpiQosCreateViewModel) {
        super(0);
        this.this$0 = dpiQosCreateViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final SingleLiveEvent<View> invoke() {
        return this.this$0.C;
    }
}
