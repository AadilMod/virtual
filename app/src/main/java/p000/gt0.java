package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements Parcelable {
    public static final Parcelable.Creator<gt0> CREATOR = new c83(29);

    /* JADX INFO: renamed from: a */
    public final String f4675a;

    /* JADX INFO: renamed from: b */
    public final String f4676b;

    /* JADX INFO: renamed from: c */
    public final boolean f4677c;

    /* JADX INFO: renamed from: d */
    public final int f4678d;

    /* JADX INFO: renamed from: e */
    public final int f4679e;

    /* JADX INFO: renamed from: f */
    public final String f4680f;

    /* JADX INFO: renamed from: m */
    public final boolean f4681m;

    /* JADX INFO: renamed from: n */
    public final boolean f4682n;

    /* JADX INFO: renamed from: o */
    public final boolean f4683o;

    /* JADX INFO: renamed from: p */
    public final boolean f4684p;

    /* JADX INFO: renamed from: q */
    public final int f4685q;

    /* JADX INFO: renamed from: r */
    public final String f4686r;

    /* JADX INFO: renamed from: s */
    public final int f4687s;

    /* JADX INFO: renamed from: t */
    public final boolean f4688t;

    public gt0(Parcel parcel) {
        this.f4675a = parcel.readString();
        this.f4676b = parcel.readString();
        this.f4677c = parcel.readInt() != 0;
        this.f4678d = parcel.readInt();
        this.f4679e = parcel.readInt();
        this.f4680f = parcel.readString();
        this.f4681m = parcel.readInt() != 0;
        this.f4682n = parcel.readInt() != 0;
        this.f4683o = parcel.readInt() != 0;
        this.f4684p = parcel.readInt() != 0;
        this.f4685q = parcel.readInt();
        this.f4686r = parcel.readString();
        this.f4687s = parcel.readInt();
        this.f4688t = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f4675a);
        sb.append(" (");
        sb.append(this.f4676b);
        sb.append(")}:");
        if (this.f4677c) {
            sb.append(" fromLayout");
        }
        int i = this.f4679e;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f4680f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f4681m) {
            sb.append(" retainInstance");
        }
        if (this.f4682n) {
            sb.append(" removing");
        }
        if (this.f4683o) {
            sb.append(" detached");
        }
        if (this.f4684p) {
            sb.append(" hidden");
        }
        String str2 = this.f4686r;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f4687s);
        }
        if (this.f4688t) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4675a);
        parcel.writeString(this.f4676b);
        parcel.writeInt(this.f4677c ? 1 : 0);
        parcel.writeInt(this.f4678d);
        parcel.writeInt(this.f4679e);
        parcel.writeString(this.f4680f);
        parcel.writeInt(this.f4681m ? 1 : 0);
        parcel.writeInt(this.f4682n ? 1 : 0);
        parcel.writeInt(this.f4683o ? 1 : 0);
        parcel.writeInt(this.f4684p ? 1 : 0);
        parcel.writeInt(this.f4685q);
        parcel.writeString(this.f4686r);
        parcel.writeInt(this.f4687s);
        parcel.writeInt(this.f4688t ? 1 : 0);
    }

    public gt0(hs0 hs0Var) {
        this.f4675a = hs0Var.getClass().getName();
        this.f4676b = hs0Var.f5189f;
        this.f4677c = hs0Var.f5197t;
        this.f4678d = hs0Var.f5157C;
        this.f4679e = hs0Var.f5158D;
        this.f4680f = hs0Var.f5159E;
        this.f4681m = hs0Var.f5162H;
        this.f4682n = hs0Var.f5196s;
        this.f4683o = hs0Var.f5161G;
        this.f4684p = hs0Var.f5160F;
        this.f4685q = hs0Var.f5176V.ordinal();
        this.f4686r = hs0Var.f5192o;
        this.f4687s = hs0Var.f5193p;
        this.f4688t = hs0Var.f5170P;
    }
}
