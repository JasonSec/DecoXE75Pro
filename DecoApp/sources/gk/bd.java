package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80748a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f80749b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80750c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80751d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80752e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80753f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80754g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80755h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f80756i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f80757j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialDivider f80758k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f80759l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextView f80760m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f80761n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPIndeterminateProgressButton f80762o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ViewFlipper f80763p;

    private bd(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TextView textView7, @NonNull TPTextView tPTextView, @NonNull TextView textView8, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ViewFlipper viewFlipper) {
        this.f80748a = constraintLayout;
        this.f80749b = layer;
        this.f80750c = textView;
        this.f80751d = textView2;
        this.f80752e = textView3;
        this.f80753f = textView4;
        this.f80754g = textView5;
        this.f80755h = textView6;
        this.f80756i = imageView;
        this.f80757j = constraintLayout2;
        this.f80758k = materialDivider;
        this.f80759l = textView7;
        this.f80760m = tPTextView;
        this.f80761n = textView8;
        this.f80762o = tPIndeterminateProgressButton;
        this.f80763p = viewFlipper;
    }

    @NonNull
    public static bd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cl_protect;
        Layer layer = (Layer) d.a(view2, R.id.cl_protect);
        if (layer != null) {
            i10 = R.id.infected_enable_tv;
            TextView textView = (TextView) d.a(view2, R.id.infected_enable_tv);
            if (textView != null) {
                i10 = R.id.infected_title_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.infected_title_tv);
                if (textView2 != null) {
                    i10 = R.id.intrusion_enable_tv;
                    TextView textView3 = (TextView) d.a(view2, R.id.intrusion_enable_tv);
                    if (textView3 != null) {
                        i10 = R.id.intrusion_title_tv;
                        TextView textView4 = (TextView) d.a(view2, R.id.intrusion_title_tv);
                        if (textView4 != null) {
                            i10 = R.id.malicious_enable_tv;
                            TextView textView5 = (TextView) d.a(view2, R.id.malicious_enable_tv);
                            if (textView5 != null) {
                                i10 = R.id.malicious_title_tv;
                                TextView textView6 = (TextView) d.a(view2, R.id.malicious_title_tv);
                                if (textView6 != null) {
                                    i10 = R.id.security_at_risk_iv;
                                    ImageView imageView = (ImageView) d.a(view2, R.id.security_at_risk_iv);
                                    if (imageView != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                        i10 = R.id.security_content_divider;
                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.security_content_divider);
                                        if (materialDivider != null) {
                                            i10 = R.id.security_display_tv;
                                            TextView textView7 = (TextView) d.a(view2, R.id.security_display_tv);
                                            if (textView7 != null) {
                                                i10 = R.id.security_protect_days_tv;
                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.security_protect_days_tv);
                                                if (tPTextView != null) {
                                                    i10 = R.id.security_title_tv;
                                                    TextView textView8 = (TextView) d.a(view2, R.id.security_title_tv);
                                                    if (textView8 != null) {
                                                        i10 = R.id.security_turn_on_bt;
                                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.security_turn_on_bt);
                                                        if (tPIndeterminateProgressButton != null) {
                                                            i10 = R.id.view_flipper;
                                                            ViewFlipper viewFlipper = (ViewFlipper) d.a(view2, R.id.view_flipper);
                                                            if (viewFlipper != null) {
                                                                return new bd(constraintLayout, layer, textView, textView2, textView3, textView4, textView5, textView6, imageView, constraintLayout, materialDivider, textView7, tPTextView, textView8, tPIndeterminateProgressButton, viewFlipper);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_security_tm, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80748a;
    }
}
