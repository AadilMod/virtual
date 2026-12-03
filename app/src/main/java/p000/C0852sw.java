package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: sw */
/* JADX INFO: loaded from: classes.dex */
public final class C0852sw {

    /* JADX INFO: renamed from: a */
    public int f12128a;

    /* JADX INFO: renamed from: b */
    public int f12129b;

    /* JADX INFO: renamed from: c */
    public float f12130c;

    /* JADX INFO: renamed from: d */
    public float f12131d;

    /* JADX INFO: renamed from: a */
    public final void m7368a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c32.f1559g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.f12130c = typedArrayObtainStyledAttributes.getFloat(index, this.f12130c);
            } else if (index == 0) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.f12128a);
                this.f12128a = i2;
                this.f12128a = C0927uw.f13015d[i2];
            } else if (index == 4) {
                this.f12129b = typedArrayObtainStyledAttributes.getInt(index, this.f12129b);
            } else if (index == 3) {
                this.f12131d = typedArrayObtainStyledAttributes.getFloat(index, this.f12131d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
