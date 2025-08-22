package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class km implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83252a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f83253b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83254c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f83255d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83256e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83257f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPBlankView f83258g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f83259h;

    private km(@NonNull NestedScrollView nestedScrollView, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f83252a = nestedScrollView;
        this.f83253b = barrier;
        this.f83254c = textView;
        this.f83255d = tPUnderlineButton;
        this.f83256e = tPConstraintCardView;
        this.f83257f = textView2;
        this.f83258g = tPBlankView;
        this.f83259h = recyclerView;
    }

    @NonNull
    public static km a(@NonNull View view) {
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.block_when_connected_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.block_when_connected_tip_tv);
            if (textView != null) {
                i10 = R.id.mobile_add_btn;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.mobile_add_btn);
                if (tPUnderlineButton != null) {
                    i10 = R.id.mobile_added_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.mobile_added_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.mobile_added_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.mobile_added_tv);
                        if (textView2 != null) {
                            i10 = R.id.mobile_empty_view;
                            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.mobile_empty_view);
                            if (tPBlankView != null) {
                                i10 = R.id.mobile_list_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mobile_list_rv);
                                if (recyclerView != null) {
                                    return new km((NestedScrollView) view, barrier, textView, tPUnderlineButton, tPConstraintCardView, textView2, tPBlankView, recyclerView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static km c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static km d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_block_when_arrive_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83252a;
    }
}
