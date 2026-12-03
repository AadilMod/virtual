package p000;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s22 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final j22 f11783a;

    /* JADX INFO: renamed from: b */
    public final g03 f11784b;

    /* JADX INFO: renamed from: c */
    public final FirebaseFirestore f11785c;

    /* JADX INFO: renamed from: d */
    public final fi2 f11786d;

    public s22(j22 j22Var, g03 g03Var, FirebaseFirestore firebaseFirestore) {
        this.f11783a = j22Var;
        g03Var.getClass();
        this.f11784b = g03Var;
        this.f11785c = firebaseFirestore;
        this.f11786d = new fi2(!g03Var.f4320f.f2849a.isEmpty(), g03Var.f4319e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s22)) {
            return false;
        }
        s22 s22Var = (s22) obj;
        return this.f11785c.equals(s22Var.f11785c) && this.f11783a.equals(s22Var.f11783a) && this.f11784b.equals(s22Var.f11784b) && this.f11786d.equals(s22Var.f11786d);
    }

    public final int hashCode() {
        return this.f11786d.hashCode() + ((this.f11784b.hashCode() + ((this.f11783a.hashCode() + (this.f11785c.hashCode() * 31)) * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r22(this, (C0078bp) this.f11784b.f4316b.f10829b.iterator());
    }
}
