package androidx.core.view;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

public final class f1 {
    @Deprecated
    public static final int A = 17;
    @Deprecated
    public static final int B = 18;
    @Deprecated
    public static final int C = 19;
    @Deprecated
    public static final int D = 20;
    @Deprecated
    public static final int E = 21;
    @Deprecated
    public static final int F = 22;
    @Deprecated
    public static final int G = 23;
    @Deprecated
    public static final int H = 24;
    @Deprecated
    public static final int I = 25;
    public static final int J = 26;
    public static final int K = 27;
    public static final int L = 28;
    @Deprecated
    public static final int M = 32;
    @Deprecated
    public static final int N = 33;
    @Deprecated
    public static final int O = 34;
    @Deprecated
    public static final int P = 35;
    @Deprecated
    public static final int Q = 36;
    @Deprecated
    public static final int R = 37;
    @Deprecated
    public static final int S = 38;
    @Deprecated
    public static final int T = 39;
    @Deprecated
    public static final int U = 40;
    @Deprecated
    public static final int V = 41;
    @Deprecated
    public static final int W = 42;
    @Deprecated
    public static final int X = 43;
    @Deprecated
    public static final int Y = 44;
    @Deprecated
    public static final int Z = 45;
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f9845a = 255;
    @Deprecated

    /* renamed from: a0  reason: collision with root package name */
    public static final int f9846a0 = 46;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f9847b = 5;
    @Deprecated

    /* renamed from: b0  reason: collision with root package name */
    public static final int f9848b0 = 47;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f9849c = 6;
    @Deprecated

    /* renamed from: c0  reason: collision with root package name */
    public static final int f9850c0 = 1;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public static final int f9851d = 7;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public static final int f9852e = 8;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final int f9853f = 65280;
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public static final int f9854g = 8;
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public static final int f9855h = 9;
    @Deprecated

    /* renamed from: i  reason: collision with root package name */
    public static final int f9856i = 10;
    @Deprecated

    /* renamed from: j  reason: collision with root package name */
    public static final int f9857j = 0;
    @Deprecated

    /* renamed from: k  reason: collision with root package name */
    public static final int f9858k = 1;
    @Deprecated

    /* renamed from: l  reason: collision with root package name */
    public static final int f9859l = 2;
    @Deprecated

    /* renamed from: m  reason: collision with root package name */
    public static final int f9860m = 3;
    @Deprecated

    /* renamed from: n  reason: collision with root package name */
    public static final int f9861n = 4;
    @Deprecated

    /* renamed from: o  reason: collision with root package name */
    public static final int f9862o = 5;
    @Deprecated

    /* renamed from: p  reason: collision with root package name */
    public static final int f9863p = 6;
    @Deprecated

    /* renamed from: q  reason: collision with root package name */
    public static final int f9864q = 7;
    @Deprecated

    /* renamed from: r  reason: collision with root package name */
    public static final int f9865r = 8;
    @Deprecated

    /* renamed from: s  reason: collision with root package name */
    public static final int f9866s = 9;
    @Deprecated

    /* renamed from: t  reason: collision with root package name */
    public static final int f9867t = 10;
    @Deprecated

    /* renamed from: u  reason: collision with root package name */
    public static final int f9868u = 11;
    @Deprecated

    /* renamed from: v  reason: collision with root package name */
    public static final int f9869v = 12;
    @Deprecated

    /* renamed from: w  reason: collision with root package name */
    public static final int f9870w = 13;
    @Deprecated

    /* renamed from: x  reason: collision with root package name */
    public static final int f9871x = 14;
    @Deprecated

    /* renamed from: y  reason: collision with root package name */
    public static final int f9872y = 15;
    @Deprecated

    /* renamed from: z  reason: collision with root package name */
    public static final int f9873z = 16;

    private f1() {
    }

    @Deprecated
    public static int a(MotionEvent motionEvent, int i10) {
        return motionEvent.findPointerIndex(i10);
    }

    @Deprecated
    public static int b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    public static int c(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    public static float d(MotionEvent motionEvent, int i10) {
        return motionEvent.getAxisValue(i10);
    }

    @Deprecated
    public static float e(MotionEvent motionEvent, int i10, int i11) {
        return motionEvent.getAxisValue(i10, i11);
    }

    @Deprecated
    public static int f(MotionEvent motionEvent) {
        return motionEvent.getButtonState();
    }

    @Deprecated
    public static int g(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    @Deprecated
    public static int h(MotionEvent motionEvent, int i10) {
        return motionEvent.getPointerId(i10);
    }

    @Deprecated
    public static int i(MotionEvent motionEvent) {
        return motionEvent.getSource();
    }

    @Deprecated
    public static float j(MotionEvent motionEvent, int i10) {
        return motionEvent.getX(i10);
    }

    @Deprecated
    public static float k(MotionEvent motionEvent, int i10) {
        return motionEvent.getY(i10);
    }

    public static boolean l(@NonNull MotionEvent motionEvent, int i10) {
        return (motionEvent.getSource() & i10) == i10;
    }
}
