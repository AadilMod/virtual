package p000;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class z90 {

    /* JADX INFO: renamed from: a */
    public final String f15313a;

    /* JADX INFO: renamed from: b */
    public final long[] f15314b;

    /* JADX INFO: renamed from: c */
    public final File[] f15315c;

    /* JADX INFO: renamed from: d */
    public final File[] f15316d;

    /* JADX INFO: renamed from: e */
    public boolean f15317e;

    /* JADX INFO: renamed from: f */
    public y90 f15318f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ aa0 f15319g;

    public z90(aa0 aa0Var, String str) {
        this.f15319g = aa0Var;
        this.f15313a = str;
        int i = aa0Var.f137m;
        File file = aa0Var.f131a;
        this.f15314b = new long[i];
        if (aa0Var.f138n) {
            this.f15315c = new File[i];
            this.f15316d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(i2);
                this.f15315c[i2] = new File(file, sb.toString());
                sb.append(".tmp");
                this.f15316d[i2] = new File(file, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m9086a(int i) {
        File[] fileArr = this.f15315c;
        if (fileArr != null) {
            return fileArr[i];
        }
        return new File(this.f15319g.f131a, this.f15313a + "." + i);
    }

    /* JADX INFO: renamed from: b */
    public final File m9087b(int i) {
        File[] fileArr = this.f15316d;
        if (fileArr != null) {
            return fileArr[i];
        }
        return new File(this.f15319g.f131a, this.f15313a + "." + i + ".tmp");
    }

    /* JADX INFO: renamed from: c */
    public final String m9088c() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.f15314b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
