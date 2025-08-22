package com.tplink.tpm5.component.parentalcontrol.tm.view.filter;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tplink.tpm5.component.parentalcontrol.tm.view.filter.ParentControlTMBlockListFragment;

public final /* synthetic */ class i implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMBlockListFragment.ParentControlAddBlockContentFragment f76010a;

    public /* synthetic */ i(ParentControlTMBlockListFragment.ParentControlAddBlockContentFragment parentControlAddBlockContentFragment) {
        this.f76010a = parentControlAddBlockContentFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f76010a.G3(textView, i10, keyEvent);
    }
}
