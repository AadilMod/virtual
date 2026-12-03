package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: tw */
/* JADX INFO: loaded from: classes.dex */
public final class C0890tw {

    /* JADX INFO: renamed from: n */
    public static final SparseIntArray f12540n;

    /* JADX INFO: renamed from: a */
    public float f12541a;

    /* JADX INFO: renamed from: b */
    public float f12542b;

    /* JADX INFO: renamed from: c */
    public float f12543c;

    /* JADX INFO: renamed from: d */
    public float f12544d;

    /* JADX INFO: renamed from: e */
    public float f12545e;

    /* JADX INFO: renamed from: f */
    public float f12546f;

    /* JADX INFO: renamed from: g */
    public float f12547g;

    /* JADX INFO: renamed from: h */
    public int f12548h;

    /* JADX INFO: renamed from: i */
    public float f12549i;

    /* JADX INFO: renamed from: j */
    public float f12550j;

    /* JADX INFO: renamed from: k */
    public float f12551k;

    /* JADX INFO: renamed from: l */
    public boolean f12552l;

    /* JADX INFO: renamed from: m */
    public float f12553m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12540n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* JADX INFO: renamed from: a */
    public final void m7603a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c32.f1561i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f12540n.get(index)) {
                case 1:
                    this.f12541a = typedArrayObtainStyledAttributes.getFloat(index, this.f12541a);
                    break;
                case 2:
                    this.f12542b = typedArrayObtainStyledAttributes.getFloat(index, this.f12542b);
                    break;
                case 3:
                    this.f12543c = typedArrayObtainStyledAttributes.getFloat(index, this.f12543c);
                    break;
                case 4:
                    this.f12544d = typedArrayObtainStyledAttributes.getFloat(index, this.f12544d);
                    break;
                case 5:
                    this.f12545e = typedArrayObtainStyledAttributes.getFloat(index, this.f12545e);
                    break;
                case 6:
                    this.f12546f = typedArrayObtainStyledAttributes.getDimension(index, this.f12546f);
                    break;
                case 7:
                    this.f12547g = typedArrayObtainStyledAttributes.getDimension(index, this.f12547g);
                    break;
                case 8:
                    this.f12549i = typedArrayObtainStyledAttributes.getDimension(index, this.f12549i);
                    break;
                case 9:
                    this.f12550j = typedArrayObtainStyledAttributes.getDimension(index, this.f12550j);
                    break;
                case 10:
                    this.f12551k = typedArrayObtainStyledAttributes.getDimension(index, this.f12551k);
                    break;
                case 11:
                    this.f12552l = true;
                    this.f12553m = typedArrayObtainStyledAttributes.getDimension(index, this.f12553m);
                    break;
                case 12:
                    this.f12548h = C0927uw.m7820e(typedArrayObtainStyledAttributes, index, this.f12548h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
