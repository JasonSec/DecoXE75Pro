package com.tplink.apps.network.kasa.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.common.AccessPoint;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetCloudInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.common.ResetDimmerSettingsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ResetRequest;
import com.tplink.apps.network.kasa.base.devices.common.ScanType;
import com.tplink.apps.network.kasa.base.devices.common.ScanWiFiRequest;
import com.tplink.apps.network.kasa.base.devices.common.ScanWiFiResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetDeviceAliasRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetTimeZoneRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetWiFiInfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.UnbindCloudRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import io.reactivex.z;
import java.util.List;
import ol.o;
import org.jetbrains.annotations.NotNull;

public class b extends KasaDeviceRepository {

    /* renamed from: c  reason: collision with root package name */
    private final f0<GetCloudInfoResponse> f44257c = new f0<>();

    class a implements o<IOTResponse<?>, io.reactivex.g> {
        a() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    /* renamed from: com.tplink.apps.network.kasa.repository.b$b  reason: collision with other inner class name */
    class C0377b implements o<IOTResponse<?>, Boolean> {
        C0377b() {
        }

        /* renamed from: a */
        public Boolean apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return Boolean.valueOf(iOTResponse.getStatus() == IOTResponseStatus.SUCCESS);
        }
    }

    class c implements o<IOTResponse<?>, Boolean> {
        c() {
        }

        /* renamed from: a */
        public Boolean apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return Boolean.valueOf(iOTResponse.getStatus() == IOTResponseStatus.SUCCESS);
        }
    }

    class d implements o<IOTResponse<?>, io.reactivex.g> {
        d() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    class e implements o<IOTResponse<?>, GetSystemInfoResponse> {
        e() {
        }

        /* renamed from: a */
        public GetSystemInfoResponse apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return (GetSystemInfoResponse) iOTResponse.getData();
        }
    }

    class f implements o<IOTResponse<?>, List<AccessPoint>> {
        f() {
        }

        /* renamed from: a */
        public List<AccessPoint> apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return ((ScanWiFiResponse) iOTResponse.getData()).getAccessPoints();
        }
    }

    class g implements o<IOTResponse<?>, GetCloudInfoResponse> {
        g() {
        }

        /* renamed from: a */
        public GetCloudInfoResponse apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return (GetCloudInfoResponse) iOTResponse.getData();
        }
    }

    class h implements o<IOTResponse<?>, io.reactivex.g> {
        h() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    class i implements o<IOTResponse<?>, Boolean> {
        i() {
        }

        /* renamed from: a */
        public Boolean apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return Boolean.valueOf(iOTResponse.getStatus() == IOTResponseStatus.SUCCESS);
        }
    }

    class j implements o<IOTResponse<?>, io.reactivex.g> {
        j() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    class k implements o<IOTResponse<?>, io.reactivex.g> {
        k() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    class l implements o<IOTResponse<?>, io.reactivex.g> {
        l() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    class m implements o<IOTResponse<?>, io.reactivex.g> {
        m() {
        }

        /* renamed from: a */
        public io.reactivex.g apply(@NotNull IOTResponse<?> iOTResponse) throws Exception {
            return io.reactivex.a.w();
        }
    }

    public b(@NotNull DeviceContext deviceContext) {
        super(deviceContext);
    }

    public z<Boolean> e() {
        return d(new DeleteAllScheduledEventsRequest()).map(new C0377b());
    }

    public io.reactivex.a f() {
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias("");
        return d(setDeviceAliasRequest).flatMapCompletable(new l());
    }

    public io.reactivex.a g() {
        return d(new ErasePowerConsumptionStatsRequest()).flatMapCompletable(new a());
    }

    public io.reactivex.a h() {
        return d(new EraseRuntimeStatsRequest()).flatMapCompletable(new m());
    }

    public LiveData<GetCloudInfoResponse> i() {
        return this.f44257c;
    }

    public z<GetCloudInfoResponse> j() {
        return d(new GetCloudInfoRequest()).map(new g());
    }

    public z<List<AccessPoint>> k() {
        ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
        scanWiFiRequest.setRefresh(0);
        scanWiFiRequest.setScanType(ScanType.FAST);
        return d(scanWiFiRequest).map(new f());
    }

    public z<GetSystemInfoResponse> l() {
        return d(new GetSystemInfoRequest()).map(new e());
    }

    public io.reactivex.a m() {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setNoReboot(1);
        return d(resetRequest).flatMapCompletable(new j());
    }

    public io.reactivex.a n() {
        return d(new ResetDimmerSettingsRequest()).flatMapCompletable(new d());
    }

    public io.reactivex.a o(BindCloudRequest bindCloudRequest) {
        return d(bindCloudRequest).flatMapCompletable(new h());
    }

    public z<Boolean> p(String str) {
        SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
        setTimeZoneRequest.setTimezoneId(str);
        return d(setTimeZoneRequest).map(new c());
    }

    public z<Boolean> q(SetWiFiInfoRequest setWiFiInfoRequest) {
        return d(setWiFiInfoRequest).map(new i());
    }

    public io.reactivex.a r() {
        return d(new UnbindCloudRequest()).flatMapCompletable(new k());
    }
}
