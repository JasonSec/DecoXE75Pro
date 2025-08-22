package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class e2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f52842a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52843b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f52844c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52845d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f52846e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52847f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f52848g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52849h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52850i;

    private e2(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull RecyclerView recyclerView2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f52842a = nestedScrollView;
        this.f52843b = tPConstraintCardView;
        this.f52844c = tPTextField;
        this.f52845d = tPConstraintCardView2;
        this.f52846e = recyclerView;
        this.f52847f = tPConstraintCardView3;
        this.f52848g = recyclerView2;
        this.f52849h = textView;
        this.f52850i = textView2;
    }

    @NonNull
    public static e2 a(@NonNull View view) {
        int i10 = c.d.device_name_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.d.device_name_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, i10);
            if (tPTextField != null) {
                i10 = c.d.location_custom_list_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.d.location_custom_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.d.location_list_cv;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView3 != null) {
                            i10 = c.d.location_list_rv;
                            RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                            if (recyclerView2 != null) {
                                i10 = c.d.location_tv;
                                TextView textView = (TextView) d.a(view, i10);
                                if (textView != null) {
                                    i10 = c.d.title_tv;
                                    TextView textView2 = (TextView) d.a(view, i10);
                                    if (textView2 != null) {
                                        return new e2((NestedScrollView) view, tPConstraintCardView, tPTextField, tPConstraintCardView2, recyclerView, tPConstraintCardView3, recyclerView2, textView, textView2);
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
    public static e2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_iot_device_tss_modify, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f52842a;
    }
}
