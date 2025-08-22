package com.tplink.tpm5.skin.widget;

import android.content.res.AssetManager;
import com.tplink.tpm5.skin.widget.SkinLottieAnimationView;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AssetManager f79430a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f79431b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f79432c;

    public /* synthetic */ a(AssetManager assetManager, String str, String str2) {
        this.f79430a = assetManager;
        this.f79431b = str;
        this.f79432c = str2;
    }

    public final Object call() {
        return SkinLottieAnimationView.a.i(this.f79430a, this.f79431b, this.f79432c);
    }
}
