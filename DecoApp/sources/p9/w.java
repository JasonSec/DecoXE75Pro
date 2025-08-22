package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f51561a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51562b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageButton f51563c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f51564d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f51565e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f51566f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51567g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f51568h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f51569i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageButton f51570j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f51571k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f51572l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageButton f51573m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final RecyclerView f51574n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f51575o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f51576p;

    private w(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull ImageButton imageButton, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull TextView textView2, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ImageButton imageButton2, @NonNull TPTextView tPTextView2, @NonNull TextView textView3, @NonNull ImageButton imageButton3, @NonNull RecyclerView recyclerView2, @NonNull TPTextView tPTextView3, @NonNull TextView textView4) {
        this.f51561a = nestedScrollView;
        this.f51562b = textView;
        this.f51563c = imageButton;
        this.f51564d = recyclerView;
        this.f51565e = tPTextView;
        this.f51566f = button;
        this.f51567g = textView2;
        this.f51568h = materialCardView;
        this.f51569i = tPSingleLineItemView;
        this.f51570j = imageButton2;
        this.f51571k = tPTextView2;
        this.f51572l = textView3;
        this.f51573m = imageButton3;
        this.f51574n = recyclerView2;
        this.f51575o = tPTextView3;
        this.f51576p = textView4;
    }

    @NonNull
    public static w a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0358c.automation_action_describe_view;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.C0358c.automation_action_iv;
            ImageButton imageButton = (ImageButton) d.a(view2, i10);
            if (imageButton != null) {
                i10 = c.C0358c.automation_action_list;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                if (recyclerView != null) {
                    i10 = c.C0358c.automation_action_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                    if (tPTextView != null) {
                        i10 = c.C0358c.automation_delete_btn;
                        Button button = (Button) d.a(view2, i10);
                        if (button != null) {
                            i10 = c.C0358c.automation_describe_tv;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.C0358c.automation_edit_card_view;
                                MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
                                if (materialCardView != null) {
                                    i10 = c.C0358c.automation_enable_view;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                    if (tPSingleLineItemView != null) {
                                        i10 = c.C0358c.automation_title_iv;
                                        ImageButton imageButton2 = (ImageButton) d.a(view2, i10);
                                        if (imageButton2 != null) {
                                            i10 = c.C0358c.automation_title_tv;
                                            TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                            if (tPTextView2 != null) {
                                                i10 = c.C0358c.automation_trigger_describe_view;
                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                if (textView3 != null) {
                                                    i10 = c.C0358c.automation_trigger_iv;
                                                    ImageButton imageButton3 = (ImageButton) d.a(view2, i10);
                                                    if (imageButton3 != null) {
                                                        i10 = c.C0358c.automation_trigger_list;
                                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                                                        if (recyclerView2 != null) {
                                                            i10 = c.C0358c.automation_trigger_tv;
                                                            TPTextView tPTextView3 = (TPTextView) d.a(view2, i10);
                                                            if (tPTextView3 != null) {
                                                                i10 = c.C0358c.manager_tip_tv;
                                                                TextView textView4 = (TextView) d.a(view2, i10);
                                                                if (textView4 != null) {
                                                                    return new w((NestedScrollView) view2, textView, imageButton, recyclerView, tPTextView, button, textView2, materialCardView, tPSingleLineItemView, imageButton2, tPTextView2, textView3, imageButton3, recyclerView2, tPTextView3, textView4);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_automation_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f51561a;
    }
}
