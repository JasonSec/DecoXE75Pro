package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class zf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86902a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PAGView f86903b;

    private zf(@NonNull ConstraintLayout constraintLayout, @NonNull PAGView pAGView) {
        this.f86902a = constraintLayout;
        this.f86903b = pAGView;
    }

    @NonNull
    public static zf a(@NonNull View view) {
        PAGView pAGView = (PAGView) d.a(view, R.id.pagView);
        if (pAGView != null) {
            return new zf((ConstraintLayout) view, pAGView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.pagView)));
    }

    @NonNull
    public static zf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_mesh_onbaording_device_place, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86902a;
    }
}
