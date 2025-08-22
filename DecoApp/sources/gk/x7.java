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
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86375a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f86376b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86377c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86378d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86379e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f86380f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86381g;

    private x7(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull TPTextField tPTextField, @NonNull TextView textView3) {
        this.f86375a = constraintLayout;
        this.f86376b = materialCardView;
        this.f86377c = textView;
        this.f86378d = textView2;
        this.f86379e = recyclerView;
        this.f86380f = tPTextField;
        this.f86381g = textView3;
    }

    @NonNull
    public static x7 a(@NonNull View view) {
        int i10 = R.id.wireless_detail_setting_card;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.wireless_detail_setting_card);
        if (materialCardView != null) {
            i10 = R.id.wireless_detail_setting_card_description;
            TextView textView = (TextView) d.a(view, R.id.wireless_detail_setting_card_description);
            if (textView != null) {
                i10 = R.id.wireless_detail_setting_card_description_down;
                TextView textView2 = (TextView) d.a(view, R.id.wireless_detail_setting_card_description_down);
                if (textView2 != null) {
                    i10 = R.id.wireless_detail_setting_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.wireless_detail_setting_rv);
                    if (recyclerView != null) {
                        i10 = R.id.wireless_detail_vlan_id_et;
                        TPTextField tPTextField = (TPTextField) d.a(view, R.id.wireless_detail_vlan_id_et);
                        if (tPTextField != null) {
                            i10 = R.id.wireless_vlan_help;
                            TextView textView3 = (TextView) d.a(view, R.id.wireless_vlan_help);
                            if (textView3 != null) {
                                return new x7((ConstraintLayout) view, materialCardView, textView, textView2, recyclerView, tPTextField, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_detail_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86375a;
    }
}
