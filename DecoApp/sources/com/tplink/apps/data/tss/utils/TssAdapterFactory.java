package com.tplink.apps.data.tss.utils;

import androidx.core.app.FrameMetricsAggregator;
import com.tplink.apps.data.tss.model.TssAccountInfo;
import com.tplink.apps.data.tss.model.TssCapability;
import com.tplink.apps.data.tss.model.TssMeshType;
import com.tplink.apps.data.tss.model.TssModemType;
import com.tplink.apps.data.tss.model.TssOwner;
import com.tplink.apps.data.tss.model.TssProvisionee;
import com.tplink.apps.data.tss.model.TssProvisioner;
import com.tplink.apps.data.tss.model.TssReport;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.model.TssSystemMode;
import com.tplink.apps.data.tss.model.TssWirelessBand;
import com.tplink.apps.data.tss.model.TssWirelessFrequency;
import com.tplink.apps.data.tss.model.TssWirelessKeyType;
import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.adapter.e;
import com.tplink.libtputility.tlv.adapter.f;
import com.tplink.libtputility.tlv.stream.c;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\f\r\t\u000eB\u0007¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TssAdapterFactory;", "Lcom/tplink/libtputility/tlv/adapter/e;", "", "T", "Lcom/tplink/libtputility/tlv/a;", "tlv", "Lcom/tplink/libtputility/tlv/adapter/f;", "typeToken", "Lcom/tplink/libtputility/tlv/adapter/d;", "a", "<init>", "()V", "TssReportAdapter", "TssResponseAdapter", "b", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class TssAdapterFactory implements e {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TssAdapterFactory$TssReportAdapter;", "Lcom/tplink/libtputility/tlv/adapter/d;", "Lcom/tplink/apps/data/tss/model/TssReport;", "Lcom/tplink/libtputility/tlv/stream/c;", "out", "value", "Lkotlin/d1;", "b", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "a", "Lcom/tplink/libtputility/tlv/a;", "Lcom/tplink/libtputility/tlv/a;", "tlv", "<init>", "(Lcom/tplink/apps/data/tss/utils/TssAdapterFactory;Lcom/tplink/libtputility/tlv/a;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public final class TssReportAdapter extends d<TssReport> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.tplink.libtputility.tlv.a f29433a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TssAdapterFactory f29434b;

        public TssReportAdapter(@NotNull TssAdapterFactory tssAdapterFactory, com.tplink.libtputility.tlv.a aVar) {
            f0.p(aVar, "tlv");
            this.f29434b = tssAdapterFactory;
            this.f29433a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public TssReport read(@NotNull com.tplink.libtputility.tlv.stream.a aVar) {
            f0.p(aVar, "in");
            TssAdapterFactory tssAdapterFactory = this.f29434b;
            byte[] a10 = aVar.a();
            f0.o(a10, "`in`.data");
            return new a(tssAdapterFactory, a10).n();
        }

        /* renamed from: b */
        public void write(@NotNull c cVar, @NotNull TssReport tssReport) {
            f0.p(cVar, "out");
            f0.p(tssReport, "value");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TssAdapterFactory$TssResponseAdapter;", "Lcom/tplink/libtputility/tlv/adapter/d;", "Lcom/tplink/apps/data/tss/model/TssResponse;", "Lcom/tplink/libtputility/tlv/stream/c;", "out", "value", "Lkotlin/d1;", "b", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "a", "Lcom/tplink/libtputility/tlv/a;", "Lcom/tplink/libtputility/tlv/a;", "tlv", "<init>", "(Lcom/tplink/apps/data/tss/utils/TssAdapterFactory;Lcom/tplink/libtputility/tlv/a;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public final class TssResponseAdapter extends d<TssResponse> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.tplink.libtputility.tlv.a f29435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TssAdapterFactory f29436b;

        public TssResponseAdapter(@NotNull TssAdapterFactory tssAdapterFactory, com.tplink.libtputility.tlv.a aVar) {
            f0.p(aVar, "tlv");
            this.f29436b = tssAdapterFactory;
            this.f29435a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public TssResponse read(@Nullable com.tplink.libtputility.tlv.stream.a aVar) {
            return new TssResponse((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (TssAccountInfo) null, 127, (u) null);
        }

        /* renamed from: b */
        public void write(@NotNull c cVar, @NotNull TssResponse tssResponse) {
            f0.p(cVar, "out");
            f0.p(tssResponse, "value");
            b bVar = new b();
            bVar.i(tssResponse);
            cVar.b(bVar.a());
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\f\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J\u0018\u0010\u001b\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J \u0010\u001d\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u001a\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 H\u0002J\u001e\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u001e\u0010'\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u001e\u0010(\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u001e\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u001e\u0010*\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u001e\u0010+\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002J\u0006\u0010,\u001a\u00020\u0002¨\u00060"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TssAdapterFactory$a;", "Lcom/tplink/libtputility/tlv/stream/b;", "Lcom/tplink/apps/data/tss/model/TssReport;", "tssReport", "", "type", "", "value", "Lkotlin/d1;", "s", "subType", "r", "bytes", "Lcom/tplink/apps/data/tss/model/TssProvisionee;", "u", "Lcom/tplink/apps/data/tss/model/TssProvisioner;", "v", "Lcom/tplink/apps/data/tss/model/TssCapability;", "t", "", "len", "x", "w", "y", "srcPos", "k", "j", "i", "length", "l", "c", "f", "", "isMacAddress", "", "g", "", "list", "d", "e", "o", "q", "p", "m", "n", "data", "<init>", "(Lcom/tplink/apps/data/tss/utils/TssAdapterFactory;[B)V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public final class a extends com.tplink.libtputility.tlv.stream.b {

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ TssAdapterFactory f29437j;

        public a(@NotNull TssAdapterFactory tssAdapterFactory, byte[] bArr) {
            f0.p(bArr, "data");
            this.f29437j = tssAdapterFactory;
            this.f57300a = bArr;
        }

        private final int c(byte[] bArr) {
            int length = bArr.length;
            return length != 2 ? length != 4 ? bArr[0] : com.tplink.libtputility.tlv.b.l(bArr) : com.tplink.libtputility.tlv.b.n(bArr);
        }

        private final void d(int i10, List<String> list) {
            for (TssMeshType tssMeshType : TssMeshType.values()) {
                if (tssMeshType.getValue() != 0 && (tssMeshType.getValue() & i10) == tssMeshType.getValue()) {
                    list.add(tssMeshType.getMeshType());
                }
            }
        }

        private final void e(int i10, List<String> list) {
            for (TssModemType tssModemType : TssModemType.values()) {
                if (tssModemType.getValue() != 0 && (tssModemType.getValue() & i10) == tssModemType.getValue()) {
                    list.add(tssModemType.getModemType());
                }
            }
        }

        private final short f(byte[] bArr) {
            return com.tplink.libtputility.tlv.b.n(bArr);
        }

        private final String g(byte[] bArr, boolean z10) {
            if (!z10) {
                return new String(bArr, kotlin.text.d.f92868b);
            }
            String o10 = com.tplink.libtputility.tlv.b.o(bArr);
            f0.o(o10, "toHexString(bytes)");
            String upperCase = o10.toUpperCase(Locale.ROOT);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return upperCase;
        }

        static /* synthetic */ String h(a aVar, byte[] bArr, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.g(bArr, z10);
        }

        private final int i(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i10, bArr2, 0, 4);
            return c(bArr2);
        }

        private final int j(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[2];
            System.arraycopy(bArr, i10, bArr2, 0, 2);
            return c(bArr2);
        }

        private final short k(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[2];
            System.arraycopy(bArr, i10, bArr2, 0, 2);
            return f(bArr2);
        }

        private final byte[] l(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        private final void m(int i10, List<String> list) {
            for (TssSystemMode tssSystemMode : TssSystemMode.values()) {
                if (tssSystemMode.getValue() != 0 && (tssSystemMode.getValue() & i10) == tssSystemMode.getValue()) {
                    list.add(tssSystemMode.getSystemMode());
                }
            }
        }

        private final void o(int i10, List<String> list) {
            for (TssWirelessBand tssWirelessBand : TssWirelessBand.values()) {
                if (tssWirelessBand.getValue() != 0 && (tssWirelessBand.getValue() & i10) == tssWirelessBand.getValue()) {
                    list.add(tssWirelessBand.getBand());
                }
            }
        }

        private final void p(int i10, List<String> list) {
            for (TssWirelessFrequency tssWirelessFrequency : TssWirelessFrequency.values()) {
                if (tssWirelessFrequency.getValue() != 0 && (tssWirelessFrequency.getValue() & i10) == tssWirelessFrequency.getValue()) {
                    list.add(tssWirelessFrequency.getFrequency());
                }
            }
        }

        private final void q(int i10, List<String> list) {
            for (TssWirelessKeyType tssWirelessKeyType : TssWirelessKeyType.values()) {
                if (tssWirelessKeyType.getValue() != 0 && (tssWirelessKeyType.getValue() & i10) == tssWirelessKeyType.getValue()) {
                    list.add(tssWirelessKeyType.getKeyType());
                }
            }
        }

        private final void r(TssReport tssReport, short s10, byte[] bArr) {
            if (s10 == 3) {
                tssReport.setProvisionee(u(bArr));
            } else if (s10 == 2) {
                tssReport.setProvisioner(v(bArr));
            } else if (s10 == 1) {
                tssReport.setCapability(t(bArr));
            }
        }

        private final void s(TssReport tssReport, short s10, byte[] bArr) {
            if (s10 == 46) {
                tssReport.setErrorNum(c(bArr));
            } else if (s10 == 17) {
                tssReport.setRssi(c(bArr));
            } else if (s10 == 59) {
                tssReport.setShellColor(h(this, bArr, false, 2, (Object) null));
            } else if (s10 == 56) {
                tssReport.setReplacementVersion(c(bArr));
            }
        }

        private final TssCapability t(byte[] bArr) {
            TssCapability tssCapability = new TssCapability((List) null, (List) null, (List) null, (List) null, (List) null, 31, (u) null);
            int i10 = 0;
            while (i10 < bArr.length - 1) {
                short k10 = k(bArr, i10);
                int i11 = i10 + 2;
                int j10 = j(bArr, i11);
                int i12 = i11 + 2;
                byte[] l10 = l(bArr, i12, j10);
                i10 = i12 + j10;
                if (k10 == 7) {
                    d(c(l10), tssCapability.getMeshType());
                } else if (k10 == 10) {
                    e(c(l10), tssCapability.getModemType());
                } else if (k10 == 6) {
                    o(c(l10), tssCapability.getBand());
                } else if (k10 == 8) {
                    q(c(l10), tssCapability.getKeyType());
                } else if (k10 == 5) {
                    p(c(l10), tssCapability.getFrequency());
                }
            }
            return tssCapability;
        }

        private final TssProvisionee u(byte[] bArr) {
            TssProvisionee tssProvisionee = new TssProvisionee((String) null, (String) null, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, FrameMetricsAggregator.f8108u, (u) null);
            int i10 = 0;
            while (i10 < bArr.length - 1) {
                short k10 = k(bArr, i10);
                int i11 = i10 + 2;
                int j10 = j(bArr, i11);
                int i12 = i11 + 2;
                byte[] l10 = l(bArr, i12, j10);
                i10 = i12 + j10;
                if (k10 == 14) {
                    tssProvisionee.setDeviceModel(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 11) {
                    tssProvisionee.setDeviceType(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 15) {
                    tssProvisionee.setDeviceMac(g(l10, true));
                } else if (k10 == 47) {
                    tssProvisionee.setGroupId(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 4) {
                    m(c(l10), tssProvisionee.getSystemMode());
                } else if (k10 == 57) {
                    tssProvisionee.setHardwareVersion(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 58) {
                    tssProvisionee.setCountryCode(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 39) {
                    tssProvisionee.setPublicKey(h(this, l10, false, 2, (Object) null));
                } else if (k10 == 42) {
                    tssProvisionee.setCa(h(this, l10, false, 2, (Object) null));
                }
            }
            return tssProvisionee;
        }

        private final TssProvisioner v(byte[] bArr) {
            TssProvisioner tssProvisioner = new TssProvisioner((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
            int i10 = 0;
            while (i10 < bArr.length - 1) {
                short k10 = k(bArr, i10);
                int i11 = i10 + 2;
                if (k10 == 1) {
                    i10 = i11 + i(bArr, i11) + 4;
                } else {
                    int j10 = j(bArr, i11);
                    int i12 = i11 + 2;
                    byte[] l10 = l(bArr, i12, j10);
                    i10 = i12 + j10;
                    if (k10 == 14) {
                        tssProvisioner.setDeviceModel(h(this, l10, false, 2, (Object) null));
                    } else if (k10 == 11) {
                        tssProvisioner.setDeviceType(h(this, l10, false, 2, (Object) null));
                    } else if (k10 == 15) {
                        tssProvisioner.setDeviceMac(g(l10, true));
                    } else if (k10 == 13) {
                        tssProvisioner.setDeviceId(h(this, l10, false, 2, (Object) null));
                    } else if (k10 == 4) {
                        tssProvisioner.setSystemMode(TssSystemMode.Companion.a(c(l10)).getSystemMode());
                    } else if (k10 == 57) {
                        tssProvisioner.setHardwareVersion(h(this, l10, false, 2, (Object) null));
                    } else if (k10 == 58) {
                        tssProvisioner.setCountryCode(h(this, l10, false, 2, (Object) null));
                    }
                }
            }
            return tssProvisioner;
        }

        private final int w(int i10) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f57300a, this.f57301b, bArr, 0, i10);
            this.f57301b += i10;
            return c(bArr);
        }

        private final short x(int i10) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f57300a, this.f57301b, bArr, 0, i10);
            this.f57301b += i10;
            return f(bArr);
        }

        private final byte[] y(int i10) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f57300a, this.f57301b, bArr, 0, i10);
            this.f57301b += i10;
            return bArr;
        }

        @NotNull
        public final TssReport n() {
            TssReport tssReport = new TssReport(0, (TssProvisionee) null, (TssProvisioner) null, (TssCapability) null, 0, (String) null, 0, 127, (u) null);
            while (this.f57301b < this.f57300a.length - 1) {
                short x10 = x(2);
                if (x10 == 1) {
                    r(tssReport, x(2), y(w(4) - 2));
                } else if (x10 == 2) {
                    y(w(4));
                } else {
                    s(tssReport, x10, y(w(2)));
                }
            }
            return tssReport;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TssAdapterFactory$b;", "Lcom/tplink/libtputility/tlv/stream/b;", "Lcom/tplink/apps/data/tss/model/TssResponse;", "tssResponse", "Lkotlin/d1;", "g", "h", "", "value", "size", "", "d", "", "type", "length", "k", "len", "j", "l", "newTlvLength", "c", "", "mac", "f", "i", "<init>", "(Lcom/tplink/apps/data/tss/utils/TssAdapterFactory;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends com.tplink.libtputility.tlv.stream.b {
        public b() {
            this.f57300a = new byte[0];
        }

        private final void c(int i10) {
            byte[] bArr = this.f57300a;
            byte[] bArr2 = new byte[(bArr.length + i10)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f57300a = bArr2;
        }

        private final byte[] d(int i10, int i11) {
            if (i11 == 1) {
                return new byte[]{(byte) i10};
            } else if (i11 == 2) {
                byte[] f10 = com.tplink.libtputility.tlv.b.f((short) i10);
                f0.o(f10, "htons(value.toShort())");
                return f10;
            } else {
                byte[] d10 = com.tplink.libtputility.tlv.b.d(i10);
                f0.o(d10, "htoni(value)");
                return d10;
            }
        }

        static /* synthetic */ byte[] e(b bVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i11 = 4;
            }
            return bVar.d(i10, i11);
        }

        private final byte[] f(String str) {
            List t62 = StringsKt___StringsKt.t6(str, 2);
            int size = t62.size();
            byte[] bArr = new byte[size];
            for (int i10 = 0; i10 < size; i10++) {
                bArr[i10] = (byte) Integer.parseInt((String) t62.get(i10), 16);
            }
            return bArr;
        }

        private final void g(TssResponse tssResponse) {
            TssAccountInfo accountInfo = tssResponse.getAccountInfo();
            if (accountInfo != null) {
                k(6, 2);
                String username = accountInfo.getUsername();
                Charset charset = kotlin.text.d.f92868b;
                byte[] bytes = username.getBytes(charset);
                f0.o(bytes, "this as java.lang.String).getBytes(charset)");
                byte[] bytes2 = accountInfo.getPassword().getBytes(charset);
                f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
                j(bytes.length + bytes2.length + 2, 4);
                k(6, 2);
                k(19, 2);
                j(bytes.length, 2);
                l(bytes);
                k(22, 2);
                j(bytes2.length, 2);
                l(bytes2);
            }
        }

        private final void h(TssResponse tssResponse) {
            String owner = tssResponse.getOwner();
            if (owner != null) {
                k(37, 2);
                byte[] d10 = d(TssOwner.Companion.b(owner).getValue(), 1);
                j(d10.length, 2);
                l(d10);
            }
            String systemMode = tssResponse.getSystemMode();
            if (systemMode != null) {
                k(4, 2);
                byte[] d11 = d(TssSystemMode.Companion.b(systemMode).getValue(), 2);
                j(d11.length, 2);
                l(d11);
            }
            String provisioneeMac = tssResponse.getProvisioneeMac();
            if (provisioneeMac != null) {
                k(15, 2);
                byte[] f10 = f(provisioneeMac);
                j(f10.length, 2);
                l(f10);
            }
            String location = tssResponse.getLocation();
            if (location != null) {
                k(54, 2);
                byte[] bytes = location.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes, "this as java.lang.String).getBytes(charset)");
                j(bytes.length, 2);
                l(bytes);
            }
            String timezone = tssResponse.getTimezone();
            if (timezone != null) {
                k(41, 2);
                byte[] bytes2 = timezone.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
                j(bytes2.length, 2);
                l(bytes2);
            }
            String publicKey = tssResponse.getPublicKey();
            if (publicKey != null) {
                k(39, 2);
                byte[] bytes3 = publicKey.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes3, "this as java.lang.String).getBytes(charset)");
                j(bytes3.length, 2);
                l(bytes3);
            }
        }

        private final void j(int i10, int i11) {
            byte[] d10 = d(i10, i11);
            c(i11);
            System.arraycopy(d10, 0, this.f57300a, this.f57301b, i11);
            this.f57301b += i11;
        }

        private final void k(short s10, int i10) {
            byte[] f10 = com.tplink.libtputility.tlv.b.f(s10);
            c(i10);
            System.arraycopy(f10, 0, this.f57300a, this.f57301b, i10);
            this.f57301b += i10;
        }

        private final void l(byte[] bArr) {
            int length = bArr.length;
            c(bArr.length);
            System.arraycopy(bArr, 0, this.f57300a, this.f57301b, length);
            this.f57301b += length;
        }

        public final void i(@NotNull TssResponse tssResponse) {
            f0.p(tssResponse, "tssResponse");
            g(tssResponse);
            h(tssResponse);
        }
    }

    @Nullable
    public <T> d<T> a(@NotNull com.tplink.libtputility.tlv.a aVar, @NotNull f<T> fVar) {
        f0.p(aVar, "tlv");
        f0.p(fVar, "typeToken");
        if (f0.g(fVar.a(), TssResponse.class)) {
            return new TssResponseAdapter(this, aVar);
        }
        if (f0.g(fVar.a(), TssReport.class)) {
            return new TssReportAdapter(this, aVar);
        }
        return null;
    }
}
