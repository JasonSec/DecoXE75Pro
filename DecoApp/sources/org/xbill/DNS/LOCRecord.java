package org.xbill.DNS;

import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import org.xbill.DNS.Tokenizer;

public class LOCRecord extends Record {
    private static final long serialVersionUID = 9058224788126750409L;

    /* renamed from: w2  reason: collision with root package name */
    private static NumberFormat f103652w2;

    /* renamed from: w3  reason: collision with root package name */
    private static NumberFormat f103653w3;
    private long altitude;
    private long hPrecision;
    private long latitude;
    private long longitude;
    private long size;
    private long vPrecision;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f103652w2 = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        f103653w3 = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(3);
    }

    LOCRecord() {
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LOCRecord(Name name, int i10, long j10, double d10, double d11, double d12, double d13, double d14, double d15) {
        super(name, 29, i10, j10);
        this.latitude = (long) ((d10 * 3600.0d * 1000.0d) + 2.147483648E9d);
        this.longitude = (long) ((3600.0d * d11 * 1000.0d) + 2.147483648E9d);
        this.altitude = (long) ((d12 + 100000.0d) * 100.0d);
        this.size = (long) (d13 * 100.0d);
        this.hPrecision = (long) (d14 * 100.0d);
        this.vPrecision = (long) (d15 * 100.0d);
    }

    private long parseDouble(Tokenizer tokenizer, String str, boolean z10, long j10, long j11, long j12) throws IOException {
        Tokenizer.Token token = tokenizer.get();
        if (!token.isEOL()) {
            String str2 = token.value;
            if (str2.length() > 1 && str2.charAt(str2.length() - 1) == 'm') {
                str2 = str2.substring(0, str2.length() - 1);
            }
            try {
                long parseFixedPoint = (long) (parseFixedPoint(str2) * 100.0d);
                if (parseFixedPoint >= j10 && parseFixedPoint <= j11) {
                    return parseFixedPoint;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid LOC ");
                stringBuffer.append(str);
                throw tokenizer.exception(stringBuffer.toString());
            } catch (NumberFormatException unused) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Invalid LOC ");
                stringBuffer2.append(str);
                throw tokenizer.exception(stringBuffer2.toString());
            }
        } else if (!z10) {
            tokenizer.unget();
            return j12;
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Invalid LOC ");
            stringBuffer3.append(str);
            throw tokenizer.exception(stringBuffer3.toString());
        }
    }

    private double parseFixedPoint(String str) {
        if (str.matches("^-?\\d+$")) {
            return (double) Integer.parseInt(str);
        }
        if (str.matches("^-?\\d+\\.\\d*$")) {
            String[] split = str.split("\\.");
            double parseInt = (double) Integer.parseInt(split[0]);
            double parseInt2 = (double) Integer.parseInt(split[1]);
            if (parseInt < 0.0d) {
                parseInt2 *= -1.0d;
            }
            return parseInt + (parseInt2 / Math.pow(10.0d, (double) split[1].length()));
        }
        throw new NumberFormatException();
    }

    private static long parseLOCformat(int i10) throws WireParseException {
        long j10 = (long) (i10 >> 4);
        int i11 = i10 & 15;
        if (j10 > 9 || i11 > 9) {
            throw new WireParseException("Invalid LOC Encoding");
        }
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return j10;
            }
            j10 *= 10;
            i11 = i12;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long parsePosition(org.xbill.DNS.Tokenizer r18, java.lang.String r19) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "latitude"
            boolean r2 = r1.equals(r2)
            int r3 = r18.getUInt16()
            r4 = 180(0xb4, float:2.52E-43)
            java.lang.String r5 = "Invalid LOC "
            if (r3 > r4) goto L_0x00ea
            r4 = 90
            if (r3 <= r4) goto L_0x001a
            if (r2 != 0) goto L_0x00ea
        L_0x001a:
            java.lang.String r4 = r18.getString()
            r6 = 0
            r7 = 0
            int r9 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x007d }
            if (r9 < 0) goto L_0x0062
            r10 = 59
            if (r9 > r10) goto L_0x0062
            java.lang.String r4 = r18.getString()     // Catch:{ NumberFormatException -> 0x005f }
            r10 = r17
            double r11 = r10.parseFixedPoint(r4)     // Catch:{ NumberFormatException -> 0x0080 }
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x0044
            r7 = 4633641066610819072(0x404e000000000000, double:60.0)
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x0044
            java.lang.String r4 = r18.getString()     // Catch:{ NumberFormatException -> 0x005d }
            goto L_0x0081
        L_0x0044:
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch:{ NumberFormatException -> 0x005d }
            r7.<init>()     // Catch:{ NumberFormatException -> 0x005d }
            r7.append(r5)     // Catch:{ NumberFormatException -> 0x005d }
            r7.append(r1)     // Catch:{ NumberFormatException -> 0x005d }
            java.lang.String r8 = " seconds"
            r7.append(r8)     // Catch:{ NumberFormatException -> 0x005d }
            java.lang.String r7 = r7.toString()     // Catch:{ NumberFormatException -> 0x005d }
            org.xbill.DNS.TextParseException r7 = r0.exception(r7)     // Catch:{ NumberFormatException -> 0x005d }
            throw r7     // Catch:{ NumberFormatException -> 0x005d }
        L_0x005d:
            r7 = r11
            goto L_0x0080
        L_0x005f:
            r10 = r17
            goto L_0x0080
        L_0x0062:
            r10 = r17
            java.lang.StringBuffer r11 = new java.lang.StringBuffer     // Catch:{ NumberFormatException -> 0x0080 }
            r11.<init>()     // Catch:{ NumberFormatException -> 0x0080 }
            r11.append(r5)     // Catch:{ NumberFormatException -> 0x0080 }
            r11.append(r1)     // Catch:{ NumberFormatException -> 0x0080 }
            java.lang.String r12 = " minutes"
            r11.append(r12)     // Catch:{ NumberFormatException -> 0x0080 }
            java.lang.String r11 = r11.toString()     // Catch:{ NumberFormatException -> 0x0080 }
            org.xbill.DNS.TextParseException r11 = r0.exception(r11)     // Catch:{ NumberFormatException -> 0x0080 }
            throw r11     // Catch:{ NumberFormatException -> 0x0080 }
        L_0x007d:
            r10 = r17
            r9 = r6
        L_0x0080:
            r11 = r7
        L_0x0081:
            int r7 = r4.length()
            r8 = 1
            if (r7 != r8) goto L_0x00d6
            long r7 = (long) r9
            long r13 = (long) r3
            r15 = 60
            long r13 = r13 * r15
            long r7 = r7 + r13
            long r7 = r7 * r15
            double r7 = (double) r7
            double r11 = r11 + r7
            r7 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r11 = r11 * r7
            long r7 = (long) r11
            char r3 = r4.charAt(r6)
            char r3 = java.lang.Character.toUpperCase(r3)
            if (r2 == 0) goto L_0x00a6
            r4 = 83
            if (r3 == r4) goto L_0x00ac
        L_0x00a6:
            if (r2 != 0) goto L_0x00ae
            r4 = 87
            if (r3 != r4) goto L_0x00ae
        L_0x00ac:
            long r7 = -r7
            goto L_0x00cf
        L_0x00ae:
            if (r2 == 0) goto L_0x00b4
            r4 = 78
            if (r3 != r4) goto L_0x00bb
        L_0x00b4:
            if (r2 != 0) goto L_0x00cf
            r2 = 69
            if (r3 != r2) goto L_0x00bb
            goto L_0x00cf
        L_0x00bb:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            org.xbill.DNS.TextParseException r0 = r0.exception(r1)
            throw r0
        L_0x00cf:
            r0 = 2147483648(0x80000000, double:1.0609978955E-314)
            long r7 = r7 + r0
            return r7
        L_0x00d6:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            org.xbill.DNS.TextParseException r0 = r0.exception(r1)
            throw r0
        L_0x00ea:
            r10 = r17
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = " degrees"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            org.xbill.DNS.TextParseException r0 = r0.exception(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.LOCRecord.parsePosition(org.xbill.DNS.Tokenizer, java.lang.String):long");
    }

    private String positionToString(long j10, char c10, char c11) {
        StringBuffer stringBuffer = new StringBuffer();
        long j11 = j10 - 2147483648L;
        if (j11 < 0) {
            j11 = -j11;
            c10 = c11;
        }
        stringBuffer.append(j11 / 3600000);
        long j12 = j11 % 3600000;
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(j12 / 60000);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        StringBuffer stringBuffer2 = stringBuffer;
        renderFixedPoint(stringBuffer2, f103653w3, j12 % 60000, 1000);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(c10);
        return stringBuffer.toString();
    }

    private void renderFixedPoint(StringBuffer stringBuffer, NumberFormat numberFormat, long j10, long j11) {
        stringBuffer.append(j10 / j11);
        long j12 = j10 % j11;
        if (j12 != 0) {
            stringBuffer.append(b.f17338h);
            stringBuffer.append(numberFormat.format(j12));
        }
    }

    private int toLOCformat(long j10) {
        byte b10 = 0;
        while (j10 > 9) {
            b10 = (byte) (b10 + 1);
            j10 /= 10;
        }
        return (int) ((j10 << 4) + ((long) b10));
    }

    public double getAltitude() {
        return ((double) (this.altitude - 10000000)) / 100.0d;
    }

    public double getHPrecision() {
        return ((double) this.hPrecision) / 100.0d;
    }

    public double getLatitude() {
        return ((double) (this.latitude - 2147483648L)) / 3600000.0d;
    }

    public double getLongitude() {
        return ((double) (this.longitude - 2147483648L)) / 3600000.0d;
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new LOCRecord();
    }

    public double getSize() {
        return ((double) this.size) / 100.0d;
    }

    public double getVPrecision() {
        return ((double) this.vPrecision) / 100.0d;
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.latitude = parsePosition(tokenizer, "latitude");
        this.longitude = parsePosition(tokenizer, "longitude");
        this.altitude = parseDouble(tokenizer, "altitude", true, -10000000, 4284967295L, 0) + 10000000;
        Tokenizer tokenizer2 = tokenizer;
        this.size = parseDouble(tokenizer2, "size", false, 0, 9000000000L, 100);
        this.hPrecision = parseDouble(tokenizer2, "horizontal precision", false, 0, 9000000000L, 1000000);
        this.vPrecision = parseDouble(tokenizer2, "vertical precision", false, 0, 9000000000L, 1000);
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        if (dNSInput.readU8() == 0) {
            this.size = parseLOCformat(dNSInput.readU8());
            this.hPrecision = parseLOCformat(dNSInput.readU8());
            this.vPrecision = parseLOCformat(dNSInput.readU8());
            this.latitude = dNSInput.readU32();
            this.longitude = dNSInput.readU32();
            this.altitude = dNSInput.readU32();
            return;
        }
        throw new WireParseException("Invalid LOC version");
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(positionToString(this.latitude, 'N', 'S'));
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(positionToString(this.longitude, 'E', 'W'));
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        StringBuffer stringBuffer2 = stringBuffer;
        renderFixedPoint(stringBuffer2, f103652w2, this.altitude - 10000000, 100);
        stringBuffer.append("m ");
        renderFixedPoint(stringBuffer2, f103652w2, this.size, 100);
        stringBuffer.append("m ");
        renderFixedPoint(stringBuffer2, f103652w2, this.hPrecision, 100);
        stringBuffer.append("m ");
        renderFixedPoint(stringBuffer2, f103652w2, this.vPrecision, 100);
        stringBuffer.append("m");
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeU8(0);
        dNSOutput.writeU8(toLOCformat(this.size));
        dNSOutput.writeU8(toLOCformat(this.hPrecision));
        dNSOutput.writeU8(toLOCformat(this.vPrecision));
        dNSOutput.writeU32(this.latitude);
        dNSOutput.writeU32(this.longitude);
        dNSOutput.writeU32(this.altitude);
    }
}
