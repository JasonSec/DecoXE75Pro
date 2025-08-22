package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ci implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f81064a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81065b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81066c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f81067d;

    private ci(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f81064a = tPConstraintCardView;
        this.f81065b = tPSingleLineItemView;
        this.f81066c = recyclerView;
        this.f81067d = tPSingleLineItemView2;
    }

    @NonNull
    public static ci a(@NonNull View view) {
        int i10 = R.id.device_title_tv;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.device_title_tv);
        if (tPSingleLineItemView != null) {
            i10 = R.id.same_deco_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.same_deco_rv);
            if (recyclerView != null) {
                i10 = R.id.usb_device_setting;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.usb_device_setting);
                if (tPSingleLineItemView2 != null) {
                    return new ci((TPConstraintCardView) view, tPSingleLineItemView, recyclerView, tPSingleLineItemView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ci c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ci d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_usb_device_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f81064a;
    }
}
