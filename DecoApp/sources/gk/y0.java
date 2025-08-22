package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86549a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86550b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86551c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86552d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86553e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f86554f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f86555g;

    private y0(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull g gVar) {
        this.f86549a = constraintLayout;
        this.f86550b = tPBlankView;
        this.f86551c = textView;
        this.f86552d = tPConstraintCardView;
        this.f86553e = recyclerView;
        this.f86554f = tPListSectionView;
        this.f86555g = gVar;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = R.id.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_view);
        if (tPBlankView != null) {
            i10 = R.id.client_acceleration_content;
            TextView textView = (TextView) d.a(view, R.id.client_acceleration_content);
            if (textView != null) {
                i10 = R.id.client_list_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_list_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.client_selected_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_selected_rv);
                    if (recyclerView != null) {
                        i10 = R.id.client_subtitle;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.client_subtitle);
                        if (tPListSectionView != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new y0((ConstraintLayout) view, tPBlankView, textView, tPConstraintCardView, recyclerView, tPListSectionView, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_acceleration, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86549a;
    }
}
