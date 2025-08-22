package androidx.activity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Landroid/graphics/Rect;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends SuspendLambda implements p<ProducerScope<? super Rect>, c<? super d1>, Object> {
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"androidx/activity/PipHintTrackerKt$trackPipAnimationHintView$flow$1$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProducerScope<Rect> f91a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f92b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver.OnScrollChangedListener f93c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View.OnLayoutChangeListener f94d;

        a(ProducerScope<? super Rect> producerScope, View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener) {
            this.f91a = producerScope;
            this.f92b = view;
            this.f93c = onScrollChangedListener;
            this.f94d = onLayoutChangeListener;
        }

        public void onViewAttachedToWindow(@NotNull View view) {
            f0.p(view, "v");
            this.f91a.m57trySendJP2dKIU(PipHintTrackerKt.c(this.f92b));
            this.f92b.getViewTreeObserver().addOnScrollChangedListener(this.f93c);
            this.f92b.addOnLayoutChangeListener(this.f94d);
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            f0.p(view, "v");
            view.getViewTreeObserver().removeOnScrollChangedListener(this.f93c);
            view.removeOnLayoutChangeListener(this.f94d);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PipHintTrackerKt$trackPipAnimationHintView$flow$1(View view, c<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> cVar) {
        super(2, cVar);
        this.$view = view;
    }

    /* access modifiers changed from: private */
    public static final void c(ProducerScope producerScope, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 != i14 || i12 != i16 || i11 != i15 || i13 != i17) {
            f0.o(view, "v");
            producerScope.m57trySendJP2dKIU(PipHintTrackerKt.c(view));
        }
    }

    /* access modifiers changed from: private */
    public static final void d(ProducerScope producerScope, View view) {
        producerScope.m57trySendJP2dKIU(PipHintTrackerKt.c(view));
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.$view, cVar);
        pipHintTrackerKt$trackPipAnimationHintView$flow$1.L$0 = obj;
        return pipHintTrackerKt$trackPipAnimationHintView$flow$1;
    }

    @Nullable
    public final Object invoke(@NotNull ProducerScope<? super Rect> producerScope, @Nullable c<? super d1> cVar) {
        return ((PipHintTrackerKt$trackPipAnimationHintView$flow$1) create(producerScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            final r rVar = new r(producerScope);
            final s sVar = new s(producerScope, this.$view);
            final a aVar = new a(producerScope, this.$view, sVar, rVar);
            if (a.f97a.a(this.$view)) {
                producerScope.m57trySendJP2dKIU(PipHintTrackerKt.c(this.$view));
                this.$view.getViewTreeObserver().addOnScrollChangedListener(sVar);
                this.$view.addOnLayoutChangeListener(rVar);
            }
            this.$view.addOnAttachStateChangeListener(aVar);
            final View view = this.$view;
            AnonymousClass1 r52 = new gm.a<d1>() {
                public final void invoke() {
                    view.getViewTreeObserver().removeOnScrollChangedListener(sVar);
                    view.removeOnLayoutChangeListener(rVar);
                    view.removeOnAttachStateChangeListener(aVar);
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, r52, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}
