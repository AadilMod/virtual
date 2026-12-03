package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m72 {

    /* JADX INFO: renamed from: a */
    public String f7650a;

    /* JADX INFO: renamed from: b */
    public boolean f7651b;

    /* JADX INFO: renamed from: c */
    public String f7652c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m72.class != obj.getClass()) {
            return false;
        }
        m72 m72Var = (m72) obj;
        if (this.f7651b == m72Var.f7651b && this.f7650a.equals(m72Var.f7650a)) {
            return this.f7652c.equals(m72Var.f7652c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7652c.hashCode() + (((this.f7650a.hashCode() * 31) + (this.f7651b ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("http");
        sb.append(this.f7651b ? "s" : "");
        sb.append("://");
        sb.append(this.f7650a);
        return sb.toString();
    }
}
