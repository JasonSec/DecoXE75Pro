package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f82764a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CoordinatorLayout f82765b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82766c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f82767d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f82768e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f82769f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f82770g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82771h;

    private j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f82764a = coordinatorLayout;
        this.f82765b = coordinatorLayout2;
        this.f82766c = tPTwoLineItemView;
        this.f82767d = tPTextField;
        this.f82768e = tPTwoLineItemView2;
        this.f82769f = button;
        this.f82770g = tPConstraintCardView;
        this.f82771h = tPConstraintCardView2;
    }

    @NonNull
    public static j a(@NonNull View view) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
        int i10 = R.id.address_detail_device_name;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.address_detail_device_name);
        if (tPTwoLineItemView != null) {
            i10 = R.id.address_detail_ip_address;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.address_detail_ip_address);
            if (tPTextField != null) {
                i10 = R.id.address_detail_mac_address;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.address_detail_mac_address);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.delete_btn;
                    Button button = (Button) d.a(view, R.id.delete_btn);
                    if (button != null) {
                        i10 = R.id.input_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.mac_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.mac_card);
                            if (tPConstraintCardView2 != null) {
                                return new j(coordinatorLayout, coordinatorLayout, tPTwoLineItemView, tPTextField, tPTwoLineItemView2, button, tPConstraintCardView, tPConstraintCardView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_address_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f82764a;
    }
}
