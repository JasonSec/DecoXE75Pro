package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81977a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81978b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81979c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81980d;

    private fu(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Button button, @NonNull TextView textView2) {
        this.f81977a = nestedScrollView;
        this.f81978b = textView;
        this.f81979c = button;
        this.f81980d = textView2;
    }

    @NonNull
    public static fu a(@NonNull View view) {
        int i10 = R.id.vlan_guide_description;
        TextView textView = (TextView) d.a(view, R.id.vlan_guide_description);
        if (textView != null) {
            i10 = R.id.vlan_guide_done;
            Button button = (Button) d.a(view, R.id.vlan_guide_done);
            if (button != null) {
                i10 = R.id.vlan_guide_title_tv;
                TextView textView2 = (TextView) d.a(view, R.id.vlan_guide_title_tv);
                if (textView2 != null) {
                    return new fu((NestedScrollView) view, textView, button, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wireless_guest_vlan_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81977a;
    }
}
