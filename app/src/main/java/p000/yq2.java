package p000;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class yq2 {

    /* JADX INFO: renamed from: d */
    public static final xq2 f15087d = new xq2();

    /* JADX INFO: renamed from: a */
    public boolean f15088a;

    /* JADX INFO: renamed from: b */
    public long f15089b;

    /* JADX INFO: renamed from: c */
    public long f15090c;

    /* JADX INFO: renamed from: a */
    public yq2 mo648a() {
        this.f15088a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public yq2 mo649b() {
        this.f15090c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo650c() {
        if (this.f15088a) {
            return this.f15089b;
        }
        C0933v1.m7860g("No deadline");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public yq2 mo651d(long j) {
        this.f15088a = true;
        this.f15089b = j;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo652e() {
        return this.f15088a;
    }

    /* JADX INFO: renamed from: f */
    public void mo653f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f15088a && this.f15089b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public yq2 mo654g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j >= 0) {
            this.f15090c = timeUnit.toNanos(j);
            return this;
        }
        C0933v1.m7864k(ky2.m4902c("timeout < 0: ", j));
        return null;
    }
}
