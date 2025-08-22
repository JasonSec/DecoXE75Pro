package gk;

import a7.g;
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
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82247a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f82248b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f82249c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final yi f82250d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f82251e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPRefreshLayout f82252f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f82253g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f82254h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82255i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f82256j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f82257k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82258l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPLoadingIndicator f82259m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f82260n;

    private h1(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPBlankView tPBlankView, @NonNull yi yiVar, @NonNull ConstraintLayout constraintLayout2, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull g gVar) {
        this.f82247a = constraintLayout;
        this.f82248b = tPListSectionView;
        this.f82249c = tPBlankView;
        this.f82250d = yiVar;
        this.f82251e = constraintLayout2;
        this.f82252f = tPRefreshLayout;
        this.f82253g = recyclerView;
        this.f82254h = imageView;
        this.f82255i = textView;
        this.f82256j = imageView2;
        this.f82257k = tPConstraintCardView;
        this.f82258l = textView2;
        this.f82259m = tPLoadingIndicator;
        this.f82260n = gVar;
    }

    @NonNull
    public static h1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.client_collection_title;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.client_collection_title);
        if (tPListSectionView != null) {
            i10 = R.id.client_empty_iv;
            TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.client_empty_iv);
            if (tPBlankView != null) {
                i10 = R.id.client_list_failed_cl;
                View a10 = d.a(view2, R.id.client_list_failed_cl);
                if (a10 != null) {
                    yi a11 = yi.a(a10);
                    i10 = R.id.client_not_empty_view;
                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.client_not_empty_view);
                    if (constraintLayout != null) {
                        i10 = R.id.client_refresh_layout;
                        TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.client_refresh_layout);
                        if (tPRefreshLayout != null) {
                            i10 = R.id.clients_recycle_view;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.clients_recycle_view);
                            if (recyclerView != null) {
                                i10 = R.id.fing_close_iv;
                                ImageView imageView = (ImageView) d.a(view2, R.id.fing_close_iv);
                                if (imageView != null) {
                                    i10 = R.id.fing_not_authorize_action;
                                    TextView textView = (TextView) d.a(view2, R.id.fing_not_authorize_action);
                                    if (textView != null) {
                                        i10 = R.id.fing_not_authorize_iv;
                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.fing_not_authorize_iv);
                                        if (imageView2 != null) {
                                            i10 = R.id.fing_not_authorize_pannel;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.fing_not_authorize_pannel);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.fing_not_authorize_tv;
                                                TextView textView2 = (TextView) d.a(view2, R.id.fing_not_authorize_tv);
                                                if (textView2 != null) {
                                                    i10 = R.id.loading_indicator;
                                                    TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                                                    if (tPLoadingIndicator != null) {
                                                        i10 = R.id.toolbar;
                                                        View a12 = d.a(view2, R.id.toolbar);
                                                        if (a12 != null) {
                                                            return new h1((ConstraintLayout) view2, tPListSectionView, tPBlankView, a11, constraintLayout, tPRefreshLayout, recyclerView, imageView, textView, imageView2, tPConstraintCardView, textView2, tPLoadingIndicator, g.a(a12));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static h1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82247a;
    }
}
