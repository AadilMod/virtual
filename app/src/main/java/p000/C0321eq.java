package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: eq */
/* JADX INFO: loaded from: classes.dex */
public final class C0321eq extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0321eq> CREATOR = new c83(17);

    /* JADX INFO: renamed from: a */
    public final boolean f3608a;

    /* JADX INFO: renamed from: b */
    public final String f3609b;

    /* JADX INFO: renamed from: c */
    public final boolean f3610c;

    /* JADX INFO: renamed from: d */
    public final List f3611d;

    public C0321eq(boolean z, String str, boolean z2, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        this.f3608a = z;
        this.f3609b = str;
        this.f3610c = z2;
        this.f3611d = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f3608a ? 1 : 0);
        f40.m2904I(parcel, 2, this.f3609b, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f3610c ? 1 : 0);
        f40.m2905K(parcel, 4, this.f3611d);
        f40.m2926d0(parcel, iM2916W);
    }
}
