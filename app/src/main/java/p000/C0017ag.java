package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: renamed from: ag */
/* JADX INFO: loaded from: classes.dex */
public final class C0017ag implements Parcelable {
    public static final Parcelable.Creator<C0017ag> CREATOR = new c83(6);

    /* JADX INFO: renamed from: A */
    public Integer f233A;

    /* JADX INFO: renamed from: B */
    public Integer f234B;

    /* JADX INFO: renamed from: C */
    public Integer f235C;

    /* JADX INFO: renamed from: D */
    public Integer f236D;

    /* JADX INFO: renamed from: E */
    public Integer f237E;

    /* JADX INFO: renamed from: F */
    public Integer f238F;

    /* JADX INFO: renamed from: G */
    public Integer f239G;

    /* JADX INFO: renamed from: H */
    public Integer f240H;

    /* JADX INFO: renamed from: I */
    public Integer f241I;

    /* JADX INFO: renamed from: J */
    public Boolean f242J;

    /* JADX INFO: renamed from: K */
    public Integer f243K;

    /* JADX INFO: renamed from: a */
    public int f244a;

    /* JADX INFO: renamed from: b */
    public Integer f245b;

    /* JADX INFO: renamed from: c */
    public Integer f246c;

    /* JADX INFO: renamed from: d */
    public Integer f247d;

    /* JADX INFO: renamed from: e */
    public Integer f248e;

    /* JADX INFO: renamed from: f */
    public Integer f249f;

    /* JADX INFO: renamed from: m */
    public Integer f250m;

    /* JADX INFO: renamed from: n */
    public Integer f251n;

    /* JADX INFO: renamed from: o */
    public int f252o;

    /* JADX INFO: renamed from: p */
    public String f253p;

    /* JADX INFO: renamed from: q */
    public int f254q;

    /* JADX INFO: renamed from: r */
    public int f255r;

    /* JADX INFO: renamed from: s */
    public int f256s;

    /* JADX INFO: renamed from: t */
    public Locale f257t;

    /* JADX INFO: renamed from: u */
    public CharSequence f258u;

    /* JADX INFO: renamed from: v */
    public CharSequence f259v;

    /* JADX INFO: renamed from: w */
    public int f260w;

    /* JADX INFO: renamed from: x */
    public int f261x;

    /* JADX INFO: renamed from: y */
    public Integer f262y;

    /* JADX INFO: renamed from: z */
    public Boolean f263z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f244a);
        parcel.writeSerializable(this.f245b);
        parcel.writeSerializable(this.f246c);
        parcel.writeSerializable(this.f247d);
        parcel.writeSerializable(this.f248e);
        parcel.writeSerializable(this.f249f);
        parcel.writeSerializable(this.f250m);
        parcel.writeSerializable(this.f251n);
        parcel.writeInt(this.f252o);
        parcel.writeString(this.f253p);
        parcel.writeInt(this.f254q);
        parcel.writeInt(this.f255r);
        parcel.writeInt(this.f256s);
        CharSequence charSequence = this.f258u;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f259v;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f260w);
        parcel.writeSerializable(this.f262y);
        parcel.writeSerializable(this.f233A);
        parcel.writeSerializable(this.f234B);
        parcel.writeSerializable(this.f235C);
        parcel.writeSerializable(this.f236D);
        parcel.writeSerializable(this.f237E);
        parcel.writeSerializable(this.f238F);
        parcel.writeSerializable(this.f241I);
        parcel.writeSerializable(this.f239G);
        parcel.writeSerializable(this.f240H);
        parcel.writeSerializable(this.f263z);
        parcel.writeSerializable(this.f257t);
        parcel.writeSerializable(this.f242J);
        parcel.writeSerializable(this.f243K);
    }
}
