package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;
import t1.d;

public final class s0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f47594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f47595d;

    private s0(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull Button button2, @NonNull Button button3) {
        this.f47592a = linearLayout;
        this.f47593b = button;
        this.f47594c = button2;
        this.f47595d = button3;
    }

    @NonNull
    public static s0 a(@NonNull View view) {
        int i10 = c.d.delete_member_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.subscribe_later_btn;
            Button button2 = (Button) d.a(view, i10);
            if (button2 != null) {
                i10 = c.d.subscribe_now_btn;
                Button button3 = (Button) d.a(view, i10);
                if (button3 != null) {
                    return new s0((LinearLayout) view, button, button2, button3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_dialog_family_care_expire, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47592a;
    }
}
