package com.tplink.base.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import bb.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45506a = "ShotView is too small.";

    /* renamed from: b  reason: collision with root package name */
    private static final String f45507b = "Out of memory,shotView is too large.";

    /* renamed from: c  reason: collision with root package name */
    private static final String f45508c = "Failed to convert bitmap to picture.";

    /* renamed from: d  reason: collision with root package name */
    private static final String f45509d = "Failed to create folder";

    /* renamed from: e  reason: collision with root package name */
    private static final String f45510e = "Failed to insert image";

    private static Bitmap a(View view) throws Exception {
        int e10 = g.e();
        int max = Math.max(g.c(), view.getMeasuredHeight());
        try {
            return Bitmap.createBitmap(e10, max, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            try {
                return Bitmap.createBitmap(e10, max, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                throw new Exception(f45507b);
            }
        }
    }

    private static Bitmap b(Context context, View view) throws Exception {
        int e10 = g.e();
        int measuredHeight = view.getMeasuredHeight();
        try {
            return Bitmap.createBitmap(e10, measuredHeight, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            try {
                return Bitmap.createBitmap(e10, measuredHeight, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                throw new Exception(f45507b);
            }
        }
    }

    private static Bitmap c(View view) throws Exception {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        try {
            return Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            try {
                return Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError e10) {
                e10.printStackTrace();
                throw new Exception(f45507b);
            }
        }
    }

    private static void d(Bitmap bitmap, View view) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmap, 0.0f, (float) view.getMeasuredHeight(), new Paint());
        Drawable background = view.getBackground();
        canvas.drawColor(background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : -1);
        view.draw(canvas);
    }

    public static Bitmap e(Context context, View view) throws Exception {
        if (view == null) {
            return null;
        }
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            throw new Exception(f45506a);
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap b10 = b(context, view);
        if (b10 != null) {
            d(b10, view);
        }
        view.setDrawingCacheEnabled(false);
        view.destroyDrawingCache();
        return b10;
    }

    public static File f(Context context, Bitmap bitmap) throws Exception {
        File file = new File(n.m(), context.getString(d.p.base_app_name));
        if (file.exists() || file.mkdirs()) {
            File file2 = new File(file, System.currentTimeMillis() + ".jpg");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return file2;
            } catch (IOException e10) {
                e10.printStackTrace();
                throw new Exception(f45508c);
            }
        } else {
            throw new Exception(f45509d);
        }
    }

    public static Bitmap g(View view, boolean z10) throws Exception {
        if (view == null) {
            return null;
        }
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            throw new Exception(f45506a);
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap c10 = z10 ? c(view) : a(view);
        if (c10 != null) {
            d(c10, view);
        }
        view.setDrawingCacheEnabled(false);
        view.destroyDrawingCache();
        return c10;
    }
}
