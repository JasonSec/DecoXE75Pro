package kotlin.io;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lkotlin/io/m;", "Lkotlin/sequences/m;", "", "", "iterator", "Ljava/io/BufferedReader;", "a", "Ljava/io/BufferedReader;", "reader", "<init>", "(Ljava/io/BufferedReader;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class m implements kotlin.sequences.m<String> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final BufferedReader f92458a;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"kotlin/io/m$a", "", "", "", "hasNext", "a", "Ljava/lang/String;", "nextValue", "b", "Z", "done", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<String>, hm.a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f92459a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f92460b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ m f92461c;

        a(m mVar) {
            this.f92461c = mVar;
        }

        @NotNull
        /* renamed from: a */
        public String next() {
            if (hasNext()) {
                String str = this.f92459a;
                this.f92459a = null;
                f0.m(str);
                return str;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            if (this.f92459a == null && !this.f92460b) {
                String readLine = this.f92461c.f92458a.readLine();
                this.f92459a = readLine;
                if (readLine == null) {
                    this.f92460b = true;
                }
            }
            return this.f92459a != null;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(@NotNull BufferedReader bufferedReader) {
        f0.p(bufferedReader, "reader");
        this.f92458a = bufferedReader;
    }

    @NotNull
    public Iterator<String> iterator() {
        return new a(this);
    }
}
