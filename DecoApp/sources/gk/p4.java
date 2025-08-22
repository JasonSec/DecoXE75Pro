package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84345a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84346b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f84347c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84348d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f84349e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f84350f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f84351g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84352h;

    private p4(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView) {
        this.f84345a = constraintLayout;
        this.f84346b = tPConstraintCardView;
        this.f84347c = tPUnderlineButton;
        this.f84348d = tPSingleLineItemView;
        this.f84349e = tPConstraintCardView2;
        this.f84350f = recyclerView;
        this.f84351g = tPListSectionView;
        this.f84352h = textView;
    }

    @NonNull
    public static p4 a(@NonNull View view) {
        int i10 = R.id.network_list_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.network_list_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.network_search_edit_tv;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.network_search_edit_tv);
            if (tPUnderlineButton != null) {
                i10 = R.id.network_search_enable;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.network_search_enable);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.network_search_enable_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.network_search_enable_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.network_search_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.network_search_rv);
                        if (recyclerView != null) {
                            i10 = R.id.network_search_selected_tips_tv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.network_search_selected_tips_tv);
                            if (tPListSectionView != null) {
                                i10 = R.id.network_search_tips_tv;
                                TextView textView = (TextView) d.a(view, R.id.network_search_tips_tv);
                                if (textView != null) {
                                    return new p4((ConstraintLayout) view, tPConstraintCardView, tPUnderlineButton, tPSingleLineItemView, tPConstraintCardView2, recyclerView, tPListSectionView, textView);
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
    public static p4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_network_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84345a;
    }
}
