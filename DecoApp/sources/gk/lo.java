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

public final class lo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83560c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83561d;

    private lo(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f83558a = constraintLayout;
        this.f83559b = tPTextField;
        this.f83560c = textView;
        this.f83561d = tPConstraintCardView;
    }

    @NonNull
    public static lo a(@NonNull View view) {
        int i10 = R.id.dns_ping_edt;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.dns_ping_edt);
        if (tPTextField != null) {
            i10 = R.id.help_text;
            TextView textView = (TextView) d.a(view, R.id.help_text);
            if (textView != null) {
                i10 = R.id.input_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
                if (tPConstraintCardView != null) {
                    return new lo((ConstraintLayout) view, tPTextField, textView, tPConstraintCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_dns_ping, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83558a;
    }
}
