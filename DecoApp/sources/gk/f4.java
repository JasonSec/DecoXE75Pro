package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81785a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f81786b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f81787c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPLoadingIndicator f81788d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f81789e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f81790f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f81791g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f81792h;

    private f4(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView2, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull NestedScrollView nestedScrollView) {
        this.f81785a = constraintLayout;
        this.f81786b = recyclerView;
        this.f81787c = tPListSectionView;
        this.f81788d = tPLoadingIndicator;
        this.f81789e = tPBlankView;
        this.f81790f = recyclerView2;
        this.f81791g = tPRefreshLayout;
        this.f81792h = nestedScrollView;
    }

    @NonNull
    public static f4 a(@NonNull View view) {
        int i10 = R.id.all_message_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.all_message_list_rv);
        if (recyclerView != null) {
            i10 = R.id.all_notification_title;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.all_notification_title);
            if (tPListSectionView != null) {
                i10 = R.id.loading_indicator;
                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.loading_indicator);
                if (tPLoadingIndicator != null) {
                    i10 = R.id.message_empty;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.message_empty);
                    if (tPBlankView != null) {
                        i10 = R.id.operation_message_rv;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.operation_message_rv);
                        if (recyclerView2 != null) {
                            i10 = R.id.refresh_layout;
                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view, R.id.refresh_layout);
                            if (tPRefreshLayout != null) {
                                i10 = R.id.scroll_view;
                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.scroll_view);
                                if (nestedScrollView != null) {
                                    return new f4((ConstraintLayout) view, recyclerView, tPListSectionView, tPLoadingIndicator, tPBlankView, recyclerView2, tPRefreshLayout, nestedScrollView);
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
    public static f4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_message_center, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81785a;
    }
}
