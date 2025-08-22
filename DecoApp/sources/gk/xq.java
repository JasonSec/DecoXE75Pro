package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f86487a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86488b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f86489c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86490d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86491e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollView f86492f;

    private xq(@NonNull FrameLayout frameLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView) {
        this.f86487a = frameLayout;
        this.f86488b = tPBlankView;
        this.f86489c = recyclerView;
        this.f86490d = tPConstraintCardView;
        this.f86491e = textView;
        this.f86492f = nestedScrollView;
    }

    @NonNull
    public static xq a(@NonNull View view) {
        int i10 = R.id.call_log_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.call_log_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.number_call_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.number_call_rv);
            if (recyclerView != null) {
                i10 = R.id.number_call_rv_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.number_call_rv_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.number_call_tv;
                    TextView textView = (TextView) d.a(view, R.id.number_call_tv);
                    if (textView != null) {
                        i10 = R.id.scroll_view;
                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.scroll_view);
                        if (nestedScrollView != null) {
                            return new xq((FrameLayout) view, tPBlankView, recyclerView, tPConstraintCardView, textView, nestedScrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_number_for_calls, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f86487a;
    }
}
