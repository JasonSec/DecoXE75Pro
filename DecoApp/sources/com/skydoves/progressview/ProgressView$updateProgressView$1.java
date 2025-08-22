package com.skydoves.progressview;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ProgressView$updateProgressView$1 implements Runnable {
    final /* synthetic */ ProgressView this$0;

    ProgressView$updateProgressView$1(ProgressView progressView) {
        this.this$0 = progressView;
    }

    public final void run() {
        this.this$0.updateHighlightView();
        this.this$0.updateLabel();
        this.this$0.autoAnimate();
    }
}
