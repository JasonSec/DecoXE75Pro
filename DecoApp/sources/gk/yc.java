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
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86663a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86664b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f86665c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86666d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f86667e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f86668f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f86669g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86670h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f86671i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f86672j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f86673k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f86674l;

    private yc(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull MaterialDivider materialDivider, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group2, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TextView textView3) {
        this.f86663a = constraintLayout;
        this.f86664b = textView;
        this.f86665c = tPSingleLineItemView;
        this.f86666d = textView2;
        this.f86667e = materialDivider;
        this.f86668f = group;
        this.f86669g = tPSingleLineItemView2;
        this.f86670h = tPIndeterminateProgressButton;
        this.f86671i = group2;
        this.f86672j = constraintLayout2;
        this.f86673k = recyclerView;
        this.f86674l = textView3;
    }

    @NonNull
    public static yc a(@NonNull View view) {
        int i10 = R.id.mode_title_tv;
        TextView textView = (TextView) d.a(view, R.id.mode_title_tv);
        if (textView != null) {
            i10 = R.id.qos_client_tip_lv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.qos_client_tip_lv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.qos_enable_title;
                TextView textView2 = (TextView) d.a(view, R.id.qos_enable_title);
                if (textView2 != null) {
                    i10 = R.id.qos_mode_divider;
                    MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.qos_mode_divider);
                    if (materialDivider != null) {
                        i10 = R.id.qos_mode_group;
                        Group group = (Group) d.a(view, R.id.qos_mode_group);
                        if (group != null) {
                            i10 = R.id.qos_mode_tip_lv;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.qos_mode_tip_lv);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.qos_start_bt;
                                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.qos_start_bt);
                                if (tPIndeterminateProgressButton != null) {
                                    i10 = R.id.qos_start_group;
                                    Group group2 = (Group) d.a(view, R.id.qos_start_group);
                                    if (group2 != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                        i10 = R.id.standard_mode_rv;
                                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.standard_mode_rv);
                                        if (recyclerView != null) {
                                            i10 = R.id.standard_mode_tips_tv;
                                            TextView textView3 = (TextView) d.a(view, R.id.standard_mode_tips_tv);
                                            if (textView3 != null) {
                                                return new yc(constraintLayout, textView, tPSingleLineItemView, textView2, materialDivider, group, tPSingleLineItemView2, tPIndeterminateProgressButton, group2, constraintLayout, recyclerView, textView3);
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
    public static yc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_qos_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86663a;
    }
}
