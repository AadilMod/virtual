package p000;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class mt1 implements InterfaceC0735pr {

    /* JADX INFO: renamed from: a */
    public final ys1 f8019a;

    /* JADX INFO: renamed from: b */
    public final Executor f8020b;

    /* JADX INFO: renamed from: c */
    public final ys1 f8021c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f8022d;

    /* JADX INFO: renamed from: e */
    public final dh1 f8023e;

    /* JADX INFO: renamed from: f */
    public final SSLSocketFactory f8024f;

    /* JADX INFO: renamed from: m */
    public final C1000wv f8025m;

    /* JADX INFO: renamed from: n */
    public final int f8026n;

    /* JADX INFO: renamed from: o */
    public final boolean f8027o;

    /* JADX INFO: renamed from: p */
    public final C0418hc f8028p;

    /* JADX INFO: renamed from: q */
    public final long f8029q;

    /* JADX INFO: renamed from: r */
    public final int f8030r;

    /* JADX INFO: renamed from: s */
    public final int f8031s;

    /* JADX INFO: renamed from: t */
    public boolean f8032t;

    public mt1(ys1 ys1Var, wz1 wz1Var, SSLSocketFactory sSLSocketFactory, C1000wv c1000wv, int i, boolean z, long j, long j2, int i2, int i3, dh1 dh1Var) {
        this.f8019a = ys1Var;
        this.f8020b = (Executor) ys1Var.mo4556d();
        this.f8021c = wz1Var;
        this.f8022d = (ScheduledExecutorService) wz1Var.mo4556d();
        this.f8024f = sSLSocketFactory;
        this.f8025m = c1000wv;
        this.f8026n = i;
        this.f8027o = z;
        this.f8028p = new C0418hc(j);
        this.f8029q = j2;
        this.f8030r = i2;
        this.f8031s = i3;
        wx0.m8388l(dh1Var, "transportTracerFactory");
        this.f8023e = dh1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8032t) {
            return;
        }
        this.f8032t = true;
        this.f8019a.mo4557n(this.f8020b);
        this.f8021c.mo4557n(this.f8022d);
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: o */
    public final ScheduledExecutorService mo3734o() {
        return this.f8022d;
    }

    @Override // p000.InterfaceC0735pr
    /* JADX INFO: renamed from: s */
    public final InterfaceC0889tv mo3735s(SocketAddress socketAddress, C0698or c0698or, v71 v71Var) {
        if (this.f8032t) {
            C0933v1.m7860g("The transport factory is closed.");
            return null;
        }
        C0418hc c0418hc = this.f8028p;
        long j = c0418hc.f4915b.get();
        wt1 wt1Var = new wt1(this, (InetSocketAddress) socketAddress, c0698or.f9914a, c0698or.f9915b, c0698or.f9916c, new RunnableC0479j1(new C0444i1(c0418hc, j, 1), 20));
        if (this.f8027o) {
            wt1Var.f14052K = true;
            wt1Var.f14053L = j;
            wt1Var.f14054M = this.f8029q;
        }
        return wt1Var;
    }
}
