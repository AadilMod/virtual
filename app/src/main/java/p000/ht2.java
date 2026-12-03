package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ht2 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f5222a;

    /* JADX INFO: renamed from: b */
    public final String f5223b;

    /* JADX INFO: renamed from: c */
    public final String f5224c;

    public ht2(String str, String str2, String str3) {
        this.f5222a = str;
        this.f5223b = str2;
        this.f5224c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht2)) {
            return false;
        }
        ht2 ht2Var = (ht2) obj;
        return this.f5222a.equals(ht2Var.f5222a) && this.f5223b.equals(ht2Var.f5223b) && this.f5224c.equals(ht2Var.f5224c);
    }

    public final int hashCode() {
        return this.f5224c.hashCode() + ((this.f5223b.hashCode() + (this.f5222a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "(" + ((Object) this.f5222a) + ", " + ((Object) this.f5223b) + ", " + ((Object) this.f5224c) + ')';
    }
}
