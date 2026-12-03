package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z92 extends AbstractC0333f1 {
    public static final Parcelable.Creator<z92> CREATOR = new m73(13);

    /* JADX INFO: renamed from: a */
    public final byte[] f15326a;

    /* JADX INFO: renamed from: b */
    public final String f15327b;

    public z92(String str, byte[] bArr) {
        this.f15326a = bArr;
        this.f15327b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z92)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Arrays.equals(this.f15326a, ((z92) obj).f15326a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f15326a))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 1, this.f15326a, false);
        f40.m2904I(parcel, 2, this.f15327b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
