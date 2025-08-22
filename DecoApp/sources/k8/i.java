package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48463a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48464b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48465c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48466d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48467e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48468f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f48469g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f48470h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f48471i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48472j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48473k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f48474l;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView) {
        this.f48463a = constraintLayout;
        this.f48464b = button;
        this.f48465c = textView;
        this.f48466d = textView2;
        this.f48467e = textView3;
        this.f48468f = imageView;
        this.f48469g = imageView2;
        this.f48470h = constraintLayout2;
        this.f48471i = constraintLayout3;
        this.f48472j = textView4;
        this.f48473k = textView5;
        this.f48474l = tPTextView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.C0337c.btn_next;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0337c.client_acceleration_content;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0337c.client_acceleration_subtitle;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0337c.content;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0337c.image_client_acceleration;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.C0337c.image_scene_acceleration;
                            ImageView imageView2 = (ImageView) d.a(view, i10);
                            if (imageView2 != null) {
                                i10 = c.C0337c.item_client_acceleration;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                                if (constraintLayout != null) {
                                    i10 = c.C0337c.item_scene_acceleration;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
                                    if (constraintLayout2 != null) {
                                        i10 = c.C0337c.scene_acceleration_content;
                                        TextView textView4 = (TextView) d.a(view, i10);
                                        if (textView4 != null) {
                                            i10 = c.C0337c.scene_acceleration_subtitle;
                                            TextView textView5 = (TextView) d.a(view, i10);
                                            if (textView5 != null) {
                                                i10 = c.C0337c.title;
                                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                                if (tPTextView != null) {
                                                    return new i((ConstraintLayout) view, button, textView, textView2, textView3, imageView, imageView2, constraintLayout, constraintLayout2, textView4, textView5, tPTextView);
                                                }
                                            }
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
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48463a;
    }
}
