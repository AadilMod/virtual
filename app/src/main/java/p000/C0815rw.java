package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: rw */
/* JADX INFO: loaded from: classes.dex */
public final class C0815rw {

    /* JADX INFO: renamed from: j */
    public static final SparseIntArray f11691j;

    /* JADX INFO: renamed from: a */
    public int f11692a;

    /* JADX INFO: renamed from: b */
    public int f11693b;

    /* JADX INFO: renamed from: c */
    public int f11694c;

    /* JADX INFO: renamed from: d */
    public float f11695d;

    /* JADX INFO: renamed from: e */
    public float f11696e;

    /* JADX INFO: renamed from: f */
    public float f11697f;

    /* JADX INFO: renamed from: g */
    public int f11698g;

    /* JADX INFO: renamed from: h */
    public String f11699h;

    /* JADX INFO: renamed from: i */
    public int f11700i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11691j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* JADX INFO: renamed from: a */
    public final void m7096a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c32.f1558f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f11691j.get(index)) {
                case 1:
                    this.f11696e = typedArrayObtainStyledAttributes.getFloat(index, this.f11696e);
                    break;
                case 2:
                    this.f11694c = typedArrayObtainStyledAttributes.getInt(index, this.f11694c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = r43.f11360a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f11692a = C0927uw.m7820e(typedArrayObtainStyledAttributes, index, this.f11692a);
                    break;
                case 6:
                    this.f11693b = typedArrayObtainStyledAttributes.getInteger(index, this.f11693b);
                    break;
                case 7:
                    this.f11695d = typedArrayObtainStyledAttributes.getFloat(index, this.f11695d);
                    break;
                case 8:
                    this.f11698g = typedArrayObtainStyledAttributes.getInteger(index, this.f11698g);
                    break;
                case 9:
                    this.f11697f = typedArrayObtainStyledAttributes.getFloat(index, this.f11697f);
                    break;
                case 10:
                    int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        this.f11700i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i2 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f11699h = string;
                        if (string.indexOf("/") > 0) {
                            this.f11700i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f11700i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
