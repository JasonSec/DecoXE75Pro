package com.skydoves.progressview;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ProgressView$updateLabel$2 implements Runnable {
    final /* synthetic */ ProgressView this$0;

    ProgressView$updateLabel$2(ProgressView progressView) {
        this.this$0 = progressView;
    }

    public final void run() {
        a aVar;
        float f10;
        ProgressView progressView;
        if (((float) this.this$0.getLabelView().getWidth()) + this.this$0.getLabelSpace() < ProgressView.getProgressSize$default(this.this$0, 0.0f, 1, (Object) null)) {
            progressView = this.this$0;
            f10 = (ProgressView.getProgressSize$default(progressView, 0.0f, 1, (Object) null) - ((float) this.this$0.getLabelView().getWidth())) - this.this$0.getLabelSpace();
            aVar = new a<d1>(this) {
                final /* synthetic */ ProgressView$updateLabel$2 this$0;

                {
                    this.this$0 = r1;
                }

                public final void invoke() {
                    this.this$0.this$0.getLabelView().setTextColor(this.this$0.this$0.getLabelColorInner());
                }
            };
        } else {
            progressView = this.this$0;
            f10 = ProgressView.getProgressSize$default(progressView, 0.0f, 1, (Object) null) + this.this$0.getLabelSpace();
            aVar = new a<d1>(this) {
                final /* synthetic */ ProgressView$updateLabel$2 this$0;

                {
                    this.this$0 = r1;
                }

                public final void invoke() {
                    this.this$0.this$0.getLabelView().setTextColor(this.this$0.this$0.getLabelColorOuter());
                }
            };
        }
        progressView.setLabelViewPosition(f10, aVar);
    }
}
