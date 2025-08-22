package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f80648a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f80649b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f80650c;

    private b3(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull g gVar) {
        this.f80648a = linearLayout;
        this.f80649b = fragmentContainerView;
        this.f80650c = gVar;
    }

    @NonNull
    public static b3 a(@NonNull View view) {
        int i10 = R.id.firmware_content;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.firmware_content);
        if (fragmentContainerView != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                return new b3((LinearLayout) view, fragmentContainerView, g.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_firmware, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f80648a;
    }
}
