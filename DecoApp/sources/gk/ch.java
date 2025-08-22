package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ch implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f81049a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPView f81050b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81051c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81052d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81053e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81054f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81055g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81056h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81057i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81058j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Layer f81059k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Layer f81060l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Layer f81061m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f81062n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f81063o;

    private ch(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPView tPView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Layer layer3, @NonNull ImageView imageView4, @NonNull Group group) {
        this.f81049a = tPConstraintCardView;
        this.f81050b = tPView;
        this.f81051c = imageView;
        this.f81052d = imageView2;
        this.f81053e = imageView3;
        this.f81054f = textView;
        this.f81055g = textView2;
        this.f81056h = textView3;
        this.f81057i = textView4;
        this.f81058j = textView5;
        this.f81059k = layer;
        this.f81060l = layer2;
        this.f81061m = layer3;
        this.f81062n = imageView4;
        this.f81063o = group;
    }

    @NonNull
    public static ch a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.antivirus_item_bg;
        TPView tPView = (TPView) d.a(view2, R.id.antivirus_item_bg);
        if (tPView != null) {
            i10 = R.id.attack_client_iv;
            ImageView imageView = (ImageView) d.a(view2, R.id.attack_client_iv);
            if (imageView != null) {
                i10 = R.id.attack_more_iv;
                ImageView imageView2 = (ImageView) d.a(view2, R.id.attack_more_iv);
                if (imageView2 != null) {
                    i10 = R.id.attack_safe_iv;
                    ImageView imageView3 = (ImageView) d.a(view2, R.id.attack_safe_iv);
                    if (imageView3 != null) {
                        i10 = R.id.attack_time_tv;
                        TextView textView = (TextView) d.a(view2, R.id.attack_time_tv);
                        if (textView != null) {
                            i10 = R.id.attack_title;
                            TextView textView2 = (TextView) d.a(view2, R.id.attack_title);
                            if (textView2 != null) {
                                i10 = R.id.attacked_classification_tv;
                                TextView textView3 = (TextView) d.a(view2, R.id.attacked_classification_tv);
                                if (textView3 != null) {
                                    i10 = R.id.attacked_client_tv;
                                    TextView textView4 = (TextView) d.a(view2, R.id.attacked_client_tv);
                                    if (textView4 != null) {
                                        i10 = R.id.attacked_from_tv;
                                        TextView textView5 = (TextView) d.a(view2, R.id.attacked_from_tv);
                                        if (textView5 != null) {
                                            i10 = R.id.cl_attack_client;
                                            Layer layer = (Layer) d.a(view2, R.id.cl_attack_client);
                                            if (layer != null) {
                                                i10 = R.id.cl_attack_title;
                                                Layer layer2 = (Layer) d.a(view2, R.id.cl_attack_title);
                                                if (layer2 != null) {
                                                    i10 = R.id.cl_attacked_from;
                                                    Layer layer3 = (Layer) d.a(view2, R.id.cl_attacked_from);
                                                    if (layer3 != null) {
                                                        i10 = R.id.collapsed_iv;
                                                        ImageView imageView4 = (ImageView) d.a(view2, R.id.collapsed_iv);
                                                        if (imageView4 != null) {
                                                            i10 = R.id.expand_group;
                                                            Group group = (Group) d.a(view2, R.id.expand_group);
                                                            if (group != null) {
                                                                return new ch((TPConstraintCardView) view2, tPView, imageView, imageView2, imageView3, textView, textView2, textView3, textView4, textView5, layer, layer2, layer3, imageView4, group);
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
    public static ch c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ch d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_security_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f81049a;
    }
}
