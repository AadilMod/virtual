package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.aadil.virtual.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class yc0 extends ListView {

    /* JADX INFO: renamed from: a */
    public final Rect f14844a;

    /* JADX INFO: renamed from: b */
    public int f14845b;

    /* JADX INFO: renamed from: c */
    public int f14846c;

    /* JADX INFO: renamed from: d */
    public int f14847d;

    /* JADX INFO: renamed from: e */
    public int f14848e;

    /* JADX INFO: renamed from: f */
    public int f14849f;

    /* JADX INFO: renamed from: m */
    public wc0 f14850m;

    /* JADX INFO: renamed from: n */
    public boolean f14851n;

    /* JADX INFO: renamed from: o */
    public final boolean f14852o;

    /* JADX INFO: renamed from: p */
    public boolean f14853p;

    /* JADX INFO: renamed from: q */
    public ae1 f14854q;

    /* JADX INFO: renamed from: r */
    public RunnableC0479j1 f14855r;

    public yc0(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f14844a = new Rect();
        this.f14845b = 0;
        this.f14846c = 0;
        this.f14847d = 0;
        this.f14848e = 0;
        this.f14852o = z;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m8802a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    /* JADX INFO: renamed from: b */
    public final boolean m8803b(MotionEvent motionEvent, int i) {
        boolean z;
        boolean zM3255e;
        View childAt;
        View childAt2;
        ae1 ae1Var;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z || z2) {
                this.f14853p = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f14849f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            ae1Var = this.f14854q;
            if (z) {
                if (ae1Var == null) {
                    this.f14854q = new ae1(this);
                }
                ae1 ae1Var2 = this.f14854q;
                boolean z3 = ae1Var2.f224v;
                ae1Var2.f224v = true;
                ae1Var2.onTouch(this, motionEvent);
            } else if (ae1Var != null) {
                if (ae1Var.f224v) {
                    ae1Var.m173d();
                }
                ae1Var.f224v = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
            z2 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.f14853p = true;
                drawableHotspotChanged(f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.f14849f;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f14849f = iPointToPosition;
                childAt3.drawableHotspotChanged(f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f14844a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f14845b;
                rect.top -= this.f14846c;
                rect.right += this.f14847d;
                rect.bottom += this.f14848e;
                if (Build.VERSION.SDK_INT >= 33) {
                    zM3255e = AbstractC0371g2.m3255e(this);
                } else {
                    Field field = xc0.f14323a;
                    if (field != null) {
                        try {
                            zM3255e = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            zM3255e = false;
                        }
                    } else {
                        zM3255e = false;
                    }
                }
                if (childAt3.isEnabled() != zM3255e) {
                    boolean z5 = !zM3255e;
                    if (Build.VERSION.SDK_INT >= 33) {
                        AbstractC0371g2.m3259i(this, z5);
                    } else {
                        Field field2 = xc0.f14323a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z5));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f, f2);
                }
                wc0 wc0Var = this.f14850m;
                if (wc0Var != null) {
                    wc0Var.f13819b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z2 = false;
                z = true;
            }
        }
        if (z) {
            this.f14853p = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f14849f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f14853p = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f14849f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        ae1Var = this.f14854q;
        if (z) {
            if (ae1Var == null) {
                this.f14854q = new ae1(this);
            }
            ae1 ae1Var3 = this.f14854q;
            boolean z6 = ae1Var3.f224v;
            ae1Var3.f224v = true;
            ae1Var3.onTouch(this, motionEvent);
        } else if (ae1Var != null) {
            if (ae1Var.f224v) {
                ae1Var.m173d();
            }
            ae1Var.f224v = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f14844a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f14855r != null) {
            return;
        }
        super.drawableStateChanged();
        wc0 wc0Var = this.f14850m;
        if (wc0Var != null) {
            wc0Var.f13819b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f14853p && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f14852o || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f14852o || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f14852o || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f14852o && this.f14851n) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f14855r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 10;
        if (actionMasked == 10 && this.f14855r == null) {
            RunnableC0479j1 runnableC0479j1 = new RunnableC0479j1(this, i2);
            this.f14855r = runnableC0479j1;
            post(runnableC0479j1);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i < 30 || !vc0.f13280d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        vc0.f13277a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        vc0.f13278b.invoke(this, Integer.valueOf(iPointToPosition));
                        vc0.f13279c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f14853p && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f14849f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0479j1 runnableC0479j1 = this.f14855r;
        if (runnableC0479j1 != null) {
            yc0 yc0Var = (yc0) runnableC0479j1.f5931b;
            yc0Var.f14855r = null;
            yc0Var.removeCallbacks(runnableC0479j1);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f14851n = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        wc0 wc0Var = null;
        if (drawable != null) {
            wc0 wc0Var2 = new wc0();
            Drawable drawable2 = wc0Var2.f13818a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            wc0Var2.f13818a = drawable;
            drawable.setCallback(wc0Var2);
            wc0Var2.f13819b = true;
            wc0Var = wc0Var2;
        }
        this.f14850m = wc0Var;
        super.setSelector(wc0Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f14845b = rect.left;
        this.f14846c = rect.top;
        this.f14847d = rect.right;
        this.f14848e = rect.bottom;
    }
}
