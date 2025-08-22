package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class e4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81539a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewStub f81540b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final PAGView f81541c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81542d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f81543e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f81544f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f81545g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageButton f81546h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81547i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f81548j;

    private e4(@NonNull ConstraintLayout constraintLayout, @NonNull ViewStub viewStub, @NonNull PAGView pAGView, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull ImageButton imageButton, @NonNull TextView textView2, @NonNull g gVar) {
        this.f81539a = constraintLayout;
        this.f81540b = viewStub;
        this.f81541c = pAGView;
        this.f81542d = textView;
        this.f81543e = tPUnderlineButton;
        this.f81544f = tPTextView;
        this.f81545g = tPTextView2;
        this.f81546h = imageButton;
        this.f81547i = textView2;
        this.f81548j = gVar;
    }

    @NonNull
    public static e4 a(@NonNull View view) {
        int i10 = R.id.error_stub;
        ViewStub viewStub = (ViewStub) d.a(view, R.id.error_stub);
        if (viewStub != null) {
            i10 = R.id.guide_pag;
            PAGView pAGView = (PAGView) d.a(view, R.id.guide_pag);
            if (pAGView != null) {
                i10 = R.id.join_wifi_tv;
                TextView textView = (TextView) d.a(view, R.id.join_wifi_tv);
                if (textView != null) {
                    i10 = R.id.led_guide_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.led_guide_tv);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.looking_device_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.looking_device_title);
                        if (tPTextView != null) {
                            i10 = R.id.plug_device_title;
                            TPTextView tPTextView2 = (TPTextView) d.a(view, R.id.plug_device_title);
                            if (tPTextView2 != null) {
                                i10 = R.id.plug_guide_button;
                                ImageButton imageButton = (ImageButton) d.a(view, R.id.plug_guide_button);
                                if (imageButton != null) {
                                    i10 = R.id.scan_wifi_tip;
                                    TextView textView2 = (TextView) d.a(view, R.id.scan_wifi_tip);
                                    if (textView2 != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new e4((ConstraintLayout) view, viewStub, pAGView, textView, tPUnderlineButton, tPTextView, tPTextView2, imageButton, textView2, g.a(a10));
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
    public static e4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_mesh_scan_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81539a;
    }
}
