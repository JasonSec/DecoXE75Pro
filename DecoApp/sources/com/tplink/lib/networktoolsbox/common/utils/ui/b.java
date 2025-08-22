package com.tplink.lib.networktoolsbox.common.utils.ui;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tplink.base.util.g;
import com.tplink.lib.networktoolsbox.c;
import sb.c;
import sb.d;

public class b {

    /* renamed from: f  reason: collision with root package name */
    private static final int f54159f = 24;

    /* renamed from: g  reason: collision with root package name */
    private static final int f54160g = 4;

    /* renamed from: h  reason: collision with root package name */
    private static final int f54161h = 48;

    /* renamed from: i  reason: collision with root package name */
    private static final int f54162i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static final int f54163j = 14;

    /* renamed from: a  reason: collision with root package name */
    private LinearLayout f54164a;

    /* renamed from: b  reason: collision with root package name */
    private View f54165b;

    /* renamed from: c  reason: collision with root package name */
    private PopupWindow f54166c;

    /* renamed from: d  reason: collision with root package name */
    private Context f54167d;

    /* renamed from: e  reason: collision with root package name */
    private c f54168e;

    public interface a {
        void a();
    }

    public b(Context context) {
        this.f54167d = context;
        View inflate = LayoutInflater.from(context).inflate(c.l.tools_layout_popwindow, (ViewGroup) null);
        this.f54165b = inflate;
        this.f54164a = (LinearLayout) inflate.findViewById(c.i.item_list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(a aVar, View view) {
        if (this.f54168e == null) {
            this.f54168e = new sb.c();
        }
        if (!this.f54168e.b(d.b("com/tplink/lib/networktoolsbox/common/utils/ui/TPPopUpWindow", "lambda$addItem$0", new Object[]{view}))) {
            aVar.a();
            this.f54166c.dismiss();
        }
    }

    public void b(String str, a aVar) {
        TextView textView = new TextView(this.f54167d);
        textView.setText(str);
        textView.setPadding(g.a(24.0f), g.a(4.0f), g.a(48.0f), g.a(4.0f));
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(this.f54167d.getResources().getColor(c.f.tools_textColorPrimary));
        textView.setBackgroundResource(c.h.tools_pop_up_transparent_clickable_item_background);
        textView.setOnClickListener(new a(this, aVar));
        this.f54164a.addView(textView);
    }

    public void c() {
        this.f54166c.dismiss();
    }

    public void e(View view) {
        f(view, 0, 0);
    }

    public void f(View view, int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(this.f54165b, -2, -2, true);
        this.f54166c = popupWindow;
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.f54166c.setOutsideTouchable(true);
        int width = this.f54165b.getWidth();
        if (this.f54166c.isShowing()) {
            this.f54166c.dismiss();
        }
        int i12 = this.f54167d.getResources().getDisplayMetrics().widthPixels;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i13 = iArr[0];
        int i14 = iArr[1];
        if (i10 + width > i12) {
            this.f54166c.showAtLocation(view, 8388659, (i13 + i10) - width, i14 + i11);
        } else {
            this.f54166c.showAtLocation(view, 8388659, i13 + i10, i14 + i11);
        }
    }
}
