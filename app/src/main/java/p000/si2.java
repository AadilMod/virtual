package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class si2 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ int[] f11975a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object[] f11976b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ int f11977c;

    public si2() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.f11975a = new int[i4];
        this.f11976b = new Object[i4];
    }

    /* JADX INFO: renamed from: a */
    public final void m7293a(int i, Object obj) {
        int iM7885d = v41.m7885d(this.f11977c, i, this.f11975a);
        if (iM7885d >= 0) {
            this.f11976b[iM7885d] = obj;
            return;
        }
        int i2 = ~iM7885d;
        int i3 = this.f11977c;
        if (i2 < i3) {
            Object[] objArr = this.f11976b;
            if (objArr[i2] == ay0.f1043d) {
                this.f11975a[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.f11975a.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            this.f11975a = Arrays.copyOf(this.f11975a, i7);
            this.f11976b = Arrays.copyOf(this.f11976b, i7);
        }
        int i8 = this.f11977c;
        if (i8 - i2 != 0) {
            int[] iArr = this.f11975a;
            int i9 = i2 + 1;
            AbstractC0380gb.m3309S(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.f11976b;
            AbstractC0380gb.m3310T(i9, i2, this.f11977c, objArr2, objArr2);
        }
        this.f11975a[i2] = i;
        this.f11976b[i2] = obj;
        this.f11977c++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        si2 si2Var = (si2) objClone;
        si2Var.f11975a = (int[]) this.f11975a.clone();
        si2Var.f11976b = (Object[]) this.f11976b.clone();
        return si2Var;
    }

    public final String toString() {
        int i = this.f11977c;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.f11977c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.f11975a[i3]);
            sb.append('=');
            Object obj = this.f11976b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
