package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f80926a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f80927b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f80928c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f80929d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPIndeterminateProgressButton f80930e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f80931f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final zk f80932g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f80933h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Guideline f80934i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f80935j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f80936k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f80937l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80938m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f80939n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final View f80940o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ConstraintLayout f80941p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ShapeableImageView f80942q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f80943r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f80944s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTextView f80945t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPMaterialToolBar f80946u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPSingleLineItemView f80947v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final RecyclerView f80948w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPConstraintCardView f80949x;

    private c5(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull Barrier barrier, @NonNull TPBlankView tPBlankView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull zk zkVar, @NonNull ImageView imageView, @NonNull Guideline guideline, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f80926a = coordinatorLayout;
        this.f80927b = appBarLayout;
        this.f80928c = barrier;
        this.f80929d = tPBlankView;
        this.f80930e = tPIndeterminateProgressButton;
        this.f80931f = tPCollapsingToolbarLayout;
        this.f80932g = zkVar;
        this.f80933h = imageView;
        this.f80934i = guideline;
        this.f80935j = tPConstraintCardView;
        this.f80936k = textView;
        this.f80937l = tPConstraintCardView2;
        this.f80938m = textView2;
        this.f80939n = textView3;
        this.f80940o = view;
        this.f80941p = constraintLayout;
        this.f80942q = shapeableImageView;
        this.f80943r = imageView2;
        this.f80944s = imageView3;
        this.f80945t = tPTextView;
        this.f80946u = tPMaterialToolBar;
        this.f80947v = tPSingleLineItemView;
        this.f80948w = recyclerView;
        this.f80949x = tPConstraintCardView3;
    }

    @NonNull
    public static c5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.app_bar);
        if (appBarLayout != null) {
            i10 = R.id.barrier;
            Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
            if (barrier != null) {
                i10 = R.id.blank_view;
                TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.blank_view);
                if (tPBlankView != null) {
                    i10 = R.id.block_btn;
                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.block_btn);
                    if (tPIndeterminateProgressButton != null) {
                        i10 = R.id.collapse_tl;
                        TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapse_tl);
                        if (tPCollapsingToolbarLayout != null) {
                            i10 = R.id.date_layout;
                            View a10 = d.a(view2, R.id.date_layout);
                            if (a10 != null) {
                                zk a11 = zk.a(a10);
                                i10 = R.id.edit_btn;
                                ImageView imageView = (ImageView) d.a(view2, R.id.edit_btn);
                                if (imageView != null) {
                                    i10 = R.id.guide_line_top;
                                    Guideline guideline = (Guideline) d.a(view2, R.id.guide_line_top);
                                    if (guideline != null) {
                                        i10 = R.id.insight_top_view;
                                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.insight_top_view);
                                        if (tPConstraintCardView != null) {
                                            i10 = R.id.name_tv;
                                            TextView textView = (TextView) d.a(view2, R.id.name_tv);
                                            if (textView != null) {
                                                i10 = R.id.online_cv;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.online_cv);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.online_time_tv;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.online_time_tv);
                                                    if (textView2 != null) {
                                                        i10 = R.id.online_tv;
                                                        TextView textView3 = (TextView) d.a(view2, R.id.online_tv);
                                                        if (textView3 != null) {
                                                            i10 = R.id.profile_bg_iv;
                                                            View a12 = d.a(view2, R.id.profile_bg_iv);
                                                            if (a12 != null) {
                                                                i10 = R.id.profile_cl;
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.profile_cl);
                                                                if (constraintLayout != null) {
                                                                    i10 = R.id.profile_iv;
                                                                    ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view2, R.id.profile_iv);
                                                                    if (shapeableImageView != null) {
                                                                        i10 = R.id.same_name_iv;
                                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.same_name_iv);
                                                                        if (imageView2 != null) {
                                                                            i10 = R.id.status_iv;
                                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.status_iv);
                                                                            if (imageView3 != null) {
                                                                                i10 = R.id.status_tv;
                                                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.status_tv);
                                                                                if (tPTextView != null) {
                                                                                    i10 = R.id.toolbar;
                                                                                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                                    if (tPMaterialToolBar != null) {
                                                                                        i10 = R.id.top_visited_item;
                                                                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.top_visited_item);
                                                                                        if (tPSingleLineItemView != null) {
                                                                                            i10 = R.id.top_visited_rv;
                                                                                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.top_visited_rv);
                                                                                            if (recyclerView != null) {
                                                                                                i10 = R.id.website_cv;
                                                                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.website_cv);
                                                                                                if (tPConstraintCardView3 != null) {
                                                                                                    return new c5((CoordinatorLayout) view2, appBarLayout, barrier, tPBlankView, tPIndeterminateProgressButton, tPCollapsingToolbarLayout, a11, imageView, guideline, tPConstraintCardView, textView, tPConstraintCardView2, textView2, textView3, a12, constraintLayout, shapeableImageView, imageView2, imageView3, tPTextView, tPMaterialToolBar, tPSingleLineItemView, recyclerView, tPConstraintCardView3);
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
    public static c5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_parental_control_tm_insights, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f80926a;
    }
}
