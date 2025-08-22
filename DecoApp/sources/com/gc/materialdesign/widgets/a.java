package com.gc.materialdesign.widgets;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.gc.materialdesign.views.ButtonFlat;
import pb.b;

public class a extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    String f20294a;

    /* renamed from: b  reason: collision with root package name */
    float f20295b = 14.0f;

    /* renamed from: c  reason: collision with root package name */
    String f20296c;

    /* renamed from: d  reason: collision with root package name */
    View.OnClickListener f20297d;

    /* renamed from: e  reason: collision with root package name */
    Activity f20298e;

    /* renamed from: f  reason: collision with root package name */
    View f20299f;

    /* renamed from: g  reason: collision with root package name */
    ButtonFlat f20300g;

    /* renamed from: h  reason: collision with root package name */
    int f20301h = Color.parseColor("#333333");

    /* renamed from: i  reason: collision with root package name */
    int f20302i = Color.parseColor("#1E88E5");

    /* renamed from: j  reason: collision with root package name */
    e f20303j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f20304k = false;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f20305l = 3000;

    /* renamed from: m  reason: collision with root package name */
    Thread f20306m = new Thread(new b());

    /* renamed from: n  reason: collision with root package name */
    Handler f20307n = new Handler(new c());

    /* renamed from: com.gc.materialdesign.widgets.a$a  reason: collision with other inner class name */
    class C0230a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f20309b;

        C0230a() {
        }

        public void onClick(View view) {
            if (this.f20309b == null) {
                this.f20309b = new sb.c();
            }
            if (!this.f20309b.b(sb.d.b("com/gc/materialdesign/widgets/SnackBar$1", "onClick", new Object[]{view}))) {
                a.this.dismiss();
                a.this.f20297d.onClick(view);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            try {
                Thread.sleep((long) a.this.f20305l);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            a.this.f20307n.sendMessage(new Message());
        }
    }

    class c implements Handler.Callback {
        c() {
        }

        public boolean handleMessage(Message message) {
            e eVar = a.this.f20303j;
            if (eVar != null) {
                eVar.a();
            }
            a.this.dismiss();
            return false;
        }
    }

    class d implements Animation.AnimationListener {
        d() {
        }

        public void onAnimationEnd(Animation animation) {
            a.super.dismiss();
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    public interface e {
        void a();
    }

    public a(Activity activity, String str) {
        super(activity, 16973839);
        this.f20298e = activity;
        this.f20294a = str;
    }

    public a(Activity activity, String str, String str2, View.OnClickListener onClickListener) {
        super(activity, 16973839);
        this.f20298e = activity;
        this.f20294a = str;
        this.f20296c = str2;
        this.f20297d = onClickListener;
    }

    public int c() {
        return this.f20305l;
    }

    public boolean d() {
        return this.f20304k;
    }

    public void dismiss() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f20298e, b.a.snackbar_hide_animation);
        loadAnimation.setAnimationListener(new d());
        this.f20299f.startAnimation(loadAnimation);
    }

    public void e(int i10) {
        this.f20301h = i10;
        View view = this.f20299f;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void f(int i10) {
        this.f20302i = i10;
        ButtonFlat buttonFlat = this.f20300g;
        if (buttonFlat != null) {
            buttonFlat.setBackgroundColor(i10);
        }
    }

    public void g(int i10) {
        this.f20305l = i10;
    }

    public void h(boolean z10) {
        this.f20304k = z10;
    }

    public void i(float f10) {
        this.f20295b = f10;
    }

    public void j(e eVar) {
        this.f20303j = eVar;
    }

    public void onBackPressed() {
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(b.k.snackbar);
        setCanceledOnTouchOutside(false);
        int i10 = b.h.text;
        ((TextView) findViewById(i10)).setText(this.f20294a);
        ((TextView) findViewById(i10)).setTextSize(this.f20295b);
        ButtonFlat buttonFlat = (ButtonFlat) findViewById(b.h.buttonflat);
        this.f20300g = buttonFlat;
        if (this.f20294a == null || this.f20297d == null) {
            buttonFlat.setVisibility(8);
        } else {
            buttonFlat.setText(this.f20296c);
            this.f20300g.setBackgroundColor(this.f20302i);
            this.f20300g.setOnClickListener(new C0230a());
        }
        View findViewById = findViewById(b.h.snackbar);
        this.f20299f = findViewById;
        findViewById.setBackgroundColor(this.f20301h);
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            dismiss();
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f20298e.dispatchTouchEvent(motionEvent);
    }

    public void show() {
        super.show();
        this.f20299f.setVisibility(0);
        this.f20299f.startAnimation(AnimationUtils.loadAnimation(this.f20298e, b.a.snackbar_show_animation));
        if (!this.f20304k) {
            this.f20306m.start();
        }
    }
}
