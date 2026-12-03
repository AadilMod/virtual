package p000;

import java.util.Locale;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: rq */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0809rq implements Runnable {

    /* JADX INFO: renamed from: a */
    public final boolean f11634a;

    /* JADX INFO: renamed from: b */
    public final boolean f11635b;

    /* JADX INFO: renamed from: c */
    public final long f11636c;

    /* JADX INFO: renamed from: d */
    public volatile ScheduledFuture f11637d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f11638e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0958vq f11639f;

    public RunnableC0809rq(C0958vq c0958vq, d40 d40Var, boolean z) {
        this.f11639f = c0958vq;
        this.f11634a = z;
        if (d40Var == null) {
            this.f11635b = false;
            this.f11636c = 0L;
        } else {
            this.f11635b = true;
            this.f11636c = d40Var.m2182a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final ak2 m7073a() {
        long j = this.f11636c;
        long jAbs = Math.abs(j) / 1000000000;
        long jAbs2 = Math.abs(j) % 1000000000;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11634a ? "Context" : "CallOptions");
        sb.append(" deadline exceeded after ");
        if (j < 0) {
            sb.append('-');
        }
        sb.append(jAbs);
        Locale locale = Locale.US;
        sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s. ");
        C0958vq c0958vq = this.f11639f;
        Long l = (Long) c0958vq.f13508h.m4494a(ay0.f1040a);
        sb.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(l == null ? 0.0d : l.longValue() / C0958vq.f13500p)));
        if (c0958vq.f13509i != null) {
            c61 c61Var = new c61(0);
            c0958vq.f13509i.mo2737i(c61Var);
            sb.append(" ");
            sb.append(c61Var);
        }
        return ak2.f303h.m242h(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m7074b() {
        this.f11638e = true;
        ScheduledFuture scheduledFuture = this.f11637d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f11639f.f13505e.getClass();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11639f.f13509i.mo3070g(m7073a());
    }
}
