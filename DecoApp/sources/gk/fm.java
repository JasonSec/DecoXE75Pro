package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public final class fm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81910a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81911b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81912c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81913d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f81914e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f81915f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81916g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f81917h;

    private fm(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView2, @NonNull TPBlankView tPBlankView) {
        this.f81910a = constraintLayout;
        this.f81911b = tPConstraintCardView;
        this.f81912c = textView;
        this.f81913d = imageView;
        this.f81914e = recyclerView;
        this.f81915f = tPListSectionView;
        this.f81916g = textView2;
        this.f81917h = tPBlankView;
    }

    @NonNull
    public static fm a(@NonNull View view) {
        int i10 = R.id.band_list_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.band_list_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.band_search_bottom_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.band_search_bottom_tip_tv);
            if (textView != null) {
                i10 = R.id.band_search_refresh_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.band_search_refresh_iv);
                if (imageView != null) {
                    i10 = R.id.band_search_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.band_search_rv);
                    if (recyclerView != null) {
                        i10 = R.id.band_search_selected_tips_tv;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.band_search_selected_tips_tv);
                        if (tPListSectionView != null) {
                            i10 = R.id.band_search_tips_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.band_search_tips_tv);
                            if (textView2 != null) {
                                i10 = R.id.loading_blank;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_blank);
                                if (tPBlankView != null) {
                                    return new fm((ConstraintLayout) view, tPConstraintCardView, textView, imageView, recyclerView, tPListSectionView, textView2, tPBlankView);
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
    public static fm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_band_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81910a;
    }
}
