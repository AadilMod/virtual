package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class if1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5497a = AtomicReferenceFieldUpdater.newUpdater(if1.class, Object.class, "_cur$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ long f5498b = AbstractC0310ef.f3478a.objectFieldOffset(if1.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new kf1(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m4018a(Runnable runnable) {
        if1 if1Var;
        while (true) {
            f5497a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5498b;
            kf1 kf1Var = (kf1) unsafe.getObjectVolatile(this, j);
            int iM4773a = kf1Var.m4773a(runnable);
            if (iM4773a == 0) {
                return true;
            }
            if (iM4773a == 1) {
                kf1 kf1VarM4776d = kf1Var.m4776d();
                while (true) {
                    Unsafe unsafe2 = AbstractC0310ef.f3478a;
                    if1Var = this;
                    if (unsafe2.compareAndSwapObject(if1Var, f5498b, kf1Var, kf1VarM4776d) || unsafe2.getObjectVolatile(if1Var, j) != kf1Var) {
                        break;
                    }
                    this = if1Var;
                }
            } else {
                if (iM4773a == 2) {
                    return false;
                }
                if1Var = this;
            }
            this = if1Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4019b() {
        if1 if1Var;
        while (true) {
            f5497a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5498b;
            kf1 kf1Var = (kf1) unsafe.getObjectVolatile(this, j);
            if (kf1Var.m4775c()) {
                return;
            }
            kf1 kf1VarM4776d = kf1Var.m4776d();
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                if1Var = this;
                if (unsafe2.compareAndSwapObject(if1Var, f5498b, kf1Var, kf1VarM4776d) || unsafe2.getObjectVolatile(if1Var, j) != kf1Var) {
                    break;
                } else {
                    this = if1Var;
                }
            }
            this = if1Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m4020c() {
        f5497a.getClass();
        kf1 kf1Var = (kf1) AbstractC0310ef.f3478a.getObjectVolatile(this, f5498b);
        kf1Var.getClass();
        long j = kf1.f6761f.get(kf1Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    /* JADX INFO: renamed from: d */
    public final Object m4021d() {
        if1 if1Var;
        while (true) {
            f5497a.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j = f5498b;
            kf1 kf1Var = (kf1) unsafe.getObjectVolatile(this, j);
            Object objM4777e = kf1Var.m4777e();
            if (objM4777e != kf1.f6762g) {
                return objM4777e;
            }
            kf1 kf1VarM4776d = kf1Var.m4776d();
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                if1Var = this;
                if (unsafe2.compareAndSwapObject(if1Var, f5498b, kf1Var, kf1VarM4776d) || unsafe2.getObjectVolatile(if1Var, j) != kf1Var) {
                    break;
                }
                this = if1Var;
            }
            this = if1Var;
        }
    }
}
