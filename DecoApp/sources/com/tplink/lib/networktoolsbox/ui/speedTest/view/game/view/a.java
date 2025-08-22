package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;
import kc.b;
import kc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00158VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/a;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "Lkc/c;", "", "w", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "Lkotlin/d1;", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "a", "", "e", "I", "mLoopFactor", "", "f", "F", "mOriX", "g", "mOriY", "h", "mTargetY", "()F", "<init>", "()V", "i", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class a extends g implements c {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final C0437a f54731i = new C0437a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final ArrayList<Integer> f54732j = CollectionsKt__CollectionsKt.s(1, 7, 8, 9, 27);

    /* renamed from: k  reason: collision with root package name */
    public static final int f54733k = 30;

    /* renamed from: l  reason: collision with root package name */
    public static final float f54734l = 62.0f;

    /* renamed from: e  reason: collision with root package name */
    private int f54735e;

    /* renamed from: f  reason: collision with root package name */
    private float f54736f;

    /* renamed from: g  reason: collision with root package name */
    private float f54737g;

    /* renamed from: h  reason: collision with root package name */
    private float f54738h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/a$a;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "LOOP_FACTOR", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "", "CAR_WIDTH", "F", "LOOP_NUM", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.a$a  reason: collision with other inner class name */
    public static final class C0437a {
        private C0437a() {
        }

        public /* synthetic */ C0437a(u uVar) {
            this();
        }

        @NotNull
        public final ArrayList<Integer> a() {
            return a.f54732j;
        }
    }

    public void a() {
        t(this.f54736f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0079  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(@org.jetbrains.annotations.NotNull com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.GameView r6, @org.jetbrains.annotations.Nullable android.graphics.Canvas r7) {
        /*
            r5 = this;
            java.lang.String r0 = "gameView"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.util.ArrayList<java.lang.Integer> r0 = f54732j
            int r1 = r5.f54735e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0017
        L_0x0015:
            r6 = r2
            goto L_0x0052
        L_0x0017:
            float r6 = r6.getDpSpeed()
            r0 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r3 = 1087163597(0x40cccccd, float:6.4)
            if (r0 > 0) goto L_0x0029
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x0029
            r0 = r1
            goto L_0x002a
        L_0x0029:
            r0 = r2
        L_0x002a:
            if (r0 == 0) goto L_0x002d
            goto L_0x0015
        L_0x002d:
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            r3 = 1091987046(0x41166666, float:9.4)
            if (r0 > 0) goto L_0x003a
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x003a
            r0 = r1
            goto L_0x003b
        L_0x003a:
            r0 = r2
        L_0x003b:
            if (r0 == 0) goto L_0x003f
            r6 = r1
            goto L_0x0052
        L_0x003f:
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 > 0) goto L_0x004c
            r0 = 1095132774(0x41466666, float:12.4)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto L_0x004c
            r6 = r1
            goto L_0x004d
        L_0x004c:
            r6 = r2
        L_0x004d:
            if (r6 == 0) goto L_0x0051
            r6 = 2
            goto L_0x0052
        L_0x0051:
            r6 = 3
        L_0x0052:
            float r0 = r5.h()
            float r6 = (float) r6
            float r0 = r0 * r6
            int r6 = kotlin.math.d.L0(r0)
            float r0 = (float) r6
            float r3 = r5.h()
            float r0 = r0 + r3
            int r0 = kotlin.math.d.L0(r0)
            android.graphics.Rect r3 = new android.graphics.Rect
            float r4 = r5.f()
            int r4 = kotlin.math.d.L0(r4)
            r3.<init>(r6, r2, r0, r4)
            android.graphics.RectF r6 = r5.g()
            if (r7 == 0) goto L_0x0081
            android.graphics.Bitmap r0 = r5.d()
            r2 = 0
            r7.drawBitmap(r0, r3, r6, r2)
        L_0x0081:
            int r6 = r5.f54735e
            int r6 = r6 + r1
            r5.f54735e = r6
            int r6 = r6 % 30
            r5.f54735e = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.a.c(com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.GameView, android.graphics.Canvas):void");
    }

    public float h() {
        return ((float) d().getWidth()) / 4.0f;
    }

    public void l(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        b.a aVar = b.f67153a;
        Bitmap a10 = aVar.a(context, "pic/car.png");
        f0.m(a10);
        Bitmap b10 = aVar.b(a10, kc.a.a(context, 62.0f) * 4);
        f0.m(b10);
        r(b10);
    }

    public void m(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        float f10 = (float) 2;
        t((((float) gameView.getWidth()) - h()) / f10);
        u(gameView.l(((float) gameView.getHeight()) - f()));
        float height = (((float) gameView.getHeight()) - (f() / f10)) - ((float) kc.a.b(context, 150));
        this.f54738h = height;
        this.f54738h = gameView.l(height);
        this.f54736f = i();
        this.f54737g = j();
    }

    public void q(@NotNull GameView gameView) {
        f0.p(gameView, "gameView");
        if (j() > this.f54738h) {
            u(j() - (gameView.getPxSpeed() * 0.5f));
        }
    }

    public final boolean w() {
        return j() <= this.f54738h;
    }
}
