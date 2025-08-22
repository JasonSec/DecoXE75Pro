package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.SessionConfig;
import java.util.List;

final class i extends SessionConfig.e {

    /* renamed from: b  reason: collision with root package name */
    private final DeferrableSurface f4254b;

    /* renamed from: c  reason: collision with root package name */
    private final List<DeferrableSurface> f4255c;

    /* renamed from: d  reason: collision with root package name */
    private final String f4256d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4257e;

    static final class b extends SessionConfig.e.a {

        /* renamed from: a  reason: collision with root package name */
        private DeferrableSurface f4258a;

        /* renamed from: b  reason: collision with root package name */
        private List<DeferrableSurface> f4259b;

        /* renamed from: c  reason: collision with root package name */
        private String f4260c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f4261d;

        b() {
        }

        public SessionConfig.e a() {
            String str = "";
            if (this.f4258a == null) {
                str = str + " surface";
            }
            if (this.f4259b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f4261d == null) {
                str = str + " surfaceGroupId";
            }
            if (str.isEmpty()) {
                return new i(this.f4258a, this.f4259b, this.f4260c, this.f4261d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public SessionConfig.e.a b(@Nullable String str) {
            this.f4260c = str;
            return this;
        }

        public SessionConfig.e.a c(List<DeferrableSurface> list) {
            if (list != null) {
                this.f4259b = list;
                return this;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }

        public SessionConfig.e.a d(DeferrableSurface deferrableSurface) {
            if (deferrableSurface != null) {
                this.f4258a = deferrableSurface;
                return this;
            }
            throw new NullPointerException("Null surface");
        }

        public SessionConfig.e.a e(int i10) {
            this.f4261d = Integer.valueOf(i10);
            return this;
        }
    }

    private i(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, @Nullable String str, int i10) {
        this.f4254b = deferrableSurface;
        this.f4255c = list;
        this.f4256d = str;
        this.f4257e = i10;
    }

    @Nullable
    public String b() {
        return this.f4256d;
    }

    @NonNull
    public List<DeferrableSurface> c() {
        return this.f4255c;
    }

    @NonNull
    public DeferrableSurface d() {
        return this.f4254b;
    }

    public int e() {
        return this.f4257e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
        r1 = r4.f4256d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.core.impl.SessionConfig.e
            r2 = 0
            if (r1 == 0) goto L_0x0043
            androidx.camera.core.impl.SessionConfig$e r5 = (androidx.camera.core.impl.SessionConfig.e) r5
            androidx.camera.core.impl.DeferrableSurface r1 = r4.f4254b
            androidx.camera.core.impl.DeferrableSurface r3 = r5.d()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0041
            java.util.List<androidx.camera.core.impl.DeferrableSurface> r1 = r4.f4255c
            java.util.List r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0041
            java.lang.String r1 = r4.f4256d
            if (r1 != 0) goto L_0x002e
            java.lang.String r1 = r5.b()
            if (r1 != 0) goto L_0x0041
            goto L_0x0038
        L_0x002e:
            java.lang.String r3 = r5.b()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0041
        L_0x0038:
            int r1 = r4.f4257e
            int r5 = r5.e()
            if (r1 != r5) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r0 = r2
        L_0x0042:
            return r0
        L_0x0043:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.i.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int hashCode = (((this.f4254b.hashCode() ^ 1000003) * 1000003) ^ this.f4255c.hashCode()) * 1000003;
        String str = this.f4256d;
        return ((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f4257e;
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f4254b + ", sharedSurfaces=" + this.f4255c + ", physicalCameraId=" + this.f4256d + ", surfaceGroupId=" + this.f4257e + "}";
    }
}
