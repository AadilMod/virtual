package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: th */
/* JADX INFO: loaded from: classes.dex */
public final class C0875th extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0875th> CREATOR = new m73(7);

    /* JADX INFO: renamed from: a */
    public final boolean f12380a;

    /* JADX INFO: renamed from: b */
    public final byte[] f12381b;

    /* JADX INFO: renamed from: c */
    public final String f12382c;

    public C0875th(boolean z, byte[] bArr, String str) {
        if (z) {
            do0.m2306i(bArr);
            do0.m2306i(str);
        }
        this.f12380a = z;
        this.f12381b = bArr;
        this.f12382c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0875th)) {
            return false;
        }
        C0875th c0875th = (C0875th) obj;
        return this.f12380a == c0875th.f12380a && Arrays.equals(this.f12381b, c0875th.f12381b) && Objects.equals(this.f12382c, c0875th.f12382c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12381b) + (Objects.hash(Boolean.valueOf(this.f12380a), this.f12382c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12380a ? 1 : 0);
        f40.m2900A(parcel, 2, this.f12381b, false);
        f40.m2904I(parcel, 3, this.f12382c, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
