package org.xbill.DNS;

import androidx.camera.core.CameraInfo;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.xbill.DNS.utils.base16;
import org.xbill.DNS.utils.base32;
import org.xbill.DNS.utils.base64;

public class Tokenizer {
    public static final int COMMENT = 5;
    public static final int EOF = 0;
    public static final int EOL = 1;
    public static final int IDENTIFIER = 3;
    public static final int QUOTED_STRING = 4;
    public static final int WHITESPACE = 2;
    private static String delim = " \t\n;()\"";
    private static String quotes = "\"";
    private Token current;
    private String delimiters;
    private String filename;
    private PushbackInputStream is;
    private int line;
    private int multiline;
    private boolean quoting;

    /* renamed from: sb  reason: collision with root package name */
    private StringBuffer f103655sb;
    private boolean ungottenToken;
    private boolean wantClose;

    public static class Token {
        public int type;
        public String value;

        private Token() {
            this.type = -1;
            this.value = null;
        }

        /* access modifiers changed from: private */
        public Token set(int i10, StringBuffer stringBuffer) {
            if (i10 >= 0) {
                this.type = i10;
                this.value = stringBuffer == null ? null : stringBuffer.toString();
                return this;
            }
            throw new IllegalArgumentException();
        }

        public boolean isEOL() {
            int i10 = this.type;
            return i10 == 1 || i10 == 0;
        }

        public boolean isString() {
            int i10 = this.type;
            return i10 == 3 || i10 == 4;
        }

        public String toString() {
            StringBuffer stringBuffer;
            String str;
            int i10 = this.type;
            if (i10 == 0) {
                return "<eof>";
            }
            if (i10 == 1) {
                return "<eol>";
            }
            if (i10 == 2) {
                return "<whitespace>";
            }
            if (i10 == 3) {
                stringBuffer = new StringBuffer();
                str = "<identifier: ";
            } else if (i10 == 4) {
                stringBuffer = new StringBuffer();
                str = "<quoted_string: ";
            } else if (i10 != 5) {
                return CameraInfo.f3601a;
            } else {
                stringBuffer = new StringBuffer();
                str = "<comment: ";
            }
            stringBuffer.append(str);
            stringBuffer.append(this.value);
            stringBuffer.append(">");
            return stringBuffer.toString();
        }
    }

    static class TokenizerException extends TextParseException {
        String message;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public TokenizerException(java.lang.String r2, int r3, java.lang.String r4) {
            /*
                r1 = this;
                java.lang.StringBuffer r0 = new java.lang.StringBuffer
                r0.<init>()
                r0.append(r2)
                java.lang.String r2 = ":"
                r0.append(r2)
                r0.append(r3)
                java.lang.String r2 = ": "
                r0.append(r2)
                r0.append(r4)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                r1.message = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Tokenizer.TokenizerException.<init>(java.lang.String, int, java.lang.String):void");
        }

        public String getBaseMessage() {
            return this.message;
        }
    }

    public Tokenizer(File file) throws FileNotFoundException {
        this((InputStream) new FileInputStream(file));
        this.wantClose = true;
        this.filename = file.getName();
    }

    public Tokenizer(InputStream inputStream) {
        this.is = new PushbackInputStream(!(inputStream instanceof BufferedInputStream) ? new BufferedInputStream(inputStream) : inputStream, 2);
        this.ungottenToken = false;
        this.multiline = 0;
        this.quoting = false;
        this.delimiters = delim;
        this.current = new Token();
        this.f103655sb = new StringBuffer();
        this.filename = "<none>";
        this.line = 1;
    }

    public Tokenizer(String str) {
        this((InputStream) new ByteArrayInputStream(str.getBytes()));
    }

    private String _getIdentifier(String str) throws IOException {
        Token token = get();
        if (token.type == 3) {
            return token.value;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("expected ");
        stringBuffer.append(str);
        throw exception(stringBuffer.toString());
    }

    private void checkUnbalancedParens() throws TextParseException {
        if (this.multiline > 0) {
            throw exception("unbalanced parentheses");
        }
    }

    private int getChar() throws IOException {
        int read = this.is.read();
        if (read == 13) {
            int read2 = this.is.read();
            if (read2 != 10) {
                this.is.unread(read2);
            }
            read = 10;
        }
        if (read == 10) {
            this.line++;
        }
        return read;
    }

    private String remainingStrings() throws IOException {
        StringBuffer stringBuffer = null;
        while (true) {
            Token token = get();
            if (!token.isString()) {
                break;
            }
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer();
            }
            stringBuffer.append(token.value);
        }
        unget();
        if (stringBuffer == null) {
            return null;
        }
        return stringBuffer.toString();
    }

    private int skipWhitespace() throws IOException {
        int i10;
        int i11 = 0;
        while (true) {
            i10 = getChar();
            if (i10 == 32 || i10 == 9 || (i10 == 10 && this.multiline > 0)) {
                i11++;
            }
        }
        ungetChar(i10);
        return i11;
    }

    private void ungetChar(int i10) throws IOException {
        if (i10 != -1) {
            this.is.unread(i10);
            if (i10 == 10) {
                this.line--;
            }
        }
    }

    public void close() {
        if (this.wantClose) {
            try {
                this.is.close();
            } catch (IOException unused) {
            }
        }
    }

    public TextParseException exception(String str) {
        return new TokenizerException(this.filename, this.line, str);
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        close();
    }

    public Token get() throws IOException {
        return get(false, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x00fa A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.xbill.DNS.Tokenizer.Token get(boolean r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r9.ungottenToken
            r1 = 5
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0020
            r9.ungottenToken = r4
            org.xbill.DNS.Tokenizer$Token r0 = r9.current
            int r5 = r0.type
            if (r5 != r2) goto L_0x0013
            if (r10 == 0) goto L_0x0020
            return r0
        L_0x0013:
            if (r5 != r1) goto L_0x0018
            if (r11 == 0) goto L_0x0020
            return r0
        L_0x0018:
            if (r5 != r3) goto L_0x001f
            int r10 = r9.line
            int r10 = r10 + r3
            r9.line = r10
        L_0x001f:
            return r0
        L_0x0020:
            int r0 = r9.skipWhitespace()
            r5 = 0
            if (r0 <= 0) goto L_0x0030
            if (r10 == 0) goto L_0x0030
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r2, r5)
            return r10
        L_0x0030:
            java.lang.StringBuffer r10 = r9.f103655sb
            r10.setLength(r4)
            r10 = 3
        L_0x0036:
            int r0 = r9.getChar()
            r2 = 10
            r6 = -1
            if (r0 == r6) goto L_0x0074
            java.lang.String r7 = r9.delimiters
            int r7 = r7.indexOf(r0)
            if (r7 == r6) goto L_0x0048
            goto L_0x0074
        L_0x0048:
            r7 = 92
            if (r0 != r7) goto L_0x005f
            int r0 = r9.getChar()
            if (r0 == r6) goto L_0x0058
            java.lang.StringBuffer r2 = r9.f103655sb
            r2.append(r7)
            goto L_0x006d
        L_0x0058:
            java.lang.String r10 = "unterminated escape sequence"
            org.xbill.DNS.TextParseException r10 = r9.exception(r10)
            throw r10
        L_0x005f:
            boolean r6 = r9.quoting
            if (r6 == 0) goto L_0x006d
            if (r0 == r2) goto L_0x0066
            goto L_0x006d
        L_0x0066:
            java.lang.String r10 = "newline in quoted string"
            org.xbill.DNS.TextParseException r10 = r9.exception(r10)
            throw r10
        L_0x006d:
            java.lang.StringBuffer r2 = r9.f103655sb
            char r0 = (char) r0
            r2.append(r0)
            goto L_0x0036
        L_0x0074:
            if (r0 != r6) goto L_0x0099
            boolean r11 = r9.quoting
            if (r11 != 0) goto L_0x0092
            java.lang.StringBuffer r11 = r9.f103655sb
            int r11 = r11.length()
            if (r11 != 0) goto L_0x0089
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r4, r5)
            return r10
        L_0x0089:
            org.xbill.DNS.Tokenizer$Token r11 = r9.current
            java.lang.StringBuffer r0 = r9.f103655sb
            org.xbill.DNS.Tokenizer$Token r10 = r11.set(r10, r0)
            return r10
        L_0x0092:
            java.lang.String r10 = "EOF in quoted string"
            org.xbill.DNS.TextParseException r10 = r9.exception(r10)
            throw r10
        L_0x0099:
            java.lang.StringBuffer r7 = r9.f103655sb
            int r7 = r7.length()
            r8 = 4
            if (r7 != 0) goto L_0x012f
            if (r10 == r8) goto L_0x012f
            r7 = 40
            if (r0 != r7) goto L_0x00b1
            int r0 = r9.multiline
            int r0 = r0 + r3
        L_0x00ab:
            r9.multiline = r0
        L_0x00ad:
            r9.skipWhitespace()
            goto L_0x0036
        L_0x00b1:
            r7 = 41
            if (r0 != r7) goto L_0x00c3
            int r0 = r9.multiline
            if (r0 <= 0) goto L_0x00bc
            int r0 = r0 + -1
            goto L_0x00ab
        L_0x00bc:
            java.lang.String r10 = "invalid close parenthesis"
            org.xbill.DNS.TextParseException r10 = r9.exception(r10)
            throw r10
        L_0x00c3:
            r7 = 34
            if (r0 != r7) goto L_0x00db
            boolean r0 = r9.quoting
            if (r0 != 0) goto L_0x00d4
            r9.quoting = r3
            java.lang.String r10 = quotes
            r9.delimiters = r10
            r10 = r8
            goto L_0x0036
        L_0x00d4:
            r9.quoting = r4
            java.lang.String r0 = delim
            r9.delimiters = r0
            goto L_0x00ad
        L_0x00db:
            if (r0 != r2) goto L_0x00e4
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r3, r5)
            return r10
        L_0x00e4:
            r7 = 59
            if (r0 != r7) goto L_0x0129
        L_0x00e8:
            int r0 = r9.getChar()
            if (r0 == r2) goto L_0x00f8
            if (r0 != r6) goto L_0x00f1
            goto L_0x00f8
        L_0x00f1:
            java.lang.StringBuffer r7 = r9.f103655sb
            char r0 = (char) r0
            r7.append(r0)
            goto L_0x00e8
        L_0x00f8:
            if (r11 == 0) goto L_0x0106
            r9.ungetChar(r0)
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            java.lang.StringBuffer r11 = r9.f103655sb
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r1, r11)
            return r10
        L_0x0106:
            if (r0 != r6) goto L_0x0114
            if (r10 == r8) goto L_0x0114
            r9.checkUnbalancedParens()
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r4, r5)
            return r10
        L_0x0114:
            int r0 = r9.multiline
            if (r0 <= 0) goto L_0x0122
            r9.skipWhitespace()
            java.lang.StringBuffer r0 = r9.f103655sb
            r0.setLength(r4)
            goto L_0x0036
        L_0x0122:
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r3, r5)
            return r10
        L_0x0129:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        L_0x012f:
            r9.ungetChar(r0)
            java.lang.StringBuffer r11 = r9.f103655sb
            int r11 = r11.length()
            if (r11 != 0) goto L_0x0146
            if (r10 == r8) goto L_0x0146
            r9.checkUnbalancedParens()
            org.xbill.DNS.Tokenizer$Token r10 = r9.current
            org.xbill.DNS.Tokenizer$Token r10 = r10.set(r4, r5)
            return r10
        L_0x0146:
            org.xbill.DNS.Tokenizer$Token r11 = r9.current
            java.lang.StringBuffer r0 = r9.f103655sb
            org.xbill.DNS.Tokenizer$Token r10 = r11.set(r10, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Tokenizer.get(boolean, boolean):org.xbill.DNS.Tokenizer$Token");
    }

    public InetAddress getAddress(int i10) throws IOException {
        try {
            return Address.getByAddress(_getIdentifier("an address"), i10);
        } catch (UnknownHostException e10) {
            throw exception(e10.getMessage());
        }
    }

    public byte[] getAddressBytes(int i10) throws IOException {
        String _getIdentifier = _getIdentifier("an address");
        byte[] byteArray = Address.toByteArray(_getIdentifier, i10);
        if (byteArray != null) {
            return byteArray;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid address: ");
        stringBuffer.append(_getIdentifier);
        throw exception(stringBuffer.toString());
    }

    public byte[] getBase32String(base32 base32) throws IOException {
        byte[] fromString = base32.fromString(_getIdentifier("a base32 string"));
        if (fromString != null) {
            return fromString;
        }
        throw exception("invalid base32 encoding");
    }

    public byte[] getBase64() throws IOException {
        return getBase64(false);
    }

    public byte[] getBase64(boolean z10) throws IOException {
        String remainingStrings = remainingStrings();
        if (remainingStrings != null) {
            byte[] fromString = base64.fromString(remainingStrings);
            if (fromString != null) {
                return fromString;
            }
            throw exception("invalid base64 encoding");
        } else if (!z10) {
            return null;
        } else {
            throw exception("expected base64 encoded string");
        }
    }

    public void getEOL() throws IOException {
        int i10 = get().type;
        if (i10 != 1 && i10 != 0) {
            throw exception("expected EOL or EOF");
        }
    }

    public byte[] getHex() throws IOException {
        return getHex(false);
    }

    public byte[] getHex(boolean z10) throws IOException {
        String remainingStrings = remainingStrings();
        if (remainingStrings != null) {
            byte[] fromString = base16.fromString(remainingStrings);
            if (fromString != null) {
                return fromString;
            }
            throw exception("invalid hex encoding");
        } else if (!z10) {
            return null;
        } else {
            throw exception("expected hex encoded string");
        }
    }

    public byte[] getHexString() throws IOException {
        byte[] fromString = base16.fromString(_getIdentifier("a hex string"));
        if (fromString != null) {
            return fromString;
        }
        throw exception("invalid hex encoding");
    }

    public String getIdentifier() throws IOException {
        return _getIdentifier("an identifier");
    }

    public long getLong() throws IOException {
        String _getIdentifier = _getIdentifier("an integer");
        if (Character.isDigit(_getIdentifier.charAt(0))) {
            try {
                return Long.parseLong(_getIdentifier);
            } catch (NumberFormatException unused) {
                throw exception("expected an integer");
            }
        } else {
            throw exception("expected an integer");
        }
    }

    public Name getName(Name name) throws IOException {
        try {
            Name fromString = Name.fromString(_getIdentifier("a name"), name);
            if (fromString.isAbsolute()) {
                return fromString;
            }
            throw new RelativeNameException(fromString);
        } catch (TextParseException e10) {
            throw exception(e10.getMessage());
        }
    }

    public String getString() throws IOException {
        Token token = get();
        if (token.isString()) {
            return token.value;
        }
        throw exception("expected a string");
    }

    public long getTTL() throws IOException {
        try {
            return TTL.parseTTL(_getIdentifier("a TTL value"));
        } catch (NumberFormatException unused) {
            throw exception("expected a TTL value");
        }
    }

    public long getTTLLike() throws IOException {
        try {
            return TTL.parse(_getIdentifier("a TTL-like value"), false);
        } catch (NumberFormatException unused) {
            throw exception("expected a TTL-like value");
        }
    }

    public int getUInt16() throws IOException {
        long j10 = getLong();
        if (j10 >= 0 && j10 <= 65535) {
            return (int) j10;
        }
        throw exception("expected an 16 bit unsigned integer");
    }

    public long getUInt32() throws IOException {
        long j10 = getLong();
        if (j10 >= 0 && j10 <= 4294967295L) {
            return j10;
        }
        throw exception("expected an 32 bit unsigned integer");
    }

    public int getUInt8() throws IOException {
        long j10 = getLong();
        if (j10 >= 0 && j10 <= 255) {
            return (int) j10;
        }
        throw exception("expected an 8 bit unsigned integer");
    }

    public void unget() {
        if (!this.ungottenToken) {
            if (this.current.type == 1) {
                this.line--;
            }
            this.ungottenToken = true;
            return;
        }
        throw new IllegalStateException("Cannot unget multiple tokens");
    }
}
