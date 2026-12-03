package p000;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class t30 {

    /* JADX INFO: renamed from: a */
    public ug1 f12217a;

    /* JADX INFO: renamed from: b */
    public w73 f12218b;

    /* JADX INFO: renamed from: c */
    public C0006a5 f12219c;

    /* JADX INFO: renamed from: d */
    public C0006a5 f12220d;

    /* JADX INFO: renamed from: e */
    public o51 f12221e;

    /* JADX INFO: renamed from: f */
    public String f12222f;

    /* JADX INFO: renamed from: g */
    public String f12223g;

    /* JADX INFO: renamed from: h */
    public int f12224h;

    /* JADX INFO: renamed from: i */
    public hm0 f12225i;

    /* JADX INFO: renamed from: j */
    public boolean f12226j;

    /* JADX INFO: renamed from: k */
    public C0097c8 f12227k;

    /* JADX INFO: renamed from: a */
    public final s31 m7413a(String str) {
        return new s31(this.f12217a, str, null, 7);
    }

    /* JADX INFO: renamed from: b */
    public final C0097c8 m7414b() {
        if (this.f12227k == null) {
            synchronized (this) {
                this.f12227k = new C0097c8(this.f12225i);
            }
        }
        return this.f12227k;
    }

    /* JADX INFO: renamed from: c */
    public final void m7415c() {
        if (this.f12217a == null) {
            C0097c8 c0097c8M7414b = m7414b();
            int i = this.f12224h;
            c0097c8M7414b.getClass();
            this.f12217a = new ug1(i, 3);
        }
        m7414b();
        if (this.f12223g == null) {
            m7414b().getClass();
            this.f12223g = "Firebase/5/23.0.0/".concat(Build.VERSION.SDK_INT + "/Android");
        }
        if (this.f12218b == null) {
            m7414b().getClass();
            this.f12218b = new w73(4);
        }
        if (this.f12221e == null) {
            C0097c8 c0097c8 = this.f12227k;
            c0097c8.getClass();
            this.f12221e = new o51(c0097c8, m7413a("RunLoop"));
        }
        if (this.f12222f == null) {
            this.f12222f = "default";
        }
        do0.m2307j(this.f12219c, "You must register an authTokenProvider before initializing Context.");
        do0.m2307j(this.f12220d, "You must register an appCheckTokenProvider before initializing Context.");
    }
}
