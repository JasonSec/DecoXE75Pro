package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.base.util.speed.m;
import com.tplink.lib.networktoolsbox.c;
import java.math.BigDecimal;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109B\u0019\b\u0016\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b8\u0010<J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tJ\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0011\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010&R\u0018\u00103\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0018\u00105\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010&¨\u0006="}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", "Lkotlin/d1;", "c", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "e", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u$a;", "listener", "g", "Landroid/view/View;", "v", "onClick", "", "pingDelay", "uploadSpeed", "downloadSpeed", "f", "onBackPressed", "show", "dismiss", "a", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u$a;", "clickListener", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "pingDetailLongTextView", "pingDetailTextView", "d", "uploadDetailTextView", "downloadDetailTextView", "summaryTextView", "tipsTextView", "", "h", "Ljava/lang/String;", "i", "pingDelayUnitTv", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "carView", "k", "Landroid/view/View;", "container", "l", "m", "n", "summary", "o", "tips", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "themeResId", "(Landroid/content/Context;I)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class u extends Dialog implements View.OnClickListener {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f54769a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TextView f54770b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private TextView f54771c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TextView f54772d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private TextView f54773e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private TextView f54774f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private TextView f54775g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f54776h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private TextView f54777i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ImageView f54778j;

    /* renamed from: k  reason: collision with root package name */
    private View f54779k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f54780l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f54781m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f54782n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f54783o;

    /* renamed from: p  reason: collision with root package name */
    private c f54784p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u$a;", "", "Lkotlin/d1;", "b", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public u(@NotNull Context context) {
        this(context, 0);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(@NotNull Context context, int i10) {
        super(context, c.s.Widget_NetworkTools_SpeedTestResultDialog);
        f0.p(context, "context");
        setContentView(c.l.tools_dialog_speed_test_result);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(48);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
    }

    private final void c() {
        float f10;
        ImageView imageView = this.f54778j;
        if (imageView != null) {
            float x10 = imageView.getX();
            float width = (float) imageView.getWidth();
            if (com.tplink.libtputility.platform.a.o(getContext())) {
                View view = this.f54779k;
                if (view == null) {
                    f0.S("container");
                    view = null;
                }
                f10 = (float) view.getWidth();
            } else {
                f10 = -width;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f10, x10});
            ofFloat.addUpdateListener(new s(imageView));
            ofFloat.setStartDelay(300);
            ofFloat.setDuration(500);
            ofFloat.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void d(ImageView imageView, ValueAnimator valueAnimator) {
        f0.p(imageView, "$it");
        f0.p(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setX(((Float) animatedValue).floatValue());
        imageView.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public static final void h(u uVar) {
        f0.p(uVar, "this$0");
        uVar.c();
    }

    public void dismiss() {
        super.dismiss();
        ImageView imageView = this.f54778j;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public final void e() {
        TextView textView = this.f54770b;
        if (textView != null) {
            textView.setText(this.f54776h);
        }
        TextView textView2 = this.f54771c;
        if (textView2 != null) {
            textView2.setText(this.f54776h);
        }
        TextView textView3 = this.f54772d;
        if (textView3 != null) {
            textView3.setText(this.f54780l);
        }
        TextView textView4 = this.f54773e;
        if (textView4 != null) {
            textView4.setText(this.f54781m);
        }
        TextView textView5 = this.f54774f;
        if (textView5 != null) {
            textView5.setText(this.f54782n);
        }
        TextView textView6 = this.f54775g;
        if (textView6 != null) {
            textView6.setText(this.f54783o);
        }
        if (f0.g(this.f54776h, getContext().getString(c.r.tools_ping_timeout))) {
            TextView textView7 = this.f54770b;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            TextView textView8 = this.f54771c;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            TextView textView9 = this.f54777i;
            if (textView9 != null) {
                textView9.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView10 = this.f54770b;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        TextView textView11 = this.f54771c;
        if (textView11 != null) {
            textView11.setVisibility(0);
        }
        TextView textView12 = this.f54777i;
        if (textView12 != null) {
            textView12.setVisibility(0);
        }
    }

    public final void f(float f10, float f11, float f12) {
        String str;
        Context context;
        int i10;
        boolean z10 = true;
        if (f10 <= 0.0f) {
            str = getContext().getString(c.r.tools_ping_timeout);
        } else {
            s0 s0Var = s0.f92571a;
            str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
            f0.o(str, "format(format, *args)");
        }
        this.f54776h = str;
        this.f54780l = String.valueOf(new BigDecimal((double) f11).setScale(1, 4).floatValue());
        this.f54781m = String.valueOf(new BigDecimal((double) f12).setScale(1, 4).floatValue());
        if (!(f12 == 0.0f)) {
            if (0.0f <= f12 && f12 <= 8.0f) {
                this.f54782n = getContext().getString(c.r.tools_speed_test_acceptable);
                context = getContext();
                i10 = c.r.tools_speed_test_acceptable_tips;
            } else {
                if (8.0f <= f12 && f12 <= 15.0f) {
                    this.f54782n = getContext().getString(c.r.tools_speed_test_good);
                    context = getContext();
                    i10 = c.r.tools_speed_test_good_tips;
                } else {
                    if (15.0f <= f12 && f12 <= 30.0f) {
                        this.f54782n = getContext().getString(c.r.tools_speed_test_great);
                        context = getContext();
                        i10 = c.r.tools_speed_test_great_tips;
                    } else {
                        if (30.0f <= f12 && f12 <= 50.0f) {
                            this.f54782n = getContext().getString(c.r.tools_speed_test_super_fast);
                            context = getContext();
                            i10 = c.r.tools_speed_test_super_fast_tips;
                        } else {
                            if (50.0f > f12 || f12 > Float.MAX_VALUE) {
                                z10 = false;
                            }
                            if (z10) {
                                this.f54782n = getContext().getString(c.r.tools_speed_test_blazing_fast);
                                context = getContext();
                                i10 = c.r.tools_speed_test_blazing_fast_tips;
                            }
                            e();
                        }
                    }
                }
            }
        } else if (m.J()) {
            this.f54782n = getContext().getString(c.r.tools_speed_test_unavailable);
            context = getContext();
            i10 = c.r.tools_speed_test_unavailable_tips;
        } else {
            this.f54782n = getContext().getString(c.r.tools_speed_test_offline);
            context = getContext();
            i10 = c.r.tools_speed_test_offline_tips;
        }
        this.f54783o = context.getString(i10);
        e();
    }

    public final void g(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f54769a = aVar;
    }

    public void onBackPressed() {
        super.onBackPressed();
        a aVar = this.f54769a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onClick(@Nullable View view) {
        a aVar;
        if (this.f54784p == null) {
            this.f54784p = new sb.c();
        }
        if (!this.f54784p.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestResultDialog", "onClick", new Object[]{view})) && (aVar = this.f54769a) != null) {
            aVar.b();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setFlags(32, 32);
        }
        ((TextView) findViewById(c.i.btn_try_again)).setOnClickListener(this);
        this.f54770b = (TextView) findViewById(c.i.tv_ping_detail_long);
        this.f54771c = (TextView) findViewById(c.i.tv_ping_detail);
        this.f54772d = (TextView) findViewById(c.i.tv_upload_detail);
        this.f54773e = (TextView) findViewById(c.i.tv_download_detail);
        this.f54774f = (TextView) findViewById(c.i.tv_summary);
        this.f54775g = (TextView) findViewById(c.i.tips_detail);
        this.f54777i = (TextView) findViewById(c.i.tv_ping_unit);
        this.f54778j = (ImageView) findViewById(c.i.iv_car);
        View findViewById = findViewById(c.i.cl_content);
        f0.o(findViewById, "findViewById(R.id.cl_content)");
        this.f54779k = findViewById;
        e();
    }

    public void show() {
        super.show();
        ImageView imageView = this.f54778j;
        if (imageView != null) {
            imageView.post(new t(this));
        }
    }
}
