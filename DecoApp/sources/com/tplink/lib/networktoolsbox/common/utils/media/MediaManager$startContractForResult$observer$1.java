package com.tplink.lib.networktoolsbox.common.utils.media;

import androidx.activity.result.g;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/media/MediaManager$startContractForResult$observer$1", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/d1;", "h", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MediaManager$startContractForResult$observer$1 implements u {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef<g<I>> f54103a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ MediaManager f54104b;

    MediaManager$startContractForResult$observer$1(Ref.ObjectRef<g<I>> objectRef, MediaManager mediaManager) {
        this.f54103a = objectRef;
        this.f54104b = mediaManager;
    }

    public void h(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        f0.p(xVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(event, NotificationCompat.f8192u0);
        if (Lifecycle.Event.ON_DESTROY == event) {
            g gVar = (g) this.f54103a.element;
            if (gVar != null) {
                gVar.d();
            }
            this.f54104b.f54098d.c(this);
        }
    }
}
