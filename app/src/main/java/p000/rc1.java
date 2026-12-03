package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class rc1 extends AbstractC0256cy implements i60 {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11460o = AtomicIntegerFieldUpdater.newUpdater(rc1.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ i60 f11461c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0256cy f11462d;

    /* JADX INFO: renamed from: e */
    public final int f11463e;

    /* JADX INFO: renamed from: f */
    public final String f11464f;

    /* JADX INFO: renamed from: m */
    public final if1 f11465m;

    /* JADX INFO: renamed from: n */
    public final Object f11466n;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public rc1(AbstractC0256cy abstractC0256cy, int i, String str) {
        i60 i60Var = abstractC0256cy instanceof i60 ? (i60) abstractC0256cy : null;
        this.f11461c = i60Var == null ? t40.f12233a : i60Var;
        this.f11462d = abstractC0256cy;
        this.f11463e = i;
        this.f11464f = str;
        this.f11465m = new if1();
        this.f11466n = new Object();
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: f */
    public final ta0 mo2718f(long j, ar2 ar2Var, InterfaceC1113zx interfaceC1113zx) {
        return this.f11461c.mo2718f(j, ar2Var, interfaceC1113zx);
    }

    @Override // p000.i60
    /* JADX INFO: renamed from: g */
    public final void mo2719g(long j, C0464im c0464im) {
        this.f11461c.mo2719g(j, c0464im);
    }

    @Override // p000.AbstractC0256cy
    public final String toString() {
        String str = this.f11464f;
        if (str != null) {
            return str;
        }
        return this.f11462d + ".limitedParallelism(" + this.f11463e + ')';
    }

    @Override // p000.AbstractC0256cy
    /* JADX INFO: renamed from: w */
    public final void mo1306w(InterfaceC1113zx interfaceC1113zx, Runnable runnable) {
        this.f11465m.m4018a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11460o;
        if (atomicIntegerFieldUpdater.get(this) < this.f11463e) {
            synchronized (this.f11466n) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f11463e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableM6949z = m6949z();
                if (runnableM6949z == null) {
                    return;
                }
                try {
                    gf2.m3367y(this.f11462d, this, new RunnableC0592m3(25, this, runnableM6949z));
                } catch (Throwable th) {
                    f11460o.decrementAndGet(this);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final Runnable m6949z() {
        while (true) {
            Runnable runnable = (Runnable) this.f11465m.m4021d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f11466n) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11460o;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f11465m.m4020c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
