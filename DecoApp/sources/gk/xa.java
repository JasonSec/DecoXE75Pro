package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86395a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86396b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86397c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f86398d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86399e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f86400f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86401g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86402h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f86403i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f86404j;

    private xa(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f86395a = constraintLayout;
        this.f86396b = button;
        this.f86397c = button2;
        this.f86398d = tPUnderlineButton;
        this.f86399e = textView;
        this.f86400f = recyclerView;
        this.f86401g = tPTwoLineItemView;
        this.f86402h = tPConstraintCardView;
        this.f86403i = tPTextView;
        this.f86404j = gVar;
    }

    @NonNull
    public static xa a(@NonNull View view) {
        int i10 = R.id.btn_add_dect;
        Button button = (Button) d.a(view, R.id.btn_add_dect);
        if (button != null) {
            i10 = R.id.btn_next;
            Button button2 = (Button) d.a(view, R.id.btn_next);
            if (button2 != null) {
                i10 = R.id.btn_skip;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_skip);
                if (tPUnderlineButton != null) {
                    i10 = R.id.dect_content;
                    TextView textView = (TextView) d.a(view, R.id.dect_content);
                    if (textView != null) {
                        i10 = R.id.dect_list;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.dect_list);
                        if (recyclerView != null) {
                            i10 = R.id.dect_pin;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dect_pin);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.dect_pin_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dect_pin_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.dect_title;
                                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.dect_title);
                                    if (tPTextView != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new xa((ConstraintLayout) view, button, button2, tPUnderlineButton, textView, recyclerView, tPTwoLineItemView, tPConstraintCardView, tPTextView, g.a(a10));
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
    public static xa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_dect_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86395a;
    }
}
