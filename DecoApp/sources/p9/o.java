package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51498a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f51499b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51500c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f51501d;

    private o(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f51498a = linearLayout;
        this.f51499b = view;
        this.f51500c = textView;
        this.f51501d = tPTwoLineItemView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.C0358c.item_mask;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.C0358c.smart_common_tips;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0358c.task_data_item_view;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    return new o((LinearLayout) view, a10, textView, tPTwoLineItemView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_task_data, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51498a;
    }
}
