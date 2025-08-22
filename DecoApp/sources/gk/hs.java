package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82522a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f82523b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f82524c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82525d;

    private hs(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f82522a = constraintLayout;
        this.f82523b = materialCardView;
        this.f82524c = tPTextField;
        this.f82525d = textView;
    }

    @NonNull
    public static hs a(@NonNull View view) {
        int i10 = R.id.enter_location_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.enter_location_cv);
        if (materialCardView != null) {
            i10 = R.id.location_et;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.location_et);
            if (tPTextField != null) {
                i10 = R.id.save_location_description;
                TextView textView = (TextView) d.a(view, R.id.save_location_description);
                if (textView != null) {
                    return new hs((ConstraintLayout) view, materialCardView, tPTextField, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_save_location, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82522a;
    }
}
