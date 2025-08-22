package androidx.core.animation;

import android.animation.Animator;
import androidx.annotation.RequiresApi;
import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a5\u0010\b\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\t\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\n\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a5\u0010\u000b\u001a\u00020\u0007*\u00020\u00002#\b\u0004\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0007\u001a/\u0010\u000e\u001a\u00020\f*\u00020\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0007\u001a¤\u0001\u0010\u0013\u001a\u00020\u0007*\u00020\u00002#\b\u0006\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\bø\u0001\u0000\u001aV\u0010\u0016\u001a\u00020\f*\u00020\u00002#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0007\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0017"}, d2 = {"Landroid/animation/Animator;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animator", "Lkotlin/d1;", "action", "Landroid/animation/Animator$AnimatorListener;", "f", "j", "e", "h", "Landroid/animation/Animator$AnimatorPauseListener;", "i", "g", "onEnd", "onStart", "onCancel", "onRepeat", "a", "onResume", "onPause", "c", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class AnimatorKt {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"androidx/core/animation/AnimatorKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8074a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8075b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8076c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8077d;

        public a(l<? super Animator, d1> lVar, l<? super Animator, d1> lVar2, l<? super Animator, d1> lVar3, l<? super Animator, d1> lVar4) {
            this.f8074a = lVar;
            this.f8075b = lVar2;
            this.f8076c = lVar3;
            this.f8077d = lVar4;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8076c.invoke(animator);
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8075b.invoke(animator);
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8074a.invoke(animator);
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8077d.invoke(animator);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"androidx/core/animation/AnimatorKt$b", "Landroid/animation/Animator$AnimatorPauseListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationPause", "onAnimationResume", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorPauseListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8080a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l<Animator, d1> f8081b;

        b(l<? super Animator, d1> lVar, l<? super Animator, d1> lVar2) {
            this.f8080a = lVar;
            this.f8081b = lVar2;
        }

        public void onAnimationPause(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8080a.invoke(animator);
        }

        public void onAnimationResume(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8081b.invoke(animator);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"androidx/core/animation/AnimatorKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f8082a;

        public c(l lVar) {
            this.f8082a = lVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8082a.invoke(animator);
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"androidx/core/animation/AnimatorKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f8083a;

        public d(l lVar) {
            this.f8083a = lVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8083a.invoke(animator);
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"androidx/core/animation/AnimatorKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f8084a;

        public e(l lVar) {
            this.f8084a = lVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8084a.invoke(animator);
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"androidx/core/animation/AnimatorKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f8085a;

        public f(l lVar) {
            this.f8085a = lVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animator");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animator");
            this.f8085a.invoke(animator);
        }
    }

    @NotNull
    public static final Animator.AnimatorListener a(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar, @NotNull l<? super Animator, d1> lVar2, @NotNull l<? super Animator, d1> lVar3, @NotNull l<? super Animator, d1> lVar4) {
        f0.p(animator, "<this>");
        f0.p(lVar, "onEnd");
        f0.p(lVar2, "onStart");
        f0.p(lVar3, "onCancel");
        f0.p(lVar4, "onRepeat");
        a aVar = new a(lVar4, lVar, lVar3, lVar2);
        animator.addListener(aVar);
        return aVar;
    }

    public static /* synthetic */ Animator.AnimatorListener b(Animator animator, l lVar, l lVar2, l lVar3, l lVar4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = AnimatorKt$addListener$1.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            lVar2 = AnimatorKt$addListener$2.INSTANCE;
        }
        if ((i10 & 4) != 0) {
            lVar3 = AnimatorKt$addListener$3.INSTANCE;
        }
        if ((i10 & 8) != 0) {
            lVar4 = AnimatorKt$addListener$4.INSTANCE;
        }
        f0.p(animator, "<this>");
        f0.p(lVar, "onEnd");
        f0.p(lVar2, "onStart");
        f0.p(lVar3, "onCancel");
        f0.p(lVar4, "onRepeat");
        a aVar = new a(lVar4, lVar, lVar3, lVar2);
        animator.addListener(aVar);
        return aVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Animator.AnimatorPauseListener c(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar, @NotNull l<? super Animator, d1> lVar2) {
        f0.p(animator, "<this>");
        f0.p(lVar, "onResume");
        f0.p(lVar2, "onPause");
        b bVar = new b(lVar2, lVar);
        a.a(animator, bVar);
        return bVar;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener d(Animator animator, l lVar, l lVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = AnimatorKt$addPauseListener$1.f8078a;
        }
        if ((i10 & 2) != 0) {
            lVar2 = AnimatorKt$addPauseListener$2.f8079a;
        }
        return c(animator, lVar, lVar2);
    }

    @NotNull
    public static final Animator.AnimatorListener e(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        c cVar = new c(lVar);
        animator.addListener(cVar);
        return cVar;
    }

    @NotNull
    public static final Animator.AnimatorListener f(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        d dVar = new d(lVar);
        animator.addListener(dVar);
        return dVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Animator.AnimatorPauseListener g(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        return d(animator, (l) null, lVar, 1, (Object) null);
    }

    @NotNull
    public static final Animator.AnimatorListener h(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        e eVar = new e(lVar);
        animator.addListener(eVar);
        return eVar;
    }

    @RequiresApi(19)
    @NotNull
    public static final Animator.AnimatorPauseListener i(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        return d(animator, lVar, (l) null, 2, (Object) null);
    }

    @NotNull
    public static final Animator.AnimatorListener j(@NotNull Animator animator, @NotNull l<? super Animator, d1> lVar) {
        f0.p(animator, "<this>");
        f0.p(lVar, h.f54092e);
        f fVar = new f(lVar);
        animator.addListener(fVar);
        return fVar;
    }
}
