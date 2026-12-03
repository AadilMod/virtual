package p000;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ex1 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3690a;

    /* JADX INFO: renamed from: b */
    public final HashMap f3691b;

    public ex1(ArrayList arrayList, HashMap map) {
        this.f3690a = arrayList;
        this.f3691b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex1)) {
            return false;
        }
        ex1 ex1Var = (ex1) obj;
        if (this.f3690a.equals(ex1Var.f3690a)) {
            return this.f3691b.equals(ex1Var.f3691b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3691b.hashCode() + (this.f3690a.hashCode() * 31);
    }

    public final String toString() {
        return xx0.m8684n(this.f3690a) + " (params: " + this.f3691b + ")";
    }
}
