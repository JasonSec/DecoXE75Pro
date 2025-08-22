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

public final class bo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80807a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80808b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80809c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f80810d;

    private bo(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextField tPTextField) {
        this.f80807a = constraintLayout;
        this.f80808b = tPConstraintCardView;
        this.f80809c = textView;
        this.f80810d = tPTextField;
    }

    @NonNull
    public static bo a(@NonNull View view) {
        int i10 = R.id.custom_dns_server_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.custom_dns_server_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.custom_dns_server_error;
            TextView textView = (TextView) d.a(view, R.id.custom_dns_server_error);
            if (textView != null) {
                i10 = R.id.custom_dns_server_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.custom_dns_server_input);
                if (tPTextField != null) {
                    return new bo((ConstraintLayout) view, tPConstraintCardView, textView, tPTextField);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_custom_dns_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80807a;
    }
}
