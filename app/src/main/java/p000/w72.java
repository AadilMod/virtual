package p000;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class w72 {

    /* JADX INFO: renamed from: a */
    public final ow2 f13760a;

    /* JADX INFO: renamed from: b */
    public long f13761b;

    /* JADX INFO: renamed from: c */
    public int f13762c;

    public w72() {
        if (eh1.f3499b == null) {
            Pattern pattern = ow2.f10010b;
            eh1.f3499b = new eh1(12);
        }
        eh1 eh1Var = eh1.f3499b;
        if (ow2.f10011c == null) {
            ow2.f10011c = new ow2(eh1Var);
        }
        this.f13760a = ow2.f10011c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m8153a() {
        boolean z;
        if (this.f13762c != 0) {
            this.f13760a.f10012a.getClass();
            if (System.currentTimeMillis() > this.f13761b) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8154b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.f13762c = 0;
            }
            return;
        }
        this.f13762c++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                double dPow = Math.pow(2.0d, this.f13762c);
                this.f13760a.getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
            } else {
                jMin = 86400000;
            }
            this.f13760a.f10012a.getClass();
            this.f13761b = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }
}
