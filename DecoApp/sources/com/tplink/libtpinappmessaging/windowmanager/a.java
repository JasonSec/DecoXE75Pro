package com.tplink.libtpinappmessaging.windowmanager;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH&¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/a;", "", "", "W", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "Lkotlin/d1;", "N", "v", "", "isShowing", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "listener", "h0", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public interface a {
    void N(@NotNull Activity activity, @NotNull FragmentManager fragmentManager);

    @NotNull
    String W();

    void h0(@NotNull b bVar);

    boolean isShowing();

    void v();
}
