package com.tplink.apps.feature.smart.onboarding.view.template;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.widget.TPLottieAnimationView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.g;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGFile;
import org.libpag.PAGView;

public class e extends com.tplink.apps.design.view.flow.template.b<IoTPageViewModel> {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ViewStub f41799b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View f41800c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f41801d;

    /* renamed from: e  reason: collision with root package name */
    private TPLottieAnimationView f41802e;

    /* renamed from: f  reason: collision with root package name */
    private PAGView f41803f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f41804g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f41805h = false;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public ImageView f41806i;

    /* renamed from: j  reason: collision with root package name */
    private TPLottieAnimationView f41807j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f41808k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f41809l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public ImageView f41810m;

    /* renamed from: n  reason: collision with root package name */
    private TextView f41811n;

    /* renamed from: o  reason: collision with root package name */
    private ViewStub f41812o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private TextView f41813p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private TextView f41814q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private Button f41815r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private TPIndeterminateProgressButton f41816s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private Button f41817t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private TextView f41818u;

    class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IoTPageViewModel f41819a;

        a(IoTPageViewModel ioTPageViewModel) {
            this.f41819a = ioTPageViewModel;
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
            e eVar = e.this;
            boolean unused = eVar.f41805h = !eVar.f41805h;
            e.this.f41806i.setImageResource(e.this.f41805h ? this.f41819a.i() : this.f41819a.f());
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IoTPageViewModel f41821a;

        b(IoTPageViewModel ioTPageViewModel) {
            this.f41821a = ioTPageViewModel;
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
            if (e.this.f41809l) {
                e eVar = e.this;
                boolean unused = eVar.f41808k = !eVar.f41808k;
            }
            e.this.f41810m.setImageResource(e.this.f41808k ? this.f41821a.o() : this.f41821a.n());
            e eVar2 = e.this;
            boolean unused2 = eVar2.f41809l = !eVar2.f41809l;
        }

        public void onAnimationStart(Animator animator) {
            boolean unused = e.this.f41808k = false;
            boolean unused2 = e.this.f41809l = false;
            e.this.f41810m.setImageResource(this.f41821a.n());
        }
    }

    public e(View view) {
        super(view);
        b(view);
    }

    private void o() {
        TextView textView = this.f41811n;
        if (textView != null) {
            g.g(textView).m(true);
        }
        ImageView imageView = this.f41801d;
        if (imageView != null) {
            g.g(imageView).g();
        }
        TextView textView2 = this.f41818u;
        if (textView2 != null) {
            g.g(textView2).g();
        }
        ImageView imageView2 = this.f41806i;
        if (imageView2 != null) {
            imageView2.setImportantForAccessibility(2);
            this.f41806i.setFocusable(false);
        }
        ImageView imageView3 = this.f41810m;
        if (imageView3 != null) {
            imageView3.setImportantForAccessibility(2);
            this.f41810m.setFocusable(false);
        }
        TPLottieAnimationView tPLottieAnimationView = this.f41802e;
        if (tPLottieAnimationView != null) {
            tPLottieAnimationView.setImportantForAccessibility(2);
            this.f41802e.setFocusable(false);
        }
        PAGView pAGView = this.f41803f;
        if (pAGView != null) {
            pAGView.setImportantForAccessibility(2);
            this.f41803f.setFocusable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(ValueAnimator valueAnimator) {
        this.f41810m.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public void A(IoTPageViewModel ioTPageViewModel) {
        if (this.f41801d != null) {
            if (ioTPageViewModel.G() > 0) {
                this.f41801d.setImageResource(ioTPageViewModel.G());
            }
            if (ioTPageViewModel.E() != null) {
                this.f41801d.setOnClickListener(ioTPageViewModel.E());
            }
            if (ioTPageViewModel.t() == 1) {
                this.f41801d.setVisibility(4);
            }
        }
    }

    public void B(IoTPageViewModel ioTPageViewModel) {
        PAGFile Load;
        if (this.f41803f != null && !TextUtils.isEmpty(ioTPageViewModel.H()) && (Load = PAGFile.Load(this.f41803f.getContext().getAssets(), ioTPageViewModel.H())) != null) {
            this.f41803f.setVisibility(0);
            this.f41803f.setComposition(Load);
            this.f41803f.setRepeatCount(0);
            r();
        }
    }

    public void C(IoTPageViewModel ioTPageViewModel) {
        int i10;
        Button button;
        if (this.f41815r != null) {
            if (ioTPageViewModel.L() > 0) {
                this.f41815r.setText(ioTPageViewModel.L());
                button = this.f41815r;
                i10 = 0;
            } else {
                button = this.f41815r;
                i10 = 8;
            }
            button.setVisibility(i10);
            if (ioTPageViewModel.J() != null) {
                this.f41815r.setOnClickListener(ioTPageViewModel.J());
            }
        }
    }

    public void D(IoTPageViewModel ioTPageViewModel) {
        int i10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        TPIndeterminateProgressButton tPIndeterminateProgressButton2 = this.f41816s;
        if (tPIndeterminateProgressButton2 != null) {
            tPIndeterminateProgressButton2.O();
            if (ioTPageViewModel.S() > 0) {
                TPIndeterminateProgressButton tPIndeterminateProgressButton3 = this.f41816s;
                tPIndeterminateProgressButton3.setDefaultText((CharSequence) tPIndeterminateProgressButton3.getContext().getString(ioTPageViewModel.S()));
                tPIndeterminateProgressButton = this.f41816s;
                i10 = 0;
            } else {
                tPIndeterminateProgressButton = this.f41816s;
                i10 = 8;
            }
            tPIndeterminateProgressButton.setVisibility(i10);
            if (ioTPageViewModel.Q() != null) {
                this.f41816s.setOnClickListener(ioTPageViewModel.Q());
            }
        }
    }

    public void E(IoTPageViewModel ioTPageViewModel) {
        int i10;
        Button button;
        if (this.f41817t != null) {
            if (ioTPageViewModel.W() > 0) {
                this.f41817t.setText(ioTPageViewModel.W());
                button = this.f41817t;
                i10 = 0;
            } else {
                button = this.f41817t;
                i10 = 8;
            }
            button.setVisibility(i10);
            if (ioTPageViewModel.V() != null) {
                this.f41817t.setOnClickListener(ioTPageViewModel.V());
            }
        }
    }

    public void F(IoTPageViewModel ioTPageViewModel) {
        TextView textView;
        int i10;
        if (this.f41814q != null) {
            if (ioTPageViewModel.Z() > 0 || !TextUtils.isEmpty(ioTPageViewModel.X())) {
                if (ioTPageViewModel.X() != null) {
                    this.f41814q.setText(ioTPageViewModel.X());
                } else {
                    this.f41814q.setText(ioTPageViewModel.Z());
                }
                textView = this.f41814q;
                i10 = 0;
            } else {
                textView = this.f41814q;
                i10 = 8;
            }
            textView.setVisibility(i10);
            if (ioTPageViewModel.Y() != 0) {
                this.f41814q.setTextColor(ioTPageViewModel.Y());
            }
        }
    }

    public void G(IoTPageViewModel ioTPageViewModel) {
        View view;
        if (this.f41812o != null) {
            if (ioTPageViewModel.b0() > 0) {
                this.f41812o.setLayoutResource(ioTPageViewModel.b0());
                view = this.f41812o.inflate();
            } else {
                view = null;
            }
            if (view != null) {
                view.setVisibility(0);
                if (ioTPageViewModel.c0() != null) {
                    new c(view).c(ioTPageViewModel.c0());
                }
                if (ioTPageViewModel.T() != null) {
                    new a(view).c(ioTPageViewModel.T());
                }
            }
        }
    }

    public void H(IoTPageViewModel ioTPageViewModel) {
        TextView textView;
        int i10;
        if (this.f41811n != null) {
            if (ioTPageViewModel.e0() > 0 || !TextUtils.isEmpty(ioTPageViewModel.d0())) {
                if (ioTPageViewModel.d0() != null) {
                    this.f41811n.setText(ioTPageViewModel.d0());
                } else {
                    this.f41811n.setText(ioTPageViewModel.e0());
                }
                textView = this.f41811n;
                i10 = 0;
            } else {
                textView = this.f41811n;
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
    }

    public void I(IoTPageViewModel ioTPageViewModel) {
        if (this.f41799b != null && ioTPageViewModel.m() > 0) {
            this.f41799b.setLayoutResource(ioTPageViewModel.m());
            this.f41800c = this.f41799b.inflate();
        }
    }

    public void b(View view) {
        this.f41799b = (ViewStub) view.findViewById(c.d.content_view_stub);
        this.f41812o = (ViewStub) view.findViewById(c.d.tip_content_view_stub);
        this.f41801d = (ImageView) view.findViewById(c.d.navigate_back_image_view);
        this.f41802e = (TPLottieAnimationView) view.findViewById(c.d.animation_view);
        this.f41803f = (PAGView) view.findViewById(c.d.pag_view);
        this.f41804g = (ImageView) view.findViewById(c.d.bg_iv);
        this.f41806i = (ImageView) view.findViewById(c.d.content_iv);
        this.f41810m = (ImageView) view.findViewById(c.d.dot_iv);
        this.f41811n = (TextView) view.findViewById(c.d.title_text_view);
        this.f41813p = (TextView) view.findViewById(c.d.description_text_view);
        this.f41814q = (TextView) view.findViewById(c.d.tip_text_view);
        this.f41815r = (Button) view.findViewById(c.d.primary_button);
        this.f41816s = (TPIndeterminateProgressButton) view.findViewById(c.d.refresh_button);
        this.f41817t = (Button) view.findViewById(c.d.second_button);
        this.f41818u = (TextView) view.findViewById(c.d.link_text_button);
        this.f41807j = (TPLottieAnimationView) view.findViewById(c.d.content_animation_view);
        o();
    }

    /* renamed from: m */
    public void c(@NotNull @NonNull IoTPageViewModel ioTPageViewModel) {
        I(ioTPageViewModel);
        G(ioTPageViewModel);
        A(ioTPageViewModel);
        s(ioTPageViewModel);
        B(ioTPageViewModel);
        t(ioTPageViewModel);
        v(ioTPageViewModel);
        w(ioTPageViewModel);
        x(ioTPageViewModel);
        H(ioTPageViewModel);
        y(ioTPageViewModel);
        F(ioTPageViewModel);
        C(ioTPageViewModel);
        D(ioTPageViewModel);
        E(ioTPageViewModel);
        z(ioTPageViewModel);
    }

    @Nullable
    public View n() {
        return this.f41800c;
    }

    public void q() {
        TPLottieAnimationView tPLottieAnimationView = this.f41802e;
        if (tPLottieAnimationView != null) {
            tPLottieAnimationView.setProgress(0.0f);
            this.f41802e.A();
        }
    }

    public void r() {
        PAGView pAGView = this.f41803f;
        if (pAGView != null) {
            pAGView.play();
        }
    }

    public void s(IoTPageViewModel ioTPageViewModel) {
        if (this.f41802e != null && !TextUtils.isEmpty(ioTPageViewModel.w())) {
            this.f41802e.setVisibility(0);
            this.f41802e.setAnimation(ioTPageViewModel.w());
            q();
        }
    }

    public void t(IoTPageViewModel ioTPageViewModel) {
        if (this.f41804g != null && ioTPageViewModel.b() > 0) {
            this.f41804g.setImageResource(ioTPageViewModel.b());
            if (ioTPageViewModel.c() > 0) {
                ImageView imageView = this.f41804g;
                imageView.setImageTintList(e.a.a(imageView.getContext(), ioTPageViewModel.c()));
            }
        }
    }

    public void u(IoTPageViewModel ioTPageViewModel) {
        if (this.f41806i != null && ioTPageViewModel.i() > 0 && ioTPageViewModel.f() > 0) {
            ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(1000);
            duration.addListener(new a(ioTPageViewModel));
            duration.setRepeatCount(-1);
            duration.setRepeatMode(1);
            duration.start();
        }
    }

    public void v(IoTPageViewModel ioTPageViewModel) {
        if (this.f41807j != null && !TextUtils.isEmpty(ioTPageViewModel.d())) {
            this.f41807j.setVisibility(0);
            this.f41807j.setAnimation(ioTPageViewModel.d());
            this.f41807j.setProgress(0.0f);
            this.f41807j.A();
        }
    }

    public void w(IoTPageViewModel ioTPageViewModel) {
        if (this.f41806i != null && ioTPageViewModel.f() > 0) {
            this.f41806i.setImageResource(ioTPageViewModel.f());
            if (ioTPageViewModel.k() > 0) {
                this.f41806i.setImageTintMode(PorterDuff.Mode.SRC_ATOP);
                ImageView imageView = this.f41806i;
                imageView.setImageTintList(e.a.a(imageView.getContext(), ioTPageViewModel.k()));
            }
            if (ioTPageViewModel.i() > 0) {
                u(ioTPageViewModel);
            }
        }
    }

    public void x(IoTPageViewModel ioTPageViewModel) {
        if (this.f41810m != null && ioTPageViewModel.n() > 0 && ioTPageViewModel.o() > 0) {
            ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(500);
            duration.addUpdateListener(new d(this));
            duration.addListener(new b(ioTPageViewModel));
            duration.setRepeatCount(-1);
            duration.setRepeatMode(2);
            duration.start();
        }
    }

    public void y(IoTPageViewModel ioTPageViewModel) {
        TextView textView;
        int i10;
        if (this.f41813p != null) {
            if (ioTPageViewModel.s() > 0 || !TextUtils.isEmpty(ioTPageViewModel.p())) {
                if (ioTPageViewModel.p() != null) {
                    this.f41813p.setText(ioTPageViewModel.p());
                } else {
                    this.f41813p.setText(ioTPageViewModel.s());
                }
                textView = this.f41813p;
                i10 = 0;
            } else {
                textView = this.f41813p;
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
    }

    public void z(IoTPageViewModel ioTPageViewModel) {
        int i10;
        TextView textView;
        if (this.f41818u != null) {
            if (ioTPageViewModel.v() > 0) {
                this.f41818u.setText(ioTPageViewModel.v());
                textView = this.f41818u;
                i10 = 0;
            } else {
                textView = this.f41818u;
                i10 = 8;
            }
            textView.setVisibility(i10);
            if (ioTPageViewModel.u() != null) {
                this.f41818u.setOnClickListener(ioTPageViewModel.u());
            }
        }
    }
}
