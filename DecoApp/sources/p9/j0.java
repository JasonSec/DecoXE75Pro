package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51466a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f51467b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f51468c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f51469d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f51470e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f51471f;

    private j0(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPSingleLineItemView tPSingleLineItemView5) {
        this.f51466a = linearLayout;
        this.f51467b = tPSingleLineItemView;
        this.f51468c = tPSingleLineItemView2;
        this.f51469d = tPSingleLineItemView3;
        this.f51470e = tPSingleLineItemView4;
        this.f51471f = tPSingleLineItemView5;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = c.C0358c.disable_item_view;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.C0358c.enable_item_view;
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView2 != null) {
                i10 = c.C0358c.high_priority_item;
                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                if (tPSingleLineItemView3 != null) {
                    i10 = c.C0358c.low_priority_item;
                    TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView4 != null) {
                        i10 = c.C0358c.middle_priority_item;
                        TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView5 != null) {
                            return new j0((LinearLayout) view, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, tPSingleLineItemView4, tPSingleLineItemView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_viewstub_smart_action_network_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51466a;
    }
}
