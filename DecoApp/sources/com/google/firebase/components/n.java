package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import java.util.Map;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f25854a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Event f25855b;

    public /* synthetic */ n(Map.Entry entry, Event event) {
        this.f25854a = entry;
        this.f25855b = event;
    }

    public final void run() {
        ((EventHandler) this.f25854a.getKey()).handle(this.f25855b);
    }
}
