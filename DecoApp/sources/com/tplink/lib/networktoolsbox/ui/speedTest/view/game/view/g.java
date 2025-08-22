package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b6\u00107J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eJ\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0000R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010)\u001a\u00020#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00102\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\u000e8VX\u0004¢\u0006\u0006\u001a\u0004\b3\u0010,R\u0014\u00103\u001a\u00020\u000e8VX\u0004¢\u0006\u0006\u001a\u0004\b5\u0010,¨\u00068"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "Lkotlin/d1;", "k", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "", "dx", "dy", "o", "destX", "destY", "p", "b", "Landroid/graphics/RectF;", "g", "obj", "Landroid/graphics/PointF;", "e", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "d", "()Landroid/graphics/Bitmap;", "r", "(Landroid/graphics/Bitmap;)V", "bitmap", "", "Z", "n", "()Z", "s", "(Z)V", "isDead", "F", "i", "()F", "t", "(F)V", "x", "j", "u", "y", "h", "w", "f", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f54752a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f54753b;

    /* renamed from: c  reason: collision with root package name */
    private float f54754c;

    /* renamed from: d  reason: collision with root package name */
    private float f54755d;

    public final void b(float f10, float f11) {
        float f12 = (float) 2;
        this.f54754c = f10 - (h() / f12);
        this.f54755d = f11 - (f() / f12);
    }

    public abstract void c(@NotNull GameView gameView, @Nullable Canvas canvas);

    @NotNull
    public final Bitmap d() {
        Bitmap bitmap = this.f54752a;
        if (bitmap != null) {
            return bitmap;
        }
        f0.S("bitmap");
        return null;
    }

    @Nullable
    public final PointF e(@NotNull g gVar) {
        f0.p(gVar, "obj");
        RectF g10 = g();
        RectF g11 = gVar.g();
        RectF rectF = new RectF();
        if (rectF.setIntersect(g10, g11)) {
            return new PointF(rectF.centerX(), rectF.centerY());
        }
        return null;
    }

    public float f() {
        return (float) d().getHeight();
    }

    @NotNull
    public final RectF g() {
        return new RectF(this.f54754c, this.f54755d, this.f54754c + h(), this.f54755d + f());
    }

    public float h() {
        return (float) d().getWidth();
    }

    public final float i() {
        return this.f54754c;
    }

    public final float j() {
        return this.f54755d;
    }

    public final void k(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        l(gameView, context);
        m(gameView, context);
    }

    public abstract void l(@NotNull GameView gameView, @NotNull Context context);

    public abstract void m(@NotNull GameView gameView, @NotNull Context context);

    public final boolean n() {
        return this.f54753b;
    }

    public final void o(float f10, float f11) {
        this.f54754c += f10;
        this.f54755d += f11;
    }

    public final void p(float f10, float f11) {
        this.f54754c = f10;
        this.f54755d = f11;
    }

    public abstract void q(@NotNull GameView gameView);

    public final void r(@NotNull Bitmap bitmap) {
        f0.p(bitmap, "<set-?>");
        this.f54752a = bitmap;
    }

    public final void s(boolean z10) {
        this.f54753b = z10;
    }

    public final void t(float f10) {
        this.f54754c = f10;
    }

    public final void u(float f10) {
        this.f54755d = f10;
    }
}
