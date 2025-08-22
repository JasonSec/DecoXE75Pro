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
import com.tplink.apps.feature.smart.smartaction.c;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f51354a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51355b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51356c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageButton f51357d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51358e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f51359f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f51360g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageButton f51361h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f51362i;

    private b0(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageButton imageButton, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull ImageButton imageButton2, @NonNull TextView textView4) {
        this.f51354a = nestedScrollView;
        this.f51355b = textView;
        this.f51356c = textView2;
        this.f51357d = imageButton;
        this.f51358e = textView3;
        this.f51359f = recyclerView;
        this.f51360g = button;
        this.f51361h = imageButton2;
        this.f51362i = textView4;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.C0358c.manager_tip_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0358c.shortcut_action_describe_view;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.C0358c.shortcut_action_tips_iv;
                ImageButton imageButton = (ImageButton) d.a(view, i10);
                if (imageButton != null) {
                    i10 = c.C0358c.shortcut_action_tips_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0358c.shortcut_choose_action_list;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            i10 = c.C0358c.shortcut_delete_btn;
                            Button button = (Button) d.a(view, i10);
                            if (button != null) {
                                i10 = c.C0358c.shortcut_title_iv;
                                ImageButton imageButton2 = (ImageButton) d.a(view, i10);
                                if (imageButton2 != null) {
                                    i10 = c.C0358c.shortcut_title_tv;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        return new b0((NestedScrollView) view, textView, textView2, imageButton, textView3, recyclerView, button, imageButton2, textView4);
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
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_shortcut_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f51354a;
    }
}
