package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ir implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82751a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f82752b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f82753c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f82754d;

    private ir(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView) {
        this.f82751a = constraintLayout;
        this.f82752b = tPListSectionView;
        this.f82753c = recyclerView;
        this.f82754d = tPBlankView;
    }

    @NonNull
    public static ir a(@NonNull View view) {
        int i10 = R.id.notes;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.notes);
        if (tPListSectionView != null) {
            i10 = R.id.port_device_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.port_device_list);
            if (recyclerView != null) {
                i10 = R.id.port_device_list_empty;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.port_device_list_empty);
                if (tPBlankView != null) {
                    return new ir((ConstraintLayout) view, tPListSectionView, recyclerView, tPBlankView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ir c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ir d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82751a;
    }
}
