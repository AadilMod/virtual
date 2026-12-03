package p000;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends AtomicInteger implements xq0, ra0 {

    /* JADX INFO: renamed from: o */
    public static final tq0[] f12924o = new tq0[0];

    /* JADX INFO: renamed from: p */
    public static final tq0[] f12925p = new tq0[0];

    /* JADX INFO: renamed from: a */
    public final AtomicReference f12926a;

    /* JADX INFO: renamed from: b */
    public final int f12927b;

    /* JADX INFO: renamed from: f */
    public volatile Serializable f12931f;

    /* JADX INFO: renamed from: m */
    public int f12932m;

    /* JADX INFO: renamed from: n */
    public volatile dh2 f12933n;

    /* JADX INFO: renamed from: e */
    public final AtomicReference f12930e = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f12928c = new AtomicReference(f12924o);

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f12929d = new AtomicBoolean();

    public uq0(AtomicReference atomicReference, int i) {
        this.f12926a = atomicReference;
        this.f12927b = i;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f12931f == null) {
            this.f12931f = is1.f5811a;
            m7787d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7786b(Object obj, boolean z) {
        int i = 0;
        if (obj != null) {
            is1 is1Var = is1.f5811a;
            tq0[] tq0VarArr = f12925p;
            AtomicReference atomicReference = this.f12928c;
            AtomicReference atomicReference2 = this.f12926a;
            if (obj != is1Var) {
                Throwable th = ((hs1) obj).f5204a;
                while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                }
                tq0[] tq0VarArr2 = (tq0[]) atomicReference.getAndSet(tq0VarArr);
                if (tq0VarArr2.length != 0) {
                    int length = tq0VarArr2.length;
                    while (i < length) {
                        tq0VarArr2[i].f12498a.onError(th);
                        i++;
                    }
                } else {
                    AbstractC0694on.m6246n(th);
                }
                return true;
            }
            if (z) {
                while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                }
                tq0[] tq0VarArr3 = (tq0[]) atomicReference.getAndSet(tq0VarArr);
                int length2 = tq0VarArr3.length;
                while (i < length2) {
                    tq0VarArr3[i].f12498a.mo1794a();
                    i++;
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f12928c;
        Object obj = atomicReference2.get();
        Object obj2 = f12925p;
        if (obj == obj2 || ((tq0[]) atomicReference2.getAndSet(obj2)) == obj2) {
            return;
        }
        do {
            atomicReference = this.f12926a;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        rm2.m7058a(this.f12930e);
    }

    /* JADX INFO: renamed from: d */
    public final void m7787d() {
        boolean z;
        Object objPoll;
        tq0[] tq0VarArr;
        Object objPoll2;
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.f12928c;
        boolean z2 = true;
        tq0[] tq0VarArr2 = (tq0[]) atomicReference.get();
        int iAddAndGet = 1;
        while (true) {
            Object obj = this.f12931f;
            dh2 dh2Var = this.f12933n;
            boolean z3 = (dh2Var == null || dh2Var.isEmpty()) ? z2 : false;
            if (m7786b(obj, z3)) {
                return;
            }
            if (z3) {
                z = z2;
            } else {
                int length = tq0VarArr2.length;
                int i = 0;
                long jMin = Long.MAX_VALUE;
                for (tq0 tq0Var : tq0VarArr2) {
                    long j = tq0Var.get();
                    if (j != Long.MIN_VALUE) {
                        jMin = Math.min(jMin, j - tq0Var.f12500c);
                    } else {
                        i++;
                    }
                }
                long j2 = 1;
                if (length == i) {
                    Object obj2 = this.f12931f;
                    try {
                        objPoll = dh2Var.poll();
                    } catch (Throwable th) {
                        lt2.m5156N(th);
                        ((lm2) this.f12930e.get()).cancel();
                        hs1 hs1Var = new hs1(th);
                        this.f12931f = hs1Var;
                        obj2 = hs1Var;
                        objPoll = null;
                    }
                    if (m7786b(obj2, objPoll == null ? z2 : false)) {
                        return;
                    }
                    if (this.f12932m != z2) {
                        ((lm2) this.f12930e.get()).mo2348d(1L);
                    }
                    z = z2;
                    tq0VarArr = tq0VarArr2;
                } else {
                    int i2 = 0;
                    while (true) {
                        long j3 = i2;
                        if (j3 < jMin) {
                            Object obj3 = this.f12931f;
                            try {
                                objPoll2 = dh2Var.poll();
                            } catch (Throwable th2) {
                                lt2.m5156N(th2);
                                ((lm2) this.f12930e.get()).cancel();
                                hs1 hs1Var2 = new hs1(th2);
                                this.f12931f = hs1Var2;
                                obj3 = hs1Var2;
                                objPoll2 = null;
                            }
                            boolean z4 = objPoll2 == null ? z2 : false;
                            if (m7786b(obj3, z4)) {
                                return;
                            }
                            if (z4) {
                                z3 = z4;
                            } else {
                                int length2 = tq0VarArr2.length;
                                int i3 = 0;
                                boolean z5 = false;
                                while (i3 < length2) {
                                    long j4 = j2;
                                    tq0 tq0Var2 = tq0VarArr2[i3];
                                    long j5 = tq0Var2.get();
                                    if (j5 != Long.MIN_VALUE) {
                                        if (j5 != Long.MAX_VALUE) {
                                            tq0Var2.f12500c += j4;
                                        }
                                        tq0Var2.f12498a.mo603e(objPoll2);
                                    } else {
                                        z5 = true;
                                    }
                                    i3++;
                                    tq0VarArr2 = tq0VarArr2;
                                    j2 = j4;
                                }
                                tq0[] tq0VarArr3 = tq0VarArr2;
                                long j6 = j2;
                                i2++;
                                tq0[] tq0VarArr4 = (tq0[]) atomicReference.get();
                                if (z5 || tq0VarArr4 != tq0VarArr3) {
                                    if (i2 != 0 && this.f12932m != 1) {
                                        ((lm2) this.f12930e.get()).mo2348d(i2);
                                    }
                                    tq0VarArr2 = tq0VarArr4;
                                    z2 = true;
                                } else {
                                    tq0VarArr2 = tq0VarArr3;
                                    z3 = z4;
                                    j2 = j6;
                                    z2 = true;
                                }
                            }
                        }
                        tq0VarArr = tq0VarArr2;
                        if (i2 != 0) {
                            z = true;
                            if (this.f12932m != 1) {
                                ((lm2) this.f12930e.get()).mo2348d(j3);
                            }
                        } else {
                            z = true;
                        }
                        if (jMin == 0 || z3) {
                        }
                        z2 = z;
                    }
                }
                tq0VarArr2 = tq0VarArr;
                z2 = z;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            tq0VarArr2 = (tq0[]) atomicReference.get();
            z2 = z;
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f12932m != 0 || this.f12933n.offer(obj)) {
            m7787d();
        } else {
            onError(new xn1("Prefetch queue is full?!"));
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7059c(this.f12930e, lm2Var)) {
            if (lm2Var instanceof x22) {
                x22 x22Var = (x22) lm2Var;
                int iMo2989q = x22Var.mo2989q(7);
                if (iMo2989q == 1) {
                    this.f12932m = iMo2989q;
                    this.f12933n = x22Var;
                    this.f12931f = is1.f5811a;
                    m7787d();
                    return;
                }
                if (iMo2989q == 2) {
                    this.f12932m = iMo2989q;
                    this.f12933n = x22Var;
                    lm2Var.mo2348d(this.f12927b);
                    return;
                }
            }
            this.f12933n = new yi2(this.f12927b);
            lm2Var.mo2348d(this.f12927b);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7788h() {
        return this.f12928c.get() == f12925p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m7789i(tq0 tq0Var) {
        tq0[] tq0VarArr;
        while (true) {
            AtomicReference atomicReference = this.f12928c;
            tq0[] tq0VarArr2 = (tq0[]) atomicReference.get();
            int length = tq0VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (tq0VarArr2[i].equals(tq0Var)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                tq0VarArr = f12924o;
            } else {
                tq0[] tq0VarArr3 = new tq0[length - 1];
                System.arraycopy(tq0VarArr2, 0, tq0VarArr3, 0, i);
                System.arraycopy(tq0VarArr2, i + 1, tq0VarArr3, i, (length - i) - 1);
                tq0VarArr = tq0VarArr3;
            }
            while (!atomicReference.compareAndSet(tq0VarArr2, tq0VarArr)) {
                if (atomicReference.get() != tq0VarArr2) {
                }
            }
            return;
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f12931f != null) {
            AbstractC0694on.m6246n(th);
        } else {
            this.f12931f = new hs1(th);
            m7787d();
        }
    }
}
