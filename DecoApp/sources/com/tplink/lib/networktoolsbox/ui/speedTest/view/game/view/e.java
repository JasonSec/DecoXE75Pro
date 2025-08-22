package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import kc.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/e;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "v", "Lkotlin/d1;", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "e", "Landroid/graphics/Bitmap;", "w", "()Landroid/graphics/Bitmap;", "x", "(Landroid/graphics/Bitmap;)V", "mMaskBitmap", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class e extends g {

    /* renamed from: e  reason: collision with root package name */
    public Bitmap f54749e;

    private final Bitmap v(GameView gameView, Context context) {
        Bitmap a10 = b.f67153a.a(context, "pic/background.png");
        f0.m(a10);
        int width = gameView.getWidth();
        int height = gameView.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        new Canvas(createBitmap).drawBitmap(a10, new Rect(0, 0, a10.getWidth(), a10.getHeight() - 2), new Rect(0, 0, width, height), (Paint) null);
        return createBitmap;
    }

    public void c(@NotNull GameView gameView, @Nullable Canvas canvas) {
        f0.p(gameView, "gameView");
        if (canvas != null) {
            canvas.drawBitmap(d(), i(), j(), (Paint) null);
        }
        if (canvas != null) {
            canvas.drawBitmap(d(), i(), j() - f(), (Paint) null);
        }
        if (canvas != null) {
            canvas.drawBitmap(d(), i(), j() - (f() * ((float) 2)), (Paint) null);
        }
        RectF rectF = new RectF(0.0f, gameView.l(0.0f), (float) gameView.getWidth(), ((float) gameView.getHeight()) / 2.0f);
        if (canvas != null) {
            canvas.drawBitmap(w(), (Rect) null, rectF, (Paint) null);
        }
    }

    public void l(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        Bitmap a10 = b.f67153a.a(context, "pic/mask.png");
        f0.m(a10);
        x(a10);
        r(v(gameView, context));
    }

    public void m(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        t(0.0f);
        u(gameView.l(0.0f));
    }

    public void q(@NotNull GameView gameView) {
        f0.p(gameView, "gameView");
        o(0.0f, gameView.getPxSpeed());
        if (j() > ((float) gameView.getHeight())) {
            u(0.0f);
        }
    }

    @NotNull
    public final Bitmap w() {
        Bitmap bitmap = this.f54749e;
        if (bitmap != null) {
            return bitmap;
        }
        f0.S("mMaskBitmap");
        return null;
    }

    public final void x(@NotNull Bitmap bitmap) {
        f0.p(bitmap, "<set-?>");
        this.f54749e = bitmap;
    }
}
