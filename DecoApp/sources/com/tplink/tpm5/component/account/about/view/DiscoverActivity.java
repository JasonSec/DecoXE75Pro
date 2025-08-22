package com.tplink.tpm5.component.account.about.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.view.d0;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.toast.TPToast;
import com.tplink.libtpinappmessaging.view.DiscoverView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.iac.g;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dd.c;
import gk.n2;
import java.util.ArrayList;

public class DiscoverActivity extends BaseActivity {
    private static final String Y = "dark";
    private static final String Z = "light";
    private n2 Q;
    private ListPopupWindow S = null;
    private DiscoverView W = null;
    /* access modifiers changed from: private */
    public MenuItem X = null;

    class a implements c {
        a() {
        }

        public void a(boolean z10) {
        }

        public void b(boolean z10) {
        }

        public void c(boolean z10) {
            if (DiscoverActivity.this.X != null) {
                DiscoverActivity.this.X.setVisible(!z10);
            }
        }
    }

    private void q2() {
        DiscoverView discoverView = this.W;
        if (discoverView != null && discoverView.n()) {
            TPToast.r(this, new p());
        }
    }

    private ListPopupWindow r2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.web_view_copy_link, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.web_view_open_browser, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_refresh, 0));
        return new TPListPopupWindow(this, this.Q.f83838c.f22378b.findViewById(R.id.common_option_more)).k(new TPSimplePopupAdapter(this, arrayList)).o(new q(this)).l(d0.f9815c).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f();
    }

    private String s2() {
        return ExtensionsKt.N(this) ? "dark" : "light";
    }

    private void t2() {
        if (this.Q.f83837b.getChildCount() != 0) {
            this.W = (DiscoverView) this.Q.f83837b.getChildAt(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(AdapterView adapterView, View view, int i10, long j10) {
        if (i10 == 0) {
            q2();
        } else if (i10 == 1) {
            w2();
        } else if (i10 == 2) {
            x2();
        }
    }

    private void w2() {
        DiscoverView discoverView = this.W;
        if (discoverView != null) {
            discoverView.t();
        }
    }

    private void x2() {
        DiscoverView discoverView = this.W;
        if (discoverView != null) {
            discoverView.u();
        }
    }

    private void y2() {
        g.y(s2());
        AccessibilityManager accessibilityManager = AccessibilityManager.f58274a;
        g.B(accessibilityManager.g());
        g.u(accessibilityManager.l());
        g.w(this.Q.f83837b, new a());
        t2();
    }

    private void z2() {
        ListPopupWindow listPopupWindow = this.S;
        if (listPopupWindow != null) {
            listPopupWindow.dismiss();
            this.S = null;
        }
        ListPopupWindow r22 = r2();
        this.S = r22;
        r22.a();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        g.r();
        y2();
    }

    public void onBackPressed() {
        if (!g.q()) {
            finish();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_more, menu);
        MenuItem findItem = menu.findItem(R.id.common_option_more);
        this.X = findItem;
        findItem.setVisible(false);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.common_option_more) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            z2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        n2 c10 = n2.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.common_discover);
    }
}
