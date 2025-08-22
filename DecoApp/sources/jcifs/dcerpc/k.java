package jcifs.dcerpc;

import jcifs.dcerpc.ndr.NdrException;

public class k {

    public static class a extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90713a;

        /* renamed from: b  reason: collision with root package name */
        public d f90714b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90713a = aVar.e();
            aVar.b(4);
            if (this.f90714b == null) {
                this.f90714b = new d();
            }
            this.f90714b.f90722a = aVar.e();
            this.f90714b.f90723b = (short) aVar.f();
            this.f90714b.f90724c = (short) aVar.f();
            this.f90714b.f90725d = (byte) aVar.g();
            this.f90714b.f90726e = (byte) aVar.g();
            int i10 = aVar.f90961e;
            aVar.a(6);
            d dVar = this.f90714b;
            if (dVar.f90727f == null) {
                dVar.f90727f = new byte[6];
            }
            jcifs.dcerpc.ndr.a i11 = aVar.i(i10);
            for (int i12 = 0; i12 < 6; i12++) {
                this.f90714b.f90727f[i12] = (byte) i11.g();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90713a);
            d dVar = this.f90714b;
            if (dVar != null) {
                aVar.k(dVar.f90722a);
                aVar.m(this.f90714b.f90723b);
                aVar.m(this.f90714b.f90724c);
                aVar.n(this.f90714b.f90725d);
                aVar.n(this.f90714b.f90726e);
                int i10 = aVar.f90961e;
                aVar.a(6);
                jcifs.dcerpc.ndr.a i11 = aVar.i(i10);
                for (int i12 = 0; i12 < 6; i12++) {
                    i11.n(this.f90714b.f90727f[i12]);
                }
                return;
            }
            throw new NdrException(NdrException.NO_NULL_REF);
        }
    }

    public static class b extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public byte f90715a;

        /* renamed from: b  reason: collision with root package name */
        public byte f90716b;

        /* renamed from: c  reason: collision with root package name */
        public byte[] f90717c;

        /* renamed from: d  reason: collision with root package name */
        public int[] f90718d;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            int e10 = aVar.e();
            this.f90715a = (byte) aVar.g();
            this.f90716b = (byte) aVar.g();
            int i10 = aVar.f90961e;
            aVar.a(6);
            int i11 = aVar.f90961e;
            aVar.a(e10 * 4);
            if (this.f90717c == null) {
                this.f90717c = new byte[6];
            }
            jcifs.dcerpc.ndr.a i12 = aVar.i(i10);
            for (int i13 = 0; i13 < 6; i13++) {
                this.f90717c[i13] = (byte) i12.g();
            }
            if (this.f90718d == null) {
                if (e10 < 0 || e10 > 65535) {
                    throw new NdrException(NdrException.INVALID_CONFORMANCE);
                }
                this.f90718d = new int[e10];
            }
            jcifs.dcerpc.ndr.a i14 = i12.i(i11);
            for (int i15 = 0; i15 < e10; i15++) {
                this.f90718d[i15] = i14.e();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            byte b10 = this.f90716b;
            aVar.k(b10);
            aVar.n(this.f90715a);
            aVar.n(this.f90716b);
            int i10 = aVar.f90961e;
            aVar.a(6);
            int i11 = aVar.f90961e;
            aVar.a(b10 * 4);
            jcifs.dcerpc.ndr.a i12 = aVar.i(i10);
            for (int i13 = 0; i13 < 6; i13++) {
                i12.n(this.f90717c[i13]);
            }
            jcifs.dcerpc.ndr.a i14 = i12.i(i11);
            for (int i15 = 0; i15 < b10; i15++) {
                i14.k(this.f90718d[i15]);
            }
        }
    }

    public static class c extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public short f90719a;

        /* renamed from: b  reason: collision with root package name */
        public short f90720b;

        /* renamed from: c  reason: collision with root package name */
        public short[] f90721c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90719a = (short) aVar.f();
            this.f90720b = (short) aVar.f();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                aVar2.e();
                int e11 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e11 * 2);
                if (this.f90721c == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90721c = new short[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e11; i12++) {
                    this.f90721c[i12] = (short) i11.f();
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90719a);
            aVar.m(this.f90720b);
            aVar.l(this.f90721c, 1);
            if (this.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90719a / 2;
                aVar2.k(this.f90720b / 2);
                aVar2.k(0);
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 2);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    i12.m(this.f90721c[i13]);
                }
            }
        }
    }

    public static class d extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90722a;

        /* renamed from: b  reason: collision with root package name */
        public short f90723b;

        /* renamed from: c  reason: collision with root package name */
        public short f90724c;

        /* renamed from: d  reason: collision with root package name */
        public byte f90725d;

        /* renamed from: e  reason: collision with root package name */
        public byte f90726e;

        /* renamed from: f  reason: collision with root package name */
        public byte[] f90727f;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90722a = aVar.e();
            this.f90723b = (short) aVar.f();
            this.f90724c = (short) aVar.f();
            this.f90725d = (byte) aVar.g();
            this.f90726e = (byte) aVar.g();
            int i10 = aVar.f90961e;
            aVar.a(6);
            if (this.f90727f == null) {
                this.f90727f = new byte[6];
            }
            jcifs.dcerpc.ndr.a i11 = aVar.i(i10);
            for (int i12 = 0; i12 < 6; i12++) {
                this.f90727f[i12] = (byte) i11.g();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90722a);
            aVar.m(this.f90723b);
            aVar.m(this.f90724c);
            aVar.n(this.f90725d);
            aVar.n(this.f90726e);
            int i10 = aVar.f90961e;
            aVar.a(6);
            jcifs.dcerpc.ndr.a i11 = aVar.i(i10);
            for (int i12 = 0; i12 < 6; i12++) {
                i11.n(this.f90727f[i12]);
            }
        }
    }
}
