package androidx.datastore.preferences.protobuf;

final class j3 {

    static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ByteString f10649a;

        a(ByteString byteString) {
            this.f10649a = byteString;
        }

        public byte a(int i10) {
            return this.f10649a.byteAt(i10);
        }

        public int size() {
            return this.f10649a.size();
        }
    }

    static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f10650a;

        b(byte[] bArr) {
            this.f10650a = bArr;
        }

        public byte a(int i10) {
            return this.f10650a[i10];
        }

        public int size() {
            return this.f10650a.length;
        }
    }

    private interface c {
        byte a(int i10);

        int size();
    }

    private j3() {
    }

    static String a(ByteString byteString) {
        return b(new a(byteString));
    }

    static String b(c cVar) {
        String str;
        StringBuilder sb2 = new StringBuilder(cVar.size());
        for (int i10 = 0; i10 < cVar.size(); i10++) {
            int a10 = cVar.a(i10);
            if (a10 == 34) {
                str = "\\\"";
            } else if (a10 == 39) {
                str = "\\'";
            } else if (a10 != 92) {
                switch (a10) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (a10 < 32 || a10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((a10 >>> 6) & 3) + 48));
                            sb2.append((char) (((a10 >>> 3) & 7) + 48));
                            a10 = (a10 & 7) + 48;
                        }
                        sb2.append((char) a10);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    static String c(byte[] bArr) {
        return b(new b(bArr));
    }

    static String d(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static String e(String str) {
        return a(ByteString.copyFromUtf8(str));
    }
}
