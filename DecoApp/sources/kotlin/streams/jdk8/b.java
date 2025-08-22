package kotlin.streams.jdk8;

import java.util.Iterator;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007\u001a\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002*\u00020\u0004H\u0007\u001a\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002*\u00020\u0007H\u0007\u001a\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002*\u00020\nH\u0007\u001a\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007\u001a\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007\u001a\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e*\u00020\u0004H\u0007\u001a\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000e*\u00020\u0007H\u0007\u001a\u0012\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e*\u00020\nH\u0007¨\u0006\u0013"}, d2 = {"T", "Ljava/util/stream/Stream;", "Lkotlin/sequences/m;", "e", "Ljava/util/stream/IntStream;", "", "c", "Ljava/util/stream/LongStream;", "", "d", "Ljava/util/stream/DoubleStream;", "", "b", "f", "", "k", "i", "j", "h", "kotlin-stdlib-jdk8"}, k = 2, mv = {1, 7, 1}, pn = "kotlin.streams")
@JvmName(name = "StreamsKt")
public final class b {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements m<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Stream f92838a;

        public a(Stream stream) {
            this.f92838a = stream;
        }

        @NotNull
        public Iterator<T> iterator() {
            Iterator<T> it2 = this.f92838a.iterator();
            f0.o(it2, "iterator()");
            return it2;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    /* renamed from: kotlin.streams.jdk8.b$b  reason: collision with other inner class name */
    public static final class C0581b implements m<Integer> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IntStream f92839a;

        public C0581b(IntStream intStream) {
            this.f92839a = intStream;
        }

        @NotNull
        public Iterator<Integer> iterator() {
            PrimitiveIterator.OfInt it2 = this.f92839a.iterator();
            f0.o(it2, "iterator()");
            return it2;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class c implements m<Long> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongStream f92840a;

        public c(LongStream longStream) {
            this.f92840a = longStream;
        }

        @NotNull
        public Iterator<Long> iterator() {
            PrimitiveIterator.OfLong it2 = this.f92840a.iterator();
            f0.o(it2, "iterator()");
            return it2;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class d implements m<Double> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DoubleStream f92841a;

        public d(DoubleStream doubleStream) {
            this.f92841a = doubleStream;
        }

        @NotNull
        public Iterator<Double> iterator() {
            PrimitiveIterator.OfDouble it2 = this.f92841a.iterator();
            f0.o(it2, "iterator()");
            return it2;
        }
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final m<Double> b(@NotNull DoubleStream doubleStream) {
        f0.p(doubleStream, "<this>");
        return new d(doubleStream);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final m<Integer> c(@NotNull IntStream intStream) {
        f0.p(intStream, "<this>");
        return new C0581b(intStream);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final m<Long> d(@NotNull LongStream longStream) {
        f0.p(longStream, "<this>");
        return new c(longStream);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final <T> m<T> e(@NotNull Stream<T> stream) {
        f0.p(stream, "<this>");
        return new a(stream);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final <T> Stream<T> f(@NotNull m<? extends T> mVar) {
        f0.p(mVar, "<this>");
        Stream<T> stream = StreamSupport.stream(new a(mVar), 16, false);
        f0.o(stream, "stream({ Spliterators.sp…literator.ORDERED, false)");
        return stream;
    }

    /* access modifiers changed from: private */
    public static final Spliterator g(m mVar) {
        f0.p(mVar, "$this_asStream");
        return Spliterators.spliteratorUnknownSize(mVar.iterator(), 16);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final List<Double> h(@NotNull DoubleStream doubleStream) {
        f0.p(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        f0.o(array, "toArray()");
        return m.p(array);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final List<Integer> i(@NotNull IntStream intStream) {
        f0.p(intStream, "<this>");
        int[] array = intStream.toArray();
        f0.o(array, "toArray()");
        return m.r(array);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final List<Long> j(@NotNull LongStream longStream) {
        f0.p(longStream, "<this>");
        long[] array = longStream.toArray();
        f0.o(array, "toArray()");
        return m.s(array);
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final <T> List<T> k(@NotNull Stream<T> stream) {
        f0.p(stream, "<this>");
        Object collect = stream.collect(Collectors.toList());
        f0.o(collect, "collect(Collectors.toList<T>())");
        return (List) collect;
    }
}
