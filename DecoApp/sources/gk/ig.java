package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ig implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82700a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f82701b;

    private ig(@NonNull ConstraintLayout constraintLayout, @NonNull TPLoadingIndicator tPLoadingIndicator) {
        this.f82700a = constraintLayout;
        this.f82701b = tPLoadingIndicator;
    }

    @NonNull
    public static ig a(@NonNull View view) {
        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.network_indicator);
        if (tPLoadingIndicator != null) {
            return new ig((ConstraintLayout) view, tPLoadingIndicator);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.network_indicator)));
    }

    @NonNull
    public static ig c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ig d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_network_loading, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82700a;
    }
}
