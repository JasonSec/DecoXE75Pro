package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPListSectionView;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35285a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f35286b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f35287c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f35288d;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView) {
        this.f35285a = constraintLayout;
        this.f35286b = tPListSectionView;
        this.f35287c = recyclerView;
        this.f35288d = tPBlankView;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.b.notes;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
        if (tPListSectionView != null) {
            i10 = c.b.port_device_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.b.port_device_list_empty;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                if (tPBlankView != null) {
                    return new b0((ConstraintLayout) view, tPListSectionView, recyclerView, tPBlankView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_port_forwarding_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35285a;
    }
}
