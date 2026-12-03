package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aa2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<aa2> CREATOR = new ue3(15);

    /* JADX INFO: renamed from: a */
    public final Bundle f150a;

    /* JADX INFO: renamed from: b */
    public final List f151b;

    public aa2(Bundle bundle, ArrayList arrayList) {
        this.f150a = bundle;
        this.f151b = arrayList;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z92 z92Var = (z92) obj;
            map.put(z92Var.f15327b, z92Var);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f150a);
        f40.m2907M(parcel, 2, this.f151b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
