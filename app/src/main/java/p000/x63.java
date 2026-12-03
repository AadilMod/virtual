package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x63 extends AbstractC0333f1 {
    public static final Parcelable.Creator<x63> CREATOR = new a72(25);

    /* JADX INFO: renamed from: a */
    public final int f14264a;

    /* JADX INFO: renamed from: b */
    public final String f14265b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f14266c;

    public x63(Map map, String str) {
        ArrayList arrayList;
        this.f14264a = 1;
        this.f14265b = str;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList2.add(new y63(str2, (ij0) map.get(str2)));
            }
            arrayList = arrayList2;
        }
        this.f14266c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f14264a);
        f40.m2904I(parcel, 2, this.f14265b, false);
        f40.m2907M(parcel, 3, this.f14266c, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public x63(int i, String str, ArrayList arrayList) {
        this.f14264a = i;
        this.f14265b = str;
        this.f14266c = arrayList;
    }
}
