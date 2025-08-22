package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81264a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f81265b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81266c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f81267d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81268e;

    private d9(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f81264a = constraintLayout;
        this.f81265b = constraintLayout2;
        this.f81266c = tPTextField;
        this.f81267d = tPConstraintCardView;
        this.f81268e = textView;
    }

    @NonNull
    public static d9 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.ddns_domain_name;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.ddns_domain_name);
        if (tPTextField != null) {
            i10 = R.id.ddns_domain_name_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ddns_domain_name_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.ddns_domain_name_tip;
                TextView textView = (TextView) d.a(view, R.id.ddns_domain_name_tip);
                if (textView != null) {
                    return new d9(constraintLayout, constraintLayout, tPTextField, tPConstraintCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ddns_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81264a;
    }
}
