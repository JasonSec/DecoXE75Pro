package com.google.firebase.messaging;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.messaging.FirebaseMessaging;

public final /* synthetic */ class s implements EventHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging.AutoInit f25981a;

    public /* synthetic */ s(FirebaseMessaging.AutoInit autoInit) {
        this.f25981a = autoInit;
    }

    public final void handle(Event event) {
        this.f25981a.lambda$initialize$0(event);
    }
}
