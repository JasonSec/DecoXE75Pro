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
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ks implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83289a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f83290b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83291c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83292d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f83293e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83294f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f83295g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f83296h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f83297i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83298j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f83299k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f83300l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPBlankView f83301m;

    private ks(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView2, @NonNull TPBlankView tPBlankView) {
        this.f83289a = constraintLayout;
        this.f83290b = constraintLayout2;
        this.f83291c = imageView;
        this.f83292d = textView;
        this.f83293e = tPSingleLineItemView;
        this.f83294f = tPConstraintCardView;
        this.f83295g = tPListSectionView;
        this.f83296h = recyclerView;
        this.f83297i = tPListSectionView2;
        this.f83298j = tPIndeterminateProgressButton;
        this.f83299k = constraintLayout3;
        this.f83300l = textView2;
        this.f83301m = tPBlankView;
    }

    @NonNull
    public static ks a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.content_view;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.content_view);
        if (constraintLayout != null) {
            i10 = R.id.hotspot_scan_iv;
            ImageView imageView = (ImageView) d.a(view2, R.id.hotspot_scan_iv);
            if (imageView != null) {
                i10 = R.id.hotspot_scan_tv;
                TextView textView = (TextView) d.a(view2, R.id.hotspot_scan_tv);
                if (textView != null) {
                    i10 = R.id.manually_add_btn;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.manually_add_btn);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.manually_add_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.manually_add_cv);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.manually_add_section;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.manually_add_section);
                            if (tPListSectionView != null) {
                                i10 = R.id.nearby_hotpot_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.nearby_hotpot_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.nearby_hotpot_section;
                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.nearby_hotpot_section);
                                    if (tPListSectionView2 != null) {
                                        i10 = R.id.next_btn;
                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.next_btn);
                                        if (tPIndeterminateProgressButton != null) {
                                            i10 = R.id.scan_view;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.scan_view);
                                            if (constraintLayout2 != null) {
                                                i10 = R.id.select_hotpot_title;
                                                TextView textView2 = (TextView) d.a(view2, R.id.select_hotpot_title);
                                                if (textView2 != null) {
                                                    i10 = R.id.select_hotspot_bv;
                                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.select_hotspot_bv);
                                                    if (tPBlankView != null) {
                                                        return new ks((ConstraintLayout) view2, constraintLayout, imageView, textView, tPSingleLineItemView, tPConstraintCardView, tPListSectionView, recyclerView, tPListSectionView2, tPIndeterminateProgressButton, constraintLayout2, textView2, tPBlankView);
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
    public static ks c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ks d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_select_hotspot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83289a;
    }
}
