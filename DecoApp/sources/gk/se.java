package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;

public final class se implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPListSectionView f85289a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f85290b;

    private se(@NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2) {
        this.f85289a = tPListSectionView;
        this.f85290b = tPListSectionView2;
    }

    @NonNull
    public static se a(@NonNull View view) {
        if (view != null) {
            TPListSectionView tPListSectionView = (TPListSectionView) view;
            return new se(tPListSectionView, tPListSectionView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static se c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static se d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_camera_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPListSectionView getRoot() {
        return this.f85289a;
    }
}
