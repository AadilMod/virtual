package p000;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class l81 extends ad2 implements Runnable {

    /* JADX INFO: renamed from: b */
    public final k81 f7120b;

    /* JADX INFO: renamed from: c */
    public final m81 f7121c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f7122d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final C0962vu f7119a = new C0962vu(0);

    public l81(k81 k81Var) {
        m81 m81Var;
        m81 m81Var2;
        this.f7120b = k81Var;
        if (k81Var.f6665c.f13541b) {
            m81Var2 = n81.f8287e;
        } else {
            do {
                if (k81Var.f6664b.isEmpty()) {
                    m81Var = new m81(k81Var.f6668f);
                    k81Var.f6665c.m8040a(m81Var);
                    break;
                }
                m81Var = (m81) k81Var.f6664b.poll();
            } while (m81Var == null);
            m81Var2 = m81Var;
        }
        this.f7121c = m81Var2;
    }

    @Override // p000.ad2
    /* JADX INFO: renamed from: a */
    public final ra0 mo148a(Runnable runnable, TimeUnit timeUnit) {
        if (this.f7119a.f13541b) {
            return ff0.f3909a;
        }
        return this.f7121c.m4855d(runnable, TimeUnit.NANOSECONDS, this.f7119a);
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        if (this.f7122d.compareAndSet(false, true)) {
            this.f7119a.mo724c();
            boolean z = n81.f8288f;
            m81 m81Var = this.f7121c;
            if (z) {
                m81Var.m4855d(this, TimeUnit.NANOSECONDS, null);
                return;
            }
            k81 k81Var = this.f7120b;
            k81Var.getClass();
            m81Var.f7659c = System.nanoTime() + k81Var.f6663a;
            k81Var.f6664b.offer(m81Var);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        k81 k81Var = this.f7120b;
        k81Var.getClass();
        long jNanoTime = System.nanoTime() + k81Var.f6663a;
        m81 m81Var = this.f7121c;
        m81Var.f7659c = jNanoTime;
        k81Var.f6664b.offer(m81Var);
    }
}
