package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;

/* JADX INFO: renamed from: nw */
/* JADX INFO: loaded from: classes.dex */
public final class C0658nw {

    /* JADX INFO: renamed from: a */
    public final float f8710a;

    /* JADX INFO: renamed from: b */
    public final float f8711b;

    /* JADX INFO: renamed from: c */
    public final float f8712c;

    /* JADX INFO: renamed from: d */
    public final float f8713d;

    /* JADX INFO: renamed from: e */
    public final int f8714e;

    public C0658nw(Context context, XmlResourceParser xmlResourceParser) {
        this.f8710a = Float.NaN;
        this.f8711b = Float.NaN;
        this.f8712c = Float.NaN;
        this.f8713d = Float.NaN;
        this.f8714e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c32.f1562j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f8714e);
                this.f8714e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C0927uw().m7823a(context, resourceId);
                }
            } else if (index == 1) {
                this.f8713d = typedArrayObtainStyledAttributes.getDimension(index, this.f8713d);
            } else if (index == 2) {
                this.f8711b = typedArrayObtainStyledAttributes.getDimension(index, this.f8711b);
            } else if (index == 3) {
                this.f8712c = typedArrayObtainStyledAttributes.getDimension(index, this.f8712c);
            } else if (index == 4) {
                this.f8710a = typedArrayObtainStyledAttributes.getDimension(index, this.f8710a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
