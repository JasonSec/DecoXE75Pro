package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49344a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49345b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f49346c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49347d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49348e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Barrier f49349f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49350g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f49351h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f49352i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f49353j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f49354k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f49355l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Layer f49356m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Layer f49357n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Layer f49358o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f49359p;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Barrier barrier, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Layer layer3, @NonNull ImageView imageView3) {
        this.f49344a = constraintLayout;
        this.f49345b = imageView;
        this.f49346c = imageView2;
        this.f49347d = textView;
        this.f49348e = textView2;
        this.f49349f = barrier;
        this.f49350g = textView3;
        this.f49351h = textView4;
        this.f49352i = textView5;
        this.f49353j = textView6;
        this.f49354k = textView7;
        this.f49355l = tPUnderlineButton;
        this.f49356m = layer;
        this.f49357n = layer2;
        this.f49358o = layer3;
        this.f49359p = imageView3;
    }

    @NonNull
    public static i a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.attack_client_iv;
        ImageView imageView = (ImageView) d.a(view2, i10);
        if (imageView != null) {
            i10 = c.C0341c.attack_safe_iv;
            ImageView imageView2 = (ImageView) d.a(view2, i10);
            if (imageView2 != null) {
                i10 = c.C0341c.attack_time_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.C0341c.attack_title;
                    TextView textView2 = (TextView) d.a(view2, i10);
                    if (textView2 != null) {
                        i10 = c.C0341c.attack_title_barrier;
                        Barrier barrier = (Barrier) d.a(view2, i10);
                        if (barrier != null) {
                            i10 = c.C0341c.attacked_client_tv;
                            TextView textView3 = (TextView) d.a(view2, i10);
                            if (textView3 != null) {
                                i10 = c.C0341c.attacked_first_tv;
                                TextView textView4 = (TextView) d.a(view2, i10);
                                if (textView4 != null) {
                                    i10 = c.C0341c.attacked_forth_tv;
                                    TextView textView5 = (TextView) d.a(view2, i10);
                                    if (textView5 != null) {
                                        i10 = c.C0341c.attacked_second_tv;
                                        TextView textView6 = (TextView) d.a(view2, i10);
                                        if (textView6 != null) {
                                            i10 = c.C0341c.attacked_third_tv;
                                            TextView textView7 = (TextView) d.a(view2, i10);
                                            if (textView7 != null) {
                                                i10 = c.C0341c.btn_website_action;
                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                                if (tPUnderlineButton != null) {
                                                    i10 = c.C0341c.cl_attacked;
                                                    Layer layer = (Layer) d.a(view2, i10);
                                                    if (layer != null) {
                                                        i10 = c.C0341c.cl_attacked_text_details;
                                                        Layer layer2 = (Layer) d.a(view2, i10);
                                                        if (layer2 != null) {
                                                            i10 = c.C0341c.cl_expanded;
                                                            Layer layer3 = (Layer) d.a(view2, i10);
                                                            if (layer3 != null) {
                                                                i10 = c.C0341c.collapsed_iv;
                                                                ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                if (imageView3 != null) {
                                                                    return new i((ConstraintLayout) view2, imageView, imageView2, textView, textView2, barrier, textView3, textView4, textView5, textView6, textView7, tPUnderlineButton, layer, layer2, layer3, imageView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_avira_antivirus_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49344a;
    }
}
