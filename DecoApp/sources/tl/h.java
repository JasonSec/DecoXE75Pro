package tl;

public interface h {
    String getUserDomain();

    boolean isAnonymous();

    boolean isGuest();

    <T extends h> T unwrap(Class<T> cls);
}
