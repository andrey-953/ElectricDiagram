package horizonSimple.electrical.packet;

import horizonSimple.electrical.Element;
import horizonSimple.electrical.ElementDrawable;

public interface ElementInfo {
    public String getName();
    public Element create();
    public ElementDrawable getDrawable();
}
