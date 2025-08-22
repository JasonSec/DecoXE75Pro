package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f49436a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f49437b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f49438c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49439d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49440e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49441f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49442g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f49443h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f49444i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f49445j;

    private u(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Button button, @NonNull Group group, @NonNull RecyclerView recyclerView) {
        this.f49436a = nestedScrollView;
        this.f49437b = textView;
        this.f49438c = imageView;
        this.f49439d = textView2;
        this.f49440e = textView3;
        this.f49441f = textView4;
        this.f49442g = textView5;
        this.f49443h = button;
        this.f49444i = group;
        this.f49445j = recyclerView;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.C0341c.device_ip_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0341c.device_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0341c.device_mac_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0341c.device_name_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0341c.device_risk_note;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            i10 = c.C0341c.device_secure_note;
                            TextView textView5 = (TextView) d.a(view, i10);
                            if (textView5 != null) {
                                i10 = c.C0341c.got_it_btn;
                                Button button = (Button) d.a(view, i10);
                                if (button != null) {
                                    i10 = c.C0341c.risk_group;
                                    Group group = (Group) d.a(view, i10);
                                    if (group != null) {
                                        i10 = c.C0341c.risk_rv;
                                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                                        if (recyclerView != null) {
                                            return new u((NestedScrollView) view, textView, imageView, textView2, textView3, textView4, textView5, button, group, recyclerView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_device_security_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f49436a;
    }
}
