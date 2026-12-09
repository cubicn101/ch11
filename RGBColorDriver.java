
public class RGBColorDriver {

    public static void main(String[] args) {

        // B3a - 6-colour gradient
        System.out.println("B3a - Gradient");

        for (int i = 0; i < 6; i++) {
            int red = 255 - 255 * i / 5;
            int green = 0;
            int blue = 255 * i / 5;

            RGBColor color = new RGBColor(red, green, blue);

            System.out.println(color.toHex() + " " + color);
        }

        System.out.println();


        // B3b - Trace
        System.out.println("B3b - Trace");

        RGBColor c1 = new RGBColor(200, 100, 300);
        RGBColor c2 = c1;
        RGBColor c3 = new RGBColor(200, 100, 255);

        System.out.println(c1);
        System.out.println(c1 == c3);
        System.out.println(c1.equals(c3));

        c2.brighten(50);
        System.out.println(c1);

        RGBColor c4 = c1.mix(c3);
        System.out.println(c4);

        c4.inverse();
        System.out.println(c4.toHex());

        System.out.println(c1 == c2);

        System.out.println();


        // B3c - Darkest colour
        System.out.println("B3c - Darkest");

        RGBColor teal = new RGBColor(14, 91, 102);
        RGBColor amber = new RGBColor(155, 20, 88);
        RGBColor paper = new RGBColor(242, 243, 241);

        RGBColor result = darkest(teal, amber, paper);

        System.out.println(result);
        System.out.println(darkest(teal, amber, paper) == teal);
        System.out.println(darkest(paper, amber, teal) == teal);
    }


    // B3c - Client method
    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {

        RGBColor answer = a;

        if (b.brightness() < answer.brightness()) {
            answer = b;
        }

        if (c.brightness() < answer.brightness()) {
            answer = c;
        }

        return answer;
    }
}
/***1. Why does changing c2 change c1?**

Because c1 and c2 reference the same mutable RGBColor object. Calling brighten() through c2 changes the object, so c1 reflects the same changes.

**2. Why does c1 == c3 print false while c1.equals(c3) prints true?**

Because c1 and c3 reference two different objects, so == returns false. However, equals() compares their RGB values, which are identical.

**3. Why is the hex code on the second-last line not the inverse colour?**

Because inverse() returns a new RGBColor object without modifying c4. Since the returned object is not stored, c4 remains unchanged.*/
