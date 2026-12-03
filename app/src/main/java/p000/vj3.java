package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vj3 extends di3 {

    /* JADX INFO: renamed from: a */
    public final ii3 f13398a;

    /* JADX INFO: renamed from: b */
    public final String f13399b;

    /* JADX INFO: renamed from: c */
    public final mg3 f13400c;

    /* JADX INFO: renamed from: d */
    public final di3 f13401d;

    public vj3(ii3 ii3Var, String str, mg3 mg3Var, di3 di3Var) {
        this.f13398a = ii3Var;
        this.f13399b = str;
        this.f13400c = mg3Var;
        this.f13401d = di3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f13398a != ii3.f5594r;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vj3) {
            vj3 vj3Var = (vj3) obj;
            return vj3Var.f13400c == this.f13400c && vj3Var.f13401d.equals(this.f13401d) && vj3Var.f13399b.equals(this.f13399b) && vj3Var.f13398a == this.f13398a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(vj3.class, this.f13399b, this.f13400c, this.f13401d, this.f13398a);
    }

    public final String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f13399b + ", dekParsingStrategy: " + String.valueOf(this.f13400c) + ", dekParametersForNewKeys: " + String.valueOf(this.f13401d) + ", variant: " + String.valueOf(this.f13398a) + ')';
    }
}
