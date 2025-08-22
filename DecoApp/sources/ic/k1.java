package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class k1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66499a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f66500b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f66501c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f66502d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f66503e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f66504f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f66505g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialDivider f66506h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialDivider f66507i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f66508j;

    private k1(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull MaterialDivider materialDivider3) {
        this.f66499a = constraintLayout;
        this.f66500b = tPSingleLineItemView;
        this.f66501c = tPSingleLineItemView2;
        this.f66502d = tPTwoLineItemView;
        this.f66503e = tPTwoLineItemView2;
        this.f66504f = tPTwoLineItemView3;
        this.f66505g = tPSingleLineItemView3;
        this.f66506h = materialDivider;
        this.f66507i = materialDivider2;
        this.f66508j = materialDivider3;
    }

    @NonNull
    public static k1 a(@NonNull View view) {
        int i10 = c.i.click_item_open_porter_check;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.i.click_item_ping_test;
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView2 != null) {
                i10 = c.i.device_brand;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.i.device_ip;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView2 != null) {
                        i10 = c.i.device_mac;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView3 != null) {
                            i10 = c.i.device_name;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView3 != null) {
                                i10 = c.i.section_divider_1;
                                MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                                if (materialDivider != null) {
                                    i10 = c.i.section_divider_2;
                                    MaterialDivider materialDivider2 = (MaterialDivider) d.a(view, i10);
                                    if (materialDivider2 != null) {
                                        i10 = c.i.top_divider;
                                        MaterialDivider materialDivider3 = (MaterialDivider) d.a(view, i10);
                                        if (materialDivider3 != null) {
                                            return new k1((ConstraintLayout) view, tPSingleLineItemView, tPSingleLineItemView2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPSingleLineItemView3, materialDivider, materialDivider2, materialDivider3);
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
    public static k1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_camera_device_modal_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66499a;
    }
}
