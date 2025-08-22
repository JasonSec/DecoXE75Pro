package gk;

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

public final class sd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85279a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85280b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f85281c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f85282d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPLoadingIndicator f85283e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f85284f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPBlankView f85285g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f85286h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f85287i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPRefreshLayout f85288j;

    private sd(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull ek ekVar, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView, @NonNull TPRefreshLayout tPRefreshLayout) {
        this.f85279a = constraintLayout;
        this.f85280b = textView;
        this.f85281c = constraintLayout2;
        this.f85282d = tPUnderlineButton;
        this.f85283e = tPLoadingIndicator;
        this.f85284f = ekVar;
        this.f85285g = tPBlankView;
        this.f85286h = recyclerView;
        this.f85287i = materialCardView;
        this.f85288j = tPRefreshLayout;
    }

    @NonNull
    public static sd a(@NonNull View view) {
        int i10 = R.id.bottom_delete_right_tv;
        TextView textView = (TextView) d.a(view, R.id.bottom_delete_right_tv);
        if (textView != null) {
            i10 = R.id.bottom_operation_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.bottom_operation_cl);
            if (constraintLayout != null) {
                i10 = R.id.bottom_select_all_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.bottom_select_all_tv);
                if (tPUnderlineButton != null) {
                    i10 = R.id.header;
                    TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.header);
                    if (tPLoadingIndicator != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            ek a11 = ek.a(a10);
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
                                            return new sd((ConstraintLayout) view, textView, constraintLayout, tPUnderlineButton, tPLoadingIndicator, a11, tPBlankView, recyclerView, materialCardView, tPRefreshLayout);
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
    public static sd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_sms_v2_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85279a;
    }
}
