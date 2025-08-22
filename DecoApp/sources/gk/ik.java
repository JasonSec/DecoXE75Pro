package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ik implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f82713a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f82714b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f82715c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82716d;

    private ik(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f82713a = linearLayout;
        this.f82714b = tPSingleLineItemView;
        this.f82715c = tPTextField;
        this.f82716d = textView;
    }

    @NonNull
    public static ik a(@NonNull View view) {
        int i10 = R.id.aftr_name_switch_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.aftr_name_switch_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.aftr_name_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.aftr_name_tf);
            if (tPTextField != null) {
                i10 = R.id.aftr_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.aftr_tips_tv);
                if (textView != null) {
                    return new ik((LinearLayout) view, tPSingleLineItemView, tPTextField, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ik c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ik d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_internet_connection_content_dslite, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f82713a;
    }
}
