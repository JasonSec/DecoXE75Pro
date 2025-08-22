package com.tplink.tpm5.widget.dropdown;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;

public class TPDropDownView extends RelativeLayout {

    /* renamed from: q  reason: collision with root package name */
    private static final long f79880q = 250;

    /* renamed from: r  reason: collision with root package name */
    private static final int f79881r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f79882s = 0;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View f79883a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View f79884b;

    /* renamed from: c  reason: collision with root package name */
    protected ViewGroup f79885c;

    /* renamed from: d  reason: collision with root package name */
    protected LinearLayout f79886d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f79887e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public View f79888f;

    /* renamed from: g  reason: collision with root package name */
    private TransitionSet f79889g;

    /* renamed from: h  reason: collision with root package name */
    private TransitionSet f79890h;

    /* renamed from: i  reason: collision with root package name */
    private ObjectAnimator f79891i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f79892j;

    /* renamed from: k  reason: collision with root package name */
    private d f79893k;

    /* renamed from: l  reason: collision with root package name */
    private int f79894l;

    /* renamed from: m  reason: collision with root package name */
    private int f79895m;

    /* renamed from: n  reason: collision with root package name */
    private final View.OnClickListener f79896n = new c();

    /* renamed from: o  reason: collision with root package name */
    private final View.OnClickListener f79897o = new a(this);

    /* renamed from: p  reason: collision with root package name */
    private sb.c f79898p;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            TPDropDownView.this.f79888f.setVisibility(8);
            TPDropDownView.this.f79888f.setAlpha(1.0f);
        }
    }

    class b extends e {
        b() {
        }

        public void onTransitionEnd(Transition transition) {
            super.onTransitionEnd(transition);
            boolean unused = TPDropDownView.this.f79892j = false;
        }

        public void onTransitionStart(Transition transition) {
            super.onTransitionStart(transition);
            boolean unused = TPDropDownView.this.f79892j = true;
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f79902b;

        c() {
        }

        public void onClick(View view) {
            if (this.f79902b == null) {
                this.f79902b = new sb.c();
            }
            if (!this.f79902b.b(sb.d.b("com/tplink/tpm5/widget/dropdown/TPDropDownView$3", "onClick", new Object[]{view}))) {
                if (TPDropDownView.this.f79887e) {
                    TPDropDownView.this.h();
                } else {
                    TPDropDownView.this.j();
                }
            }
        }
    }

    public interface d {
        void a();

        void b();
    }

    static class e implements Transition.TransitionListener {
        e() {
        }

        public void onTransitionCancel(Transition transition) {
        }

        public void onTransitionEnd(Transition transition) {
        }

        public void onTransitionPause(Transition transition) {
        }

        public void onTransitionResume(Transition transition) {
        }

        public void onTransitionStart(Transition transition) {
        }
    }

    public TPDropDownView(Context context) {
        super(context);
        l(context, (AttributeSet) null);
    }

    public TPDropDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l(context, attributeSet);
    }

    public TPDropDownView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l(context, attributeSet);
    }

    public TPDropDownView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        l(context, attributeSet);
    }

    private void e() {
        this.f79891i.start();
        TransitionManager.beginDelayedTransition(this.f79886d, this.f79890h);
    }

    private void f() {
        TransitionManager.beginDelayedTransition(this, this.f79889g);
    }

    private void g() {
        this.f79886d = (LinearLayout) findViewById(R.id.drop_down_container);
        this.f79888f = findViewById(R.id.empty_drop_down_space);
        this.f79885c = (ViewGroup) findViewById(R.id.drop_down_header);
    }

    private TransitionSet i() {
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.addTarget(this.f79886d);
        Fade fade = new Fade();
        fade.addTarget(this.f79888f);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(changeBounds);
        transitionSet.addTransition(fade);
        transitionSet.setInterpolator(new AccelerateDecelerateInterpolator());
        transitionSet.addListener(new b());
        return transitionSet;
    }

    private void k(Context context, AttributeSet attributeSet) {
        if (!(context == null || attributeSet == null)) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.t.DropDownView, 0, 0);
            try {
                this.f79894l = obtainStyledAttributes.getColor(0, ContextCompat.getColor(context, R.color.transparent));
                this.f79895m = obtainStyledAttributes.getColor(1, ContextCompat.getColor(context, R.color.transparent));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        if (this.f79894l == 0) {
            this.f79894l = ContextCompat.getColor(context, R.color.transparent);
        }
        if (this.f79895m == 0) {
            this.f79895m = ContextCompat.getColor(context, R.color.transparent);
        }
    }

    private void l(Context context, AttributeSet attributeSet) {
        k(context, attributeSet);
        View.inflate(getContext(), R.layout.view_ddv_drop_down, this);
        g();
        p();
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        if (this.f79898p == null) {
            this.f79898p = new sb.c();
        }
        if (!this.f79898p.b(sb.d.b("com/tplink/tpm5/widget/dropdown/TPDropDownView", "lambda$new$0", new Object[]{view}))) {
            h();
        }
    }

    private void o() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f79888f, View.ALPHA, new float[]{0.0f});
        this.f79891i = ofFloat;
        ofFloat.setDuration(250);
        this.f79891i.setInterpolator(new AccelerateInterpolator());
        this.f79891i.addListener(new a());
        this.f79889g = i();
        TransitionSet i10 = i();
        this.f79890h = i10;
        i10.setDuration(250);
    }

    private void p() {
        this.f79888f.setOnClickListener(this.f79897o);
        this.f79885c.setOnClickListener(this.f79896n);
        this.f79886d.setBackgroundColor(this.f79894l);
        this.f79885c.setBackgroundColor(this.f79894l);
        this.f79888f.setBackgroundColor(this.f79895m);
    }

    @Nullable
    public d getDropDownListener() {
        return this.f79893k;
    }

    public void h() {
        if (this.f79887e && !this.f79892j && this.f79883a != null) {
            e();
            this.f79883a.setVisibility(8);
            d dVar = this.f79893k;
            if (dVar != null) {
                dVar.b();
            }
            this.f79887e = false;
        }
    }

    public void j() {
        if (!this.f79887e && !this.f79892j && this.f79883a != null) {
            f();
            d dVar = this.f79893k;
            if (dVar != null) {
                dVar.a();
            }
            this.f79888f.setVisibility(0);
            this.f79883a.setVisibility(0);
            this.f79887e = true;
        }
    }

    public boolean m() {
        return this.f79887e;
    }

    public void setDropDownListener(d dVar) {
        this.f79893k = dVar;
    }

    public void setExpandedView(@NonNull View view) {
        this.f79883a = view;
        if (this.f79886d.getChildCount() > 1) {
            for (int i10 = 1; i10 < this.f79886d.getChildCount(); i10++) {
                this.f79886d.removeViewAt(i10);
            }
        }
        this.f79886d.addView(view);
        view.setVisibility(this.f79887e ? 0 : 8);
    }

    public void setHeaderView(@NonNull View view) {
        this.f79884b = view;
        if (this.f79885c.getChildCount() > 0) {
            for (int i10 = 0; i10 < this.f79885c.getChildCount(); i10++) {
                this.f79885c.removeViewAt(i10);
            }
        }
        this.f79885c.addView(view);
    }
}
