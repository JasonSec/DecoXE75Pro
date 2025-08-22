package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPListSectionView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPListSectionView f22372a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f22373b;

    private d(@NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2) {
        this.f22372a = tPListSectionView;
        this.f22373b = tPListSectionView2;
    }

    @NonNull
    public static d a(@NonNull View view) {
        if (view != null) {
            TPListSectionView tPListSectionView = (TPListSectionView) view;
            return new d(tPListSectionView, tPListSectionView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_item_section_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPListSectionView getRoot() {
        return this.f22372a;
    }
}
