package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: renamed from: ix */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0474ix {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0511jx f5860a;

    static {
        AbstractC0511jx kq2Var;
        AtomicReference atomicReference = new AtomicReference();
        try {
            kq2Var = (AbstractC0511jx) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(AbstractC0511jx.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            kq2Var = new kq2();
        } catch (Exception e2) {
            C0933v1.m7863j("Storage override failed to initialize", e2);
            return;
        }
        f5860a = kq2Var;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            C0548kx.f6986a.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
