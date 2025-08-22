package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import kc.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/c;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/b;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "Lkotlin/d1;", "l", "<init>", "()V", "k", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class c extends b {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f54745k = new a((u) null);

    /* renamed from: l  reason: collision with root package name */
    private static final float f54746l = 43.0f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/c$a;", "", "", "DIAMOND_WIDTH", "F", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public void l(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        int a10 = kc.a.a(context, f54746l);
        b.a aVar = b.f67153a;
        Bitmap a11 = aVar.a(context, "pic/diamond.png");
        f0.m(a11);
        Bitmap b10 = aVar.b(a11, a10);
        f0.m(b10);
        r(b10);
        x(d.L0(((float) gameView.getWidth()) - h()) - kc.a.b(context, 10));
        y(kc.a.b(context, 10));
    }
}
