package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85077a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f85078b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f85079c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f85080d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f85081e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85082f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85083g;

    private rq(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4) {
        this.f85077a = constraintLayout;
        this.f85078b = tPTwoLineItemView;
        this.f85079c = tPTextView;
        this.f85080d = tPTextView2;
        this.f85081e = tPTwoLineItemView2;
        this.f85082f = tPTwoLineItemView3;
        this.f85083g = tPTwoLineItemView4;
    }

    @NonNull
    public static rq a(@NonNull View view) {
        int i10 = R.id.add_ap_device_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.add_ap_device_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.add_device_subtitle;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.add_device_subtitle);
            if (tPTextView != null) {
                i10 = R.id.add_device_title;
                TPTextView tPTextView2 = (TPTextView) d.a(view, R.id.add_device_title);
                if (tPTextView2 != null) {
                    i10 = R.id.add_easy_mesh_device_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.add_easy_mesh_device_item);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.add_re_device_item;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.add_re_device_item);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.fast_switch_device_item;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.fast_switch_device_item);
                            if (tPTwoLineItemView4 != null) {
                                return new rq((ConstraintLayout) view, tPTwoLineItemView, tPTextView, tPTextView2, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_network_add_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85077a;
    }
}
