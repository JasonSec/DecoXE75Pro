package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86837a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86838b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f86839c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86840d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f86841e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f86842f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f86843g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f86844h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86845i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f86846j;

    private z5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Group group, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f86837a = constraintLayout;
        this.f86838b = tPConstraintCardView;
        this.f86839c = tPSingleLineItemView;
        this.f86840d = tPConstraintCardView2;
        this.f86841e = tPSingleLineItemView2;
        this.f86842f = tPListSectionView;
        this.f86843g = tPConstraintCardView3;
        this.f86844h = group;
        this.f86845i = textView;
        this.f86846j = recyclerView;
    }

    @NonNull
    public static z5 a(@NonNull View view) {
        int i10 = R.id.add_website_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.add_website_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.add_website_tv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.add_website_tv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.security_item_interception_ccv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.security_item_interception_ccv);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.security_item_interception_lv;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.security_item_interception_lv);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.security_item_title_tv;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.security_item_title_tv);
                        if (tPListSectionView != null) {
                            i10 = R.id.whitelist_ccv;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.whitelist_ccv);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.whitelist_enable_group;
                                Group group = (Group) d.a(view, R.id.whitelist_enable_group);
                                if (group != null) {
                                    i10 = R.id.whitelist_feature_tip;
                                    TextView textView = (TextView) d.a(view, R.id.whitelist_feature_tip);
                                    if (textView != null) {
                                        i10 = R.id.whitelist_rv;
                                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.whitelist_rv);
                                        if (recyclerView != null) {
                                            return new z5((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPSingleLineItemView2, tPListSectionView, tPConstraintCardView3, group, textView, recyclerView);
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
    public static z5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_security_whitelist, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86837a;
    }
}
