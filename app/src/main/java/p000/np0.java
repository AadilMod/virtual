package p000;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class np0 extends mp0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8631c = 1;

    /* JADX INFO: renamed from: d */
    public Throwable f8632d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f8633e;

    /* JADX INFO: renamed from: f */
    public final AtomicInteger f8634f;

    /* JADX INFO: renamed from: m */
    public final Object f8635m;

    public np0(xq0 xq0Var, int i) {
        super(xq0Var);
        this.f8635m = new zi2(i);
        this.f8634f = new AtomicInteger();
    }

    @Override // p000.mp0
    /* JADX INFO: renamed from: c */
    public final void mo5402c() {
        switch (this.f8631c) {
            case 0:
                m5666g();
                break;
            default:
                m5666g();
                break;
        }
    }

    @Override // p000.mp0
    /* JADX INFO: renamed from: e */
    public final void mo5403e() {
        switch (this.f8631c) {
            case 0:
                if (this.f8634f.getAndIncrement() == 0) {
                    ((zi2) this.f8635m).clear();
                }
                break;
            default:
                if (this.f8634f.getAndIncrement() == 0) {
                    ((AtomicReference) this.f8635m).lazySet(null);
                }
                break;
        }
    }

    @Override // p000.mp0
    /* JADX INFO: renamed from: f */
    public final boolean mo5404f(Throwable th) {
        switch (this.f8631c) {
            case 0:
                if (this.f8633e || this.f7964b.m2243d()) {
                    return false;
                }
                this.f8632d = th;
                this.f8633e = true;
                m5666g();
                return true;
            default:
                if (this.f8633e || this.f7964b.m2243d()) {
                    return false;
                }
                this.f8632d = th;
                this.f8633e = true;
                m5666g();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0101  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00eb A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final void m5666g() {
        boolean z;
        Throwable th;
        boolean z2;
        boolean z3;
        Throwable th2;
        switch (this.f8631c) {
            case 0:
                if (this.f8634f.getAndIncrement() == 0) {
                    xq0 xq0Var = this.f7963a;
                    zi2 zi2Var = (zi2) this.f8635m;
                    int iAddAndGet = 1;
                    do {
                        long j = get();
                        for (long j2 = 0; j2 != j; j2++) {
                            if (this.f7964b.m2243d()) {
                                zi2Var.clear();
                            } else {
                                boolean z4 = this.f8633e;
                                Object objPoll = zi2Var.poll();
                                boolean z5 = objPoll == null;
                                if (z4 && z5) {
                                    Throwable th3 = this.f8632d;
                                    if (th3 != null) {
                                        m5401b(th3);
                                    } else {
                                        m5400a();
                                    }
                                } else if (z5) {
                                    if (j2 == j) {
                                        if (this.f7964b.m2243d()) {
                                            zi2Var.clear();
                                        } else {
                                            z = this.f8633e;
                                            boolean zIsEmpty = zi2Var.isEmpty();
                                            if (z && zIsEmpty) {
                                                th = this.f8632d;
                                                if (th != null) {
                                                    m5401b(th);
                                                } else {
                                                    m5400a();
                                                }
                                            }
                                        }
                                    }
                                    if (j2 != 0) {
                                        f40.m2949t(this, j2);
                                    }
                                    iAddAndGet = this.f8634f.addAndGet(-iAddAndGet);
                                } else {
                                    xq0Var.mo603e(objPoll);
                                }
                            }
                            break;
                        }
                        if (j2 == j) {
                            if (this.f7964b.m2243d()) {
                                zi2Var.clear();
                            } else {
                                z = this.f8633e;
                                boolean zIsEmpty2 = zi2Var.isEmpty();
                                if (z) {
                                    th = this.f8632d;
                                    if (th != null) {
                                        m5401b(th);
                                    } else {
                                        m5400a();
                                    }
                                }
                            }
                        }
                        if (j2 != 0) {
                            f40.m2949t(this, j2);
                        }
                        iAddAndGet = this.f8634f.addAndGet(-iAddAndGet);
                        break;
                    } while (iAddAndGet != 0);
                }
                break;
            default:
                if (this.f8634f.getAndIncrement() == 0) {
                    xq0 xq0Var2 = this.f7963a;
                    AtomicReference atomicReference = (AtomicReference) this.f8635m;
                    int iAddAndGet2 = 1;
                    do {
                        long j3 = get();
                        for (long j4 = 0; j4 != j3; j4++) {
                            if (this.f7964b.m2243d()) {
                                atomicReference.lazySet(null);
                            } else {
                                boolean z6 = this.f8633e;
                                Object andSet = atomicReference.getAndSet(null);
                                boolean z7 = andSet == null;
                                if (z6 && z7) {
                                    Throwable th4 = this.f8632d;
                                    if (th4 != null) {
                                        m5401b(th4);
                                    } else {
                                        m5400a();
                                    }
                                } else if (z7) {
                                    if (j4 == j3) {
                                        if (this.f7964b.m2243d()) {
                                            atomicReference.lazySet(null);
                                        } else {
                                            z2 = this.f8633e;
                                            if (atomicReference.get() == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z2 && z3) {
                                                th2 = this.f8632d;
                                                if (th2 != null) {
                                                    m5401b(th2);
                                                } else {
                                                    m5400a();
                                                }
                                            }
                                        }
                                    }
                                    if (j4 != 0) {
                                        f40.m2949t(this, j4);
                                    }
                                    iAddAndGet2 = this.f8634f.addAndGet(-iAddAndGet2);
                                } else {
                                    xq0Var2.mo603e(andSet);
                                }
                            }
                            break;
                        }
                        if (j4 == j3) {
                            if (this.f7964b.m2243d()) {
                                atomicReference.lazySet(null);
                            } else {
                                z2 = this.f8633e;
                                if (atomicReference.get() == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2) {
                                    th2 = this.f8632d;
                                    if (th2 != null) {
                                        m5401b(th2);
                                    } else {
                                        m5400a();
                                    }
                                }
                            }
                        }
                        if (j4 != 0) {
                            f40.m2949t(this, j4);
                        }
                        iAddAndGet2 = this.f8634f.addAndGet(-iAddAndGet2);
                        break;
                    } while (iAddAndGet2 != 0);
                }
                break;
        }
    }

    public np0(xq0 xq0Var) {
        super(xq0Var);
        this.f8635m = new AtomicReference();
        this.f8634f = new AtomicInteger();
    }
}
