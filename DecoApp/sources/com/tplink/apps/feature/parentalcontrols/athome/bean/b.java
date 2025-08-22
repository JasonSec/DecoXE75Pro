package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;

public class b implements Comparable<b> {

    /* renamed from: a  reason: collision with root package name */
    private final ProfileInsightDpiUsedClient f36147a;

    /* renamed from: b  reason: collision with root package name */
    private final ClientSampleModel f36148b;

    public b(ProfileInsightDpiUsedClient profileInsightDpiUsedClient, ClientSampleModel clientSampleModel) {
        this.f36147a = profileInsightDpiUsedClient;
        this.f36148b = clientSampleModel;
    }

    /* renamed from: a */
    public int compareTo(b bVar) {
        if (this.f36147a.getElapsedTime() != bVar.f36147a.getElapsedTime()) {
            return Integer.compare(bVar.f36147a.getElapsedTime(), this.f36147a.getElapsedTime());
        }
        if (!g() || !bVar.g()) {
            return g() ? -1 : 1;
        }
        if (this.f36147a.getClientName() == null && bVar.e().getClientName() == null) {
            return 0;
        }
        if (this.f36147a.getClientName() == null) {
            return 1;
        }
        if (bVar.e().getClientName() == null) {
            return -1;
        }
        return this.f36147a.getClientName().compareToIgnoreCase(bVar.e().getClientName());
    }

    public ClientSampleModel c() {
        return this.f36148b;
    }

    public ProfileInsightDpiUsedClient e() {
        return this.f36147a;
    }

    public boolean g() {
        ClientSampleModel clientSampleModel = this.f36148b;
        return clientSampleModel != null && clientSampleModel.X();
    }
}
