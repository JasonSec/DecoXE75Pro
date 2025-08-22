package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f82233a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f82234b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f82235c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f82236d;

    private gu(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull View view2) {
        this.f82233a = view;
        this.f82234b = linearLayout;
        this.f82235c = frameLayout;
        this.f82236d = view2;
    }

    @NonNull
    public static gu a(@NonNull View view) {
        int i10 = R.id.drop_down_container;
        LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.drop_down_container);
        if (linearLayout != null) {
            i10 = R.id.drop_down_header;
            FrameLayout frameLayout = (FrameLayout) d.a(view, R.id.drop_down_header);
            if (frameLayout != null) {
                i10 = R.id.empty_drop_down_space;
                View a10 = d.a(view, R.id.empty_drop_down_space);
                if (a10 != null) {
                    return new gu(view, linearLayout, frameLayout, a10);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gu b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.view_ddv_drop_down, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }

    @NonNull
    public View getRoot() {
        return this.f82233a;
    }
}
