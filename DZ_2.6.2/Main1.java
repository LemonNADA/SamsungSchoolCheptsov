interface Moveable {
    void move(float dx, float dy);
    void resize(float koeff);
}

abstract class Figure {
    protected float x;
    protected float y;

    public Figure(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract float getArea();
    public abstract float getPerimeter();
}


class Rectangle extends Figure implements Moveable {
    private float height;
    private float width;

    public Rectangle(float x, float y, float height, float width) {
        super(x, y);
        this.height = height;
        this.width = width;
    }

    @Override
    public float getArea() {
        return height * width;
    }

    @Override
    public float getPerimeter() {
        return 2 * (height + width);
    }

    @Override
    public void move(float dx, float dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void resize(float koeff) {
        height *= koeff;
        width *= koeff;
    }

    @Override
    public String toString() {
        float centerX = x + width / 2.0f;
        float centerY = y + height / 2.0f;
        return "Rectangle\n" +
            "Center: (" + centerX + ", " + centerY + ")\n" +
            "Height: " + height + "\n" +
            "Width: " + width;
    }
}

class Circle extends Figure implements Moveable {
    private float radius;

    public Circle(float x, float y, float radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public float getArea() {
        return (float) (Math.PI * radius * radius);
    }

    @Override
    public float getPerimeter() {
        return (float) (2 * Math.PI * radius);
    }

    @Override
    public void move(float dx, float dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void resize(float koeff) {
        radius *= koeff;
    }

    @Override
    public String toString() {
        return "Circle\n" +
            "Center: (" + x + ", " + y + ")\n" +
            "Radius: " + radius;
    }
}