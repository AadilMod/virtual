package p000;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ij0 extends AbstractC0333f1 {
    public static final t63 CREATOR = new t63();

    /* JADX INFO: renamed from: a */
    public final int f5609a;

    /* JADX INFO: renamed from: b */
    public final int f5610b;

    /* JADX INFO: renamed from: c */
    public final boolean f5611c;

    /* JADX INFO: renamed from: d */
    public final int f5612d;

    /* JADX INFO: renamed from: e */
    public final boolean f5613e;

    /* JADX INFO: renamed from: f */
    public final String f5614f;

    /* JADX INFO: renamed from: m */
    public final int f5615m;

    /* JADX INFO: renamed from: n */
    public final Class f5616n;

    /* JADX INFO: renamed from: o */
    public final String f5617o;

    /* JADX INFO: renamed from: p */
    public z63 f5618p;

    /* JADX INFO: renamed from: q */
    public final wk2 f5619q;

    public ij0(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, n53 n53Var) {
        this.f5609a = i;
        this.f5610b = i2;
        this.f5611c = z;
        this.f5612d = i3;
        this.f5613e = z2;
        this.f5614f = str;
        this.f5615m = i4;
        if (str2 == null) {
            this.f5616n = null;
            this.f5617o = null;
        } else {
            this.f5616n = fc2.class;
            this.f5617o = str2;
        }
        if (n53Var == null) {
            this.f5619q = null;
            return;
        }
        wk2 wk2Var = n53Var.f8235b;
        if (wk2Var != null) {
            this.f5619q = wk2Var;
        } else {
            C0933v1.m7860g("There was no converter wrapped in this ConverterWrapper.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ij0 m4111c(int i, String str) {
        return new ij0(7, true, 7, true, str, i, null);
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(Integer.valueOf(this.f5609a), "versionCode");
        te0Var.m7515h(Integer.valueOf(this.f5610b), "typeIn");
        te0Var.m7515h(Boolean.valueOf(this.f5611c), "typeInArray");
        te0Var.m7515h(Integer.valueOf(this.f5612d), "typeOut");
        te0Var.m7515h(Boolean.valueOf(this.f5613e), "typeOutArray");
        te0Var.m7515h(this.f5614f, "outputFieldName");
        te0Var.m7515h(Integer.valueOf(this.f5615m), "safeParcelFieldId");
        String str = this.f5617o;
        if (str == null) {
            str = null;
        }
        te0Var.m7515h(str, "concreteTypeName");
        Class cls = this.f5616n;
        if (cls != null) {
            te0Var.m7515h(cls.getCanonicalName(), "concreteType.class");
        }
        if (this.f5619q != null) {
            te0Var.m7515h(wk2.class.getCanonicalName(), "converterName");
        }
        return te0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f5609a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f5610b);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f5611c ? 1 : 0);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f5612d);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f5613e ? 1 : 0);
        f40.m2904I(parcel, 6, this.f5614f, false);
        f40.m2915V(parcel, 7, 4);
        parcel.writeInt(this.f5615m);
        String str = this.f5617o;
        if (str == null) {
            str = null;
        }
        f40.m2904I(parcel, 8, str, false);
        wk2 wk2Var = this.f5619q;
        f40.m2903H(parcel, 9, wk2Var != null ? new n53(wk2Var) : null, i, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public ij0(int i, boolean z, int i2, boolean z2, String str, int i3, Class cls) {
        this.f5609a = 1;
        this.f5610b = i;
        this.f5611c = z;
        this.f5612d = i2;
        this.f5613e = z2;
        this.f5614f = str;
        this.f5615m = i3;
        this.f5616n = cls;
        if (cls == null) {
            this.f5617o = null;
        } else {
            this.f5617o = cls.getCanonicalName();
        }
        this.f5619q = null;
    }
}
