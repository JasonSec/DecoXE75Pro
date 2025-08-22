package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52379a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f52380b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52381c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52382d;

    private m(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f52379a = linearLayout;
        this.f52380b = tPBlankView;
        this.f52381c = recyclerView;
        this.f52382d = tPConstraintCardView;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.e.schedule_item_empty;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.e.schedule_item_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.schedule_item_list_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    return new m((LinearLayout) view, tPBlankView, recyclerView, tPConstraintCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_schedule_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52379a;
    }
}
