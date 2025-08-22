package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48609a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48610b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f48611c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48612d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48613e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48614f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PAGView f48615g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f48616h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48617i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48618j;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull PAGView pAGView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f48609a = constraintLayout;
        this.f48610b = imageView;
        this.f48611c = tPConstraintCardView;
        this.f48612d = textView;
        this.f48613e = textView2;
        this.f48614f = textView3;
        this.f48615g = pAGView;
        this.f48616h = imageView2;
        this.f48617i = textView4;
        this.f48618j = textView5;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.C0337c.btn_client_remove;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0337c.client_info_item;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.C0337c.content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0337c.detail;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0337c.label;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0337c.pag;
                            PAGView pAGView = (PAGView) d.a(view, i10);
                            if (pAGView != null) {
                                i10 = c.C0337c.start_icon;
                                ImageView imageView2 = (ImageView) d.a(view, i10);
                                if (imageView2 != null) {
                                    i10 = c.C0337c.tag;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = c.C0337c.title;
                                        TextView textView5 = (TextView) d.a(view, i10);
                                        if (textView5 != null) {
                                            return new x((ConstraintLayout) view, imageView, tPConstraintCardView, textView, textView2, textView3, pAGView, imageView2, textView4, textView5);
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
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_client_accelerate, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48609a;
    }
}
