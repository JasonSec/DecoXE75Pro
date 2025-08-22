package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageDownload f25983a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25984b;

    public /* synthetic */ v(ImageDownload imageDownload, TaskCompletionSource taskCompletionSource) {
        this.f25983a = imageDownload;
        this.f25984b = taskCompletionSource;
    }

    public final void run() {
        this.f25983a.lambda$start$0(this.f25984b);
    }
}
