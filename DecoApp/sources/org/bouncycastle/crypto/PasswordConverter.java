package org.bouncycastle.crypto;

public enum PasswordConverter implements i {
    ASCII {
        public byte[] convert(char[] cArr) {
            return c0.b(cArr);
        }

        public String getType() {
            return "ASCII";
        }
    },
    UTF8 {
        public byte[] convert(char[] cArr) {
            return c0.c(cArr);
        }

        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 {
        public byte[] convert(char[] cArr) {
            return c0.a(cArr);
        }

        public String getType() {
            return "PKCS12";
        }
    }
}
