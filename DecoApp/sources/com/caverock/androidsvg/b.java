package com.caverock.androidsvg;

import android.graphics.Canvas;
import java.lang.reflect.Method;

class b {

    /* renamed from: a  reason: collision with root package name */
    static final int f20172a;

    /* renamed from: b  reason: collision with root package name */
    private static final Method f20173b;

    static {
        Class<Canvas> cls = Canvas.class;
        try {
            f20172a = ((Integer) cls.getField("MATRIX_SAVE_FLAG").get((Object) null)).intValue();
            f20173b = cls.getMethod("save", new Class[]{Integer.TYPE});
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    b() {
    }

    static void a(Canvas canvas, int i10) {
        try {
            f20173b.invoke(canvas, new Object[]{Integer.valueOf(i10)});
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    private static RuntimeException b(Throwable th2) {
        if (th2 != null) {
            return (RuntimeException) c(th2);
        }
        throw new NullPointerException("t");
    }

    private static <T extends Throwable> T c(Throwable th2) throws Throwable {
        throw th2;
    }
}
