package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.ScoreView;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;
import gm.l;
import kc.d;
import kc.e;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00012\u00020\u0001:\b\u0001.2\u0001\u0001B\u0011\b\u0016\u0012\u0006\u0010z\u001a\u00020\u0011¢\u0006\u0004\b{\u0010|B\u001b\b\u0016\u0012\u0006\u0010z\u001a\u00020\u0011\u0012\b\u0010~\u001a\u0004\u0018\u00010}¢\u0006\u0004\b{\u0010B#\b\u0016\u0012\u0006\u0010z\u001a\u00020\u0011\u0012\u0006\u0010~\u001a\u00020}\u0012\u0007\u0010\u0001\u001a\u00020\u0012¢\u0006\u0005\b{\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0014\u0010\u0014\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0014\u0010\u0015\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0014\u0010\u0017\u001a\u00020\u0005*\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0012H\u0002J\u0014\u0010\u0018\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0012H\u0002J\u0006\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014J\u0012\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0017J\u0010\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0012H\u0016J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u000bR\u0016\u00100\u001a\u00020-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u00060=R\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u00060AR\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u00060ER\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010PR\u0014\u0010R\u001a\u00020O8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010PR\u0016\u0010T\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010SR\u0016\u0010U\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010SR\u0016\u0010W\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010SR\u0014\u0010Y\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010XR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010SR\u0016\u0010]\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\\R\u0016\u0010^\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\\R\u0016\u0010_\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\\R\u0016\u0010`\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\\R$\u0010c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0004\u0010X\"\u0004\ba\u0010bR$\u0010f\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0002@BX\u000e¢\u0006\f\n\u0004\bd\u0010X\"\u0004\be\u0010bR\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010hR?\u0010t\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(m\u0012\u0004\u0012\u00020\u0002\u0018\u00010j8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR?\u0010y\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(u\u0012\u0004\u0012\u00020\u0002\u0018\u00010j8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bv\u0010o\u001a\u0004\bw\u0010q\"\u0004\bx\u0010s¨\u0006\u0001"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "Landroid/view/View;", "Lkotlin/d1;", "n", "w", "", "networkSpeed", "p", "getNetSpeed", "t", "h", "", "o", "Landroid/graphics/Canvas;", "canvas", "setCameraRotate", "i", "Landroid/content/Context;", "", "value", "k", "j", "px", "q", "r", "u", "v", "m", "isReady", "s", "speed", "setDownloadSpeed", "setUploadSpeed", "getPxSpeed", "getDpSpeed", "y", "l", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "visibility", "setVisibility", "isMuted", "setMuted", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/a;", "a", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/a;", "mCarView", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/e;", "b", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/e;", "mRoadView", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/f;", "c", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/f;", "mSpeedUpView", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/d;", "d", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/d;", "mEndLineView", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$CoinManager;", "e", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$CoinManager;", "mCoinManager", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$b;", "f", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$b;", "mDiamondManager", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$ScoreEffectManager;", "g", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$ScoreEffectManager;", "mScoreViewManager", "Lkc/e;", "Lkc/e;", "mSoundManager", "Landroid/graphics/Camera;", "Landroid/graphics/Camera;", "mCamera", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "mMatrix", "mInvertMatrix", "Z", "mIsRunning", "mIsFirstDraw", "mSlowDown", "mIsReadyForCoin", "I", "mCoinSpacingPx", "mDiamondFactor", "mLastIsDiamond", "F", "mLastX", "mDownloadSpeed", "mUploadSpeed", "mPxSpeed", "setMScore", "(I)V", "mScore", "x", "setMCoinCount", "mCoinCount", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$GameState;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$GameState;", "mGameState", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "score", "z", "Lgm/l;", "getScoreBlock", "()Lgm/l;", "setScoreBlock", "(Lgm/l;)V", "scoreBlock", "coinCount", "A", "getCoinCountBlock", "setCoinCountBlock", "coinCountBlock", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "B", "CoinManager", "GameState", "ScoreEffectManager", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GameView extends View {
    @NotNull
    public static final a B = new a((u) null);
    public static final float C = 10.0f;
    public static final float D = 180.0f;
    @NotNull
    public static final String E = "sound/coin_collision.mp3";
    @NotNull
    public static final String F = "sound/diamond_collision.mp3";
    @NotNull
    public static final String G = "sound/speed_up.mp3";
    @Nullable
    private l<? super Integer, d1> A;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public a f54690a;

    /* renamed from: b  reason: collision with root package name */
    private e f54691b;

    /* renamed from: c  reason: collision with root package name */
    private f f54692c;

    /* renamed from: d  reason: collision with root package name */
    private d f54693d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final CoinManager f54694e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final b f54695f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final ScoreEffectManager f54696g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final e f54697h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Camera f54698i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Matrix f54699j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Matrix f54700k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f54701l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f54702m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f54703n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f54704o;

    /* renamed from: p  reason: collision with root package name */
    private final int f54705p;

    /* renamed from: q  reason: collision with root package name */
    private int f54706q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f54707r;

    /* renamed from: s  reason: collision with root package name */
    private float f54708s;

    /* renamed from: t  reason: collision with root package name */
    private float f54709t;

    /* renamed from: u  reason: collision with root package name */
    private float f54710u;

    /* renamed from: v  reason: collision with root package name */
    private float f54711v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public int f54712w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public int f54713x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private GameState f54714y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private l<? super Integer, d1> f54715z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$CoinManager;", "Lkc/d;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/b;", "f", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public class CoinManager extends d<b> {
        public CoinManager() {
            super(AnonymousClass1.f54717a, new l<b, d1>(GameView.this) {
                public final void a(@NotNull b bVar) {
                    ScoreView.ScoreType scoreType;
                    f0.p(bVar, "it");
                    a a10 = r3.f54690a;
                    if (a10 == null) {
                        f0.S("mCarView");
                        a10 = null;
                    }
                    PointF e10 = bVar.e(a10);
                    if (e10 != null) {
                        bVar.s(true);
                        ScoreView scoreView = (ScoreView) r3.f54696g.d();
                        scoreView.v(e10);
                        if (bVar instanceof c) {
                            r3.f54697h.b(GameView.F);
                            GameView gameView = r3;
                            gameView.setMScore(gameView.f54712w + 100);
                            scoreType = ScoreView.ScoreType.SCORE_100;
                        } else {
                            r3.f54697h.b(GameView.E);
                            GameView gameView2 = r3;
                            gameView2.setMScore(gameView2.f54712w + 10);
                            GameView gameView3 = r3;
                            gameView3.setMCoinCount(gameView3.f54713x + 1);
                            scoreType = ScoreView.ScoreType.SCORE_10;
                        }
                        scoreView.w(scoreType);
                        return;
                    }
                    bVar.q(r3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((b) obj);
                    return d1.f92397a;
                }
            });
        }

        @NotNull
        /* renamed from: f */
        public b e() {
            b bVar = new b();
            GameView gameView = GameView.this;
            Context context = gameView.getContext();
            f0.o(context, "context");
            bVar.k(gameView, context);
            return bVar;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$GameState;", "", "(Ljava/lang/String;I)V", "UPLOAD", "DOWNLOAD", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum GameState {
        UPLOAD,
        DOWNLOAD
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$ScoreEffectManager;", "Lkc/d;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/ScoreView;", "f", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class ScoreEffectManager extends d<ScoreView> {
        public ScoreEffectManager() {
            super(AnonymousClass1.f54719a, new l<ScoreView, d1>(GameView.this) {
                public final void a(@NotNull ScoreView scoreView) {
                    f0.p(scoreView, "it");
                    scoreView.q(r3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((ScoreView) obj);
                    return d1.f92397a;
                }
            });
        }

        @NotNull
        /* renamed from: f */
        public ScoreView e() {
            ScoreView scoreView = new ScoreView();
            GameView gameView = GameView.this;
            Context context = gameView.getContext();
            f0.o(context, "context");
            scoreView.k(gameView, context);
            return scoreView;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$a;", "", "", "CAMERA_ROTATE_X", "F", "COIN_SPACING", "", "SOUND_COLLISION_COIN", "Ljava/lang/String;", "SOUND_COLLISION_DIAMOND", "SOUND_SPEED_UP", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$b;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView$CoinManager;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/b;", "f", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends CoinManager {
        public b() {
            super();
        }

        @NotNull
        /* renamed from: f */
        public b e() {
            c cVar = new c();
            GameView gameView = GameView.this;
            Context context = gameView.getContext();
            f0.o(context, "context");
            cVar.k(gameView, context);
            return cVar;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public GameView(@NotNull Context context) {
        this(context, (AttributeSet) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public GameView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f0.p(context, "context");
        f0.m(attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        this.f54694e = new CoinManager();
        this.f54695f = new b();
        this.f54696g = new ScoreEffectManager();
        Context context2 = getContext();
        f0.o(context2, "context");
        this.f54697h = new e(context2, 3);
        this.f54698i = new Camera();
        this.f54699j = new Matrix();
        this.f54700k = new Matrix();
        this.f54702m = true;
        this.f54704o = true;
        Context context3 = getContext();
        f0.o(context3, "context");
        this.f54705p = j(context3, 180.0f);
        this.f54714y = GameState.DOWNLOAD;
        n();
    }

    private final float getNetSpeed() {
        return this.f54709t + this.f54710u;
    }

    private final void h() {
        boolean z10;
        if (this.f54701l && !this.f54703n && o()) {
            int g12 = u.g1(new kotlin.ranges.l(1, 10), Random.Default);
            if (this.f54706q == 2 && g12 == 10) {
                this.f54695f.d();
                z10 = true;
            } else {
                this.f54694e.d();
                z10 = false;
            }
            this.f54707r = z10;
            int i10 = this.f54706q + 1;
            this.f54706q = i10;
            this.f54706q = i10 % 3;
        }
    }

    private final void i() {
        v();
    }

    private final int j(Context context, float f10) {
        return (int) (f10 * context.getResources().getDisplayMetrics().density);
    }

    private final int k(Context context, int i10) {
        return (int) (((float) i10) * context.getResources().getDisplayMetrics().density);
    }

    private final void n() {
        this.f54690a = new a();
        this.f54691b = new e();
        this.f54692c = new f();
        this.f54693d = new d();
        this.f54697h.a(E);
        this.f54697h.a(F);
        this.f54697h.a(G);
    }

    private final boolean o() {
        if (this.f54707r) {
            if (this.f54695f.c().isEmpty() || ((b) this.f54695f.c().get(0)).j() > ((float) this.f54705p)) {
                return true;
            }
        } else if (this.f54694e.c().isEmpty() || ((b) this.f54694e.c().get(0)).j() > ((float) this.f54705p)) {
            return true;
        }
        return false;
    }

    private final float p(float f10) {
        float A2 = u.A(((float) BandwidthType.BANDWIDTH320) + (f10 * 10.0f), this.f54714y == GameState.DOWNLOAD ? 800.0f : 1000.0f);
        Context context = getContext();
        f0.o(context, "context");
        return (float) j(context, A2 / 50.0f);
    }

    private final float q(Context context, int i10) {
        return ((float) i10) / context.getResources().getDisplayMetrics().density;
    }

    private final float r(View view, int i10) {
        Context context = view.getContext();
        f0.o(context, "context");
        return q(context, i10);
    }

    private final void setCameraRotate(Canvas canvas) {
        this.f54699j.reset();
        this.f54698i.save();
        this.f54698i.rotateX(10.0f);
        this.f54698i.getMatrix(this.f54699j);
        this.f54698i.restore();
        this.f54699j.preTranslate(((float) (-getWidth())) / 2.0f, ((float) (-getHeight())) / 2.0f);
        this.f54699j.postTranslate(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f);
        this.f54699j.invert(this.f54700k);
        if (canvas != null) {
            canvas.concat(this.f54699j);
        }
    }

    /* access modifiers changed from: private */
    public final void setMCoinCount(int i10) {
        l<? super Integer, d1> lVar;
        this.f54713x = i10;
        if (this.f54701l && !this.f54703n && (lVar = this.A) != null) {
            lVar.invoke(Integer.valueOf(i10));
        }
    }

    /* access modifiers changed from: private */
    public final void setMScore(int i10) {
        l<? super Integer, d1> lVar;
        this.f54712w = i10;
        if (this.f54701l && !this.f54703n && (lVar = this.f54715z) != null) {
            lVar.invoke(Integer.valueOf(i10));
        }
    }

    private final void t() {
        e eVar = this.f54691b;
        a aVar = null;
        if (eVar == null) {
            f0.S("mRoadView");
            eVar = null;
        }
        eVar.q(this);
        f fVar = this.f54692c;
        if (fVar == null) {
            f0.S("mSpeedUpView");
            fVar = null;
        }
        fVar.q(this);
        d dVar = this.f54693d;
        if (dVar == null) {
            f0.S("mEndLineView");
            dVar = null;
        }
        dVar.q(this);
        a aVar2 = this.f54690a;
        if (aVar2 == null) {
            f0.S("mCarView");
        } else {
            aVar = aVar2;
        }
        aVar.q(this);
        this.f54694e.a();
        this.f54695f.a();
        this.f54696g.a();
    }

    private final void w() {
        this.f54711v = p(getNetSpeed());
    }

    @Nullable
    public final l<Integer, d1> getCoinCountBlock() {
        return this.A;
    }

    public final float getDpSpeed() {
        return r(this, d.L0(getPxSpeed()));
    }

    public final float getPxSpeed() {
        if (this.f54703n) {
            float f10 = this.f54711v;
            float f11 = (float) 1;
            d dVar = this.f54693d;
            if (dVar == null) {
                f0.S("mEndLineView");
                dVar = null;
            }
            float j10 = f10 * (f11 - (dVar.j() / ((float) getHeight())));
            Context context = getContext();
            f0.o(context, "context");
            return u.t(j10, (float) k(context, 3));
        } else if (this.f54704o) {
            return this.f54711v;
        } else {
            Context context2 = getContext();
            f0.o(context2, "context");
            return (float) k(context2, 3);
        }
    }

    @Nullable
    public final l<Integer, d1> getScoreBlock() {
        return this.f54715z;
    }

    public final float l(float f10) {
        float[] fArr = {0.0f, f10};
        this.f54700k.mapPoints(fArr);
        return fArr[1];
    }

    public final void m() {
        d dVar = this.f54693d;
        if (dVar == null) {
            f0.S("mEndLineView");
            dVar = null;
        }
        dVar.v();
        this.f54703n = true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        a aVar = null;
        if (this.f54702m) {
            this.f54702m = false;
            e eVar = this.f54691b;
            if (eVar == null) {
                f0.S("mRoadView");
                eVar = null;
            }
            Context context = getContext();
            f0.o(context, "context");
            eVar.k(this, context);
            a aVar2 = this.f54690a;
            if (aVar2 == null) {
                f0.S("mCarView");
                aVar2 = null;
            }
            Context context2 = getContext();
            f0.o(context2, "context");
            aVar2.k(this, context2);
            f fVar = this.f54692c;
            if (fVar == null) {
                f0.S("mSpeedUpView");
                fVar = null;
            }
            Context context3 = getContext();
            f0.o(context3, "context");
            fVar.k(this, context3);
            d dVar = this.f54693d;
            if (dVar == null) {
                f0.S("mEndLineView");
                dVar = null;
            }
            Context context4 = getContext();
            f0.o(context4, "context");
            dVar.k(this, context4);
        }
        a aVar3 = this.f54690a;
        if (aVar3 == null) {
            f0.S("mCarView");
            aVar3 = null;
        }
        if (aVar3.w() && this.f54704o) {
            h();
        }
        setCameraRotate(canvas);
        e eVar2 = this.f54691b;
        if (eVar2 == null) {
            f0.S("mRoadView");
            eVar2 = null;
        }
        eVar2.c(this, canvas);
        f fVar2 = this.f54692c;
        if (fVar2 == null) {
            f0.S("mSpeedUpView");
            fVar2 = null;
        }
        if (!fVar2.n()) {
            f fVar3 = this.f54692c;
            if (fVar3 == null) {
                f0.S("mSpeedUpView");
                fVar3 = null;
            }
            fVar3.c(this, canvas);
        }
        d dVar2 = this.f54693d;
        if (dVar2 == null) {
            f0.S("mEndLineView");
            dVar2 = null;
        }
        if (!dVar2.n()) {
            d dVar3 = this.f54693d;
            if (dVar3 == null) {
                f0.S("mEndLineView");
                dVar3 = null;
            }
            dVar3.c(this, canvas);
        }
        a aVar4 = this.f54690a;
        if (aVar4 == null) {
            f0.S("mCarView");
        } else {
            aVar = aVar4;
        }
        aVar.c(this, canvas);
        if (this.f54701l && !this.f54703n) {
            for (b c10 : this.f54694e.c()) {
                c10.c(this, canvas);
            }
            for (b c11 : this.f54695f.c()) {
                c11.c(this, canvas);
            }
            for (ScoreView c12 : this.f54696g.c()) {
                c12.c(this, canvas);
            }
        }
        this.f54702m = false;
        if (this.f54701l) {
            t();
            postInvalidate();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        if (!this.f54701l || this.f54703n) {
            return super.onTouchEvent(motionEvent);
        }
        a aVar = null;
        Integer valueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (valueOf != null && valueOf.intValue() == 2) {
            float x10 = motionEvent.getX() - this.f54708s;
            a aVar2 = this.f54690a;
            if (aVar2 == null) {
                f0.S("mCarView");
                aVar2 = null;
            }
            aVar2.o(x10, 0.0f);
            a aVar3 = this.f54690a;
            if (aVar3 == null) {
                f0.S("mCarView");
                aVar3 = null;
            }
            float i10 = aVar3.i();
            a aVar4 = this.f54690a;
            if (aVar4 == null) {
                f0.S("mCarView");
                aVar4 = null;
            }
            if (i10 + aVar4.h() > ((float) getWidth())) {
                a aVar5 = this.f54690a;
                if (aVar5 == null) {
                    f0.S("mCarView");
                    aVar5 = null;
                }
                float width = (float) getWidth();
                a aVar6 = this.f54690a;
                if (aVar6 == null) {
                    f0.S("mCarView");
                } else {
                    aVar = aVar6;
                }
                aVar5.t(width - aVar.h());
            } else {
                a aVar7 = this.f54690a;
                if (aVar7 == null) {
                    f0.S("mCarView");
                    aVar7 = null;
                }
                if (aVar7.i() < 0.0f) {
                    a aVar8 = this.f54690a;
                    if (aVar8 == null) {
                        f0.S("mCarView");
                    } else {
                        aVar = aVar8;
                    }
                    aVar.t(0.0f);
                }
            }
        } else if (valueOf == null || valueOf.intValue() != 0) {
            return true;
        }
        this.f54708s = motionEvent.getX();
        return true;
    }

    public final void s(boolean z10) {
        this.f54704o = z10;
    }

    public final void setCoinCountBlock(@Nullable l<? super Integer, d1> lVar) {
        this.A = lVar;
    }

    public final void setDownloadSpeed(float f10) {
        this.f54709t = f10;
        this.f54714y = GameState.DOWNLOAD;
        w();
    }

    public final void setMuted(boolean z10) {
        this.f54697h.c(z10);
    }

    public final void setScoreBlock(@Nullable l<? super Integer, d1> lVar) {
        this.f54715z = lVar;
    }

    public final void setUploadSpeed(float f10) {
        this.f54710u = f10;
        if (this.f54701l && this.f54714y == GameState.DOWNLOAD) {
            f fVar = this.f54692c;
            if (fVar == null) {
                f0.S("mSpeedUpView");
                fVar = null;
            }
            fVar.v();
            this.f54697h.b(G);
        }
        this.f54714y = GameState.UPLOAD;
        w();
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 8) {
            i();
        }
    }

    public final void u() {
        this.f54701l = true;
        d dVar = this.f54693d;
        a aVar = null;
        if (dVar == null) {
            f0.S("mEndLineView");
            dVar = null;
        }
        dVar.s(true);
        setMScore(0);
        setMCoinCount(0);
        this.f54709t = 0.0f;
        this.f54710u = 0.0f;
        this.f54703n = false;
        this.f54694e.b();
        this.f54695f.b();
        this.f54696g.b();
        a aVar2 = this.f54690a;
        if (aVar2 == null) {
            f0.S("mCarView");
        } else {
            aVar = aVar2;
        }
        aVar.a();
        postInvalidate();
    }

    public final void v() {
        this.f54701l = false;
    }
}
