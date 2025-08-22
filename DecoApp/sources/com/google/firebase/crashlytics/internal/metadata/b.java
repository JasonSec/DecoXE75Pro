package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata.SerializeableKeysMap f25918a;

    public /* synthetic */ b(UserMetadata.SerializeableKeysMap serializeableKeysMap) {
        this.f25918a = serializeableKeysMap;
    }

    public final Object call() {
        return this.f25918a.lambda$scheduleSerializationTaskIfNeeded$0();
    }
}
