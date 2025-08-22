package com.tplink.tpm5.component.appwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.annotation.LayoutRes;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.appwidget.e;
import com.tplink.tpm5.component.dashboard.view.MainActivity;

public abstract class a<T extends e> implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    protected Context f60094a;

    /* renamed from: b  reason: collision with root package name */
    protected AppWidgetManager f60095b;

    /* renamed from: c  reason: collision with root package name */
    protected RemoteViews f60096c;

    /* renamed from: d  reason: collision with root package name */
    protected T f60097d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f60098e = false;

    protected a(Context context) {
        this.f60094a = context;
        this.f60095b = AppWidgetManager.getInstance(context);
    }

    /* access modifiers changed from: protected */
    public abstract void a();

    /* access modifiers changed from: protected */
    public abstract PendingIntent b();

    /* access modifiers changed from: protected */
    public abstract Class<?> c();

    /* access modifiers changed from: protected */
    @LayoutRes
    public abstract int d();

    /* access modifiers changed from: protected */
    public boolean e() {
        return this.f60095b.getAppWidgetIds(new ComponentName(this.f60094a, c())).length > 0;
    }

    /* access modifiers changed from: protected */
    public abstract T f(Context context);

    /* access modifiers changed from: protected */
    public void g() {
        if (e()) {
            a();
            this.f60096c.setViewVisibility(R.id.data_load_fail_view, 8);
            this.f60096c.setViewVisibility(R.id.no_login_view, 8);
            this.f60096c.setViewVisibility(R.id.already_login_view, 8);
            this.f60096c.setViewVisibility(R.id.deco_connection_fail, 0);
            this.f60096c.setOnClickPendingIntent(R.id.deco_connection_fail, i.i(this.f60094a, i.B, MainActivity.class, c(), (Bundle) null, false));
            this.f60095b.updateAppWidget(new ComponentName(this.f60094a, c()), this.f60096c);
        }
    }

    /* access modifiers changed from: protected */
    public void h() {
        this.f60097d.j(this.f60095b, this.f60096c);
    }

    /* access modifiers changed from: protected */
    public void i() {
        if (e()) {
            this.f60096c.setViewVisibility(R.id.data_load_fail_view, 0);
            this.f60096c.setViewVisibility(R.id.no_login_view, 8);
            this.f60096c.setViewVisibility(R.id.already_login_view, 8);
            this.f60096c.setViewVisibility(R.id.deco_connection_fail, 8);
            this.f60096c.setOnClickPendingIntent(R.id.data_load_fail_view, i.i(this.f60094a, i.A, MainActivity.class, c(), (Bundle) null, false));
            this.f60095b.updateAppWidget(new ComponentName(this.f60094a, c()), this.f60096c);
        }
    }

    /* access modifiers changed from: protected */
    public void j() {
        if (e()) {
            this.f60096c.setViewVisibility(R.id.already_login_view, 0);
            this.f60096c.setViewVisibility(R.id.no_login_view, 8);
            this.f60096c.setViewVisibility(R.id.data_load_fail_view, 8);
            this.f60096c.setViewVisibility(R.id.deco_connection_fail, 8);
            PendingIntent b10 = b();
            if (b10 != null) {
                this.f60096c.setOnClickPendingIntent(R.id.already_login_view, b10);
            }
            this.f60095b.updateAppWidget(new ComponentName(this.f60094a, c()), this.f60096c);
            this.f60097d.d();
            h();
        }
    }

    /* access modifiers changed from: protected */
    public void k() {
        if (e()) {
            this.f60096c.setViewVisibility(R.id.already_login_view, 8);
            this.f60096c.setViewVisibility(R.id.no_login_view, 0);
            this.f60096c.setViewVisibility(R.id.data_load_fail_view, 8);
            this.f60096c.setViewVisibility(R.id.deco_connection_fail, 8);
            this.f60096c.setOnClickPendingIntent(R.id.no_login_bt, i.i(this.f60094a, i.f60177z, LoginActivity.class, c(), (Bundle) null, false));
            this.f60095b.updateAppWidget(new ComponentName(this.f60094a, c()), this.f60096c);
        }
    }

    public void run() {
        if ((!com.tplink.tpm5.base.lifecycle.e.q() || this.f60098e) && e()) {
            this.f60096c = new RemoteViews(this.f60094a.getPackageName(), d());
            T f10 = f(this.f60094a);
            this.f60097d = f10;
            f10.k(this);
        }
    }
}
