package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80429a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80430b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f80431c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80432d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f80433e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f80434f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f80435g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f80436h;

    private a5(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull Button button2, @NonNull TPBlankView tPBlankView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull RecyclerView recyclerView) {
        this.f80429a = constraintLayout;
        this.f80430b = button;
        this.f80431c = tPLoadingIndicator;
        this.f80432d = button2;
        this.f80433e = tPBlankView;
        this.f80434f = constraintLayout2;
        this.f80435g = tPRefreshLayout;
        this.f80436h = recyclerView;
    }

    @NonNull
    public static a5 a(@NonNull View view) {
        int i10 = R.id.bind_confirm;
        Button button = (Button) d.a(view, R.id.bind_confirm);
        if (button != null) {
            i10 = R.id.loading_indicator;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.loading_indicator);
            if (tPLoadingIndicator != null) {
                i10 = R.id.no_profile_action_btn;
                Button button2 = (Button) d.a(view, R.id.no_profile_action_btn);
                if (button2 != null) {
                    i10 = R.id.no_profile_blank;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.no_profile_blank);
                    if (tPBlankView != null) {
                        i10 = R.id.no_profile_cl;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.no_profile_cl);
                        if (constraintLayout != null) {
                            i10 = R.id.parental_control_refresh_layout;
                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view, R.id.parental_control_refresh_layout);
                            if (tPRefreshLayout != null) {
                                i10 = R.id.parental_control_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.parental_control_rv);
                                if (recyclerView != null) {
                                    return new a5((ConstraintLayout) view, button, tPLoadingIndicator, button2, tPBlankView, constraintLayout, tPRefreshLayout, recyclerView);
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
    public static a5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_parent_control_profile_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80429a;
    }
}
