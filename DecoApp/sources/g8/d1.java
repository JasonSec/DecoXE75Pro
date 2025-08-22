package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class d1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f47213a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f47214b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47215c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f47216d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f47217e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f47218f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f47219g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f47220h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f47221i;

    private d1(@NonNull MaterialCardView materialCardView, @NonNull LinearLayout linearLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7) {
        this.f47213a = materialCardView;
        this.f47214b = linearLayout;
        this.f47215c = tPTwoLineItemView;
        this.f47216d = tPTwoLineItemView2;
        this.f47217e = tPTwoLineItemView3;
        this.f47218f = tPTwoLineItemView4;
        this.f47219g = tPTwoLineItemView5;
        this.f47220h = tPTwoLineItemView6;
        this.f47221i = tPTwoLineItemView7;
    }

    @NonNull
    public static d1 a(@NonNull View view) {
        int i10 = c.d.custom_time_ll;
        LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
        if (linearLayout != null) {
            i10 = c.d.friday_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.d.monday_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView2 != null) {
                    i10 = c.d.saturday_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView3 != null) {
                        i10 = c.d.sunday_item;
                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView4 != null) {
                            i10 = c.d.thursday_item;
                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, i10);
                            if (tPTwoLineItemView5 != null) {
                                i10 = c.d.tuesday_item;
                                TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view, i10);
                                if (tPTwoLineItemView6 != null) {
                                    i10 = c.d.wednesday_item;
                                    TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view, i10);
                                    if (tPTwoLineItemView7 != null) {
                                        return new d1((MaterialCardView) view, linearLayout, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7);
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
    public static d1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_time_mode_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f47213a;
    }
}
