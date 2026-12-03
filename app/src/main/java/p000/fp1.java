package p000;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fp1 implements hs2 {

    /* JADX INFO: renamed from: b */
    public final List f4087b;

    public fp1(hs2... hs2VarArr) {
        if (hs2VarArr.length != 0) {
            this.f4087b = Arrays.asList(hs2VarArr);
        } else {
            pt1.m6581o("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // p000.hs2
    /* JADX INFO: renamed from: a */
    public final j82 mo3121a(Context context, j82 j82Var, int i, int i2) {
        Iterator it = this.f4087b.iterator();
        j82 j82Var2 = j82Var;
        while (it.hasNext()) {
            j82 j82VarMo3121a = ((hs2) it.next()).mo3121a(context, j82Var2, i, i2);
            if (j82Var2 != null && !j82Var2.equals(j82Var) && !j82Var2.equals(j82VarMo3121a)) {
                j82Var2.mo3710e();
            }
            j82Var2 = j82VarMo3121a;
        }
        return j82Var2;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        Iterator it = this.f4087b.iterator();
        while (it.hasNext()) {
            ((hs2) it.next()).mo1286b(messageDigest);
        }
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof fp1) {
            return this.f4087b.equals(((fp1) obj).f4087b);
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f4087b.hashCode();
    }
}
