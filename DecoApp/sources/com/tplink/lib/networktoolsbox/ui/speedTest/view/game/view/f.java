package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import kc.a;
import kc.b;
import kc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0004\u001a\u00020\u0003J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/f;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "Lkc/c;", "Lkotlin/d1;", "v", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "a", "", "e", "F", "mOriX", "f", "mOriY", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class f extends g implements c {

    /* renamed from: e  reason: collision with root package name */
    private float f54750e;

    /* renamed from: f  reason: collision with root package name */
    private float f54751f;

    public void a() {
        t(this.f54750e);
        u(this.f54751f);
    }

    public void c(@NotNull GameView gameView, @Nullable Canvas canvas) {
        f0.p(gameView, "gameView");
        if (canvas != null) {
            canvas.drawBitmap(d(), i(), j(), (Paint) null);
        }
    }

    public void l(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        b.a aVar = b.f67153a;
        Bitmap b10 = aVar.b(aVar.a(context, "pic/tools_speed_up.png"), a.b(context, 127));
        f0.m(b10);
        r(b10);
    }

    public void m(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        b(((float) gameView.getWidth()) / 2.0f, ((float) gameView.getHeight()) * 0.3f);
        this.f54750e = i();
        this.f54751f = j();
        s(true);
    }

    public void q(@NotNull GameView gameView) {
        f0.p(gameView, "gameView");
        if (!n()) {
            o(0.0f, gameView.getPxSpeed());
            if (j() > ((float) gameView.getHeight())) {
                s(true);
            }
        }
    }

    public final void v() {
        a();
        s(false);
    }
}
