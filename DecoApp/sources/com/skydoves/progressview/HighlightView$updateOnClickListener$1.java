package com.skydoves.progressview;

import android.view.View;
import kotlin.Metadata;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class HighlightView$updateOnClickListener$1 implements View.OnClickListener {
    private c $$clickProxy;
    final /* synthetic */ HighlightView this$0;

    HighlightView$updateOnClickListener$1(HighlightView highlightView) {
        this.this$0 = highlightView;
    }

    public final void onClick(View view) {
        if (this.$$clickProxy == null) {
            this.$$clickProxy = new c();
        }
        if (!this.$$clickProxy.b(d.b("com/skydoves/progressview/HighlightView$updateOnClickListener$1", "onClick", new Object[]{view}))) {
            HighlightView highlightView = this.this$0;
            highlightView.setHighlighting(true ^ highlightView.getHighlighting());
            OnProgressClickListener onProgressClickListener = this.this$0.getOnProgressClickListener();
            if (onProgressClickListener != null) {
                onProgressClickListener.onClickProgress(this.this$0.getHighlighting());
            }
        }
    }
}
