package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35490a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f35491b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35492c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f35493d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f35494e;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f35490a = constraintLayout;
        this.f35491b = textView;
        this.f35492c = tPConstraintCardView;
        this.f35493d = tPTextField;
        this.f35494e = tPTextField2;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.b.ip_address_notice;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.b.ip_and_mac_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.ip_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.b.mac_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                    if (tPTextField2 != null) {
                        return new z((ConstraintLayout) view, textView, tPConstraintCardView, tPTextField, tPTextField2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_custom_mac_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35490a;
    }
}
