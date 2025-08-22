package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82535a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82536b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f82537c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f82538d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f82539e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f82540f;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull g gVar) {
        this.f82535a = constraintLayout;
        this.f82536b = tPConstraintCardView;
        this.f82537c = button;
        this.f82538d = tPTextField;
        this.f82539e = tPTextField2;
        this.f82540f = gVar;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = R.id.address_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.address_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.delete_btn;
            Button button = (Button) d.a(view, R.id.delete_btn);
            if (button != null) {
                i10 = R.id.ip_address_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.ip_address_tf);
                if (tPTextField != null) {
                    i10 = R.id.mac_address_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.mac_address_tf);
                    if (tPTextField2 != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new i((ConstraintLayout) view, tPConstraintCardView, button, tPTextField, tPTextField2, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_address_custom_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82535a;
    }
}
