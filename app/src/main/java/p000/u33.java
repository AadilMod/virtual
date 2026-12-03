package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class u33 {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f12639a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f12634b = AtomicReferenceFieldUpdater.newUpdater(u33.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f12638f = AbstractC0310ef.f3478a.objectFieldOffset(u33.class.getDeclaredField("lastScheduledTask$volatile"));

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12635c = AtomicIntegerFieldUpdater.newUpdater(u33.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12636d = AtomicIntegerFieldUpdater.newUpdater(u33.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12637e = AtomicIntegerFieldUpdater.newUpdater(u33.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final np2 m7623a(np2 np2Var) {
        f12634b.getClass();
        np2 np2Var2 = (np2) AbstractC0310ef.f3478a.getAndSetObject(this, f12638f, np2Var);
        if (np2Var2 == null) {
            return null;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12635c;
        if (atomicIntegerFieldUpdater.get(this) - f12636d.get(this) == 127) {
            return np2Var2;
        }
        if (np2Var2.f8640b) {
            f12637e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f12639a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, np2Var2);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m7624b() {
        f12634b.getClass();
        Object objectVolatile = AbstractC0310ef.f3478a.getObjectVolatile(this, f12638f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12636d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f12635c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m7625c(oy0 oy0Var) {
        f12634b.getClass();
        np2 np2Var = (np2) AbstractC0310ef.f3478a.getAndSetObject(this, f12638f, (Object) null);
        if (np2Var != null) {
            oy0Var.m4018a(np2Var);
        }
        while (true) {
            np2 np2VarM7627e = m7627e();
            if (np2VarM7627e == null) {
                return;
            } else {
                oy0Var.m4018a(np2VarM7627e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final np2 m7626d() {
        f12634b.getClass();
        np2 np2Var = (np2) AbstractC0310ef.f3478a.getAndSetObject(this, f12638f, (Object) null);
        return np2Var == null ? m7627e() : np2Var;
    }

    /* JADX INFO: renamed from: e */
    public final np2 m7627e() {
        np2 np2Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12636d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - f12635c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (np2Var = (np2) this.f12639a.getAndSet(i2, null)) != null) {
                if (np2Var.f8640b) {
                    f12637e.decrementAndGet(this);
                }
                return np2Var;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final np2 m7628f() {
        u33 u33Var;
        while (true) {
            f12634b.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f12638f;
            np2 np2Var = (np2) unsafe.getObjectVolatile(this, j);
            if (np2Var == null || !np2Var.f8640b) {
                break;
            }
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                u33Var = this;
                if (unsafe2.compareAndSwapObject(u33Var, f12638f, np2Var, (Object) null)) {
                    return np2Var;
                }
                if (unsafe2.getObjectVolatile(u33Var, j) != np2Var) {
                    break;
                }
                this = u33Var;
            }
            this = u33Var;
        }
        u33 u33Var2 = this;
        int i = f12636d.get(u33Var2);
        int i2 = f12635c.get(u33Var2);
        while (i != i2 && f12637e.get(u33Var2) != 0) {
            i2--;
            np2 np2VarM7629g = u33Var2.m7629g(i2, true);
            if (np2VarM7629g != null) {
                return np2VarM7629g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final np2 m7629g(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.f12639a;
        np2 np2Var = (np2) atomicReferenceArray.get(i2);
        if (np2Var != null && np2Var.f8640b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, np2Var, null)) {
                if (atomicReferenceArray.get(i2) != np2Var) {
                }
            }
            if (z) {
                f12637e.decrementAndGet(this);
            }
            return np2Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final long m7630h(int i, w52 w52Var) {
        u33 u33Var;
        while (true) {
            f12634b.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f12638f;
            np2 np2Var = (np2) unsafe.getObjectVolatile(this, j);
            if (np2Var == null) {
                return -2L;
            }
            if (((np2Var.f8640b ? 1 : 2) & i) == 0) {
                return -2L;
            }
            qp2.f11098f.getClass();
            long jNanoTime = System.nanoTime() - np2Var.f8639a;
            long j2 = qp2.f11094b;
            if (jNanoTime < j2) {
                return j2 - jNanoTime;
            }
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                u33Var = this;
                if (unsafe2.compareAndSwapObject(u33Var, f12638f, np2Var, (Object) null)) {
                    w52Var.f13714a = np2Var;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(u33Var, j) != np2Var) {
                    break;
                }
                this = u33Var;
            }
            this = u33Var;
        }
    }
}
