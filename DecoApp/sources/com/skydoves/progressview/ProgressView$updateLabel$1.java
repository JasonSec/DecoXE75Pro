package com.skydoves.progressview;

import com.skydoves.progressview.TextForm;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/skydoves/progressview/TextForm$Builder;", "Lkotlin/d1;", "invoke", "(Lcom/skydoves/progressview/TextForm$Builder;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ProgressView$updateLabel$1 extends Lambda implements l<TextForm.Builder, d1> {
    final /* synthetic */ ProgressView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ProgressView$updateLabel$1(ProgressView progressView) {
        super(1);
        this.this$0 = progressView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TextForm.Builder) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull TextForm.Builder builder) {
        f0.q(builder, "$receiver");
        builder.text = this.this$0.getLabelText();
        builder.textSize = this.this$0.getLabelSize();
        builder.textTypeface = this.this$0.getLabelTypeface();
        builder.textTypefaceObject = this.this$0.getLabelTypefaceObject();
    }
}
