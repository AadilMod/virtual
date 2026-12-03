package p000;

import android.content.Context;

/* JADX INFO: renamed from: vd */
/* JADX INFO: loaded from: classes.dex */
public final class C0945vd extends AbstractC1041xz {

    /* JADX INFO: renamed from: a */
    public final Context f13308a;

    /* JADX INFO: renamed from: b */
    public final vh1 f13309b;

    /* JADX INFO: renamed from: c */
    public final vh1 f13310c;

    /* JADX INFO: renamed from: d */
    public final String f13311d;

    public C0945vd(Context context, vh1 vh1Var, vh1 vh1Var2, String str) {
        if (context == null) {
            C0933v1.m7865l("Null applicationContext");
            throw null;
        }
        this.f13308a = context;
        if (vh1Var == null) {
            C0933v1.m7865l("Null wallClock");
            throw null;
        }
        this.f13309b = vh1Var;
        if (vh1Var2 == null) {
            C0933v1.m7865l("Null monotonicClock");
            throw null;
        }
        this.f13310c = vh1Var2;
        if (str != null) {
            this.f13311d = str;
        } else {
            C0933v1.m7865l("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1041xz) {
            C0945vd c0945vd = (C0945vd) ((AbstractC1041xz) obj);
            if (this.f13308a.equals(c0945vd.f13308a) && this.f13309b.equals(c0945vd.f13309b) && this.f13310c.equals(c0945vd.f13310c) && this.f13311d.equals(c0945vd.f13311d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13311d.hashCode() ^ ((((((this.f13308a.hashCode() ^ 1000003) * 1000003) ^ this.f13309b.hashCode()) * 1000003) ^ this.f13310c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f13308a);
        sb.append(", wallClock=");
        sb.append(this.f13309b);
        sb.append(", monotonicClock=");
        sb.append(this.f13310c);
        sb.append(", backendName=");
        return li2.m5071l(sb, this.f13311d, "}");
    }
}
