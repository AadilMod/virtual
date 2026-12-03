package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ch0 implements Runnable, Comparable, ta0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a */
    public long f1701a;

    /* JADX INFO: renamed from: b */
    public int f1702b = -1;

    public ch0(long j) {
        this.f1701a = j;
    }

    @Override // p000.ta0
    /* JADX INFO: renamed from: c */
    public final void mo1391c() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                ji3 ji3Var = ho3.f5102a;
                if (obj == ji3Var) {
                    return;
                }
                dh0 dh0Var = obj instanceof dh0 ? (dh0) obj : null;
                if (dh0Var != null) {
                    synchronized (dh0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof mq2 ? (mq2) obj2 : null) != null) {
                            dh0Var.m5417b(this.f1702b);
                        }
                    }
                }
                this._heap = ji3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f1701a - ((ch0) obj).f1701a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m1392d(long j, dh0 dh0Var, eh0 eh0Var) {
        synchronized (this) {
            if (this._heap == ho3.f5102a) {
                return 2;
            }
            synchronized (dh0Var) {
                try {
                    ch0[] ch0VarArr = dh0Var.f7989a;
                    ch0 ch0Var = ch0VarArr != null ? ch0VarArr[0] : null;
                    if (eh0.f3496o.get(eh0Var) == 1) {
                        return 1;
                    }
                    if (ch0Var == null) {
                        dh0Var.f2998c = j;
                    } else {
                        long j2 = ch0Var.f1701a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - dh0Var.f2998c > 0) {
                            dh0Var.f2998c = j;
                        }
                    }
                    long j3 = this.f1701a;
                    long j4 = dh0Var.f2998c;
                    if (j3 - j4 < 0) {
                        this.f1701a = j4;
                    }
                    dh0Var.m5416a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1393q(dh0 dh0Var) {
        if (this._heap != ho3.f5102a) {
            this._heap = dh0Var;
        } else {
            pt1.m6581o("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f1701a + ']';
    }
}
