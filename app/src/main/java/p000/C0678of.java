package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: of */
/* JADX INFO: loaded from: classes.dex */
public final class C0678of implements Parcelable {
    public static final Parcelable.Creator<C0678of> CREATOR = new c83(4);

    /* JADX INFO: renamed from: a */
    public final int[] f8968a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8969b;

    /* JADX INFO: renamed from: c */
    public final int[] f8970c;

    /* JADX INFO: renamed from: d */
    public final int[] f8971d;

    /* JADX INFO: renamed from: e */
    public final int f8972e;

    /* JADX INFO: renamed from: f */
    public final String f8973f;

    /* JADX INFO: renamed from: m */
    public final int f8974m;

    /* JADX INFO: renamed from: n */
    public final int f8975n;

    /* JADX INFO: renamed from: o */
    public final CharSequence f8976o;

    /* JADX INFO: renamed from: p */
    public final int f8977p;

    /* JADX INFO: renamed from: q */
    public final CharSequence f8978q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f8979r;

    /* JADX INFO: renamed from: s */
    public final ArrayList f8980s;

    /* JADX INFO: renamed from: t */
    public final boolean f8981t;

    public C0678of(C0641nf c0641nf) {
        int size = c0641nf.f8413a.size();
        this.f8968a = new int[size * 6];
        if (!c0641nf.f8419g) {
            C0933v1.m7860g("Not on back stack");
            throw null;
        }
        this.f8969b = new ArrayList(size);
        this.f8970c = new int[size];
        this.f8971d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            lt0 lt0Var = (lt0) c0641nf.f8413a.get(i2);
            int i3 = i + 1;
            this.f8968a[i] = lt0Var.f7438a;
            ArrayList arrayList = this.f8969b;
            hs0 hs0Var = lt0Var.f7439b;
            arrayList.add(hs0Var != null ? hs0Var.f5189f : null);
            int[] iArr = this.f8968a;
            iArr[i3] = lt0Var.f7440c ? 1 : 0;
            iArr[i + 2] = lt0Var.f7441d;
            iArr[i + 3] = lt0Var.f7442e;
            int i4 = i + 5;
            iArr[i + 4] = lt0Var.f7443f;
            i += 6;
            iArr[i4] = lt0Var.f7444g;
            this.f8970c[i2] = lt0Var.f7445h.ordinal();
            this.f8971d[i2] = lt0Var.f7446i.ordinal();
        }
        this.f8972e = c0641nf.f8418f;
        this.f8973f = c0641nf.f8421i;
        this.f8974m = c0641nf.f8431s;
        this.f8975n = c0641nf.f8422j;
        this.f8976o = c0641nf.f8423k;
        this.f8977p = c0641nf.f8424l;
        this.f8978q = c0641nf.f8425m;
        this.f8979r = c0641nf.f8426n;
        this.f8980s = c0641nf.f8427o;
        this.f8981t = c0641nf.f8428p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f8968a);
        parcel.writeStringList(this.f8969b);
        parcel.writeIntArray(this.f8970c);
        parcel.writeIntArray(this.f8971d);
        parcel.writeInt(this.f8972e);
        parcel.writeString(this.f8973f);
        parcel.writeInt(this.f8974m);
        parcel.writeInt(this.f8975n);
        TextUtils.writeToParcel(this.f8976o, parcel, 0);
        parcel.writeInt(this.f8977p);
        TextUtils.writeToParcel(this.f8978q, parcel, 0);
        parcel.writeStringList(this.f8979r);
        parcel.writeStringList(this.f8980s);
        parcel.writeInt(this.f8981t ? 1 : 0);
    }

    public C0678of(Parcel parcel) {
        this.f8968a = parcel.createIntArray();
        this.f8969b = parcel.createStringArrayList();
        this.f8970c = parcel.createIntArray();
        this.f8971d = parcel.createIntArray();
        this.f8972e = parcel.readInt();
        this.f8973f = parcel.readString();
        this.f8974m = parcel.readInt();
        this.f8975n = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f8976o = (CharSequence) creator.createFromParcel(parcel);
        this.f8977p = parcel.readInt();
        this.f8978q = (CharSequence) creator.createFromParcel(parcel);
        this.f8979r = parcel.createStringArrayList();
        this.f8980s = parcel.createStringArrayList();
        this.f8981t = parcel.readInt() != 0;
    }
}
