package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.terminal.view.TerminalSearchActivity$playScaleAnim$1$1$1", f = "TerminalSearchActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TerminalSearchActivity$playScaleAnim$1$1$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    int label;
    final /* synthetic */ TerminalSearchActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TerminalSearchActivity$playScaleAnim$1$1$1(TerminalSearchActivity terminalSearchActivity, c<? super TerminalSearchActivity$playScaleAnim$1$1$1> cVar) {
        super(1, cVar);
        this.this$0 = terminalSearchActivity;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new TerminalSearchActivity$playScaleAnim$1$1$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((TerminalSearchActivity$playScaleAnim$1$1$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            ConstraintLayout constraintLayout = TerminalSearchActivity.m3(this.this$0).f66670c;
            f0.o(constraintLayout, "viewBinding.clScanRadar");
            ConstraintLayout constraintLayout2 = TerminalSearchActivity.m3(this.this$0).f66669b;
            f0.o(constraintLayout2, "viewBinding.clScanHeader");
            TPTextView tPTextView = TerminalSearchActivity.m3(this.this$0).A;
            f0.o(tPTextView, "viewBinding.tvSsidRadar");
            TPTextView tPTextView2 = TerminalSearchActivity.m3(this.this$0).f66693z;
            f0.o(tPTextView2, "viewBinding.tvSsidHeader");
            TextView textView = TerminalSearchActivity.m3(this.this$0).f66690w;
            f0.o(textView, "viewBinding.tvProgressRadar");
            TextView textView2 = TerminalSearchActivity.m3(this.this$0).f66689v;
            f0.o(textView2, "viewBinding.tvProgressHeader");
            TextView textView3 = TerminalSearchActivity.m3(this.this$0).f66687t;
            f0.o(textView3, "viewBinding.tvPercentRadar");
            TextView textView4 = TerminalSearchActivity.m3(this.this$0).f66685r;
            f0.o(textView4, "viewBinding.tvPercentHeader");
            int height = (TerminalSearchActivity.m3(this.this$0).f66670c.getHeight() - TerminalSearchActivity.m3(this.this$0).f66680m.getHeight()) + this.this$0.M3();
            this.this$0.Z = tPTextView.getX() + constraintLayout.getX();
            this.this$0.f54786b1 = tPTextView.getY() + constraintLayout.getY();
            this.this$0.f54788i1 = tPTextView2.getX() + constraintLayout2.getX();
            float f10 = (float) height;
            this.this$0.f54790v1 = (tPTextView2.getY() + constraintLayout2.getY()) - f10;
            this.this$0.f54794x1 = textView.getX() + constraintLayout.getX();
            this.this$0.f54796y1 = textView.getY() + constraintLayout.getY();
            this.this$0.V1 = textView2.getX() + constraintLayout2.getX();
            this.this$0.f54787b2 = (textView2.getY() + constraintLayout2.getY()) - f10;
            this.this$0.f54789i2 = textView3.getX() + constraintLayout.getX();
            this.this$0.f54791v2 = textView3.getY() + constraintLayout.getY();
            this.this$0.f54792w2 = textView4.getX() + constraintLayout2.getX();
            this.this$0.f54795x2 = (textView4.getY() + constraintLayout2.getY()) - f10;
            this.this$0.J3(true);
            this.this$0.X = true;
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
