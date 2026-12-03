package p000;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class vm3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<vm3> CREATOR = new in3(0);

    /* JADX INFO: renamed from: a */
    public final String f13448a;

    /* JADX INFO: renamed from: b */
    public final boolean f13449b;

    /* JADX INFO: renamed from: c */
    public final boolean f13450c;

    /* JADX INFO: renamed from: d */
    public final Context f13451d;

    /* JADX INFO: renamed from: e */
    public final boolean f13452e;

    /* JADX INFO: renamed from: f */
    public final boolean f13453f;

    /* JADX INFO: renamed from: m */
    public final boolean f13454m;

    public vm3(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4, boolean z5) {
        this.f13448a = str;
        this.f13449b = z;
        this.f13450c = z2;
        this.f13451d = (Context) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder));
        this.f13452e = z3;
        this.f13453f = z4;
        this.f13454m = z5;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f13448a, false);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f13449b ? 1 : 0);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f13450c ? 1 : 0);
        f40.m2901D(parcel, 4, ObjectWrapper.wrap(this.f13451d));
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f13452e ? 1 : 0);
        f40.m2915V(parcel, 6, 4);
        parcel.writeInt(this.f13453f ? 1 : 0);
        f40.m2915V(parcel, 8, 4);
        parcel.writeInt(this.f13454m ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
