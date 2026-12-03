package p000;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: fc */
/* JADX INFO: loaded from: classes.dex */
public class C0344fc extends yq2 {

    /* JADX INFO: renamed from: h */
    public static final ug1 f3871h;

    /* JADX INFO: renamed from: i */
    public static C0344fc f3872i;

    /* JADX INFO: renamed from: j */
    public static final ReentrantLock f3873j;

    /* JADX INFO: renamed from: k */
    public static final Condition f3874k;

    /* JADX INFO: renamed from: l */
    public static final long f3875l;

    /* JADX INFO: renamed from: m */
    public static final long f3876m;

    /* JADX INFO: renamed from: e */
    public int f3877e;

    /* JADX INFO: renamed from: f */
    public int f3878f = -1;

    /* JADX INFO: renamed from: g */
    public long f3879g;

    static {
        ug1 ug1Var = new ug1((char) 0, 12);
        ug1Var.f12786c = new C0344fc[8];
        f3871h = ug1Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        f3873j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        f3874k = conditionNewCondition;
        f3875l = 60000L;
        f3876m = TimeUnit.MILLISECONDS.toNanos(60000L);
    }

    /* JADX INFO: renamed from: h */
    public final void m3032h() {
        long j = this.f15090c;
        boolean z = this.f15088a;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = f3873j;
            reentrantLock.lock();
            try {
                if (this.f3877e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f3877e = 1;
                po2.m6530A(this);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3033i() {
        ReentrantLock reentrantLock = f3873j;
        reentrantLock.lock();
        try {
            int i = this.f3877e;
            this.f3877e = 0;
            if (i != 1) {
                return i == 2;
            }
            f3871h.m7703p(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo3034j() {
    }
}
