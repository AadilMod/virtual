package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: yh */
/* JADX INFO: loaded from: classes.dex */
public final class C1060yh extends lt2 implements jt1 {

    /* JADX INFO: renamed from: w */
    public static final Object[] f14969w = new Object[0];

    /* JADX INFO: renamed from: x */
    public static final C1023xh[] f14970x = new C1023xh[0];

    /* JADX INFO: renamed from: y */
    public static final C1023xh[] f14971y = new C1023xh[0];

    /* JADX INFO: renamed from: q */
    public final AtomicReference f14972q;

    /* JADX INFO: renamed from: r */
    public final AtomicReference f14973r;

    /* JADX INFO: renamed from: s */
    public final Lock f14974s;

    /* JADX INFO: renamed from: t */
    public final Lock f14975t;

    /* JADX INFO: renamed from: u */
    public final AtomicReference f14976u;

    /* JADX INFO: renamed from: v */
    public long f14977v;

    public C1060yh() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f14974s = reentrantReadWriteLock.readLock();
        this.f14975t = reentrantReadWriteLock.writeLock();
        this.f14973r = new AtomicReference(f14970x);
        this.f14972q = new AtomicReference();
        this.f14976u = new AtomicReference();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lt2
    /* JADX INFO: renamed from: L */
    public final void mo2391L(jt1 jt1Var) {
        d10 d10Var;
        Object obj;
        C1023xh c1023xh = new C1023xh(jt1Var, this);
        jt1Var.mo723b(c1023xh);
        AtomicReference atomicReference = this.f14973r;
        while (true) {
            C1023xh[] c1023xhArr = (C1023xh[]) atomicReference.get();
            if (c1023xhArr == f14971y) {
                Throwable th = (Throwable) this.f14976u.get();
                if (th == kh0.f6786a) {
                    jt1Var.mo722a();
                    return;
                } else {
                    jt1Var.onError(th);
                    return;
                }
            }
            int length = c1023xhArr.length;
            C1023xh[] c1023xhArr2 = new C1023xh[length + 1];
            System.arraycopy(c1023xhArr, 0, c1023xhArr2, 0, length);
            c1023xhArr2[length] = c1023xh;
            do {
                if (atomicReference.compareAndSet(c1023xhArr, c1023xhArr2)) {
                    if (c1023xh.f14411m) {
                        m8862Q(c1023xh);
                        return;
                    }
                    if (c1023xh.f14411m) {
                        return;
                    }
                    synchronized (c1023xh) {
                        try {
                            if (c1023xh.f14411m) {
                                return;
                            }
                            if (c1023xh.f14407c) {
                                return;
                            }
                            C1060yh c1060yh = c1023xh.f14406b;
                            Lock lock = c1060yh.f14974s;
                            lock.lock();
                            c1023xh.f14412n = c1060yh.f14977v;
                            Object obj2 = c1060yh.f14972q.get();
                            lock.unlock();
                            c1023xh.f14408d = obj2 != null;
                            c1023xh.f14407c = true;
                            if (obj2 == null || c1023xh.test(obj2)) {
                                return;
                            }
                            while (!c1023xh.f14411m) {
                                synchronized (c1023xh) {
                                    try {
                                        d10Var = c1023xh.f14409e;
                                        if (d10Var == null) {
                                            c1023xh.f14408d = false;
                                            return;
                                        }
                                        c1023xh.f14409e = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                for (Object[] objArr = (Object[]) d10Var.f2810c; objArr != null; objArr = objArr[4]) {
                                    for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                                        if (c1023xh.test(obj)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == c1023xhArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m8862Q(C1023xh c1023xh) {
        C1023xh[] c1023xhArr;
        while (true) {
            AtomicReference atomicReference = this.f14973r;
            C1023xh[] c1023xhArr2 = (C1023xh[]) atomicReference.get();
            int length = c1023xhArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (c1023xhArr2[i] == c1023xh) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                c1023xhArr = f14970x;
            } else {
                C1023xh[] c1023xhArr3 = new C1023xh[length - 1];
                System.arraycopy(c1023xhArr2, 0, c1023xhArr3, 0, i);
                System.arraycopy(c1023xhArr2, i + 1, c1023xhArr3, i, (length - i) - 1);
                c1023xhArr = c1023xhArr3;
            }
            while (!atomicReference.compareAndSet(c1023xhArr2, c1023xhArr)) {
                if (atomicReference.get() != c1023xhArr2) {
                }
            }
            return;
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: a */
    public final void mo722a() {
        AtomicReference atomicReference;
        C1042y c1042y = kh0.f6786a;
        do {
            atomicReference = this.f14976u;
            if (atomicReference.compareAndSet(null, c1042y)) {
                AtomicReference atomicReference2 = this.f14973r;
                C1023xh[] c1023xhArr = f14971y;
                C1023xh[] c1023xhArr2 = (C1023xh[]) atomicReference2.getAndSet(c1023xhArr);
                is1 is1Var = is1.f5811a;
                if (c1023xhArr2 != c1023xhArr) {
                    Lock lock = this.f14975t;
                    lock.lock();
                    this.f14977v++;
                    this.f14972q.lazySet(is1Var);
                    lock.unlock();
                }
                for (C1023xh c1023xh : c1023xhArr2) {
                    c1023xh.m8557a(is1Var, this.f14977v);
                }
                return;
            }
        } while (atomicReference.get() == null);
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: b */
    public final void mo723b(ra0 ra0Var) {
        if (this.f14976u.get() != null) {
            ra0Var.mo724c();
        }
    }

    @Override // p000.jt1
    /* JADX INFO: renamed from: e */
    public final void mo725e(Object obj) {
        xk1.m8604v(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f14976u.get() != null) {
            return;
        }
        Lock lock = this.f14975t;
        lock.lock();
        this.f14977v++;
        this.f14972q.lazySet(obj);
        lock.unlock();
        for (C1023xh c1023xh : (C1023xh[]) this.f14973r.get()) {
            c1023xh.m8557a(obj, this.f14977v);
        }
    }

    @Override // p000.jt1
    public final void onError(Throwable th) {
        AtomicReference atomicReference;
        xk1.m8604v(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        do {
            atomicReference = this.f14976u;
            if (atomicReference.compareAndSet(null, th)) {
                hs1 hs1Var = new hs1(th);
                AtomicReference atomicReference2 = this.f14973r;
                C1023xh[] c1023xhArr = f14971y;
                C1023xh[] c1023xhArr2 = (C1023xh[]) atomicReference2.getAndSet(c1023xhArr);
                if (c1023xhArr2 != c1023xhArr) {
                    Lock lock = this.f14975t;
                    lock.lock();
                    this.f14977v++;
                    this.f14972q.lazySet(hs1Var);
                    lock.unlock();
                }
                for (C1023xh c1023xh : c1023xhArr2) {
                    c1023xh.m8557a(hs1Var, this.f14977v);
                }
                return;
            }
        } while (atomicReference.get() == null);
        AbstractC0694on.m6246n(th);
    }
}
