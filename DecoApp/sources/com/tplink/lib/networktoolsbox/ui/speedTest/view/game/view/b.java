package com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import kc.b;
import kc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.random.Random;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0016\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\u000eB\u0007¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016R\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/b;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/g;", "Lkc/c;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/GameView;", "gameView", "Landroid/content/Context;", "context", "Lkotlin/d1;", "l", "m", "Landroid/graphics/Canvas;", "canvas", "c", "q", "a", "", "e", "I", "v", "()I", "x", "(I)V", "mMaxX", "f", "w", "y", "mMinX", "", "g", "F", "mOriY", "<init>", "()V", "h", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class b extends g implements c {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f54739h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static final float f54740i = 40.0f;

    /* renamed from: j  reason: collision with root package name */
    public static final int f54741j = 10;

    /* renamed from: e  reason: collision with root package name */
    private int f54742e;

    /* renamed from: f  reason: collision with root package name */
    private int f54743f;

    /* renamed from: g  reason: collision with root package name */
    private float f54744g;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/game/view/b$a;", "", "", "COIN_WIDTH", "F", "", "SIDE_PADDING", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public void a() {
        p((float) u.g1(new l(this.f54743f, this.f54742e), Random.Default), this.f54744g);
        s(false);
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
        int a10 = kc.a.a(context, 40.0f);
        b.a aVar = kc.b.f67153a;
        Bitmap a11 = aVar.a(context, "pic/coin.png");
        f0.m(a11);
        Bitmap b10 = aVar.b(a11, a10);
        f0.m(b10);
        r(b10);
        this.f54742e = d.L0(((float) gameView.getWidth()) - h()) - kc.a.b(context, 10);
        this.f54743f = kc.a.b(context, 10);
    }

    public void m(@NotNull GameView gameView, @NotNull Context context) {
        f0.p(gameView, "gameView");
        f0.p(context, "context");
        int g12 = u.g1(new l(this.f54743f, this.f54742e), Random.Default);
        float l10 = gameView.l(0.0f);
        this.f54744g = l10;
        p((float) g12, l10);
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

    public final int v() {
        return this.f54742e;
    }

    public final int w() {
        return this.f54743f;
    }

    public final void x(int i10) {
        this.f54742e = i10;
    }

    public final void y(int i10) {
        this.f54743f = i10;
    }
}
