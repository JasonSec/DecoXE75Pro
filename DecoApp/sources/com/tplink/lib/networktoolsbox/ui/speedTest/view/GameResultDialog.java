package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.content.res.h;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%B+\b\u0016\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010&\u001a\u00020\f\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016¢\u0006\u0004\b$\u0010(J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0006\u0010\b\u001a\u00020\u0005J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0007R*\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R:\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00168\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u000f\u0010\u0019\"\u0004\b\u001a\u0010\u001bR#\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/GameResultDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "onCreate", "show", "d", "Landroid/view/View;", "v", "onClick", "", "g", "value", "a", "I", "c", "()I", "f", "(I)V", "result", "Lkotlin/Function0;", "b", "Lgm/a;", "()Lgm/a;", "e", "(Lgm/a;)V", "finishListener", "Lcom/airbnb/lottie/LottieAnimationView;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "()Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnim", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "gameResult", "finishBlock", "(Landroid/content/Context;ILgm/a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GameResultDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private int f54652a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private gm.a<d1> f54653b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f54654c;

    /* renamed from: d  reason: collision with root package name */
    private c f54655d;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/GameResultDialog$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GameResultDialog f54656a;

        a(GameResultDialog gameResultDialog) {
            this.f54656a = gameResultDialog;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            gm.a<d1> a10 = this.f54656a.a();
            if (a10 != null) {
                a10.invoke();
            }
            this.f54656a.dismiss();
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameResultDialog(@NotNull Context context) {
        super(context, c.s.Widget_NetworkTools_SpeedTestResultDialog);
        f0.p(context, "context");
        this.f54654c = r.a(new GameResultDialog$lottieAnim$2(this));
        setContentView(c.l.tools_dialog_game_result);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameResultDialog(@NotNull Context context, int i10, @Nullable gm.a<d1> aVar) {
        super(context);
        f0.p(context, "context");
        this.f54654c = r.a(new GameResultDialog$lottieAnim$2(this));
        f(i10);
        e(aVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GameResultDialog(Context context, int i10, gm.a aVar, int i11, u uVar) {
        this(context, i10, (i11 & 4) != 0 ? null : aVar);
    }

    @Nullable
    public final gm.a<d1> a() {
        return this.f54653b;
    }

    public final LottieAnimationView b() {
        return (LottieAnimationView) this.f54654c.getValue();
    }

    public final int c() {
        return this.f54652a;
    }

    public final void d() {
        ((TextView) findViewById(c.i.result_text)).setText(String.valueOf(this.f54652a));
        ((ImageView) findViewById(c.i.back_img)).setImageDrawable(h.g(getContext().getResources(), g(), (Resources.Theme) null));
        b().A();
    }

    public final void e(@Nullable gm.a<d1> aVar) {
        this.f54653b = aVar;
    }

    public final void f(int i10) {
        this.f54652a = i10;
    }

    @DrawableRes
    public final int g() {
        int i10 = this.f54652a;
        boolean z10 = true;
        if (i10 >= 0 && i10 < 301) {
            return c.h.tools_copper_rtl;
        }
        if (300 > i10 || i10 >= 701) {
            z10 = false;
        }
        return z10 ? c.h.tools_silver_rtl : c.h.tools_gold_rtl;
    }

    public void onClick(@Nullable View view) {
        if (this.f54655d == null) {
            this.f54655d = new sb.c();
        }
        this.f54655d.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/view/GameResultDialog", "onClick", new Object[]{view}));
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        b().i(new a(this));
    }

    public void show() {
        super.show();
        d();
    }
}
