package p000;

/* JADX INFO: loaded from: classes.dex */
public final class pz0 {

    /* JADX INFO: renamed from: a */
    public final String f10596a;

    /* JADX INFO: renamed from: b */
    public int f10597b;

    /* JADX INFO: renamed from: c */
    public String f10598c;

    public pz0(String str, String str2) {
        str2.getClass();
        this.f10596a = str;
        this.f10597b = 0;
        this.f10598c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz0)) {
            return false;
        }
        pz0 pz0Var = (pz0) obj;
        return this.f10596a.equals(pz0Var.f10596a) && this.f10597b == pz0Var.f10597b && mb1.m5298b(this.f10598c, pz0Var.f10598c);
    }

    public final int hashCode() {
        return this.f10598c.hashCode() + ((Integer.hashCode(this.f10597b) + (this.f10596a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        int i = this.f10597b;
        String str = this.f10598c;
        StringBuilder sb = new StringBuilder("Hit(reason=");
        sb.append(this.f10596a);
        sb.append(", count=");
        sb.append(i);
        sb.append(", last=");
        return li2.m5071l(sb, str, ")");
    }
}
