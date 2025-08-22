package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33391a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f33392b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33393c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33394d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33395e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33396f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33397g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f33398h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f33399i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33400j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f33401k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f33402l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextView f33403m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f33404n;

    private j0(@NonNull NestedScrollView nestedScrollView, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2) {
        this.f33391a = nestedScrollView;
        this.f33392b = group;
        this.f33393c = tPConstraintCardView;
        this.f33394d = tPConstraintCardView2;
        this.f33395e = tPTwoLineItemView;
        this.f33396f = tPTwoLineItemView2;
        this.f33397g = tPTwoLineItemView3;
        this.f33398h = tPTwoLineItemView4;
        this.f33399i = tPTwoLineItemView5;
        this.f33400j = tPTwoLineItemView6;
        this.f33401k = tPTwoLineItemView7;
        this.f33402l = textView;
        this.f33403m = tPTextView;
        this.f33404n = textView2;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.adv_group;
        Group group = (Group) d.a(view2, i10);
        if (group != null) {
            i10 = c.e.cv_feature1;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView != null) {
                i10 = c.e.cv_feature2;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.e.item_56g_network;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.e.item_lan_port;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView2 != null) {
                            i10 = c.e.item_led;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView3 != null) {
                                i10 = c.e.item_usb;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = c.e.item_voip;
                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView5 != null) {
                                        i10 = c.e.item_wan_port;
                                        TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView6 != null) {
                                            i10 = c.e.item_wifi_performance;
                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView7 != null) {
                                                i10 = c.e.tv_adv;
                                                TextView textView = (TextView) d.a(view2, i10);
                                                if (textView != null) {
                                                    i10 = c.e.tv_maintain_performance_tip2;
                                                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                    if (tPTextView != null) {
                                                        i10 = c.e.tv_tips;
                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                        if (textView2 != null) {
                                                            return new j0((NestedScrollView) view2, group, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7, textView, tPTextView, textView2);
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
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_feature, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33391a;
    }
}
