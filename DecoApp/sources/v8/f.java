package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52178a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f52179b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52180c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52181d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f52182e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52183f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Barrier f52184g;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Barrier barrier) {
        this.f52178a = constraintLayout;
        this.f52179b = tPBlankView;
        this.f52180c = recyclerView;
        this.f52181d = tPConstraintCardView;
        this.f52182e = nestedScrollView;
        this.f52183f = textView;
        this.f52184g = barrier;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.e.automation_blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.e.automation_item_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.automation_item_list_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.e.automation_list_nsv;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                    if (nestedScrollView != null) {
                        i10 = c.e.automation_show_tip;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.e.avs_device_barrier;
                            Barrier barrier = (Barrier) d.a(view, i10);
                            if (barrier != null) {
                                return new f((ConstraintLayout) view, tPBlankView, recyclerView, tPConstraintCardView, nestedScrollView, textView, barrier);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_automation_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52178a;
    }
}
