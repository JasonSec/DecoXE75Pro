package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class il implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82717a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82718b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f82719c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82720d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82721e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82722f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82723g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82724h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82725i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82726j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f82727k;

    private il(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull g gVar) {
        this.f82717a = constraintLayout;
        this.f82718b = button;
        this.f82719c = imageView;
        this.f82720d = textView;
        this.f82721e = textView2;
        this.f82722f = textView3;
        this.f82723g = textView4;
        this.f82724h = textView5;
        this.f82725i = textView6;
        this.f82726j = textView7;
        this.f82727k = gVar;
    }

    @NonNull
    public static il a(@NonNull View view) {
        int i10 = R.id.third_party_add_btn;
        Button button = (Button) d.a(view, R.id.third_party_add_btn);
        if (button != null) {
            i10 = R.id.third_party_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.third_party_iv);
            if (imageView != null) {
                i10 = R.id.third_party_learn_btn;
                TextView textView = (TextView) d.a(view, R.id.third_party_learn_btn);
                if (textView != null) {
                    i10 = R.id.third_party_tip1;
                    TextView textView2 = (TextView) d.a(view, R.id.third_party_tip1);
                    if (textView2 != null) {
                        i10 = R.id.third_party_tip2;
                        TextView textView3 = (TextView) d.a(view, R.id.third_party_tip2);
                        if (textView3 != null) {
                            i10 = R.id.third_party_tip3;
                            TextView textView4 = (TextView) d.a(view, R.id.third_party_tip3);
                            if (textView4 != null) {
                                i10 = R.id.third_party_tip4;
                                TextView textView5 = (TextView) d.a(view, R.id.third_party_tip4);
                                if (textView5 != null) {
                                    i10 = R.id.third_party_tip5;
                                    TextView textView6 = (TextView) d.a(view, R.id.third_party_tip5);
                                    if (textView6 != null) {
                                        i10 = R.id.third_party_title;
                                        TextView textView7 = (TextView) d.a(view, R.id.third_party_title);
                                        if (textView7 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new il((ConstraintLayout) view, button, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, g.a(a10));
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
    public static il c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static il d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_third_party_vpn, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82717a;
    }
}
