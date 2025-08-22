package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81859a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81860b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81861c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81862d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81863e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f81864f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f81865g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81866h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f81867i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f81868j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f81869k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f81870l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f81871m;

    private fb(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull TextView textView4, @NonNull Button button2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView5, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f81859a = constraintLayout;
        this.f81860b = textView;
        this.f81861c = imageView;
        this.f81862d = textView2;
        this.f81863e = textView3;
        this.f81864f = recyclerView;
        this.f81865g = button;
        this.f81866h = textView4;
        this.f81867i = button2;
        this.f81868j = tPConstraintCardView;
        this.f81869k = textView5;
        this.f81870l = tPTextView;
        this.f81871m = gVar;
    }

    @NonNull
    public static fb a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.content_tv;
        TextView textView = (TextView) d.a(view2, R.id.content_tv);
        if (textView != null) {
            i10 = R.id.device_iv;
            ImageView imageView = (ImageView) d.a(view2, R.id.device_iv);
            if (imageView != null) {
                i10 = R.id.device_mac_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.device_mac_tv);
                if (textView2 != null) {
                    i10 = R.id.device_model_tv;
                    TextView textView3 = (TextView) d.a(view2, R.id.device_model_tv);
                    if (textView3 != null) {
                        i10 = R.id.devices_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.devices_rv);
                        if (recyclerView != null) {
                            i10 = R.id.done_btn;
                            Button button = (Button) d.a(view2, R.id.done_btn);
                            if (button != null) {
                                i10 = R.id.multi_re_tip_tv;
                                TextView textView4 = (TextView) d.a(view2, R.id.multi_re_tip_tv);
                                if (textView4 != null) {
                                    i10 = R.id.next_btn;
                                    Button button2 = (Button) d.a(view2, R.id.next_btn);
                                    if (button2 != null) {
                                        i10 = R.id.select_device_card;
                                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.select_device_card);
                                        if (tPConstraintCardView != null) {
                                            i10 = R.id.tip_tv;
                                            TextView textView5 = (TextView) d.a(view2, R.id.tip_tv);
                                            if (textView5 != null) {
                                                i10 = R.id.title_tv;
                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.title_tv);
                                                if (tPTextView != null) {
                                                    i10 = R.id.toolbar;
                                                    View a10 = d.a(view2, R.id.toolbar);
                                                    if (a10 != null) {
                                                        return new fb((ConstraintLayout) view2, textView, imageView, textView2, textView3, recyclerView, button, textView4, button2, tPConstraintCardView, textView5, tPTextView, g.a(a10));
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_fast_switch_select_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81859a;
    }
}
