package com.tplink.lib.networktoolsbox.common.utils.media;

import androidx.activity.result.a;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f54123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaManager f54124b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaManager$startContractForResult$observer$1 f54125c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f54126d;

    public /* synthetic */ k(Ref.ObjectRef objectRef, MediaManager mediaManager, MediaManager$startContractForResult$observer$1 mediaManager$startContractForResult$observer$1, a aVar) {
        this.f54123a = objectRef;
        this.f54124b = mediaManager;
        this.f54125c = mediaManager$startContractForResult$observer$1;
        this.f54126d = aVar;
    }

    public final void a(Object obj) {
        MediaManager.r(this.f54123a, this.f54124b, this.f54125c, this.f54126d, obj);
    }
}
