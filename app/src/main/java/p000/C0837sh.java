package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: sh */
/* JADX INFO: loaded from: classes.dex */
public final class C0837sh extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0837sh> CREATOR = new m73(6);

    /* JADX INFO: renamed from: a */
    public final boolean f11963a;

    /* JADX INFO: renamed from: b */
    public final String f11964b;

    public C0837sh(String str, boolean z) {
        if (z) {
            do0.m2306i(str);
        }
        this.f11963a = z;
        this.f11964b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0837sh)) {
            return false;
        }
        C0837sh c0837sh = (C0837sh) obj;
        return this.f11963a == c0837sh.f11963a && gf2.m3360n(this.f11964b, c0837sh.f11964b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f11963a), this.f11964b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11963a ? 1 : 0);
        f40.m2904I(parcel, 2, this.f11964b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
