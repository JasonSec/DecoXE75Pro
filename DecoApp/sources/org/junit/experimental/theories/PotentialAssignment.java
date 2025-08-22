package org.junit.experimental.theories;

public abstract class PotentialAssignment {

    public static class CouldNotGenerateValueException extends Exception {
        private static final long serialVersionUID = 1;

        public CouldNotGenerateValueException() {
        }

        public CouldNotGenerateValueException(Throwable th2) {
            super(th2);
        }
    }

    static class a extends PotentialAssignment {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f103262a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f103263b;

        a(Object obj, String str) {
            this.f103262a = obj;
            this.f103263b = str;
        }

        public String b() {
            String str;
            Object obj = this.f103262a;
            if (obj == null) {
                str = "null";
            } else {
                try {
                    str = String.format("\"%s\"", new Object[]{obj});
                } catch (Throwable th2) {
                    str = String.format("[toString() threw %s: %s]", new Object[]{th2.getClass().getSimpleName(), th2.getMessage()});
                }
            }
            return String.format("%s <from %s>", new Object[]{str, this.f103263b});
        }

        public Object c() {
            return this.f103262a;
        }

        public String toString() {
            return String.format("[%s]", new Object[]{this.f103262a});
        }
    }

    public static PotentialAssignment a(String str, Object obj) {
        return new a(obj, str);
    }

    public abstract String b() throws CouldNotGenerateValueException;

    public abstract Object c() throws CouldNotGenerateValueException;
}
