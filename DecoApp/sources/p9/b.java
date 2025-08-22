package p9;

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
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51347a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f51348b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f51349c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f51350d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f51351e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51352f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Barrier f51353g;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Barrier barrier) {
        this.f51347a = constraintLayout;
        this.f51348b = tPBlankView;
        this.f51349c = recyclerView;
        this.f51350d = tPConstraintCardView;
        this.f51351e = nestedScrollView;
        this.f51352f = textView;
        this.f51353g = barrier;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.C0358c.automation_blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.C0358c.automation_item_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0358c.automation_item_list_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0358c.automation_list_nsv;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                    if (nestedScrollView != null) {
                        i10 = c.C0358c.automation_show_tip;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.C0358c.avs_device_barrier;
                            Barrier barrier = (Barrier) d.a(view, i10);
                            if (barrier != null) {
                                return new b((ConstraintLayout) view, tPBlankView, recyclerView, tPConstraintCardView, nestedScrollView, textView, barrier);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_activity_smart_automation_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51347a;
    }
}
