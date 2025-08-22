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
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82023a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82024b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82025c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f82026d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f82027e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f82028f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPLoadingIndicator f82029g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f82030h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f82031i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f82032j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPRefreshLayout f82033k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f82034l;

    private g6(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull g gVar) {
        this.f82023a = constraintLayout;
        this.f82024b = textView;
        this.f82025c = textView2;
        this.f82026d = constraintLayout2;
        this.f82027e = tPUnderlineButton;
        this.f82028f = tPLoadingIndicator;
        this.f82029g = tPLoadingIndicator2;
        this.f82030h = tPBlankView;
        this.f82031i = recyclerView;
        this.f82032j = materialCardView;
        this.f82033k = tPRefreshLayout;
        this.f82034l = gVar;
    }

    @NonNull
    public static g6 a(@NonNull View view) {
        int i10 = R.id.bottom_delete_middle_tv;
        TextView textView = (TextView) d.a(view, R.id.bottom_delete_middle_tv);
        if (textView != null) {
            i10 = R.id.bottom_delete_right_tv;
            TextView textView2 = (TextView) d.a(view, R.id.bottom_delete_right_tv);
            if (textView2 != null) {
                i10 = R.id.bottom_operation_cl;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.bottom_operation_cl);
                if (constraintLayout != null) {
                    i10 = R.id.bottom_read_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.bottom_read_tv);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.footer;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.footer);
                        if (tPLoadingIndicator != null) {
                            i10 = R.id.header;
                            TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) d.a(view, R.id.header);
                            if (tPLoadingIndicator2 != null) {
                                i10 = R.id.sms_empty_tv;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.sms_empty_tv);
                                if (tPBlankView != null) {
                                    i10 = R.id.sms_list_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.sms_list_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.swipe_refresh_card;
                                        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.swipe_refresh_card);
                                        if (materialCardView != null) {
                                            i10 = R.id.swipe_refresh_layout;
                                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view, R.id.swipe_refresh_layout);
                                            if (tPRefreshLayout != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view, R.id.toolbar);
                                                if (a10 != null) {
                                                    return new g6((ConstraintLayout) view, textView, textView2, constraintLayout, tPUnderlineButton, tPLoadingIndicator, tPLoadingIndicator2, tPBlankView, recyclerView, materialCardView, tPRefreshLayout, g.a(a10));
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
    public static g6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_sms_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82023a;
    }
}
