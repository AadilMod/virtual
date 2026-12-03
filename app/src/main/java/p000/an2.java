package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class an2 extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class[] f356e;

    /* JADX INFO: renamed from: f */
    public static final Class[] f357f;

    /* JADX INFO: renamed from: a */
    public final Object[] f358a;

    /* JADX INFO: renamed from: b */
    public final Object[] f359b;

    /* JADX INFO: renamed from: c */
    public final Context f360c;

    /* JADX INFO: renamed from: d */
    public Object f361d;

    static {
        Class[] clsArr = {Context.class};
        f356e = clsArr;
        f357f = clsArr;
    }

    public an2(Context context) {
        super(context);
        this.f360c = context;
        Object[] objArr = {context};
        this.f358a = objArr;
        this.f359b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m300a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m300a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m301b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        zm2 zm2Var = new zm2(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    pt1.m6575i("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                pt1.m6575i("Unexpected end of document");
                return;
            }
            Menu menu2 = zm2Var.f15616a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f360c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k32.f6520p);
                        zm2Var.f15617b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        zm2Var.f15618c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        zm2Var.f15619d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        zm2Var.f15620e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        zm2Var.f15621f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        zm2Var.f15622g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, k32.f6521q);
                        zm2Var.f15624i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        zm2Var.f15625j = (typedArrayObtainStyledAttributes2.getInt(5, zm2Var.f15618c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, zm2Var.f15619d) & 65535);
                        zm2Var.f15626k = typedArrayObtainStyledAttributes2.getText(7);
                        zm2Var.f15627l = typedArrayObtainStyledAttributes2.getText(8);
                        zm2Var.f15628m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        zm2Var.f15629n = string == null ? (char) 0 : string.charAt(0);
                        zm2Var.f15630o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        zm2Var.f15631p = string2 == null ? (char) 0 : string2.charAt(0);
                        zm2Var.f15632q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            zm2Var.f15633r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            zm2Var.f15633r = zm2Var.f15620e;
                        }
                        zm2Var.f15634s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        zm2Var.f15635t = typedArrayObtainStyledAttributes2.getBoolean(4, zm2Var.f15621f);
                        zm2Var.f15636u = typedArrayObtainStyledAttributes2.getBoolean(1, zm2Var.f15622g);
                        zm2Var.f15637v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        zm2Var.f15640y = typedArrayObtainStyledAttributes2.getString(12);
                        zm2Var.f15638w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        zm2Var.f15639x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && zm2Var.f15638w == 0 && zm2Var.f15639x == null) {
                            zm2Var.f15641z = (il1) zm2Var.m9227a(string3, f357f, this.f359b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            zm2Var.f15641z = null;
                        }
                        zm2Var.f15611A = typedArrayObtainStyledAttributes2.getText(17);
                        zm2Var.f15612B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            zm2Var.f15614D = pc0.m6445c(typedArrayObtainStyledAttributes2.getInt(19, -1), zm2Var.f15614D);
                        } else {
                            zm2Var.f15614D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = by0.m1248m(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            zm2Var.f15613C = colorStateList;
                        } else {
                            zm2Var.f15613C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        zm2Var.f15623h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        zm2Var.f15623h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(zm2Var.f15617b, zm2Var.f15624i, zm2Var.f15625j, zm2Var.f15626k);
                        zm2Var.m9228b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        m301b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        zm2Var.f15617b = 0;
                        zm2Var.f15618c = 0;
                        zm2Var.f15619d = 0;
                        zm2Var.f15620e = 0;
                        zm2Var.f15621f = true;
                        zm2Var.f15622g = true;
                    } else if (name3.equals("item")) {
                        if (!zm2Var.f15623h) {
                            il1 il1Var = zm2Var.f15641z;
                            if (il1Var == null || !il1Var.f5655b.hasSubMenu()) {
                                zm2Var.f15623h = true;
                                zm2Var.m9228b(menu2.add(zm2Var.f15617b, zm2Var.f15624i, zm2Var.f15625j, zm2Var.f15626k));
                            } else {
                                zm2Var.f15623h = true;
                                zm2Var.m9228b(menu2.addSubMenu(zm2Var.f15617b, zm2Var.f15624i, zm2Var.f15625j, zm2Var.f15626k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof el1)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f360c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof el1) {
                    el1 el1Var = (el1) menu;
                    if (!el1Var.f3564v) {
                        el1Var.m2778w();
                        z = true;
                    }
                }
                m301b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((el1) menu).m2777v();
                }
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((el1) menu).m2777v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
