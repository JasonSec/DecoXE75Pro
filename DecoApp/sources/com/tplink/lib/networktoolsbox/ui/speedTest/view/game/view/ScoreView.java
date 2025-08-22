package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import kc.b;
import kc.c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0002\u0014+B\u0007¢\u0006\u0004\b(\u0010)J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/ScoreView;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "Lkc/c;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/ScoreView$ScoreType;", "type", "Lkotlin/d1;", "w", "Landroid/graphics/PointF;", "point", "v", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "a", "Landroid/graphics/Bitmap;", "e", "Landroid/graphics/Bitmap;", "mScore10Bitmap", "f", "mScore100Bitmap", "g", "Landroid/graphics/PointF;", "mEffectPoint", "", "h", "F", "mScale", "i", "mAlpha", "Landroid/graphics/Paint;", "j", "Landroid/graphics/Paint;", "mPaint", "<init>", "()V", "k", "ScoreType", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ScoreView extends g implements c {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f54721k = new a((u) null);

    /* renamed from: l  reason: collision with root package name */
    public static final float f54722l = 0.06f;

    /* renamed from: m  reason: collision with root package name */
    public static final int f54723m = 111;

    /* renamed from: e  reason: collision with root package name */
    private Bitmap f54724e;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f54725f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final PointF f54726g = new PointF();

    /* renamed from: h  reason: collision with root package name */
    private float f54727h;

    /* renamed from: i  reason: collision with root package name */
    private float f54728i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Paint f54729j = new Paint();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/ScoreView$ScoreType;", "", "(Ljava/lang/String;I)V", "SCORE_10", "SCORE_100", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ScoreType {
        SCORE_10,
        SCORE_100
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/ScoreView$a;", "", "", "RATE", "F", "", "SCORE_VIEW_WIDTH", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54730a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView$ScoreType[] r0 = com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView.ScoreType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView$ScoreType r1 = com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView.ScoreType.SCORE_10     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView$ScoreType r1 = com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView.ScoreType.SCORE_100     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f54730a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView.b.<clinit>():void");
        }
    }

    public void a() {
        this.f54727h = 0.0f;
        this.f54728i = 0.0f;
        s(false);
    }

    public void c(@NotNull GameView gameView, @Nullable Canvas canvas) {
        f0.p(gameView, "gameView");
        if (canvas != null) {
            this.f54729j.setAlpha((int) (((float) 255) * this.f54728i));
            float h10 = h() * this.f54727h;
            float f10 = f() * this.f54727h;
            PointF pointF = this.f54726g;
            float f11 = (float) 2;
            float f12 = pointF.x - (h10 / f11);
            float f13 = pointF.y - (f10 / f11);
            canvas.drawBitmap(d(), (Rect) null, new RectF(f12, f13, h10 + f12, f10 + f13), this.f54729j);
        }
    }

    public void l(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        int b10 = kc.a.b(context, 111);
        b.a aVar = kc.b.f67153a;
        Bitmap b11 = aVar.b(aVar.a(context, "pic/score_10.png"), b10);
        f0.m(b11);
        this.f54724e = b11;
        Bitmap b12 = aVar.b(aVar.a(context, "pic/score_100.png"), b10);
        f0.m(b12);
        this.f54725f = b12;
        Bitmap bitmap = this.f54724e;
        if (bitmap == null) {
            f0.S("mScore10Bitmap");
            bitmap = null;
        }
        r(bitmap);
    }

    public void m(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
    }

    public void q(@NotNull GameView gameView) {
        f0.p(gameView, "gameView");
        if (!n()) {
            this.f54727h += 0.06f;
            float f10 = this.f54728i + 0.06f;
            this.f54728i = f10;
            if (f10 > 1.0f) {
                s(true);
            }
        }
    }

    public final void v(@NotNull PointF pointF) {
        f0.p(pointF, "point");
        b(pointF.x, pointF.y);
        this.f54726g.set(pointF);
    }

    public final void w(@NotNull ScoreType scoreType) {
        Bitmap bitmap;
        String str;
        f0.p(scoreType, "type");
        int i10 = b.f54730a[scoreType.ordinal()];
        Bitmap bitmap2 = null;
        if (i10 == 1) {
            bitmap = this.f54724e;
            if (bitmap == null) {
                str = "mScore10Bitmap";
            }
            bitmap2 = bitmap;
            r(bitmap2);
        } else if (i10 == 2) {
            bitmap = this.f54725f;
            if (bitmap == null) {
                str = "mScore100Bitmap";
            }
            bitmap2 = bitmap;
            r(bitmap2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        f0.S(str);
        r(bitmap2);
    }
}
