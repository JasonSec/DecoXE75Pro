package com.tplink.design.layout;

import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&R\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/design/layout/AppBarStateChangeListener;", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "verticalOffset", "Lkotlin/d1;", "onOffsetChanged", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "state", "onStateChanged", "a", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "mCurrentState", "<init>", "()V", "State", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private State f46365a = State.IDLE;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "IDLE", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (r0 != r1) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001c, code lost:
        if (r0 != r1) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onOffsetChanged(@org.jetbrains.annotations.NotNull com.google.android.material.appbar.AppBarLayout r3, int r4) {
        /*
            r2 = this;
            java.lang.String r0 = "appBarLayout"
            kotlin.jvm.internal.f0.p(r3, r0)
            if (r4 != 0) goto L_0x000e
            com.tplink.design.layout.AppBarStateChangeListener$State r0 = r2.f46365a
            com.tplink.design.layout.AppBarStateChangeListener$State r1 = com.tplink.design.layout.AppBarStateChangeListener.State.EXPANDED
            if (r0 == r1) goto L_0x0024
        L_0x000d:
            goto L_0x0021
        L_0x000e:
            int r0 = java.lang.Math.abs(r4)
            int r1 = r3.getTotalScrollRange()
            if (r0 < r1) goto L_0x001f
            com.tplink.design.layout.AppBarStateChangeListener$State r0 = r2.f46365a
            com.tplink.design.layout.AppBarStateChangeListener$State r1 = com.tplink.design.layout.AppBarStateChangeListener.State.COLLAPSED
            if (r0 == r1) goto L_0x0024
            goto L_0x000d
        L_0x001f:
            com.tplink.design.layout.AppBarStateChangeListener$State r1 = com.tplink.design.layout.AppBarStateChangeListener.State.IDLE
        L_0x0021:
            r2.onStateChanged(r3, r1, r4)
        L_0x0024:
            r2.f46365a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.layout.AppBarStateChangeListener.onOffsetChanged(com.google.android.material.appbar.AppBarLayout, int):void");
    }

    public abstract void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull State state, int i10);
}
