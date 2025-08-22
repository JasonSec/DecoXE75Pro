package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.f;
import com.bumptech.glide.util.m;

public class l extends e<Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    private final RemoteViews f19752d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f19753e;

    /* renamed from: f  reason: collision with root package name */
    private final int f19754f;

    /* renamed from: g  reason: collision with root package name */
    private final String f19755g;

    /* renamed from: h  reason: collision with root package name */
    private final Notification f19756h;

    /* renamed from: i  reason: collision with root package name */
    private final int f19757i;

    public l(Context context, int i10, int i11, int i12, RemoteViews remoteViews, Notification notification, int i13, String str) {
        super(i10, i11);
        this.f19753e = (Context) m.e(context, "Context must not be null!");
        this.f19756h = (Notification) m.e(notification, "Notification object can not be null!");
        this.f19752d = (RemoteViews) m.e(remoteViews, "RemoteViews object can not be null!");
        this.f19757i = i12;
        this.f19754f = i13;
        this.f19755g = str;
    }

    public l(Context context, int i10, RemoteViews remoteViews, Notification notification, int i11) {
        this(context, i10, remoteViews, notification, i11, (String) null);
    }

    public l(Context context, int i10, RemoteViews remoteViews, Notification notification, int i11, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, notification, i11, str);
    }

    private void c(@Nullable Bitmap bitmap) {
        this.f19752d.setImageViewBitmap(this.f19757i, bitmap);
        d();
    }

    private void d() {
        ((NotificationManager) m.d((NotificationManager) this.f19753e.getSystemService("notification"))).notify(this.f19755g, this.f19754f, this.f19756h);
    }

    /* renamed from: b */
    public void k(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
        c(bitmap);
    }

    public void j(@Nullable Drawable drawable) {
        c((Bitmap) null);
    }
}
