package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48036a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48037b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f48038c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f48039d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48040e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48041f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f48042g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f48043h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48044i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPLoadingIndicator f48045j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48046k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f48047l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f48048m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f48049n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f48050o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final FragmentContainerView f48051p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f48052q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final PAGView f48053r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f48054s;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull MaterialButton materialButton, @NonNull Group group, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Group group2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView2, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull FragmentContainerView fragmentContainerView, @NonNull TextView textView5, @NonNull PAGView pAGView, @NonNull TextView textView6) {
        this.f48036a = constraintLayout;
        this.f48037b = tPIndeterminateProgressButton;
        this.f48038c = materialButton;
        this.f48039d = group;
        this.f48040e = imageView;
        this.f48041f = textView;
        this.f48042g = group2;
        this.f48043h = tPLoadingIndicator;
        this.f48044i = textView2;
        this.f48045j = tPLoadingIndicator2;
        this.f48046k = textView3;
        this.f48047l = textView4;
        this.f48048m = constraintLayout2;
        this.f48049n = constraintLayout3;
        this.f48050o = tPConstraintCardView;
        this.f48051p = fragmentContainerView;
        this.f48052q = textView5;
        this.f48053r = pAGView;
        this.f48054s = textView6;
    }

    @NonNull
    public static h a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0331c.error_locate_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0331c.get_fail_btn;
            MaterialButton materialButton = (MaterialButton) d.a(view2, i10);
            if (materialButton != null) {
                i10 = c.C0331c.get_fail_group;
                Group group = (Group) d.a(view2, i10);
                if (group != null) {
                    i10 = c.C0331c.get_fail_iv;
                    ImageView imageView = (ImageView) d.a(view2, i10);
                    if (imageView != null) {
                        i10 = c.C0331c.get_fail_tv;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.C0331c.initial_group;
                            Group group2 = (Group) d.a(view2, i10);
                            if (group2 != null) {
                                i10 = c.C0331c.initial_indicator;
                                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                if (tPLoadingIndicator != null) {
                                    i10 = c.C0331c.initial_indicator_tv;
                                    TextView textView2 = (TextView) d.a(view2, i10);
                                    if (textView2 != null) {
                                        i10 = c.C0331c.locate_indicator;
                                        TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) d.a(view2, i10);
                                        if (tPLoadingIndicator2 != null) {
                                            i10 = c.C0331c.locate_tv;
                                            TextView textView3 = (TextView) d.a(view2, i10);
                                            if (textView3 != null) {
                                                i10 = c.C0331c.location_card_title_tv;
                                                TextView textView4 = (TextView) d.a(view2, i10);
                                                if (textView4 != null) {
                                                    i10 = c.C0331c.location_info_cl;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                    if (constraintLayout != null) {
                                                        i10 = c.C0331c.location_initial_cl;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                        if (constraintLayout2 != null) {
                                                            i10 = c.C0331c.location_map_card;
                                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                                            if (tPConstraintCardView != null) {
                                                                i10 = c.C0331c.location_map_frame_ly;
                                                                FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, i10);
                                                                if (fragmentContainerView != null) {
                                                                    i10 = c.C0331c.normal_location_tv;
                                                                    TextView textView5 = (TextView) d.a(view2, i10);
                                                                    if (textView5 != null) {
                                                                        i10 = c.C0331c.page_view;
                                                                        PAGView pAGView = (PAGView) d.a(view2, i10);
                                                                        if (pAGView != null) {
                                                                            i10 = c.C0331c.time_tv;
                                                                            TextView textView6 = (TextView) d.a(view2, i10);
                                                                            if (textView6 != null) {
                                                                                return new h((ConstraintLayout) view2, tPIndeterminateProgressButton, materialButton, group, imageView, textView, group2, tPLoadingIndicator, textView2, tPLoadingIndicator2, textView3, textView4, constraintLayout, constraintLayout2, tPConstraintCardView, fragmentContainerView, textView5, pAGView, textView6);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_kid_shield_location_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48036a;
    }
}
