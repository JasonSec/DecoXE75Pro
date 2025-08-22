package androidx.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlinx.coroutines.channels.ProducerScope;

public final /* synthetic */ class s implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProducerScope f165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f166b;

    public /* synthetic */ s(ProducerScope producerScope, View view) {
        this.f165a = producerScope;
        this.f166b = view;
    }

    public final void onScrollChanged() {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1.d(this.f165a, this.f166b);
    }
}
