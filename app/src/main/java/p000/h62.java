package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class h62 extends AbstractC0333f1 {
    public static final Parcelable.Creator<h62> CREATOR = new ww0(26);

    /* JADX INFO: renamed from: a */
    public final byte[] f4852a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4853b;

    /* JADX INFO: renamed from: c */
    public final String f4854c;

    public h62(byte[] bArr, byte[] bArr2, String str) {
        bArr.getClass();
        bArr2.getClass();
        str.getClass();
        this.f4852a = bArr;
        this.f4853b = bArr2;
        this.f4854c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 1, this.f4852a, false);
        f40.m2900A(parcel, 2, this.f4853b, false);
        f40.m2904I(parcel, 3, this.f4854c, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
