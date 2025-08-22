package androidx.activity;

import android.view.View;
import kotlinx.coroutines.channels.ProducerScope;

public final /* synthetic */ class r implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProducerScope f116a;

    public /* synthetic */ r(ProducerScope producerScope) {
        this.f116a = producerScope;
    }

    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1.c(this.f116a, view, i10, i11, i12, i13, i14, i15, i16, i17);
    }
}
