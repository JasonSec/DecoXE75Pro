package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.picker.TPTimePickerView;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33763a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f33764b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTimePickerView f33765c;

    private q(@NonNull LinearLayout linearLayout, @NonNull MaterialDivider materialDivider, @NonNull TPTimePickerView tPTimePickerView) {
        this.f33763a = linearLayout;
        this.f33764b = materialDivider;
        this.f33765c = tPTimePickerView;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.C0293c.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.C0293c.time_picker;
            TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view, i10);
            if (tPTimePickerView != null) {
                return new q((LinearLayout) view, materialDivider, tPTimePickerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_item_time_picker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33763a;
    }
}
