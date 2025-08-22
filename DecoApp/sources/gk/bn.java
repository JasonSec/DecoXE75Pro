package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80802a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f80803b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f80804c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f80805d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f80806e;

    private bn(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f80802a = constraintLayout;
        this.f80803b = constraintLayout2;
        this.f80804c = recyclerView;
        this.f80805d = tPBlankView;
        this.f80806e = tPBlankView2;
    }

    @NonNull
    public static bn a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.address_select_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.address_select_list);
        if (recyclerView != null) {
            i10 = R.id.address_select_list_blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.address_select_list_blank_view);
            if (tPBlankView != null) {
                i10 = R.id.data_loading;
                TPBlankView tPBlankView2 = (TPBlankView) d.a(view, R.id.data_loading);
                if (tPBlankView2 != null) {
                    return new bn(constraintLayout, constraintLayout, recyclerView, tPBlankView, tPBlankView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_address_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80802a;
    }
}
