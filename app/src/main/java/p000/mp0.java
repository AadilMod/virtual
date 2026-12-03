package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class mp0 extends AtomicLong implements lm2 {

    /* JADX INFO: renamed from: a */
    public final xq0 f7963a;

    /* JADX INFO: renamed from: b */
    public final df0 f7964b = new df0(2);

    public mp0(xq0 xq0Var) {
        this.f7963a = xq0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5400a() {
        df0 df0Var = this.f7964b;
        if (df0Var.m2243d()) {
            return;
        }
        try {
            this.f7963a.mo1794a();
        } finally {
            ua0.m7665a(df0Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5401b(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        df0 df0Var = this.f7964b;
        if (df0Var.m2243d()) {
            return false;
        }
        try {
            this.f7963a.onError(th);
            return true;
        } finally {
            ua0.m7665a(df0Var);
        }
    }

    @Override // p000.lm2
    public final void cancel() {
        df0 df0Var = this.f7964b;
        df0Var.getClass();
        ua0.m7665a(df0Var);
        mo5403e();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j)) {
            f40.m2921b(this, j);
            mo5402c();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean mo5404f(Throwable th) {
        return m5401b(th);
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return getClass().getSimpleName() + "{" + super.toString() + "}";
    }

    /* JADX INFO: renamed from: c */
    public void mo5402c() {
    }

    /* JADX INFO: renamed from: e */
    public void mo5403e() {
    }
}
