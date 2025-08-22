package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81341a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ShapeableImageView f81342b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f81343c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f81344d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ShapeableImageView f81345e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81346f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f81347g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f81348h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f81349i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f81350j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81351k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f81352l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81353m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81354n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f81355o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f81356p;

    private dj(@NonNull NestedScrollView nestedScrollView, @NonNull ShapeableImageView shapeableImageView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ShapeableImageView shapeableImageView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView) {
        this.f81341a = nestedScrollView;
        this.f81342b = shapeableImageView;
        this.f81343c = tPSingleLineItemView;
        this.f81344d = tPConstraintCardView;
        this.f81345e = shapeableImageView2;
        this.f81346f = tPTwoLineItemView;
        this.f81347g = tPSingleLineItemView2;
        this.f81348h = tPTwoLineItemView2;
        this.f81349i = tPSingleLineItemView3;
        this.f81350j = tPConstraintCardView2;
        this.f81351k = tPConstraintCardView3;
        this.f81352l = tPTwoLineItemView3;
        this.f81353m = textView;
        this.f81354n = textView2;
        this.f81355o = textView3;
        this.f81356p = tPTextView;
    }

    @NonNull
    public static dj a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.account_avatar_iv;
        ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view2, R.id.account_avatar_iv);
        if (shapeableImageView != null) {
            i10 = R.id.app_settings_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.app_settings_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.banner_container_fl;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.banner_container_fl);
                if (tPConstraintCardView != null) {
                    i10 = R.id.crown_iv;
                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) d.a(view2, R.id.crown_iv);
                    if (shapeableImageView2 != null) {
                        i10 = R.id.discover_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.discover_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.help_item;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.help_item);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.home_shield_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.home_shield_item);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.link_account_item;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.link_account_item);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = R.id.list_cv;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.list_cv);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.network_entry_cv;
                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.network_entry_cv);
                                            if (tPConstraintCardView3 != null) {
                                                i10 = R.id.network_entry_item;
                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.network_entry_item);
                                                if (tPTwoLineItemView3 != null) {
                                                    i10 = R.id.side_menu_account_view_tv;
                                                    TextView textView = (TextView) d.a(view2, R.id.side_menu_account_view_tv);
                                                    if (textView != null) {
                                                        i10 = R.id.side_menu_email_tv;
                                                        TextView textView2 = (TextView) d.a(view2, R.id.side_menu_email_tv);
                                                        if (textView2 != null) {
                                                            i10 = R.id.side_menu_user_tag_tv;
                                                            TextView textView3 = (TextView) d.a(view2, R.id.side_menu_user_tag_tv);
                                                            if (textView3 != null) {
                                                                i10 = R.id.side_menu_username_tv;
                                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.side_menu_username_tv);
                                                                if (tPTextView != null) {
                                                                    return new dj((NestedScrollView) view2, shapeableImageView, tPSingleLineItemView, tPConstraintCardView, shapeableImageView2, tPTwoLineItemView, tPSingleLineItemView2, tPTwoLineItemView2, tPSingleLineItemView3, tPConstraintCardView2, tPConstraintCardView3, tPTwoLineItemView3, textView, textView2, textView3, tPTextView);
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
    public static dj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_dashboard_sidebar_menu, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81341a;
    }
}
