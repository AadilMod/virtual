package p000;

import java.io.File;

/* JADX INFO: renamed from: rl */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0804rl implements InterfaceC1112zw, vy1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0841sl f11588b;

    public /* synthetic */ C0804rl(C0841sl c0841sl, int i) {
        this.f11587a = i;
        this.f11588b = c0841sl;
    }

    @Override // p000.InterfaceC1112zw
    public void accept(Object obj) {
        switch (this.f11587a) {
            case 0:
                this.f11588b.f12041d = (yj0) obj;
                break;
            default:
                this.f11588b.f12041d = null;
                break;
        }
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        C0841sl c0841sl = this.f11588b;
        c0841sl.getClass();
        long jM8868v = ((yj0) obj).m8868v();
        c0841sl.f12040c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(c0841sl.f12039b.getApplicationContext().getFilesDir(), "fiam_eligible_campaigns_cache_file");
        if (jM8868v != 0) {
            return jCurrentTimeMillis < jM8868v;
        }
        return !file.exists() || jCurrentTimeMillis < file.lastModified() + 86400000;
    }
}
