package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class m0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53049a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f53050b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53051c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f53052d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53053e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AppBarLayout f53054f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53055g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialToolbar f53056h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f53057i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f53058j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f53059k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextViewDrawable f53060l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Button f53061m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f53062n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f53063o;

    private m0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView2, @NonNull MaterialToolbar materialToolbar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull Button button2, @NonNull TextView textView3, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f53049a = constraintLayout;
        this.f53050b = constraintLayout2;
        this.f53051c = textView;
        this.f53052d = tPTwoLineItemView;
        this.f53053e = tPTextViewDrawable;
        this.f53054f = appBarLayout;
        this.f53055g = textView2;
        this.f53056h = materialToolbar;
        this.f53057i = tPUnderlineButton;
        this.f53058j = button;
        this.f53059k = tPConstraintCardView;
        this.f53060l = tPTextViewDrawable2;
        this.f53061m = button2;
        this.f53062n = textView3;
        this.f53063o = tPTwoLineItemView2;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.description_card;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
        if (constraintLayout != null) {
            i10 = c.d.description_text_view;
            TextView textView = (TextView) d.a(view2, i10);
            if (textView != null) {
                i10 = c.d.device_type_tlt;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.d.first_tip_tv;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, i10);
                    if (tPTextViewDrawable != null) {
                        i10 = c.d.inner_appbar;
                        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
                        if (appBarLayout != null) {
                            i10 = c.d.inner_title_text_view;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.d.inner_toolbar;
                                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
                                if (materialToolbar != null) {
                                    i10 = c.d.link_text_button;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                    if (tPUnderlineButton != null) {
                                        i10 = c.d.primary_button;
                                        Button button = (Button) d.a(view2, i10);
                                        if (button != null) {
                                            i10 = c.d.product_info_ccv;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                            if (tPConstraintCardView != null) {
                                                i10 = c.d.second_tip_tv;
                                                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, i10);
                                                if (tPTextViewDrawable2 != null) {
                                                    i10 = c.d.secondary_button;
                                                    Button button2 = (Button) d.a(view2, i10);
                                                    if (button2 != null) {
                                                        i10 = c.d.tip_text_view;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.d.vendor_tlt;
                                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                                            if (tPTwoLineItemView2 != null) {
                                                                return new m0((ConstraintLayout) view2, constraintLayout, textView, tPTwoLineItemView, tPTextViewDrawable, appBarLayout, textView2, materialToolbar, tPUnderlineButton, button, tPConstraintCardView, tPTextViewDrawable2, button2, textView3, tPTwoLineItemView2);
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
    public static m0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_matter_device_add_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53049a;
    }
}
