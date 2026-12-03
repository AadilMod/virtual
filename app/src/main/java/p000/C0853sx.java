package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: sx */
/* JADX INFO: loaded from: classes.dex */
public final class C0853sx extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public AbstractC0741px f12136a;

    /* JADX INFO: renamed from: b */
    public boolean f12137b;

    /* JADX INFO: renamed from: c */
    public final int f12138c;

    /* JADX INFO: renamed from: d */
    public final int f12139d;

    /* JADX INFO: renamed from: e */
    public final int f12140e;

    /* JADX INFO: renamed from: f */
    public final int f12141f;

    /* JADX INFO: renamed from: g */
    public int f12142g;

    /* JADX INFO: renamed from: h */
    public int f12143h;

    /* JADX INFO: renamed from: i */
    public int f12144i;

    /* JADX INFO: renamed from: j */
    public int f12145j;

    /* JADX INFO: renamed from: k */
    public View f12146k;

    /* JADX INFO: renamed from: l */
    public View f12147l;

    /* JADX INFO: renamed from: m */
    public boolean f12148m;

    /* JADX INFO: renamed from: n */
    public boolean f12149n;

    /* JADX INFO: renamed from: o */
    public final Rect f12150o;

    public C0853sx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12137b = false;
        this.f12138c = 0;
        this.f12139d = 0;
        this.f12140e = -1;
        this.f12141f = -1;
        this.f12142g = 0;
        this.f12143h = 0;
        this.f12150o = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d32.f2842b);
        this.f12138c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f12141f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f12139d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f12140e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f12142g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f12143h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f12137b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f613z;
            AbstractC0741px abstractC0741px = null;
            if (!TextUtils.isEmpty(string)) {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f613z;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f610B;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f609A);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0741px = (AbstractC0741px) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    C0933v1.m7863j("Could not inflate Behavior subclass ".concat(string), e);
                    throw null;
                }
            }
            this.f12136a = abstractC0741px;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0741px abstractC0741px2 = this.f12136a;
        if (abstractC0741px2 != null) {
            abstractC0741px2.mo1563g(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7369a(int i) {
        if (i == 0) {
            return this.f12148m;
        }
        if (i != 1) {
            return false;
        }
        return this.f12149n;
    }

    public C0853sx() {
        super(-2, -2);
        this.f12137b = false;
        this.f12138c = 0;
        this.f12139d = 0;
        this.f12140e = -1;
        this.f12141f = -1;
        this.f12142g = 0;
        this.f12143h = 0;
        this.f12150o = new Rect();
    }

    public C0853sx(C0853sx c0853sx) {
        super((ViewGroup.MarginLayoutParams) c0853sx);
        this.f12137b = false;
        this.f12138c = 0;
        this.f12139d = 0;
        this.f12140e = -1;
        this.f12141f = -1;
        this.f12142g = 0;
        this.f12143h = 0;
        this.f12150o = new Rect();
    }

    public C0853sx(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f12137b = false;
        this.f12138c = 0;
        this.f12139d = 0;
        this.f12140e = -1;
        this.f12141f = -1;
        this.f12142g = 0;
        this.f12143h = 0;
        this.f12150o = new Rect();
    }

    public C0853sx(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f12137b = false;
        this.f12138c = 0;
        this.f12139d = 0;
        this.f12140e = -1;
        this.f12141f = -1;
        this.f12142g = 0;
        this.f12143h = 0;
        this.f12150o = new Rect();
    }
}
