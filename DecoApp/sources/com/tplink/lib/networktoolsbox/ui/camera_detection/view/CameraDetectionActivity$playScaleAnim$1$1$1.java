package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.camera_detection.view.CameraDetectionActivity$playScaleAnim$1$1$1", f = "CameraDetectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CameraDetectionActivity$playScaleAnim$1$1$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    int label;
    final /* synthetic */ CameraDetectionActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CameraDetectionActivity$playScaleAnim$1$1$1(CameraDetectionActivity cameraDetectionActivity, c<? super CameraDetectionActivity$playScaleAnim$1$1$1> cVar) {
        super(1, cVar);
        this.this$0 = cameraDetectionActivity;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new CameraDetectionActivity$playScaleAnim$1$1$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((CameraDetectionActivity$playScaleAnim$1$1$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            ConstraintLayout constraintLayout = CameraDetectionActivity.k3(this.this$0).f66287h;
            f0.o(constraintLayout, "viewBinding.clScanRadar");
            ConstraintLayout constraintLayout2 = CameraDetectionActivity.k3(this.this$0).f66286g;
            f0.o(constraintLayout2, "viewBinding.clScanHeader");
            TPTextView tPTextView = CameraDetectionActivity.k3(this.this$0).B;
            f0.o(tPTextView, "viewBinding.tvSsidRadar");
            TPTextView tPTextView2 = CameraDetectionActivity.k3(this.this$0).A;
            f0.o(tPTextView2, "viewBinding.tvSsidHeader");
            TextView textView = CameraDetectionActivity.k3(this.this$0).f66304y;
            f0.o(textView, "viewBinding.tvProgressRadar");
            TextView textView2 = CameraDetectionActivity.k3(this.this$0).f66303x;
            f0.o(textView2, "viewBinding.tvProgressHeader");
            TextView textView3 = CameraDetectionActivity.k3(this.this$0).f66301v;
            f0.o(textView3, "viewBinding.tvPercentRadar");
            TextView textView4 = CameraDetectionActivity.k3(this.this$0).f66299t;
            f0.o(textView4, "viewBinding.tvPercentHeader");
            int height = (constraintLayout.getHeight() - CameraDetectionActivity.k3(this.this$0).f66294o.getHeight()) + this.this$0.M3();
            this.this$0.f54248b1 = tPTextView.getX() + constraintLayout.getX();
            this.this$0.f54250i1 = tPTextView.getY() + constraintLayout.getY();
            this.this$0.f54252v1 = tPTextView2.getX() + constraintLayout2.getX();
            float f10 = (float) height;
            this.this$0.f54256x1 = (tPTextView2.getY() + constraintLayout2.getY()) - f10;
            this.this$0.f54258y1 = textView.getX() + constraintLayout.getX();
            this.this$0.V1 = textView.getY() + constraintLayout.getY();
            this.this$0.f54249b2 = textView2.getX() + constraintLayout2.getX();
            this.this$0.f54251i2 = (textView2.getY() + constraintLayout2.getY()) - f10;
            this.this$0.f54253v2 = textView3.getX() + constraintLayout.getX();
            this.this$0.f54254w2 = textView3.getY() + constraintLayout.getY();
            this.this$0.f54257x2 = textView4.getX() + constraintLayout2.getX();
            this.this$0.f54259y2 = (textView4.getY() + constraintLayout2.getY()) - f10;
            this.this$0.I3(true);
            this.this$0.Z = true;
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
