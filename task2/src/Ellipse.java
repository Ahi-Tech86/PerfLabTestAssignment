import java.math.BigDecimal;

public class Ellipse {
    private BigDecimal centerX;
    private BigDecimal centerY;
    private BigDecimal radiusA;
    private BigDecimal radiusB;

    public Ellipse() {
    }

    public Ellipse(BigDecimal centerX, BigDecimal centerY, BigDecimal radiusA, BigDecimal radiusB) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radiusA = radiusA;
        this.radiusB = radiusB;
    }

    public BigDecimal getCenterX() {
        return centerX;
    }

    public void setCenterX(BigDecimal centerX) {
        this.centerX = centerX;
    }

    public BigDecimal getCenterY() {
        return centerY;
    }

    public void setCenterY(BigDecimal centerY) {
        this.centerY = centerY;
    }

    public BigDecimal getRadiusA() {
        return radiusA;
    }

    public void setRadiusA(BigDecimal radiusA) {
        this.radiusA = radiusA;
    }

    public BigDecimal getRadiusB() {
        return radiusB;
    }

    public void setRadiusB(BigDecimal radiusB) {
        this.radiusB = radiusB;
    }

    @Override
    public String toString() {
        return "Ellipse{" +
                "centerX=" + centerX +
                ", centerY=" + centerY +
                ", radiusX=" + radiusA +
                ", radiusY=" + radiusB +
                '}';
    }
}
