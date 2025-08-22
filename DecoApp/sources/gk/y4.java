package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86576a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f86577b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f86578c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f86579d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86580e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f86581f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86582g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86583h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86584i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86585j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f86586k;

    private y4(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull Layer layer2, @NonNull TPBlankView tPBlankView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f86576a = constraintLayout;
        this.f86577b = layer;
        this.f86578c = layer2;
        this.f86579d = tPBlankView;
        this.f86580e = tPIndeterminateProgressButton;
        this.f86581f = group;
        this.f86582g = textView;
        this.f86583h = textView2;
        this.f86584i = textView3;
        this.f86585j = textView4;
        this.f86586k = textView5;
    }

    @NonNull
    public static y4 a(@NonNull View view) {
        int i10 = R.id.cl_guide_1;
        Layer layer = (Layer) d.a(view, R.id.cl_guide_1);
        if (layer != null) {
            i10 = R.id.cl_guide_2;
            Layer layer2 = (Layer) d.a(view, R.id.cl_guide_2);
            if (layer2 != null) {
                i10 = R.id.loading_blank;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_blank);
                if (tPBlankView != null) {
                    i10 = R.id.pair_action;
                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.pair_action);
                    if (tPIndeterminateProgressButton != null) {
                        i10 = R.id.pair_action_group;
                        Group group = (Group) d.a(view, R.id.pair_action_group);
                        if (group != null) {
                            i10 = R.id.pair_guide_1;
                            TextView textView = (TextView) d.a(view, R.id.pair_guide_1);
                            if (textView != null) {
                                i10 = R.id.pair_guide_2;
                                TextView textView2 = (TextView) d.a(view, R.id.pair_guide_2);
                                if (textView2 != null) {
                                    i10 = R.id.pair_item_number_1;
                                    TextView textView3 = (TextView) d.a(view, R.id.pair_item_number_1);
                                    if (textView3 != null) {
                                        i10 = R.id.pair_item_number_2;
                                        TextView textView4 = (TextView) d.a(view, R.id.pair_item_number_2);
                                        if (textView4 != null) {
                                            i10 = R.id.pair_tip;
                                            TextView textView5 = (TextView) d.a(view, R.id.pair_tip);
                                            if (textView5 != null) {
                                                return new y4((ConstraintLayout) view, layer, layer2, tPBlankView, tPIndeterminateProgressButton, group, textView, textView2, textView3, textView4, textView5);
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
    public static y4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_pair, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86576a;
    }
}
