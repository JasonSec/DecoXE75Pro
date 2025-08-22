package com.tplink.apps.data.client.model;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\"'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006\"'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Ljava/util/Comparator;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lkotlin/Comparator;", "a", "Ljava/util/Comparator;", "i", "()Ljava/util/Comparator;", "clientNameComparator", "b", "j", "clientNameIgnoreCaseComparator", "c", "l", "clientOnlineNameComparator", "d", "k", "clientNameOnlineComparator", "client_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<ClientSampleModel> f28199a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator<ClientSampleModel> f28200b = new b();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Comparator<ClientSampleModel> f28201c = new c();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Comparator<ClientSampleModel> f28202d = new d();

    /* access modifiers changed from: private */
    public static final int e(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        if (clientSampleModel.V() == null && clientSampleModel2.V() == null) {
            return 0;
        }
        if (clientSampleModel.V() == null) {
            return 1;
        }
        if (clientSampleModel2.V() == null) {
            return -1;
        }
        return clientSampleModel.V().compareTo(clientSampleModel2.V());
    }

    /* access modifiers changed from: private */
    public static final int f(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        if (clientSampleModel.V() == null && clientSampleModel2.V() == null) {
            return 0;
        }
        if (clientSampleModel.V() == null) {
            return 1;
        }
        if (clientSampleModel2.V() == null) {
            return -1;
        }
        return u.r1(clientSampleModel.V(), clientSampleModel2.V(), true);
    }

    /* access modifiers changed from: private */
    public static final int g(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        boolean z10 = false;
        if (!f0.g(clientSampleModel.V(), clientSampleModel2.V())) {
            String V = clientSampleModel.V();
            if (!(V == null || V.length() == 0)) {
                String V2 = clientSampleModel2.V();
                if (V2 == null || V2.length() == 0) {
                    z10 = true;
                }
                if (z10) {
                    return -1;
                }
                return u.r1(clientSampleModel.V(), clientSampleModel2.V(), true);
            }
        } else if (clientSampleModel.X() == clientSampleModel2.X()) {
            return 0;
        } else {
            if (!clientSampleModel2.X()) {
                return -1;
            }
        }
        return 1;
    }

    /* access modifiers changed from: private */
    public static final int h(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        if (clientSampleModel.X() && !clientSampleModel2.X()) {
            return -1;
        }
        if (!clientSampleModel2.X() || clientSampleModel.X()) {
            if (clientSampleModel.V() == null && clientSampleModel2.V() == null) {
                return 0;
            }
            if (clientSampleModel.V() != null) {
                if (clientSampleModel2.V() == null) {
                    return -1;
                }
                return clientSampleModel.V().compareTo(clientSampleModel2.V());
            }
        }
        return 1;
    }

    @NotNull
    public static final Comparator<ClientSampleModel> i() {
        return f28199a;
    }

    @NotNull
    public static final Comparator<ClientSampleModel> j() {
        return f28200b;
    }

    @NotNull
    public static final Comparator<ClientSampleModel> k() {
        return f28202d;
    }

    @NotNull
    public static final Comparator<ClientSampleModel> l() {
        return f28201c;
    }
}
