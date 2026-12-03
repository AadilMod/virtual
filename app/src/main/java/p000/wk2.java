package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wk2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<wk2> CREATOR = new a72(18);

    /* JADX INFO: renamed from: a */
    public final int f13950a;

    /* JADX INFO: renamed from: b */
    public final HashMap f13951b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final SparseArray f13952c = new SparseArray();

    public wk2(int i, ArrayList arrayList) {
        this.f13950a = i;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b63 b63Var = (b63) arrayList.get(i2);
            String str = b63Var.f1181b;
            int i3 = b63Var.f1182c;
            this.f13951b.put(str, Integer.valueOf(i3));
            this.f13952c.put(i3, str);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13950a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f13951b;
        for (String str : map.keySet()) {
            arrayList.add(new b63(str, ((Integer) map.get(str)).intValue()));
        }
        f40.m2907M(parcel, 2, arrayList, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
