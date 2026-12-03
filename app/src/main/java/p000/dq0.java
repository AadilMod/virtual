package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class dq0 extends AtomicInteger implements xq0, lm2 {

    /* JADX INFO: renamed from: w */
    public static final cq0[] f3134w = new cq0[0];

    /* JADX INFO: renamed from: x */
    public static final cq0[] f3135x = new cq0[0];

    /* JADX INFO: renamed from: a */
    public final xq0 f3136a;

    /* JADX INFO: renamed from: b */
    public final ku0 f3137b;

    /* JADX INFO: renamed from: c */
    public final int f3138c;

    /* JADX INFO: renamed from: d */
    public final int f3139d;

    /* JADX INFO: renamed from: e */
    public volatile ch2 f3140e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f3141f;

    /* JADX INFO: renamed from: m */
    public final C0455ic f3142m = new C0455ic();

    /* JADX INFO: renamed from: n */
    public volatile boolean f3143n;

    /* JADX INFO: renamed from: o */
    public final AtomicReference f3144o;

    /* JADX INFO: renamed from: p */
    public final AtomicLong f3145p;

    /* JADX INFO: renamed from: q */
    public lm2 f3146q;

    /* JADX INFO: renamed from: r */
    public long f3147r;

    /* JADX INFO: renamed from: s */
    public long f3148s;

    /* JADX INFO: renamed from: t */
    public int f3149t;

    /* JADX INFO: renamed from: u */
    public int f3150u;

    /* JADX INFO: renamed from: v */
    public final int f3151v;

    public dq0(xq0 xq0Var, po2 po2Var, int i, int i2) {
        AtomicReference atomicReference = new AtomicReference();
        this.f3144o = atomicReference;
        this.f3145p = new AtomicLong();
        this.f3136a = xq0Var;
        this.f3137b = po2Var;
        this.f3138c = i;
        this.f3139d = i2;
        this.f3151v = Math.max(1, i >> 1);
        atomicReference.lazySet(f3134w);
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: a */
    public final void mo1794a() {
        if (this.f3141f) {
            return;
        }
        this.f3141f = true;
        m2347c();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2346b() {
        if (this.f3143n) {
            ch2 ch2Var = this.f3140e;
            if (ch2Var != null) {
                ch2Var.clear();
                return true;
            }
        } else {
            if (this.f3142m.get() == null) {
                return false;
            }
            ch2 ch2Var2 = this.f3140e;
            if (ch2Var2 != null) {
                ch2Var2.clear();
            }
            C0455ic c0455ic = this.f3142m;
            c0455ic.getClass();
            Throwable thM4781b = kh0.m4781b(c0455ic);
            if (thM4781b != kh0.f6786a) {
                this.f3136a.onError(thM4781b);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m2347c() {
        if (getAndIncrement() == 0) {
            m2349h();
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        ch2 ch2Var;
        cq0[] cq0VarArr;
        if (this.f3143n) {
            return;
        }
        this.f3143n = true;
        this.f3146q.cancel();
        AtomicReference atomicReference = this.f3144o;
        cq0[] cq0VarArr2 = (cq0[]) atomicReference.get();
        cq0[] cq0VarArr3 = f3135x;
        if (cq0VarArr2 != cq0VarArr3 && (cq0VarArr = (cq0[]) atomicReference.getAndSet(cq0VarArr3)) != cq0VarArr3) {
            for (cq0 cq0Var : cq0VarArr) {
                cq0Var.getClass();
                rm2.m7058a(cq0Var);
            }
            C0455ic c0455ic = this.f3142m;
            c0455ic.getClass();
            Throwable thM4781b = kh0.m4781b(c0455ic);
            if (thM4781b != null && thM4781b != kh0.f6786a) {
                AbstractC0694on.m6246n(thM4781b);
            }
        }
        if (getAndIncrement() != 0 || (ch2Var = this.f3140e) == null) {
            return;
        }
        ch2Var.clear();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j)) {
            f40.m2921b(this.f3145p, j);
            m2347c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        if (this.f3141f) {
            return;
        }
        try {
            Object objApply = this.f3137b.apply(obj);
            xk1.m8604v(objApply, "The mapper returned a null Publisher");
            r12 r12Var = (r12) objApply;
            if (r12Var instanceof Callable) {
                try {
                    Object objCall = ((Callable) r12Var).call();
                    if (objCall == null) {
                        if (this.f3138c == Integer.MAX_VALUE || this.f3143n) {
                            return;
                        }
                        int i = this.f3150u + 1;
                        this.f3150u = i;
                        int i2 = this.f3151v;
                        if (i == i2) {
                            this.f3150u = 0;
                            this.f3146q.mo2348d(i2);
                            return;
                        }
                        return;
                    }
                    if (get() == 0 && compareAndSet(0, 1)) {
                        long j = this.f3145p.get();
                        ch2 ch2VarM2350i = this.f3140e;
                        if (j == 0 || !(ch2VarM2350i == null || ch2VarM2350i.isEmpty())) {
                            if (ch2VarM2350i == null) {
                                ch2VarM2350i = m2350i();
                            }
                            if (!ch2VarM2350i.offer(objCall)) {
                                onError(new IllegalStateException("Scalar queue full?!"));
                                return;
                            }
                        } else {
                            this.f3136a.mo603e(objCall);
                            if (j != Long.MAX_VALUE) {
                                this.f3145p.decrementAndGet();
                            }
                            if (this.f3138c != Integer.MAX_VALUE && !this.f3143n) {
                                int i3 = this.f3150u + 1;
                                this.f3150u = i3;
                                int i4 = this.f3151v;
                                if (i3 == i4) {
                                    this.f3150u = 0;
                                    this.f3146q.mo2348d(i4);
                                }
                            }
                        }
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } else if (!m2350i().offer(objCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    } else if (getAndIncrement() != 0) {
                        return;
                    }
                    m2349h();
                    return;
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    C0455ic c0455ic = this.f3142m;
                    c0455ic.getClass();
                    kh0.m4780a(c0455ic, th);
                    m2347c();
                    return;
                }
            }
            long j2 = this.f3147r;
            this.f3147r = 1 + j2;
            cq0 cq0Var = new cq0(this, j2);
            AtomicReference atomicReference = this.f3144o;
            while (true) {
                cq0[] cq0VarArr = (cq0[]) atomicReference.get();
                if (cq0VarArr == f3135x) {
                    rm2.m7058a(cq0Var);
                    return;
                }
                int length = cq0VarArr.length;
                cq0[] cq0VarArr2 = new cq0[length + 1];
                System.arraycopy(cq0VarArr, 0, cq0VarArr2, 0, length);
                cq0VarArr2[length] = cq0Var;
                do {
                    if (atomicReference.compareAndSet(cq0VarArr, cq0VarArr2)) {
                        r12Var.mo3117a(cq0Var);
                        return;
                    }
                } while (atomicReference.get() == cq0VarArr);
            }
        } catch (Throwable th2) {
            lt2.m5156N(th2);
            this.f3146q.cancel();
            onError(th2);
        }
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: g */
    public final void mo1796g(lm2 lm2Var) {
        if (rm2.m7061s(this.f3146q, lm2Var)) {
            this.f3146q = lm2Var;
            this.f3136a.mo1796g(this);
            if (this.f3143n) {
                return;
            }
            int i = this.f3138c;
            if (i == Integer.MAX_VALUE) {
                lm2Var.mo2348d(Long.MAX_VALUE);
            } else {
                lm2Var.mo2348d(i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:115:0x0183  */
    /* JADX WARN: Code duplicated, block: B:117:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0181 A[EDGE_INSN: B:153:0x0181->B:114:0x0181 BREAK  A[LOOP:3: B:65:0x00dc->B:118:0x0188], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x013c A[EDGE_INSN: B:160:0x013c->B:91:0x013c BREAK  A[LOOP:5: B:77:0x00fc->B:85:0x0112], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112 A[LOOP:5: B:77:0x00fc->B:85:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:95:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX INFO: renamed from: h */
    public final void m2349h() {
        boolean z;
        long j;
        long j2;
        boolean z2;
        long j3;
        int i;
        boolean z3;
        int i2;
        cq0 cq0Var;
        Object objPoll;
        dh2 dh2Var;
        boolean z4;
        Object obj;
        xq0 xq0Var = this.f3136a;
        int iAddAndGet = 1;
        while (!m2346b()) {
            ch2 ch2Var = this.f3140e;
            long jAddAndGet = this.f3145p.get();
            boolean z5 = jAddAndGet == Long.MAX_VALUE;
            long j4 = 0;
            if (ch2Var != null) {
                j = 0;
                do {
                    long j5 = 0;
                    obj = null;
                    while (true) {
                        if (jAddAndGet == 0) {
                            z = true;
                            break;
                        }
                        z = true;
                        Object objPoll2 = ch2Var.poll();
                        if (m2346b()) {
                            return;
                        }
                        if (objPoll2 == null) {
                            obj = objPoll2;
                            break;
                        }
                        xq0Var.mo603e(objPoll2);
                        j++;
                        j5++;
                        jAddAndGet--;
                        obj = objPoll2;
                    }
                    if (j5 != 0) {
                        jAddAndGet = z5 ? Long.MAX_VALUE : this.f3145p.addAndGet(-j5);
                    }
                    if (jAddAndGet == 0) {
                        break;
                    }
                } while (obj != null);
            } else {
                z = true;
                j = 0;
            }
            boolean z6 = this.f3141f;
            ch2 ch2Var2 = this.f3140e;
            cq0[] cq0VarArr = (cq0[]) this.f3144o.get();
            int length = cq0VarArr.length;
            if (z6 && ((ch2Var2 == null || ch2Var2.isEmpty()) && length == 0)) {
                C0455ic c0455ic = this.f3142m;
                c0455ic.getClass();
                Throwable thM4781b = kh0.m4781b(c0455ic);
                if (thM4781b != kh0.f6786a) {
                    if (thM4781b == null) {
                        xq0Var.mo1794a();
                        return;
                    } else {
                        xq0Var.onError(thM4781b);
                        return;
                    }
                }
                return;
            }
            if (length != 0) {
                long j6 = this.f3148s;
                int i3 = this.f3149t;
                if (length > i3) {
                    j3 = 1;
                    if (cq0VarArr[i3].f2530a != j6) {
                    }
                    i = i3;
                    z3 = false;
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            cq0VarArr = cq0VarArr;
                            j2 = j4;
                            break;
                        }
                        if (m2346b()) {
                            return;
                        }
                        cq0Var = cq0VarArr[i];
                        objPoll = null;
                        while (!m2346b()) {
                            dh2Var = cq0Var.f2535f;
                            if (dh2Var == null) {
                                cq0VarArr = cq0VarArr;
                                j2 = j4;
                            } else {
                                j2 = j4;
                                while (jAddAndGet != j2) {
                                    try {
                                        objPoll = dh2Var.poll();
                                        if (objPoll == null) {
                                            break;
                                        }
                                        xq0Var.mo603e(objPoll);
                                        if (m2346b()) {
                                            return;
                                        }
                                        jAddAndGet -= j3;
                                        j4 += j3;
                                    } catch (Throwable th) {
                                        lt2.m5156N(th);
                                        rm2.m7058a(cq0Var);
                                        C0455ic c0455ic2 = this.f3142m;
                                        c0455ic2.getClass();
                                        kh0.m4780a(c0455ic2, th);
                                        this.f3146q.cancel();
                                        if (m2346b()) {
                                            return;
                                        }
                                        m2351j(cq0Var);
                                        i2++;
                                        cq0VarArr = cq0VarArr;
                                        z3 = z;
                                    }
                                }
                                if (j4 != j2) {
                                    if (z5) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.f3145p.addAndGet(-j4);
                                    }
                                    cq0Var.m1795b(j4);
                                } else {
                                    cq0VarArr = cq0VarArr;
                                }
                                if (jAddAndGet == j2 && objPoll != null) {
                                    cq0VarArr = cq0VarArr;
                                    j4 = j2;
                                }
                            }
                            z4 = cq0Var.f2534e;
                            dh2 dh2Var2 = cq0Var.f2535f;
                            if (z4 && (dh2Var2 == null || dh2Var2.isEmpty())) {
                                m2351j(cq0Var);
                                if (m2346b()) {
                                    return;
                                }
                                j += j3;
                                z3 = z;
                            }
                            if (jAddAndGet == j2) {
                                break;
                            }
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                            i2++;
                            cq0VarArr = cq0VarArr;
                            j4 = j2;
                        }
                        return;
                    }
                    z2 = z3;
                    this.f3149t = i;
                    this.f3148s = cq0VarArr[i].f2530a;
                } else {
                    j3 = 1;
                }
                if (length <= i3) {
                    i3 = 0;
                }
                for (int i4 = 0; i4 < length && cq0VarArr[i3].f2530a != j6; i4++) {
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                }
                this.f3149t = i3;
                this.f3148s = cq0VarArr[i3].f2530a;
                i = i3;
                z3 = false;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        cq0VarArr = cq0VarArr;
                        j2 = j4;
                        break;
                    }
                    if (m2346b()) {
                        return;
                    }
                    cq0Var = cq0VarArr[i];
                    objPoll = null;
                    while (!m2346b()) {
                        dh2Var = cq0Var.f2535f;
                        if (dh2Var == null) {
                            cq0VarArr = cq0VarArr;
                            j2 = j4;
                        } else {
                            j2 = j4;
                            while (jAddAndGet != j2) {
                                objPoll = dh2Var.poll();
                                if (objPoll == null) {
                                    break;
                                    break;
                                }
                                xq0Var.mo603e(objPoll);
                                if (m2346b()) {
                                    return;
                                }
                                jAddAndGet -= j3;
                                j4 += j3;
                            }
                            if (j4 != j2) {
                                if (z5) {
                                    jAddAndGet = this.f3145p.addAndGet(-j4);
                                } else {
                                    jAddAndGet = Long.MAX_VALUE;
                                }
                                cq0Var.m1795b(j4);
                            } else {
                                cq0VarArr = cq0VarArr;
                            }
                            if (jAddAndGet == j2) {
                            }
                        }
                        z4 = cq0Var.f2534e;
                        dh2 dh2Var3 = cq0Var.f2535f;
                        if (z4) {
                            m2351j(cq0Var);
                            if (m2346b()) {
                                return;
                            }
                            j += j3;
                            z3 = z;
                        }
                        if (jAddAndGet == j2) {
                            break;
                            break;
                        }
                        i++;
                        if (i == length) {
                            i = 0;
                        }
                        i2++;
                        cq0VarArr = cq0VarArr;
                        j4 = j2;
                    }
                    return;
                }
                z2 = z3;
                this.f3149t = i;
                this.f3148s = cq0VarArr[i].f2530a;
            } else {
                j2 = 0;
                z2 = false;
            }
            long j7 = j;
            if (j7 != j2 && !this.f3143n) {
                this.f3146q.mo2348d(j7);
            }
            if (!z2 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final ch2 m2350i() {
        ch2 zi2Var = this.f3140e;
        if (zi2Var == null) {
            zi2Var = this.f3138c == Integer.MAX_VALUE ? new zi2(this.f3139d) : new yi2(this.f3138c);
            this.f3140e = zi2Var;
        }
        return zi2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m2351j(cq0 cq0Var) {
        cq0[] cq0VarArr;
        while (true) {
            AtomicReference atomicReference = this.f3144o;
            cq0[] cq0VarArr2 = (cq0[]) atomicReference.get();
            int length = cq0VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cq0VarArr2[i] == cq0Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                cq0VarArr = f3134w;
            } else {
                cq0[] cq0VarArr3 = new cq0[length - 1];
                System.arraycopy(cq0VarArr2, 0, cq0VarArr3, 0, i);
                System.arraycopy(cq0VarArr2, i + 1, cq0VarArr3, i, (length - i) - 1);
                cq0VarArr = cq0VarArr3;
            }
            while (!atomicReference.compareAndSet(cq0VarArr2, cq0VarArr)) {
                if (atomicReference.get() != cq0VarArr2) {
                }
            }
            return;
        }
    }

    @Override // p000.xq0
    public final void onError(Throwable th) {
        if (this.f3141f) {
            AbstractC0694on.m6246n(th);
            return;
        }
        C0455ic c0455ic = this.f3142m;
        c0455ic.getClass();
        if (!kh0.m4780a(c0455ic, th)) {
            AbstractC0694on.m6246n(th);
            return;
        }
        this.f3141f = true;
        for (cq0 cq0Var : (cq0[]) this.f3144o.getAndSet(f3135x)) {
            cq0Var.getClass();
            rm2.m7058a(cq0Var);
        }
        m2347c();
    }
}
