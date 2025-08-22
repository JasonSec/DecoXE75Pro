package com.tplink.tpm5.widget;

import com.google.android.material.appbar.AppBarLayout;

public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {

    /* renamed from: a  reason: collision with root package name */
    private State f79594a = State.IDLE;

    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        if (r0 != r1) goto L_0x0008;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        if (r0 != r1) goto L_0x0008;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onOffsetChanged(com.google.android.material.appbar.AppBarLayout r3, int r4) {
        /*
            r2 = this;
            if (r4 != 0) goto L_0x000e
            com.tplink.tpm5.widget.AppBarStateChangeListener$State r0 = r2.f79594a
            com.tplink.tpm5.widget.AppBarStateChangeListener$State r1 = com.tplink.tpm5.widget.AppBarStateChangeListener.State.EXPANDED
            if (r0 == r1) goto L_0x000b
        L_0x0008:
            r2.onStateChanged(r3, r1, r4)
        L_0x000b:
            r2.f79594a = r1
            goto L_0x0026
        L_0x000e:
            int r0 = java.lang.Math.abs(r4)
            int r1 = r3.getTotalScrollRange()
            if (r0 < r1) goto L_0x001f
            com.tplink.tpm5.widget.AppBarStateChangeListener$State r0 = r2.f79594a
            com.tplink.tpm5.widget.AppBarStateChangeListener$State r1 = com.tplink.tpm5.widget.AppBarStateChangeListener.State.COLLAPSED
            if (r0 == r1) goto L_0x000b
            goto L_0x0008
        L_0x001f:
            com.tplink.tpm5.widget.AppBarStateChangeListener$State r0 = com.tplink.tpm5.widget.AppBarStateChangeListener.State.IDLE
            r2.onStateChanged(r3, r0, r4)
            r2.f79594a = r0
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.widget.AppBarStateChangeListener.onOffsetChanged(com.google.android.material.appbar.AppBarLayout, int):void");
    }

    public abstract void onStateChanged(AppBarLayout appBarLayout, State state, int i10);
}
