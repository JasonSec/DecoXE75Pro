package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83939a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83940b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83941c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83942d;

    private nm(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f83939a = constraintLayout;
        this.f83940b = tPBlankView;
        this.f83941c = recyclerView;
        this.f83942d = tPConstraintCardView;
    }

    @NonNull
    public static nm a(@NonNull View view) {
        int i10 = R.id.setting_item_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.setting_item_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.setting_item_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.setting_item_list);
            if (recyclerView != null) {
                i10 = R.id.setting_item_list_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.setting_item_list_card);
                if (tPConstraintCardView != null) {
                    return new nm((ConstraintLayout) view, tPBlankView, recyclerView, tPConstraintCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_call_forwarding_condition, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83939a;
    }
}
