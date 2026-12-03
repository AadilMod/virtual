package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ou1 extends RuntimeException {
    public ou1(Throwable th) {
        super("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th == null ? new NullPointerException() : th);
    }
}
