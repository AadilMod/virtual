package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class fx0 extends AbstractC0333f1 {
    public static final Parcelable.Creator<fx0> CREATOR = new m73(4);

    /* JADX INFO: renamed from: a */
    public final String f4245a;

    /* JADX INFO: renamed from: b */
    public final String f4246b;

    /* JADX INFO: renamed from: c */
    public final String f4247c;

    /* JADX INFO: renamed from: d */
    public final String f4248d;

    /* JADX INFO: renamed from: e */
    public final boolean f4249e;

    /* JADX INFO: renamed from: f */
    public final int f4250f;

    public fx0(String str, String str2, String str3, String str4, boolean z, int i) {
        do0.m2306i(str);
        this.f4245a = str;
        this.f4246b = str2;
        this.f4247c = str3;
        this.f4248d = str4;
        this.f4249e = z;
        this.f4250f = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fx0)) {
            return false;
        }
        fx0 fx0Var = (fx0) obj;
        return gf2.m3360n(this.f4245a, fx0Var.f4245a) && gf2.m3360n(this.f4248d, fx0Var.f4248d) && gf2.m3360n(this.f4246b, fx0Var.f4246b) && gf2.m3360n(Boolean.valueOf(this.f4249e), Boolean.valueOf(fx0Var.f4249e)) && this.f4250f == fx0Var.f4250f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4245a, this.f4246b, this.f4248d, Boolean.valueOf(this.f4249e), Integer.valueOf(this.f4250f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f4245a, false);
        f40.m2904I(parcel, 2, this.f4246b, false);
        f40.m2904I(parcel, 3, this.f4247c, false);
        f40.m2904I(parcel, 4, this.f4248d, false);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f4249e ? 1 : 0);
        f40.m2915V(parcel, 6, 4);
        parcel.writeInt(this.f4250f);
        f40.m2926d0(parcel, iM2916W);
    }
}
