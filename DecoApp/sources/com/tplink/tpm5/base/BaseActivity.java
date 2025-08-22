package com.tplink.tpm5.base;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.tpm5.R;
import g7.b;
import t1.c;

public abstract class BaseActivity<T extends c> extends BaseMvvmActivity<T> {
    protected b M;
    protected a.d P;

    /* access modifiers changed from: private */
    public /* synthetic */ void h2() {
        if (W0() == null) {
            View findViewById = findViewById(R.id.toolbar);
            if (findViewById instanceof Toolbar) {
                f1((Toolbar) findViewById);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void i2(int i10) {
        View findViewById = findViewById(R.id.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationIcon(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void j2(Drawable drawable) {
        View findViewById = findViewById(R.id.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationIcon(drawable);
        }
    }

    /* access modifiers changed from: protected */
    public void k2(int i10) {
        View findViewById = findViewById(R.id.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationContentDescription(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void l2(int i10) {
        View findViewById = findViewById(R.id.toolbar_title);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(i10);
            return;
        }
        View findViewById2 = findViewById(R.id.toolbar);
        if (findViewById2 instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById2;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription((int) R.string.talkback_back);
        }
    }

    /* access modifiers changed from: protected */
    public void m2(CharSequence charSequence) {
        View findViewById = findViewById(R.id.toolbar_title);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(charSequence);
            return;
        }
        View findViewById2 = findViewById(R.id.toolbar);
        if (findViewById2 instanceof Toolbar) {
            ((Toolbar) findViewById2).setTitle(charSequence);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        this.M = z1();
        this.P = a.d();
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.M.post(new f(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    public T t1(@Nullable Bundle bundle) {
        return null;
    }
}
