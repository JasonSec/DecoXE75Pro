package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.f;
import com.bumptech.glide.util.m;

public class a extends e<Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    private final int[] f19718d;

    /* renamed from: e  reason: collision with root package name */
    private final ComponentName f19719e;

    /* renamed from: f  reason: collision with root package name */
    private final RemoteViews f19720f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f19721g;

    /* renamed from: h  reason: collision with root package name */
    private final int f19722h;

    public a(Context context, int i10, int i11, int i12, RemoteViews remoteViews, ComponentName componentName) {
        super(i10, i11);
        this.f19721g = (Context) m.e(context, "Context can not be null!");
        this.f19720f = (RemoteViews) m.e(remoteViews, "RemoteViews object can not be null!");
        this.f19719e = (ComponentName) m.e(componentName, "ComponentName can not be null!");
        this.f19722h = i12;
        this.f19718d = null;
    }

    public a(Context context, int i10, int i11, int i12, RemoteViews remoteViews, int... iArr) {
        super(i10, i11);
        if (iArr.length != 0) {
            this.f19721g = (Context) m.e(context, "Context can not be null!");
            this.f19720f = (RemoteViews) m.e(remoteViews, "RemoteViews object can not be null!");
            this.f19718d = (int[]) m.e(iArr, "WidgetIds can not be null!");
            this.f19722h = i12;
            this.f19719e = null;
            return;
        }
        throw new IllegalArgumentException("WidgetIds must have length > 0");
    }

    public a(Context context, int i10, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, componentName);
    }

    public a(Context context, int i10, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, iArr);
    }

    private void c(@Nullable Bitmap bitmap) {
        this.f19720f.setImageViewBitmap(this.f19722h, bitmap);
        d();
    }

    private void d() {
        AppWidgetManager instance = AppWidgetManager.getInstance(this.f19721g);
        ComponentName componentName = this.f19719e;
        if (componentName != null) {
            instance.updateAppWidget(componentName, this.f19720f);
        } else {
            instance.updateAppWidget(this.f19718d, this.f19720f);
        }
    }

    /* renamed from: b */
    public void k(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        c(bitmap);
    }

    public void j(@Nullable Drawable drawable) {
        c((Bitmap) null);
    }
}
