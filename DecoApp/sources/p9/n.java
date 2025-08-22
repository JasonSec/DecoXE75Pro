package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPListSectionView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f51496b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f51497c;

    private n(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f51495a = linearLayout;
        this.f51496b = recyclerView;
        this.f51497c = tPListSectionView;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.C0358c.detail_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.C0358c.subtitle_view;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
            if (tPListSectionView != null) {
                return new n((LinearLayout) view, recyclerView, tPListSectionView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_subtitle_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51495a;
    }
}
