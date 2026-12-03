package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class xx2 extends wx2 {

    /* JADX INFO: renamed from: a */
    public jw1[] f14620a;

    /* JADX INFO: renamed from: b */
    public String f14621b;

    /* JADX INFO: renamed from: c */
    public int f14622c;

    public xx2(xx2 xx2Var) {
        this.f14620a = null;
        this.f14622c = 0;
        this.f14621b = xx2Var.f14621b;
        jw1[] jw1VarArr = xx2Var.f14620a;
        jw1[] jw1VarArr2 = new jw1[jw1VarArr.length];
        for (int i = 0; i < jw1VarArr.length; i++) {
            jw1VarArr2[i] = new jw1(jw1VarArr[i]);
        }
        this.f14620a = jw1VarArr2;
    }

    public jw1[] getPathData() {
        return this.f14620a;
    }

    public String getPathName() {
        return this.f14621b;
    }

    public void setPathData(jw1[] jw1VarArr) {
        jw1[] jw1VarArr2 = this.f14620a;
        if (jw1VarArr2 != null && jw1VarArr != null && jw1VarArr2.length == jw1VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= jw1VarArr2.length) {
                    jw1[] jw1VarArr3 = this.f14620a;
                    for (int i2 = 0; i2 < jw1VarArr.length; i2++) {
                        jw1VarArr3[i2].f6434a = jw1VarArr[i2].f6434a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = jw1VarArr[i2].f6435b;
                            if (i3 < fArr.length) {
                                jw1VarArr3[i2].f6435b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                jw1 jw1Var = jw1VarArr2[i];
                char c = jw1Var.f6434a;
                jw1 jw1Var2 = jw1VarArr[i];
                if (c != jw1Var2.f6434a || jw1Var.f6435b.length != jw1Var2.f6435b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        jw1[] jw1VarArr4 = new jw1[jw1VarArr.length];
        for (int i4 = 0; i4 < jw1VarArr.length; i4++) {
            jw1VarArr4[i4] = new jw1(jw1VarArr[i4]);
        }
        this.f14620a = jw1VarArr4;
    }

    public xx2() {
        this.f14620a = null;
        this.f14622c = 0;
    }
}
