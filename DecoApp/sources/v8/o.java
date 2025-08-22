package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52408a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f52409b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52410c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52411d;

    private o(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f52408a = linearLayout;
        this.f52409b = tPBlankView;
        this.f52410c = recyclerView;
        this.f52411d = textView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.e.device_empty_iv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.e.device_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.smart_device_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new o((LinearLayout) view, tPBlankView, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52408a;
    }
}
