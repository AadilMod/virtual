package p000;

import com.google.firebase.firestore.FirebaseFirestore;

/* JADX INFO: loaded from: classes.dex */
public final class k22 {

    /* JADX INFO: renamed from: a */
    public final FirebaseFirestore f6492a;

    /* JADX INFO: renamed from: b */
    public final jb0 f6493b;

    /* JADX INFO: renamed from: c */
    public final kp1 f6494c;

    /* JADX INFO: renamed from: d */
    public final fi2 f6495d;

    public k22(FirebaseFirestore firebaseFirestore, jb0 jb0Var, kp1 kp1Var, boolean z, boolean z2) {
        this.f6492a = firebaseFirestore;
        jb0Var.getClass();
        this.f6493b = jb0Var;
        this.f6494c = kp1Var;
        this.f6495d = new fi2(z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k22)) {
            return false;
        }
        k22 k22Var = (k22) obj;
        if (!this.f6492a.equals(k22Var.f6492a) || !this.f6493b.equals(k22Var.f6493b) || !this.f6495d.equals(k22Var.f6495d)) {
            return false;
        }
        kp1 kp1Var = k22Var.f6494c;
        kp1 kp1Var2 = this.f6494c;
        if (kp1Var2 == null) {
            return kp1Var == null;
        }
        return kp1Var != null && kp1Var2.f6894e.equals(kp1Var.f6894e);
    }

    public final int hashCode() {
        int iHashCode = (this.f6493b.f6106a.hashCode() + (this.f6492a.hashCode() * 31)) * 31;
        kp1 kp1Var = this.f6494c;
        return this.f6495d.hashCode() + ((((iHashCode + (kp1Var != null ? kp1Var.f6890a.f6106a.hashCode() : 0)) * 31) + (kp1Var != null ? kp1Var.f6894e.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "DocumentSnapshot{key=" + this.f6493b + ", metadata=" + this.f6495d + ", doc=" + this.f6494c + '}';
    }
}
