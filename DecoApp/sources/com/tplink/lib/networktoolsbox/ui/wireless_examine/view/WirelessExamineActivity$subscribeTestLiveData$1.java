package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.y;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.TestControlEnum;
import gm.l;
import gm.p;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Pair;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/TestControlEnum;", "", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeTestLiveData$1 extends Lambda implements l<Pair<? extends TestControlEnum, ? extends Boolean>, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeTestLiveData$1$1", f = "WirelessExamineActivity.kt", i = {}, l = {559, 564, 567}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeTestLiveData$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(wirelessExamineActivity2, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x017d A[RETURN] */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
                int r2 = r0.label
                r3 = 2
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.String r6 = "scaleY"
                java.lang.String r7 = "scaleX"
                java.lang.String r8 = "alpha"
                r9 = 1
                r10 = 3
                if (r2 == 0) goto L_0x0031
                if (r2 == r9) goto L_0x002d
                if (r2 == r3) goto L_0x0028
                if (r2 != r10) goto L_0x0020
                kotlin.d0.n(r19)
                goto L_0x017e
            L_0x0020:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0028:
                kotlin.d0.n(r19)
                goto L_0x00ff
            L_0x002d:
                kotlin.d0.n(r19)
                goto L_0x0075
            L_0x0031:
                kotlin.d0.n(r19)
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r11 = r1
                android.view.View[] r12 = new android.view.View[r9]
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r11)
                com.airbnb.lottie.LottieAnimationView r2 = r2.A
                java.lang.String r13 = "viewBinding.pingAnim"
                kotlin.jvm.internal.f0.o(r2, r13)
                r13 = 0
                r12[r13] = r2
                android.view.View[] r2 = new android.view.View[r9]
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r14 = r1
                ic.t r14 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r14)
                android.widget.TextView r14 = r14.B
                java.lang.String r15 = "viewBinding.pingContentTv"
                kotlin.jvm.internal.f0.o(r14, r15)
                r2[r13] = r14
                r14 = 0
                r15 = 0
                r16 = 12
                r17 = 0
                r13 = r2
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.h4(r11, r12, r13, r14, r15, r16, r17)
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                com.airbnb.lottie.LottieAnimationView r2 = r2.D
                r2.n()
                r0.label = r9
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r4, r0)
                if (r2 != r1) goto L_0x0075
                return r1
            L_0x0075:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                android.widget.TextView r2 = r2.E
                java.lang.String r9 = "viewBinding.pingGatewayContentTv"
                kotlin.jvm.internal.f0.o(r2, r9)
                float[] r9 = new float[r10]
                r9 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r8, r9)
                float[] r11 = new float[r10]
                r11 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r2, r7, r11)
                float[] r12 = new float[r10]
                r12 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r6, r12)
                android.animation.AnimatorSet r12 = new android.animation.AnimatorSet
                r12.<init>()
                android.animation.AnimatorSet$Builder r9 = r12.play(r9)
                android.animation.AnimatorSet$Builder r9 = r9.with(r11)
                r9.with(r2)
                r12.start()
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                com.airbnb.lottie.LottieAnimationView r2 = r2.D
                java.lang.String r9 = "viewBinding.pingGatewayAnim"
                kotlin.jvm.internal.f0.o(r2, r9)
                float[] r9 = new float[r10]
                r9 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r8, r9)
                float[] r11 = new float[r10]
                r11 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r2, r7, r11)
                float[] r12 = new float[r10]
                r12 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r6, r12)
                android.animation.AnimatorSet r12 = new android.animation.AnimatorSet
                r12.<init>()
                android.animation.AnimatorSet$Builder r9 = r12.play(r9)
                android.animation.AnimatorSet$Builder r9 = r9.with(r11)
                r9.with(r2)
                r12.start()
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                com.airbnb.lottie.LottieAnimationView r2 = r2.L
                r2.n()
                r0.label = r3
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r4, r0)
                if (r2 != r1) goto L_0x00ff
                return r1
            L_0x00ff:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                android.widget.TextView r2 = r2.M
                java.lang.String r3 = "viewBinding.pingWebpageContentTv"
                kotlin.jvm.internal.f0.o(r2, r3)
                float[] r3 = new float[r10]
                r3 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r2, r8, r3)
                float[] r9 = new float[r10]
                r9 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r7, r9)
                float[] r11 = new float[r10]
                r11 = {0, 1050253722, 1065353216} // fill-array
                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r6, r11)
                android.animation.AnimatorSet r11 = new android.animation.AnimatorSet
                r11.<init>()
                android.animation.AnimatorSet$Builder r3 = r11.play(r3)
                android.animation.AnimatorSet$Builder r3 = r3.with(r9)
                r3.with(r2)
                r11.start()
                com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity r2 = r1
                ic.t r2 = com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity.C3(r2)
                com.airbnb.lottie.LottieAnimationView r2 = r2.L
                java.lang.String r3 = "viewBinding.pingWebpageAnim"
                kotlin.jvm.internal.f0.o(r2, r3)
                float[] r3 = new float[r10]
                r3 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r2, r8, r3)
                float[] r8 = new float[r10]
                r8 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r2, r7, r8)
                float[] r8 = new float[r10]
                r8 = {1065353216, 1050253722, 0} // fill-array
                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r6, r8)
                android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
                r6.<init>()
                android.animation.AnimatorSet$Builder r3 = r6.play(r3)
                android.animation.AnimatorSet$Builder r3 = r3.with(r7)
                r3.with(r2)
                r6.start()
                r0.label = r10
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r4, r0)
                if (r2 != r1) goto L_0x017e
                return r1
            L_0x017e:
                kotlin.d1 r1 = kotlin.d1.f92397a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$subscribeTestLiveData$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f55094a;

        static {
            int[] iArr = new int[TestControlEnum.values().length];
            try {
                iArr[TestControlEnum.PING_TEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f55094a = iArr;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeTestLiveData$1(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(Pair<? extends TestControlEnum, Boolean> pair) {
        if (!pair.getSecond().booleanValue()) {
            NestedScrollView nestedScrollView = WirelessExamineActivity.C3(this.this$0).f66805v2;
            f0.o(nestedScrollView, "viewBinding.scrollview");
            Object obj = this.this$0.f55085w2.get(((TestControlEnum) pair.getFirst()).toString());
            f0.m(obj);
            ExtensionKt.U(nestedScrollView, (View) obj, 0, 2, (Object) null);
            WirelessExamineActivity wirelessExamineActivity = this.this$0;
            HashMap z32 = wirelessExamineActivity.f55080b2;
            Object obj2 = z32.get(pair.getFirst() + this.this$0.f55082i2);
            f0.m(obj2);
            HashMap z33 = this.this$0.f55080b2;
            Object obj3 = z33.get(pair.getFirst() + this.this$0.f55084v2);
            f0.m(obj3);
            wirelessExamineActivity.i4((View[]) obj2, (View[]) obj3);
            this.this$0.V3().increasePercent();
        } else if (a.f55094a[((TestControlEnum) pair.getFirst()).ordinal()] == 1) {
            LifecycleCoroutineScope a10 = y.a(this.this$0);
            final WirelessExamineActivity wirelessExamineActivity2 = this.this$0;
            Job unused = BuildersKt__Builders_commonKt.launch$default(a10, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((c<? super AnonymousClass1>) null), 3, (Object) null);
        } else {
            WirelessExamineActivity wirelessExamineActivity3 = this.this$0;
            HashMap z34 = wirelessExamineActivity3.f55080b2;
            Object obj4 = z34.get(pair.getFirst() + this.this$0.f55082i2);
            f0.m(obj4);
            HashMap z35 = this.this$0.f55080b2;
            Object obj5 = z35.get(pair.getFirst() + this.this$0.f55084v2);
            f0.m(obj5);
            WirelessExamineActivity.h4(wirelessExamineActivity3, (View[]) obj4, (View[]) obj5, (gm.a) null, false, 12, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return d1.f92397a;
    }
}
