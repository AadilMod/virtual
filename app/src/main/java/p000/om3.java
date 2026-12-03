package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class om3 extends vf3 {
    public static final Parcelable.Creator<om3> CREATOR = new ue3(29);

    /* JADX INFO: renamed from: f */
    public static final HashMap f9855f;

    /* JADX INFO: renamed from: a */
    public final HashSet f9856a;

    /* JADX INFO: renamed from: b */
    public final int f9857b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9858c;

    /* JADX INFO: renamed from: d */
    public final int f9859d;

    /* JADX INFO: renamed from: e */
    public final jo3 f9860e;

    static {
        HashMap map = new HashMap();
        f9855f = map;
        map.put("authenticatorData", new ij0(11, true, 11, true, "authenticatorData", 2, hp3.class));
        map.put("progress", new ij0(11, false, 11, false, "progress", 4, jo3.class));
    }

    public om3(HashSet hashSet, int i, ArrayList arrayList, int i2, jo3 jo3Var) {
        this.f9856a = hashSet;
        this.f9857b = i;
        this.f9858c = arrayList;
        this.f9859d = i2;
        this.f9860e = jo3Var;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map mo3041a() {
        return f9855f;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: b */
    public final Object mo3820b(ij0 ij0Var) {
        int i = ij0Var.f5615m;
        if (i == 1) {
            return Integer.valueOf(this.f9857b);
        }
        if (i == 2) {
            return this.f9858c;
        }
        if (i == 4) {
            return this.f9860e;
        }
        C0933v1.m7860g(hl0.m3740e(i, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: d */
    public final boolean mo3821d(ij0 ij0Var) {
        return this.f9856a.contains(Integer.valueOf(ij0Var.f5615m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        HashSet hashSet = this.f9856a;
        if (hashSet.contains(1)) {
            f40.m2915V(parcel, 1, 4);
            parcel.writeInt(this.f9857b);
        }
        if (hashSet.contains(2)) {
            f40.m2907M(parcel, 2, this.f9858c, true);
        }
        if (hashSet.contains(3)) {
            f40.m2915V(parcel, 3, 4);
            parcel.writeInt(this.f9859d);
        }
        if (hashSet.contains(4)) {
            f40.m2903H(parcel, 4, this.f9860e, i, true);
        }
        f40.m2926d0(parcel, iM2916W);
    }
}
