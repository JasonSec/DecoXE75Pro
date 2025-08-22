package com.google.android.datatransport.runtime;

import android.annotation.SuppressLint;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.g;
import r2.a;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final String f21213a = "ForcedSender";

    private m() {
    }

    @WorkerThread
    @SuppressLint({"DiscouragedApi"})
    public static void a(g<?> gVar, Priority priority) {
        if (gVar instanceof u) {
            w.c().e().u(((u) gVar).d().f(priority), 1);
            return;
        }
        a.i(f21213a, "Expected instance of `TransportImpl`, got `%s`.", gVar);
    }
}
