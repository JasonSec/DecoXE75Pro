package com.tplink.tpm5.widget;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CropImageView f79809a;

    public /* synthetic */ a(CropImageView cropImageView) {
        this.f79809a = cropImageView;
    }

    public final void run() {
        this.f79809a.invalidate();
    }
}
