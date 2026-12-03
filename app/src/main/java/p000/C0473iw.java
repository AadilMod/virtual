package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;

/* JADX INFO: renamed from: iw */
/* JADX INFO: loaded from: classes.dex */
public final class C0473iw {

    /* JADX INFO: renamed from: a */
    public boolean f5834a = false;

    /* JADX INFO: renamed from: b */
    public int f5835b;

    /* JADX INFO: renamed from: c */
    public int f5836c;

    /* JADX INFO: renamed from: d */
    public float f5837d;

    /* JADX INFO: renamed from: e */
    public String f5838e;

    /* JADX INFO: renamed from: f */
    public boolean f5839f;

    /* JADX INFO: renamed from: g */
    public int f5840g;

    public C0473iw(C0473iw c0473iw, Object obj) {
        c0473iw.getClass();
        this.f5835b = c0473iw.f5835b;
        m4217b(obj);
    }

    /* JADX INFO: renamed from: a */
    public static void m4216a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c32.f1556d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i = 0;
        boolean z = false;
        Object objValueOf = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            int i3 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i4 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i4 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i4 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i3 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i = i3;
                            }
                        }
                        i = 7;
                    }
                }
                i = i4;
            }
        }
        if (string != null && objValueOf != null) {
            C0473iw c0473iw = new C0473iw();
            c0473iw.f5835b = i;
            c0473iw.f5834a = z;
            c0473iw.m4217b(objValueOf);
            map.put(string, c0473iw);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final void m4217b(Object obj) {
        switch (li2.m5079t(this.f5835b)) {
            case 0:
            case 7:
                this.f5836c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f5837d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f5840g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f5838e = (String) obj;
                break;
            case 5:
                this.f5839f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f5837d = ((Float) obj).floatValue();
                break;
        }
    }
}
