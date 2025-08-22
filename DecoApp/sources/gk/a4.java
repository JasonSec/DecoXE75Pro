package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80423a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f80424b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80425c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f80426d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f80427e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80428f;

    private a4(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f80423a = constraintLayout;
        this.f80424b = tPBlankView;
        this.f80425c = tPConstraintCardView;
        this.f80426d = nestedScrollView;
        this.f80427e = recyclerView;
        this.f80428f = textView;
    }

    @NonNull
    public static a4 a(@NonNull View view) {
        int i10 = R.id.login_activity_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.login_activity_bv);
        if (tPBlankView != null) {
            i10 = R.id.login_activity_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.login_activity_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.login_activity_nv;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.login_activity_nv);
                if (nestedScrollView != null) {
                    i10 = R.id.login_activity_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.login_activity_rv);
                    if (recyclerView != null) {
                        i10 = R.id.login_activity_tv;
                        TextView textView = (TextView) d.a(view, R.id.login_activity_tv);
                        if (textView != null) {
                            return new a4((ConstraintLayout) view, tPBlankView, tPConstraintCardView, nestedScrollView, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_login_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80423a;
    }
}
