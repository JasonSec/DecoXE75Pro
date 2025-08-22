package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

final class HpackHuffmanEncoder {
    /* access modifiers changed from: private */
    public final int[] codes;
    private final EncodeProcessor encodeProcessor;
    private final EncodedLengthProcessor encodedLengthProcessor;
    /* access modifiers changed from: private */
    public final byte[] lengths;

    private final class EncodeProcessor implements ByteProcessor {
        private long current;

        /* renamed from: n  reason: collision with root package name */
        private int f87885n;
        ByteBuf out;

        private EncodeProcessor() {
        }

        /* access modifiers changed from: package-private */
        public void end() {
            try {
                int i10 = this.f87885n;
                if (i10 > 0) {
                    long j10 = (this.current << (8 - i10)) | ((long) (255 >>> i10));
                    this.current = j10;
                    this.out.writeByte((int) j10);
                }
            } finally {
                this.out = null;
                this.current = 0;
                this.f87885n = 0;
            }
        }

        public boolean process(byte b10) {
            byte b11 = b10 & 255;
            byte b12 = HpackHuffmanEncoder.this.lengths[b11];
            long j10 = this.current << b12;
            this.current = j10;
            this.current = j10 | ((long) HpackHuffmanEncoder.this.codes[b11]);
            this.f87885n += b12;
            while (true) {
                int i10 = this.f87885n;
                if (i10 < 8) {
                    return true;
                }
                int i11 = i10 - 8;
                this.f87885n = i11;
                this.out.writeByte((int) (this.current >> i11));
            }
        }
    }

    private final class EncodedLengthProcessor implements ByteProcessor {
        private long len;

        private EncodedLengthProcessor() {
        }

        /* access modifiers changed from: package-private */
        public int length() {
            return (int) ((this.len + 7) >> 3);
        }

        public boolean process(byte b10) {
            this.len += (long) HpackHuffmanEncoder.this.lengths[b10 & 255];
            return true;
        }

        /* access modifiers changed from: package-private */
        public void reset() {
            this.len = 0;
        }
    }

    HpackHuffmanEncoder() {
        this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }

    private HpackHuffmanEncoder(int[] iArr, byte[] bArr) {
        this.encodedLengthProcessor = new EncodedLengthProcessor();
        this.encodeProcessor = new EncodeProcessor();
        this.codes = iArr;
        this.lengths = bArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void encodeSlowPath(io.netty.buffer.ByteBuf r8, java.lang.CharSequence r9) {
        /*
            r7 = this;
            r0 = 0
            r2 = 0
            r3 = r2
        L_0x0004:
            int r4 = r9.length()
            r5 = 255(0xff, float:3.57E-43)
            if (r2 >= r4) goto L_0x0031
            char r4 = r9.charAt(r2)
            byte r4 = io.netty.util.AsciiString.c2b(r4)
            r4 = r4 & r5
            int[] r5 = r7.codes
            r5 = r5[r4]
            byte[] r6 = r7.lengths
            byte r4 = r6[r4]
            long r0 = r0 << r4
            long r5 = (long) r5
            long r0 = r0 | r5
            int r3 = r3 + r4
        L_0x0021:
            r4 = 8
            if (r3 < r4) goto L_0x002e
            int r3 = r3 + -8
            long r4 = r0 >> r3
            int r4 = (int) r4
            r8.writeByte(r4)
            goto L_0x0021
        L_0x002e:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0031:
            if (r3 <= 0) goto L_0x003e
            int r9 = 8 - r3
            long r0 = r0 << r9
            int r9 = r5 >>> r3
            long r2 = (long) r9
            long r0 = r0 | r2
            int r9 = (int) r0
            r8.writeByte(r9)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HpackHuffmanEncoder.encodeSlowPath(io.netty.buffer.ByteBuf, java.lang.CharSequence):void");
    }

    private int getEncodedLengthSlowPath(CharSequence charSequence) {
        long j10 = 0;
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            j10 += (long) this.lengths[AsciiString.c2b(charSequence.charAt(i10)) & 255];
        }
        return (int) ((j10 + 7) >> 3);
    }

    public void encode(ByteBuf byteBuf, CharSequence charSequence) {
        ObjectUtil.checkNotNull(byteBuf, "out");
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            try {
                EncodeProcessor encodeProcessor2 = this.encodeProcessor;
                encodeProcessor2.out = byteBuf;
                asciiString.forEachByte(encodeProcessor2);
            } catch (Exception e10) {
                PlatformDependent.throwException(e10);
            } catch (Throwable th2) {
                this.encodeProcessor.end();
                throw th2;
            }
            this.encodeProcessor.end();
            return;
        }
        encodeSlowPath(byteBuf, charSequence);
    }

    /* access modifiers changed from: package-private */
    public int getEncodedLength(CharSequence charSequence) {
        if (!(charSequence instanceof AsciiString)) {
            return getEncodedLengthSlowPath(charSequence);
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            this.encodedLengthProcessor.reset();
            asciiString.forEachByte(this.encodedLengthProcessor);
            return this.encodedLengthProcessor.length();
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }
}
