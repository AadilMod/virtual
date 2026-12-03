package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z63 extends AbstractC0333f1 {
    public static final Parcelable.Creator<z63> CREATOR = new a72(24);

    /* JADX INFO: renamed from: a */
    public final int f15275a;

    /* JADX INFO: renamed from: b */
    public final HashMap f15276b;

    /* JADX INFO: renamed from: c */
    public final String f15277c;

    public z63(int i, String str, ArrayList arrayList) {
        this.f15275a = i;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            x63 x63Var = (x63) arrayList.get(i2);
            String str2 = x63Var.f14265b;
            ArrayList arrayList2 = x63Var.f14266c;
            HashMap map2 = new HashMap();
            do0.m2306i(arrayList2);
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                y63 y63Var = (y63) arrayList2.get(i3);
                map2.put(y63Var.f14756b, y63Var.f14757c);
            }
            map.put(str2, map2);
        }
        this.f15276b = map;
        do0.m2306i(str);
        this.f15277c = str;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map3 = (Map) map.get((String) it.next());
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                ((ij0) map3.get((String) it2.next())).f5618p = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap map = this.f15276b;
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map2.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f15275a);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f15276b;
        for (String str : map.keySet()) {
            arrayList.add(new x63((Map) map.get(str), str));
        }
        f40.m2907M(parcel, 2, arrayList, false);
        f40.m2904I(parcel, 3, this.f15277c, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
