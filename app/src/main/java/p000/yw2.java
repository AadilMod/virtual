package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class yw2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<yw2> CREATOR = new ue3(8);

    /* JADX INFO: renamed from: a */
    public final List f15142a;

    public yw2(ArrayList arrayList) {
        this.f15142a = arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final JSONArray m8959c() {
        try {
            JSONArray jSONArray = new JSONArray();
            List list = this.f15142a;
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    zw2 zw2Var = (zw2) list.get(i);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) zw2Var.f15757c);
                    jSONArray2.put((int) zw2Var.f15756b);
                    jSONArray2.put((int) zw2Var.f15757c);
                    jSONArray.put(i, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            C0933v1.m7863j("Error encoding UvmEntries to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yw2)) {
            return false;
        }
        List list = ((yw2) obj).f15142a;
        List list2 = this.f15142a;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        List list = this.f15142a;
        return Arrays.hashCode(new Object[]{list == null ? null : new HashSet(list)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2907M(parcel, 1, this.f15142a, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
