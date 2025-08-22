package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class la implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83448a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83449b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83450c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f83451d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f83452e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83453f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f83454g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83455h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f83456i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f83457j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialCardView f83458k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f83459l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f83460m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPUnderlineButton f83461n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f83462o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final g f83463p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f83464q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Barrier f83465r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f83466s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTextField f83467t;

    private la(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTextField tPTextField2, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Barrier barrier, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTextField tPTextField3) {
        this.f83448a = constraintLayout;
        this.f83449b = tPTwoLineItemView;
        this.f83450c = tPTextField;
        this.f83451d = tPTwoLineItemView2;
        this.f83452e = materialCardView;
        this.f83453f = tPTwoLineItemView3;
        this.f83454g = button;
        this.f83455h = tPTwoLineItemView4;
        this.f83456i = tPTextField2;
        this.f83457j = tPTwoLineItemView5;
        this.f83458k = materialCardView2;
        this.f83459l = tPTwoLineItemView6;
        this.f83460m = tPConstraintCardView;
        this.f83461n = tPUnderlineButton;
        this.f83462o = tPTextView;
        this.f83463p = gVar;
        this.f83464q = tPConstraintCardView2;
        this.f83465r = barrier;
        this.f83466s = tPTwoLineItemView7;
        this.f83467t = tPTextField3;
    }

    @NonNull
    public static la a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.apn_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.apn_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.apn_tf;
            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.apn_tf);
            if (tPTextField != null) {
                i10 = R.id.apn_type_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.apn_type_item);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.authentication_type_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.authentication_type_cv);
                    if (materialCardView != null) {
                        i10 = R.id.authentication_type_item;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.authentication_type_item);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.next_btn;
                            Button button = (Button) d.a(view2, R.id.next_btn);
                            if (button != null) {
                                i10 = R.id.password_item;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.password_item);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.password_tf;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.password_tf);
                                    if (tPTextField2 != null) {
                                        i10 = R.id.pdp_type_item;
                                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.pdp_type_item);
                                        if (tPTwoLineItemView5 != null) {
                                            i10 = R.id.profile_type_cv;
                                            MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, R.id.profile_type_cv);
                                            if (materialCardView2 != null) {
                                                i10 = R.id.profile_type_item;
                                                TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.profile_type_item);
                                                if (tPTwoLineItemView6 != null) {
                                                    i10 = R.id.setting_cv;
                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.setting_cv);
                                                    if (tPConstraintCardView != null) {
                                                        i10 = R.id.text_btn;
                                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.text_btn);
                                                        if (tPUnderlineButton != null) {
                                                            i10 = R.id.title_tv;
                                                            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.title_tv);
                                                            if (tPTextView != null) {
                                                                i10 = R.id.toolbar;
                                                                View a10 = d.a(view2, R.id.toolbar);
                                                                if (a10 != null) {
                                                                    g a11 = g.a(a10);
                                                                    i10 = R.id.type_cv;
                                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.type_cv);
                                                                    if (tPConstraintCardView2 != null) {
                                                                        i10 = R.id.username_barrier;
                                                                        Barrier barrier = (Barrier) d.a(view2, R.id.username_barrier);
                                                                        if (barrier != null) {
                                                                            i10 = R.id.username_item;
                                                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, R.id.username_item);
                                                                            if (tPTwoLineItemView7 != null) {
                                                                                i10 = R.id.username_tf;
                                                                                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.username_tf);
                                                                                if (tPTextField3 != null) {
                                                                                    return new la((ConstraintLayout) view2, tPTwoLineItemView, tPTextField, tPTwoLineItemView2, materialCardView, tPTwoLineItemView3, button, tPTwoLineItemView4, tPTextField2, tPTwoLineItemView5, materialCardView2, tPTwoLineItemView6, tPConstraintCardView, tPUnderlineButton, tPTextView, a11, tPConstraintCardView2, barrier, tPTwoLineItemView7, tPTextField3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static la c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static la d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wan_setting_cpe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83448a;
    }
}
