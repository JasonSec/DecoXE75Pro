package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class y0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47737a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f47738b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f47739c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f47740d;

    private y0(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f47737a = linearLayout;
        this.f47738b = tPBlankView;
        this.f47739c = recyclerView;
        this.f47740d = tPTextView;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = c.d.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.d.family_profile_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.d.title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    return new y0((LinearLayout) view, tPBlankView, recyclerView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_family_select_devices, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47737a;
    }
}
