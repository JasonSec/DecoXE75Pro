package com.tplink.tpm5.component.more.speedtest.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.wd;

public class SpeedTestView extends ConstraintLayout {
    private static final int E4 = 2000;
    private static final int G5 = 1000;
    private static final float M3 = -20.0f;
    private static final int M4 = 600;
    private static final int S4 = 500;
    private sb.c E3;
    private final int I;
    private final int J;
    private final int K;
    private final int L;
    private final int M;
    private boolean O2;
    private final PointF P;
    private final PointF Q;
    private final PointF S;
    private AnimatorSet V1;
    /* access modifiers changed from: private */
    public boolean V2;
    private final PointF W;

    /* renamed from: b1  reason: collision with root package name */
    private final Path f65303b1;

    /* renamed from: b2  reason: collision with root package name */
    private AnimatorSet f65304b2;

    /* renamed from: i1  reason: collision with root package name */
    private final Paint f65305i1;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public Animator f65306i2;

    /* renamed from: v1  reason: collision with root package name */
    private final Path f65307v1;

    /* renamed from: v2  reason: collision with root package name */
    private int f65308v2;

    /* renamed from: w2  reason: collision with root package name */
    private int f65309w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f65310w3;

    /* renamed from: x1  reason: collision with root package name */
    private final Paint f65311x1;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public View.OnClickListener f65312x2;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public final wd f65313y1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f65314y2;

    class a implements Animator.AnimatorListener {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            SpeedTestView.this.f65312x2.onClick(SpeedTestView.this.f65313y1.f86158d);
            boolean unused = SpeedTestView.this.V2 = false;
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
            boolean unused = SpeedTestView.this.V2 = true;
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            SpeedTestView.this.f65306i2.start();
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    class c implements Animator.AnimatorListener {
        c() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            animator.start();
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    class d implements Animator.AnimatorListener {
        d() {
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            animator.start();
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public SpeedTestView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.I = ContextCompat.getColor(getContext(), R.color.transparent);
        this.J = ContextCompat.getColor(getContext(), R.color.speed_test_circle_start);
        this.K = ContextCompat.getColor(getContext(), R.color.speed_test_circle_end);
        this.L = ContextCompat.getColor(getContext(), R.color.speed_test_circle_middle);
        this.M = ContextCompat.getColor(getContext(), R.color.speed_test_circle_anim_start);
        this.P = new PointF();
        this.Q = new PointF();
        this.S = new PointF();
        this.W = new PointF();
        this.f65303b1 = new Path();
        this.f65305i1 = new Paint();
        this.f65307v1 = new Path();
        this.f65311x1 = new Paint();
        this.f65314y2 = true;
        this.O2 = true;
        this.f65310w3 = false;
        this.f65313y1 = wd.a(LayoutInflater.from(context).inflate(R.layout.fragment_speed_test_window_container, this));
        U();
    }

    private ObjectAnimator M(boolean z10) {
        int i10 = z10 ? -this.f65308v2 : this.f65309w2;
        ImageView imageView = z10 ? this.f65313y1.f86160f : this.f65313y1.f86159e;
        td.a.g("end", String.valueOf(i10));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationY", new float[]{0.0f, (float) i10});
        ofFloat.setDuration(2000);
        ofFloat.setInterpolator(new AccelerateInterpolator(3.0f));
        return ofFloat;
    }

    private Animator N(boolean z10) {
        ImageView imageView;
        int i10;
        this.f65313y1.f86170p.setVisibility(0);
        if (z10) {
            imageView = this.f65313y1.f86170p;
            i10 = R.mipmap.ic_hook_circle;
        } else {
            imageView = this.f65313y1.f86170p;
            i10 = R.drawable.svg_cross_circle_error;
        }
        imageView.setImageResource(i10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f65313y1.f86170p, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f65313y1.f86170p, "scaleY", new float[]{0.0f, 1.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000);
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        return animatorSet;
    }

    private AnimatorSet O(boolean z10) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        if (z10) {
            wd wdVar = this.f65313y1;
            imageView3 = wdVar.f86166l;
            imageView2 = wdVar.f86167m;
            imageView = wdVar.f86168n;
        } else {
            wd wdVar2 = this.f65313y1;
            imageView3 = wdVar2.f86162h;
            imageView2 = wdVar2.f86163i;
            imageView = wdVar2.f86164j;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(Q(imageView3));
        animatorSet.play(Q(imageView2)).after(500);
        animatorSet.play(Q(imageView)).after(1000);
        return animatorSet;
    }

    private Animator P(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 1.0f}), ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 1.0f})});
        return animatorSet;
    }

    private AnimatorSet Q(ImageView imageView) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", new float[]{1.0f, 3.5f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", new float[]{1.0f, 3.5f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", new float[]{1.0f, 0.0f});
        animatorSet.setDuration(600);
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2, ofFloat3});
        return animatorSet;
    }

    private void R() {
        int i10 = this.I;
        int[] iArr = {i10, this.M, i10};
        PointF pointF = this.S;
        SweepGradient sweepGradient = new SweepGradient(pointF.x, pointF.y, iArr, new float[]{0.0f, 0.25f, 0.5f});
        this.f65305i1.reset();
        this.f65305i1.setAntiAlias(true);
        this.f65305i1.setStyle(Paint.Style.STROKE);
        this.f65305i1.setStrokeCap(Paint.Cap.ROUND);
        this.f65305i1.setShader(sweepGradient);
        this.f65305i1.setColor(-1);
        this.f65305i1.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(getContext(), 4.0f));
    }

    private void S() {
        int i10 = this.L;
        int[] iArr = {i10, this.K, i10, this.J, i10};
        PointF pointF = this.S;
        SweepGradient sweepGradient = new SweepGradient(pointF.x, pointF.y, iArr, new float[]{0.0f, 0.25f, 0.5f, 0.625f, 1.0f});
        this.f65311x1.reset();
        this.f65311x1.setAntiAlias(true);
        this.f65311x1.setDither(true);
        this.f65311x1.setStyle(Paint.Style.STROKE);
        this.f65311x1.setStrokeCap(Paint.Cap.ROUND);
        this.f65311x1.setShader(sweepGradient);
        this.f65311x1.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(getContext(), 4.0f));
    }

    private void T() {
        this.f65307v1.reset();
        Path path = this.f65307v1;
        PointF pointF = this.P;
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = this.Q;
        path.addArc(f10, f11, pointF2.x, pointF2.y, -135.0f, -270.0f);
    }

    private void U() {
        this.f65313y1.f86158d.setOnClickListener(new s0(this));
        g.g(this.f65313y1.f86158d).g().r(new t0(this));
        g.g(this.f65313y1.f86157c).t();
        wd wdVar = this.f65313y1;
        g.x(wdVar.f86158d, wdVar.f86157c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(PathMeasure pathMeasure, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.f65303b1.reset();
        pathMeasure.getSegment(pathMeasure.getLength() * (animatedFraction - 0.5f) * 2.0f, pathMeasure.getLength() * animatedFraction * 2.0f, this.f65303b1, true);
        invalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(View view) {
        View.OnClickListener onClickListener;
        if (this.E3 == null) {
            this.E3 = new sb.c();
        }
        if (!this.E3.b(sb.d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestView", "lambda$initView$0", new Object[]{view})) && (onClickListener = this.f65312x2) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X() {
        return this.f65313y1.getRoot().getContext().getString(R.string.speed_test_hide_the_speed_test_animation);
    }

    private void Y() {
        this.f65306i2 = getCircleAnimator();
        Animator transitionAnimator = getTransitionAnimator();
        transitionAnimator.addListener(new b());
        transitionAnimator.start();
    }

    private void Z(boolean z10) {
        AnimatorSet animatorSet;
        Animator.AnimatorListener animatorListener;
        ObjectAnimator M2 = M(true);
        AnimatorSet O = O(true);
        ObjectAnimator M5 = M(false);
        AnimatorSet O3 = O(false);
        if (z10) {
            this.V1 = new AnimatorSet();
            AnimatorSet animatorSet2 = this.f65304b2;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
                this.f65304b2.end();
            }
            this.V1.playSequentially(new Animator[]{M2, O});
            this.V1.start();
            animatorSet = this.V1;
            animatorListener = new c();
        } else {
            this.f65304b2 = new AnimatorSet();
            AnimatorSet animatorSet3 = this.V1;
            if (animatorSet3 != null) {
                animatorSet3.removeAllListeners();
                this.V1.end();
            }
            this.f65304b2.playSequentially(new Animator[]{M5, O3});
            this.f65304b2.start();
            animatorSet = this.f65304b2;
            animatorListener = new d();
        }
        animatorSet.addListener(animatorListener);
    }

    private Animator getCircleAnimator() {
        PathMeasure pathMeasure = new PathMeasure(this.f65307v1, false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(2500);
        ofFloat.addUpdateListener(new u0(this, pathMeasure));
        ofFloat.setRepeatCount(-1);
        return ofFloat;
    }

    private Animator getTransitionAnimator() {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator P2 = P(this.f65313y1.f86165k);
        Animator P3 = P(this.f65313y1.f86166l);
        Animator P4 = P(this.f65313y1.f86167m);
        Animator P5 = P(this.f65313y1.f86168n);
        Animator P6 = P(this.f65313y1.f86159e);
        animatorSet.playTogether(new Animator[]{P2, ObjectAnimator.ofFloat(this.f65313y1.f86169o, "scaleY", new float[]{0.0f, 1.0f}), P3, P4, P5, P6});
        animatorSet.setDuration(500);
        return animatorSet;
    }

    public void a0() {
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.V1.end();
        }
        AnimatorSet animatorSet2 = this.f65304b2;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.f65304b2.end();
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PointF pointF = this.S;
        canvas.rotate(M3, pointF.x, pointF.y);
        canvas.drawPath(this.f65307v1, this.f65311x1);
        canvas.drawPath(this.f65303b1, this.f65305i1);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.W.x = ((float) (this.f65313y1.f86165k.getLeft() + this.f65313y1.f86165k.getRight())) / 2.0f;
        this.W.y = (((float) (this.f65313y1.f86165k.getTop() + this.f65313y1.f86165k.getBottom())) / 2.0f) + ((float) getPaddingTop());
        this.P.x = this.W.x - ((float) com.tplink.libtputility.platform.a.b(getContext(), 54.0f));
        this.P.y = this.W.y - ((float) com.tplink.libtputility.platform.a.b(getContext(), 15.0f));
        this.Q.x = this.W.x + ((float) com.tplink.libtputility.platform.a.b(getContext(), 54.0f));
        this.Q.y = this.W.y + ((float) com.tplink.libtputility.platform.a.b(getContext(), 15.0f));
        PointF pointF = this.S;
        PointF pointF2 = this.P;
        float f10 = pointF2.x;
        PointF pointF3 = this.Q;
        pointF.x = (f10 + pointF3.x) / 2.0f;
        pointF.y = (pointF2.y + pointF3.y) / 2.0f;
        S();
        T();
        R();
        if (this.f65314y2) {
            Y();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f65308v2 = this.f65313y1.f86169o.getMeasuredHeight() + this.f65313y1.f86161g.getMeasuredHeight();
        this.f65309w2 = this.f65313y1.f86169o.getMeasuredHeight() + this.f65313y1.f86165k.getMeasuredHeight();
    }

    public void setConnectivityCheckSupport(boolean z10) {
        this.f65310w3 = z10;
    }

    public void setOnBackClickListener(View.OnClickListener onClickListener) {
        this.f65312x2 = onClickListener;
    }

    public void setSpeedResult(boolean z10) {
        a0();
        Animator N = N(z10);
        N.addListener(new a());
        N.start();
        this.f65313y1.f86157c.setText(z10 ? R.string.common_succeeded : R.string.common_failed);
        TextView textView = this.f65313y1.f86157c;
        textView.announceForAccessibility(textView.getText().toString());
    }

    public void setSpeedTestMode(Boolean bool) {
        if (bool != null) {
            this.f65313y1.f86156b.setVisibility(0);
            this.f65313y1.f86156b.setText(this.f65310w3 ? R.string.connectivity_check_tips : R.string.m6_speed_test_tips_new);
            this.f65313y1.f86157c.setText(bool.booleanValue() ? R.string.speedtest_testing_upload : R.string.speedtest_testing_download);
            if (!this.f65314y2) {
                if (!Boolean.TRUE.equals(Boolean.valueOf(this.O2 != bool.booleanValue()))) {
                    return;
                }
            }
            if (this.f65309w2 != 0 && this.f65308v2 != 0) {
                Z(bool.booleanValue());
                this.O2 = bool.booleanValue();
                this.f65314y2 = false;
            }
        } else if (!this.V2) {
            this.f65313y1.f86156b.setVisibility(8);
            this.f65313y1.f86157c.setText(this.f65310w3 ? R.string.connectivity_check_prepare_tips : R.string.m6_speed_test_prepare_tips_new);
            a0();
        }
    }
}
