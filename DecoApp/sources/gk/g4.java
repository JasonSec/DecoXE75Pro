package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82016a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f82017b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f82018c;

    private g4(@NonNull ConstraintLayout constraintLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull RecyclerView recyclerView) {
        this.f82016a = constraintLayout;
        this.f82017b = tPLoadingIndicator;
        this.f82018c = recyclerView;
    }

    @NonNull
    public static g4 a(@NonNull View view) {
        int i10 = R.id.message_indicator;
        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.message_indicator);
        if (tPLoadingIndicator != null) {
            i10 = R.id.operation_message_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.operation_message_rv);
            if (recyclerView != null) {
                return new g4((ConstraintLayout) view, tPLoadingIndicator, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_message_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82016a;
    }
}
