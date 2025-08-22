package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPListSectionView;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPRefreshLayout f51580a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51581b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f51582c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f51583d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f51584e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f51585f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f51586g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f51587h;

    private y(@NonNull TPRefreshLayout tPRefreshLayout, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull TPLoadingIndicator tPLoadingIndicator) {
        this.f51580a = tPRefreshLayout;
        this.f51581b = textView;
        this.f51582c = tPBlankView;
        this.f51583d = materialCardView;
        this.f51584e = recyclerView;
        this.f51585f = tPListSectionView;
        this.f51586g = tPRefreshLayout2;
        this.f51587h = tPLoadingIndicator;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.C0358c.describe_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0358c.device_blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.C0358c.device_list_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                if (materialCardView != null) {
                    i10 = c.C0358c.device_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.C0358c.device_list_title_tv;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                        if (tPListSectionView != null) {
                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) view;
                            i10 = c.C0358c.loading_indicator;
                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
                            if (tPLoadingIndicator != null) {
                                return new y(tPRefreshLayout, textView, tPBlankView, materialCardView, recyclerView, tPListSectionView, tPRefreshLayout, tPLoadingIndicator);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPRefreshLayout getRoot() {
        return this.f51580a;
    }
}
