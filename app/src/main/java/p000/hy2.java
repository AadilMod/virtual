package p000;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class hy2 extends gy2 {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f5282d;

    /* JADX INFO: renamed from: e */
    public final Parcel f5283e;

    /* JADX INFO: renamed from: f */
    public final int f5284f;

    /* JADX INFO: renamed from: g */
    public final int f5285g;

    /* JADX INFO: renamed from: h */
    public final String f5286h;

    /* JADX INFO: renamed from: i */
    public int f5287i;

    /* JADX INFO: renamed from: j */
    public int f5288j;

    /* JADX INFO: renamed from: k */
    public int f5289k;

    public hy2(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0942va(0), new C0942va(0), new C0942va(0));
    }

    @Override // p000.gy2
    /* JADX INFO: renamed from: a */
    public final hy2 mo3572a() {
        Parcel parcel = this.f5283e;
        int iDataPosition = parcel.dataPosition();
        int i = this.f5288j;
        if (i == this.f5284f) {
            i = this.f5285g;
        }
        return new hy2(parcel, iDataPosition, i, li2.m5071l(new StringBuilder(), this.f5286h, "  "), this.f4742a, this.f4743b, this.f4744c);
    }

    @Override // p000.gy2
    /* JADX INFO: renamed from: e */
    public final boolean mo3576e(int i) {
        while (true) {
            int i2 = this.f5288j;
            int i3 = this.f5289k;
            if (i2 >= this.f5285g) {
                return i3 == i;
            }
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.f5288j;
            Parcel parcel = this.f5283e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f5289k = parcel.readInt();
            this.f5288j += i5;
        }
    }

    @Override // p000.gy2
    /* JADX INFO: renamed from: i */
    public final void mo3580i(int i) {
        int i2 = this.f5287i;
        SparseIntArray sparseIntArray = this.f5282d;
        Parcel parcel = this.f5283e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.f5287i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public hy2(Parcel parcel, int i, int i2, String str, C0942va c0942va, C0942va c0942va2, C0942va c0942va3) {
        super(c0942va, c0942va2, c0942va3);
        this.f5282d = new SparseIntArray();
        this.f5287i = -1;
        this.f5289k = -1;
        this.f5283e = parcel;
        this.f5284f = i;
        this.f5285g = i2;
        this.f5288j = i;
        this.f5286h = str;
    }
}
