package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class kh0 {

    /* JADX INFO: renamed from: a */
    public static final C1042y f6786a = new C1042y("No further exceptions", 1);

    /* JADX INFO: renamed from: a */
    public static boolean m4780a(AtomicReference atomicReference, Throwable th) {
        while (true) {
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 == f6786a) {
                return false;
            }
            Throwable c1036xu = th2 == null ? th : new C1036xu(th2, th);
            while (!atomicReference.compareAndSet(th2, c1036xu)) {
                if (atomicReference.get() != th2) {
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Throwable m4781b(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        C1042y c1042y = f6786a;
        return th != c1042y ? (Throwable) atomicReference.getAndSet(c1042y) : th;
    }

    /* JADX INFO: renamed from: c */
    public static RuntimeException m4782c(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
