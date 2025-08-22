package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f51588a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f51589b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f51590c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f51591d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f51592e;

    private z(@NonNull NestedScrollView nestedScrollView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPTextField tPTextField, @NonNull LinearLayout linearLayout) {
        this.f51588a = nestedScrollView;
        this.f51589b = tPListSectionView;
        this.f51590c = recyclerView;
        this.f51591d = tPTextField;
        this.f51592e = linearLayout;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.C0358c.smart_icon_describe_tv;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
        if (tPListSectionView != null) {
            i10 = c.C0358c.smart_icons_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0358c.smart_name_edit_tv;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.C0358c.smart_name_ll;
                    LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                    if (linearLayout != null) {
                        return new z((NestedScrollView) view, tPListSectionView, recyclerView, tPTextField, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_name, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f51588a;
    }
}
