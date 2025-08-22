package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81284a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f81285b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81286c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81287d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81288e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f81289f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f81290g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81291h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81292i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81293j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f81294k;

    private dc(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull g gVar) {
        this.f81284a = constraintLayout;
        this.f81285b = imageButton;
        this.f81286c = textView;
        this.f81287d = imageView;
        this.f81288e = imageView2;
        this.f81289f = imageView3;
        this.f81290g = tPTextView;
        this.f81291h = textView2;
        this.f81292i = textView3;
        this.f81293j = textView4;
        this.f81294k = gVar;
    }

    @NonNull
    public static dc a(@NonNull View view) {
        int i10 = R.id.next_btn;
        ImageButton imageButton = (ImageButton) d.a(view, R.id.next_btn);
        if (imageButton != null) {
            i10 = R.id.sync_guide_content;
            TextView textView = (TextView) d.a(view, R.id.sync_guide_content);
            if (textView != null) {
                i10 = R.id.sync_guide_iv_deco;
                ImageView imageView = (ImageView) d.a(view, R.id.sync_guide_iv_deco);
                if (imageView != null) {
                    i10 = R.id.sync_guide_iv_replace;
                    ImageView imageView2 = (ImageView) d.a(view, R.id.sync_guide_iv_replace);
                    if (imageView2 != null) {
                        i10 = R.id.sync_guide_iv_router;
                        ImageView imageView3 = (ImageView) d.a(view, R.id.sync_guide_iv_router);
                        if (imageView3 != null) {
                            i10 = R.id.sync_guide_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.sync_guide_title);
                            if (tPTextView != null) {
                                i10 = R.id.sync_guide_tv_deco;
                                TextView textView2 = (TextView) d.a(view, R.id.sync_guide_tv_deco);
                                if (textView2 != null) {
                                    i10 = R.id.sync_guide_tv_router;
                                    TextView textView3 = (TextView) d.a(view, R.id.sync_guide_tv_router);
                                    if (textView3 != null) {
                                        i10 = R.id.sync_guide_tv_router_ssid;
                                        TextView textView4 = (TextView) d.a(view, R.id.sync_guide_tv_router_ssid);
                                        if (textView4 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new dc((ConstraintLayout) view, imageButton, textView, imageView, imageView2, imageView3, tPTextView, textView2, textView3, textView4, g.a(a10));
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
    public static dc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_replace_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81284a;
    }
}
