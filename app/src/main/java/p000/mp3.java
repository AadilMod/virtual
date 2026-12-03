package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class mp3 extends pm3 {

    /* JADX INFO: renamed from: a */
    public final int f7968a;

    /* JADX INFO: renamed from: b */
    public final int f7969b;

    /* JADX INFO: renamed from: c */
    public final ii3 f7970c;

    public mp3(int i, int i2, ii3 ii3Var) {
        this.f7968a = i;
        this.f7969b = i2;
        this.f7970c = ii3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f7970c != ii3.f5601y;
    }

    /* JADX INFO: renamed from: b */
    public final int m5409b() {
        ii3 ii3Var = ii3.f5601y;
        int i = this.f7969b;
        ii3 ii3Var2 = this.f7970c;
        if (ii3Var2 == ii3Var) {
            return i;
        }
        if (ii3Var2 == ii3.f5598v || ii3Var2 == ii3.f5599w || ii3Var2 == ii3.f5600x) {
            return i + 5;
        }
        C0933v1.m7860g("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mp3)) {
            return false;
        }
        mp3 mp3Var = (mp3) obj;
        return mp3Var.f7968a == this.f7968a && mp3Var.m5409b() == m5409b() && mp3Var.f7970c == this.f7970c;
    }

    public final int hashCode() {
        return Objects.hash(mp3.class, Integer.valueOf(this.f7968a), Integer.valueOf(this.f7969b), this.f7970c);
    }

    public final String toString() {
        StringBuilder sbM5073n = li2.m5073n("AES-CMAC Parameters (variant: ", String.valueOf(this.f7970c), ", ");
        sbM5073n.append(this.f7969b);
        sbM5073n.append("-byte tags, and ");
        return li2.m5070k(sbM5073n, this.f7968a, "-byte key)");
    }
}
