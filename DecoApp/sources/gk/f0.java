package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81756a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81757b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81758c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f81759d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81760e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f81761f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f81762g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81763h;

    private f0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView2) {
        this.f81756a = constraintLayout;
        this.f81757b = tPConstraintCardView;
        this.f81758c = textView;
        this.f81759d = tPSingleLineItemView;
        this.f81760e = tPConstraintCardView2;
        this.f81761f = recyclerView;
        this.f81762g = tPListSectionView;
        this.f81763h = textView2;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        int i10 = R.id.band_list_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.band_list_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.band_search_edit_tv;
            TextView textView = (TextView) d.a(view, R.id.band_search_edit_tv);
            if (textView != null) {
                i10 = R.id.band_search_enable;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.band_search_enable);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.band_search_enable_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.band_search_enable_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.band_search_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.band_search_rv);
                        if (recyclerView != null) {
                            i10 = R.id.band_search_selected_tips_tv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.band_search_selected_tips_tv);
                            if (tPListSectionView != null) {
                                i10 = R.id.band_search_tips_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.band_search_tips_tv);
                                if (textView2 != null) {
                                    return new f0((ConstraintLayout) view, tPConstraintCardView, textView, tPSingleLineItemView, tPConstraintCardView2, recyclerView, tPListSectionView, textView2);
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
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_band_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81756a;
    }
}
