package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86804a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86805b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86806c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86807d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppBarLayout f86808e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPView f86809f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final NestedScrollView f86810g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f86811h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f86812i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86813j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ek f86814k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f86815l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f86816m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPMaterialToolBar f86817n;

    private z2(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull AppBarLayout appBarLayout, @NonNull TPView tPView, @NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f86804a = coordinatorLayout;
        this.f86805b = button;
        this.f86806c = tPConstraintCardView;
        this.f86807d = tPTwoLineItemView;
        this.f86808e = appBarLayout;
        this.f86809f = tPView;
        this.f86810g = nestedScrollView;
        this.f86811h = constraintLayout;
        this.f86812i = imageView;
        this.f86813j = textView;
        this.f86814k = ekVar;
        this.f86815l = tPConstraintCardView2;
        this.f86816m = tPTwoLineItemView2;
        this.f86817n = tPMaterialToolBar;
    }

    @NonNull
    public static z2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.button_enable_all;
        Button button = (Button) d.a(view2, R.id.button_enable_all);
        if (button != null) {
            i10 = R.id.dos_protection_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.dos_protection_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.dos_protection_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.dos_protection_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.firewall_appBar;
                    AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.firewall_appBar);
                    if (appBarLayout != null) {
                        i10 = R.id.firewall_bg_iv;
                        TPView tPView = (TPView) d.a(view2, R.id.firewall_bg_iv);
                        if (tPView != null) {
                            i10 = R.id.firewall_operation_items;
                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.firewall_operation_items);
                            if (nestedScrollView != null) {
                                i10 = R.id.firewall_status;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.firewall_status);
                                if (constraintLayout != null) {
                                    i10 = R.id.firewall_status_icon;
                                    ImageView imageView = (ImageView) d.a(view2, R.id.firewall_status_icon);
                                    if (imageView != null) {
                                        i10 = R.id.firewall_status_tip;
                                        TextView textView = (TextView) d.a(view2, R.id.firewall_status_tip);
                                        if (textView != null) {
                                            i10 = R.id.manager_tip_layout;
                                            View a10 = d.a(view2, R.id.manager_tip_layout);
                                            if (a10 != null) {
                                                ek a11 = ek.a(a10);
                                                i10 = R.id.spi_firewall_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.spi_firewall_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.spi_firewall_item;
                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.spi_firewall_item);
                                                    if (tPTwoLineItemView2 != null) {
                                                        i10 = R.id.toolbar;
                                                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                        if (tPMaterialToolBar != null) {
                                                            return new z2((CoordinatorLayout) view2, button, tPConstraintCardView, tPTwoLineItemView, appBarLayout, tPView, nestedScrollView, constraintLayout, imageView, textView, a11, tPConstraintCardView2, tPTwoLineItemView2, tPMaterialToolBar);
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
    public static z2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_firewall_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86804a;
    }
}
