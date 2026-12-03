package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: pc */
/* JADX INFO: loaded from: classes.dex */
public final class C0720pc extends AbstractC0527kc {
    public static final Parcelable.Creator<C0720pc> CREATOR = new ue3(27);

    /* JADX INFO: renamed from: a */
    public final og0 f10264a;

    /* JADX INFO: renamed from: b */
    public final String f10265b;

    /* JADX INFO: renamed from: c */
    public final int f10266c;

    public C0720pc(int i, int i2, String str) {
        try {
            this.f10264a = og0.m5874a(i);
            this.f10265b = str;
            this.f10266c = i2;
        } catch (mg0 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0720pc)) {
            return false;
        }
        C0720pc c0720pc = (C0720pc) obj;
        return gf2.m3360n(this.f10264a, c0720pc.f10264a) && gf2.m3360n(this.f10265b, c0720pc.f10265b) && gf2.m3360n(Integer.valueOf(this.f10266c), Integer.valueOf(c0720pc.f10266c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10264a, this.f10265b, Integer.valueOf(this.f10266c)});
    }

    public final String toString() {
        za3 za3Var = new za3(getClass().getSimpleName());
        String strValueOf = String.valueOf(this.f10264a.f9028a);
        ef3 ef3Var = new ef3(4);
        ((za3) za3Var.f15364d).f15364d = ef3Var;
        za3Var.f15364d = ef3Var;
        ef3Var.f15363c = strValueOf;
        ef3Var.f15362b = "errorCode";
        String str = this.f10265b;
        if (str != null) {
            za3Var.m9101d(str, "errorMessage");
        }
        return za3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        int i2 = this.f10264a.f9028a;
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(i2);
        f40.m2904I(parcel, 3, this.f10265b, false);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f10266c);
        f40.m2926d0(parcel, iM2916W);
    }
}
