package androidx.core.transition;

import android.annotation.SuppressLint;
import android.transition.Transition;
import androidx.annotation.RequiresApi;
import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a5\u0010\b\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\t\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\n\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\u000b\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\f\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001aÉ\u0001\u0010\u0012\u001a\u00020\u0007*\u00020\u00002#\b\u0006\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0013"}, d2 = {"Landroid/transition/Transition;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "transition", "Lkotlin/d1;", "action", "Landroid/transition/Transition$TransitionListener;", "d", "g", "c", "f", "e", "onEnd", "onStart", "onCancel", "onResume", "onPause", "a", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
@SuppressLint({"ClassVerificationFailure"})
public final class TransitionKt {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<Transition, d1> f9405a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l<Transition, d1> f9406b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l<Transition, d1> f9407c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ l<Transition, d1> f9408d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l<Transition, d1> f9409e;

        public a(l<? super Transition, d1> lVar, l<? super Transition, d1> lVar2, l<? super Transition, d1> lVar3, l<? super Transition, d1> lVar4, l<? super Transition, d1> lVar5) {
            this.f9405a = lVar;
            this.f9406b = lVar2;
            this.f9407c = lVar3;
            this.f9408d = lVar4;
            this.f9409e = lVar5;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9408d.invoke(transition);
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9405a.invoke(transition);
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9407c.invoke(transition);
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9406b.invoke(transition);
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9409e.invoke(transition);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f9410a;

        public b(l lVar) {
            this.f9410a = lVar;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9410a.invoke(transition);
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f9411a;

        public c(l lVar) {
            this.f9411a = lVar;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9411a.invoke(transition);
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f9412a;

        public d(l lVar) {
            this.f9412a = lVar;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9412a.invoke(transition);
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f9413a;

        public e(l lVar) {
            this.f9413a = lVar;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9413a.invoke(transition);
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/core/transition/TransitionKt$a", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "transition", "Lkotlin/d1;", "onTransitionEnd", "onTransitionResume", "onTransitionPause", "onTransitionCancel", "onTransitionStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements Transition.TransitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f9414a;

        public f(l lVar) {
            this.f9414a = lVar;
        }

        public void onTransitionCancel(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionEnd(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionPause(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionResume(@NotNull Transition transition) {
            f0.p(transition, "transition");
        }

        public void onTransitionStart(@NotNull Transition transition) {
            f0.p(transition, "transition");
            this.f9414a.invoke(transition);
        }
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener a(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar, @NotNull l<? super Transition, d1> lVar2, @NotNull l<? super Transition, d1> lVar3, @NotNull l<? super Transition, d1> lVar4, @NotNull l<? super Transition, d1> lVar5) {
        f0.p(transition, "<this>");
        f0.p(lVar, "onEnd");
        f0.p(lVar2, "onStart");
        f0.p(lVar3, "onCancel");
        f0.p(lVar4, "onResume");
        f0.p(lVar5, "onPause");
        a aVar = new a(lVar, lVar4, lVar5, lVar3, lVar2);
        transition.addListener(aVar);
        return aVar;
    }

    public static /* synthetic */ Transition.TransitionListener b(Transition transition, l lVar, l lVar2, l lVar3, l lVar4, l lVar5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = TransitionKt$addListener$1.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            lVar2 = TransitionKt$addListener$2.INSTANCE;
        }
        l lVar6 = lVar2;
        if ((i10 & 4) != 0) {
            lVar3 = TransitionKt$addListener$3.INSTANCE;
        }
        l lVar7 = lVar3;
        if ((i10 & 8) != 0) {
            lVar4 = TransitionKt$addListener$4.INSTANCE;
        }
        if ((i10 & 16) != 0) {
            lVar5 = TransitionKt$addListener$5.INSTANCE;
        }
        f0.p(transition, "<this>");
        f0.p(lVar, "onEnd");
        f0.p(lVar6, "onStart");
        f0.p(lVar7, "onCancel");
        f0.p(lVar4, "onResume");
        f0.p(lVar5, "onPause");
        a aVar = new a(lVar, lVar4, lVar5, lVar7, lVar6);
        transition.addListener(aVar);
        return aVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener c(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar) {
        f0.p(transition, "<this>");
        f0.p(lVar, h.f54092e);
        b bVar = new b(lVar);
        transition.addListener(bVar);
        return bVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener d(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar) {
        f0.p(transition, "<this>");
        f0.p(lVar, h.f54092e);
        c cVar = new c(lVar);
        transition.addListener(cVar);
        return cVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener e(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar) {
        f0.p(transition, "<this>");
        f0.p(lVar, h.f54092e);
        d dVar = new d(lVar);
        transition.addListener(dVar);
        return dVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener f(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar) {
        f0.p(transition, "<this>");
        f0.p(lVar, h.f54092e);
        e eVar = new e(lVar);
        transition.addListener(eVar);
        return eVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Transition.TransitionListener g(@NotNull Transition transition, @NotNull l<? super Transition, d1> lVar) {
        f0.p(transition, "<this>");
        f0.p(lVar, h.f54092e);
        f fVar = new f(lVar);
        transition.addListener(fVar);
        return fVar;
    }
}
